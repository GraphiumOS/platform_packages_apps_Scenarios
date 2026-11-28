package com.graphium.scenarios.ui;

import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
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

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.graphium.scenarios.R;
import com.graphium.scenarios.interfaces.OnActionValueListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AppPickerBottomSheet extends BottomSheetDialogFragment {

    public static class AppEntry {
        public String label;
        public String packageName;
        public Drawable icon;

        public AppEntry(String label, String packageName, Drawable icon) {
            this.label = label;
            this.packageName = packageName;
            this.icon = icon;
        }
    }

    private EditText etSearch;
    private RecyclerView rvApps;
    private Button btnCancel;
    private AppAdapter mAdapter;
    private OnActionValueListener mListener;
    private ActionInfo mActionInfo;

    public AppPickerBottomSheet(OnActionValueListener listener, ActionInfo actionInfo) {
        this.mListener = listener;
        this.mActionInfo = actionInfo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_app_picker, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        etSearch = view.findViewById(R.id.et_search_app);
        rvApps = view.findViewById(R.id.rv_apps);
        btnCancel = view.findViewById(R.id.btn_cancel);

        btnCancel.setOnClickListener(v -> dismiss());

        rvApps.setLayoutManager(new LinearLayoutManager(getContext()));
        List<AppEntry> installedApps = loadInstalledApps();
        mAdapter = new AppAdapter(installedApps, entry -> {
            mActionInfo.setValue(new ActionValue("Open " + entry.label, entry.packageName));
            if (mListener != null) {
                mListener.onActionValue(mActionInfo);
            }
            dismiss();
        });
        rvApps.setAdapter(mAdapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                mAdapter.filter(s != null ? s.toString() : "");
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private List<AppEntry> loadInstalledApps() {
        List<AppEntry> list = new ArrayList<>();
        if (getContext() == null) return list;

        PackageManager pm = getContext().getPackageManager();
        Intent mainIntent = new Intent(Intent.ACTION_MAIN, null);
        mainIntent.addCategory(Intent.CATEGORY_LAUNCHER);

        List<ResolveInfo> resolveInfos = pm.queryIntentActivities(mainIntent, 0);
        for (ResolveInfo info : resolveInfos) {
            String label = info.loadLabel(pm).toString();
            String packageName = info.activityInfo.packageName;
            Drawable icon = info.loadIcon(pm);
            list.add(new AppEntry(label, packageName, icon));
        }

        Collections.sort(list, Comparator.comparing(a -> a.label.toLowerCase()));
        return list;
    }

    private static class AppAdapter extends RecyclerView.Adapter<AppAdapter.ViewHolder> {

        interface OnAppClickListener {
            void onAppClick(AppEntry entry);
        }

        private final List<AppEntry> mAllApps;
        private List<AppEntry> mFilteredApps;
        private final OnAppClickListener mClickListener;

        AppAdapter(List<AppEntry> apps, OnAppClickListener clickListener) {
            this.mAllApps = new ArrayList<>(apps);
            this.mFilteredApps = new ArrayList<>(apps);
            this.mClickListener = clickListener;
        }

        void filter(String query) {
            if (query == null || query.trim().isEmpty()) {
                mFilteredApps = new ArrayList<>(mAllApps);
            } else {
                String lower = query.toLowerCase().trim();
                mFilteredApps = new ArrayList<>();
                for (AppEntry app : mAllApps) {
                    if (app.label.toLowerCase().contains(lower) || app.packageName.toLowerCase().contains(lower)) {
                        mFilteredApps.add(app);
                    }
                }
            }
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_app_picker, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            AppEntry app = mFilteredApps.get(position);
            holder.tvName.setText(app.label);
            holder.tvPackage.setText(app.packageName);
            holder.imgIcon.setImageDrawable(app.icon);

            holder.itemView.setOnClickListener(v -> {
                if (mClickListener != null) {
                    mClickListener.onAppClick(app);
                }
            });
        }

        @Override
        public int getItemCount() {
            return mFilteredApps.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            ImageView imgIcon;
            TextView tvName, tvPackage;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                imgIcon = itemView.findViewById(R.id.img_app_icon);
                tvName = itemView.findViewById(R.id.tv_app_name);
                tvPackage = itemView.findViewById(R.id.tv_package_name);
            }
        }
    }
}
