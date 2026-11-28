package com.graphium.scenarios.ui;

import android.Manifest;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerValue;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.graphium.scenarios.R;
import com.graphium.scenarios.interfaces.OnActionValueListener;
import com.graphium.scenarios.interfaces.OnTriggerValueListener;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WifiPickerBottomSheet extends BottomSheetDialogFragment {

    public static class WifiItem {
        public String ssid;
        public String status;

        public WifiItem(String ssid, String status) {
            this.ssid = ssid;
            this.status = status;
        }
    }

    private TextView tvTitle, tvSubtitle;
    private EditText etSearch;
    private RecyclerView rvList;
    private Button btnCancel, btnConfirmManual, btnGrantPermission;

    private OnActionValueListener mActionListener;
    private ActionInfo mActionInfo;

    private OnTriggerValueListener mTriggerListener;
    private TriggerInfo mTriggerInfo;

    private WifiAdapter mAdapter;

    private final ActivityResultLauncher<String> mPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    refreshWifiList();
                }
            });

    public WifiPickerBottomSheet(OnActionValueListener listener, ActionInfo actionInfo) {
        this.mActionListener = listener;
        this.mActionInfo = actionInfo;
    }

    public WifiPickerBottomSheet(OnTriggerValueListener listener, TriggerInfo triggerInfo) {
        this.mTriggerListener = listener;
        this.mTriggerInfo = triggerInfo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_picker_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tvTitle = view.findViewById(R.id.tv_picker_title);
        tvSubtitle = view.findViewById(R.id.tv_picker_subtitle);
        etSearch = view.findViewById(R.id.et_picker_search);
        rvList = view.findViewById(R.id.rv_picker_list);
        btnCancel = view.findViewById(R.id.btn_cancel);
        btnConfirmManual = view.findViewById(R.id.btn_confirm_manual);
        btnGrantPermission = view.findViewById(R.id.btn_grant_permission);

        tvTitle.setText("Select Wi-Fi Network");
        tvSubtitle.setText("Choose a Wi-Fi network or type custom SSID");
        etSearch.setHint("Type Wi-Fi Network Name (SSID)...");

        btnCancel.setOnClickListener(v -> dismiss());

        btnGrantPermission.setText("Grant Location Permission for Wi-Fi");
        btnGrantPermission.setOnClickListener(v -> mPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION));

        rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        mAdapter = new WifiAdapter(new ArrayList<>(), item -> selectWifi(item.ssid));
        rvList.setAdapter(mAdapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String text = s != null ? s.toString() : "";
                if (mAdapter != null) mAdapter.filter(text);
                btnConfirmManual.setEnabled(!text.trim().isEmpty());
                btnConfirmManual.setAlpha(!text.trim().isEmpty() ? 1.0f : 0.5f);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnConfirmManual.setOnClickListener(v -> {
            String text = etSearch.getText().toString().trim();
            if (!text.isEmpty()) {
                selectWifi(text);
            }
        });

        refreshWifiList();
    }

    private void refreshWifiList() {
        if (getContext() == null) return;

        boolean hasPermission = ContextCompat.checkSelfPermission(getContext(), Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;

        List<WifiItem> wifiList = loadRealWifiNetworks();
        mAdapter.updateData(wifiList);

        if (hasPermission) {
            btnGrantPermission.setVisibility(View.GONE);
            if (wifiList.isEmpty()) {
                tvSubtitle.setText("No saved Wi-Fi networks found on device. Type SSID below.");
            } else {
                tvSubtitle.setText("Showing " + wifiList.size() + " Wi-Fi networks from device.");
            }
        } else {
            btnGrantPermission.setVisibility(View.VISIBLE);
            tvSubtitle.setText("Location permission required to scan active Wi-Fi SSIDs.");
        }
    }

    private void selectWifi(String ssid) {
        if (mActionInfo != null && mActionListener != null) {
            mActionInfo.setValue(new ActionValue(ssid, ssid));
            mActionListener.onActionValue(mActionInfo);
        } else if (mTriggerInfo != null && mTriggerListener != null) {
            mTriggerInfo.setValue(new TriggerValue(ssid, ssid));
            mTriggerListener.onTriggerValue(mTriggerInfo);
        }
        dismiss();
    }

    @SuppressWarnings("deprecation")
    private List<WifiItem> loadRealWifiNetworks() {
        List<WifiItem> list = new ArrayList<>();
        if (getContext() == null) return list;

        Set<String> addedSSIDs = new HashSet<>();

        try {
            WifiManager wm = (WifiManager) getContext().getApplicationContext().getSystemService(Context.WIFI_SERVICE);
            if (wm != null) {
                WifiInfo connectionInfo = wm.getConnectionInfo();
                if (connectionInfo != null && connectionInfo.getSSID() != null) {
                    String current = connectionInfo.getSSID().replace("\"", "").trim();
                    if (!current.isEmpty() && !current.equals("<unknown ssid>")) {
                        list.add(new WifiItem(current, "Currently Connected"));
                        addedSSIDs.add(current);
                    }
                }

                List<WifiConfiguration> configs = wm.getConfiguredNetworks();
                if (configs != null) {
                    for (WifiConfiguration config : configs) {
                        if (config.SSID != null) {
                            String name = config.SSID.replace("\"", "").trim();
                            if (!name.isEmpty() && !addedSSIDs.contains(name)) {
                                list.add(new WifiItem(name, "Saved Network"));
                                addedSSIDs.add(name);
                            }
                        }
                    }
                }
            }
        } catch (Throwable ignored) {}

        return list;
    }

    private static class WifiAdapter extends RecyclerView.Adapter<WifiAdapter.ViewHolder> {
        interface OnWifiClickListener {
            void onWifiClick(WifiItem item);
        }

        private List<WifiItem> mAll;
        private List<WifiItem> mFiltered;
        private final OnWifiClickListener mListener;

        WifiAdapter(List<WifiItem> list, OnWifiClickListener listener) {
            this.mAll = new ArrayList<>(list);
            this.mFiltered = new ArrayList<>(list);
            this.mListener = listener;
        }

        void updateData(List<WifiItem> list) {
            this.mAll = new ArrayList<>(list);
            this.mFiltered = new ArrayList<>(list);
            notifyDataSetChanged();
        }

        void filter(String query) {
            if (query == null || query.trim().isEmpty()) {
                mFiltered = new ArrayList<>(mAll);
            } else {
                String lower = query.toLowerCase().trim();
                mFiltered = new ArrayList<>();
                for (WifiItem item : mAll) {
                    if (item.ssid.toLowerCase().contains(lower)) {
                        mFiltered.add(item);
                    }
                }
            }
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_picker_row, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            WifiItem item = mFiltered.get(position);
            holder.tvTitle.setText(item.ssid);
            holder.tvSubtitle.setText(item.status);
            holder.imgIcon.setImageResource(R.drawable.ic_wifi);

            holder.itemView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onWifiClick(item);
                }
            });
        }

        @Override
        public int getItemCount() {
            return mFiltered.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView imgIcon;
            TextView tvTitle, tvSubtitle;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                imgIcon = itemView.findViewById(R.id.img_item_icon);
                tvTitle = itemView.findViewById(R.id.tv_item_title);
                tvSubtitle = itemView.findViewById(R.id.tv_item_subtitle);
            }
        }
    }
}
