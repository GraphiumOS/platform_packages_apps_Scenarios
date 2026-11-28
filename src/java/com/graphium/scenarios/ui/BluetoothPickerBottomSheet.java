package com.graphium.scenarios.ui;

import android.Manifest;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerValue;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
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
import java.util.List;
import java.util.Set;

public class BluetoothPickerBottomSheet extends BottomSheetDialogFragment {

    public static class BtItem {
        public String name;
        public String address;

        public BtItem(String name, String address) {
            this.name = name;
            this.address = address;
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

    private BtAdapter mAdapter;

    private final ActivityResultLauncher<String> mPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    refreshBtList();
                }
            });

    public BluetoothPickerBottomSheet(OnActionValueListener listener, ActionInfo actionInfo) {
        this.mActionListener = listener;
        this.mActionInfo = actionInfo;
    }

    public BluetoothPickerBottomSheet(OnTriggerValueListener listener, TriggerInfo triggerInfo) {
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

        tvTitle.setText("Select Bluetooth Device");
        tvSubtitle.setText("Choose a paired Bluetooth device or type device name");
        etSearch.setHint("Type Bluetooth Device Name...");

        btnCancel.setOnClickListener(v -> dismiss());

        btnGrantPermission.setText("Grant Bluetooth Permission");
        btnGrantPermission.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                mPermissionLauncher.launch(Manifest.permission.BLUETOOTH_CONNECT);
            } else {
                mPermissionLauncher.launch(Manifest.permission.BLUETOOTH);
            }
        });

        rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        mAdapter = new BtAdapter(new ArrayList<>(), item -> selectDevice(item.name, item.address));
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
                selectDevice(text, text);
            }
        });

        refreshBtList();
    }

    private void refreshBtList() {
        if (getContext() == null) return;

        boolean hasPermission = true;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            hasPermission = ContextCompat.checkSelfPermission(getContext(), Manifest.permission.BLUETOOTH_CONNECT)
                    == PackageManager.PERMISSION_GRANTED;
        }

        List<BtItem> btList = loadRealBluetoothDevices();
        mAdapter.updateData(btList);

        if (hasPermission) {
            btnGrantPermission.setVisibility(View.GONE);
            if (btList.isEmpty()) {
                tvSubtitle.setText("No paired Bluetooth devices found on device. Type device name below.");
            } else {
                tvSubtitle.setText("Showing " + btList.size() + " paired Bluetooth devices.");
            }
        } else {
            btnGrantPermission.setVisibility(View.VISIBLE);
            tvSubtitle.setText("Bluetooth permission required to read paired devices.");
        }
    }

    private void selectDevice(String name, String address) {
        if (mActionInfo != null && mActionListener != null) {
            mActionInfo.setValue(new ActionValue(name, address));
            mActionListener.onActionValue(mActionInfo);
        } else if (mTriggerInfo != null && mTriggerListener != null) {
            mTriggerInfo.setValue(new TriggerValue(name, address));
            mTriggerListener.onTriggerValue(mTriggerInfo);
        }
        dismiss();
    }

    @SuppressWarnings("deprecation")
    private List<BtItem> loadRealBluetoothDevices() {
        List<BtItem> list = new ArrayList<>();
        if (getContext() == null) return list;

        try {
            BluetoothAdapter adapter = null;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                BluetoothManager bm = (BluetoothManager) getContext().getSystemService(Context.BLUETOOTH_SERVICE);
                if (bm != null) adapter = bm.getAdapter();
            }
            if (adapter == null) {
                adapter = BluetoothAdapter.getDefaultAdapter();
            }

            if (adapter != null) {
                Set<BluetoothDevice> bonded = adapter.getBondedDevices();
                if (bonded != null) {
                    for (BluetoothDevice dev : bonded) {
                        String name = dev.getName();
                        String addr = dev.getAddress();
                        if (name == null || name.trim().isEmpty()) name = "Bluetooth Device";
                        list.add(new BtItem(name.trim(), addr != null ? addr : ""));
                    }
                }
            }
        } catch (Throwable ignored) {}

        return list;
    }

    private static class BtAdapter extends RecyclerView.Adapter<BtAdapter.ViewHolder> {
        interface OnBtClickListener {
            void onBtClick(BtItem item);
        }

        private List<BtItem> mAll;
        private List<BtItem> mFiltered;
        private final OnBtClickListener mListener;

        BtAdapter(List<BtItem> list, OnBtClickListener listener) {
            this.mAll = new ArrayList<>(list);
            this.mFiltered = new ArrayList<>(list);
            this.mListener = listener;
        }

        void updateData(List<BtItem> list) {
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
                for (BtItem item : mAll) {
                    if (item.name.toLowerCase().contains(lower) || item.address.toLowerCase().contains(lower)) {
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
            BtItem item = mFiltered.get(position);
            holder.tvTitle.setText(item.name);
            holder.tvSubtitle.setText(item.address);
            holder.imgIcon.setImageResource(R.drawable.ic_bluetooth);

            holder.itemView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onBtClick(item);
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
