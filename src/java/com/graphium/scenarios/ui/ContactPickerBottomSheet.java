package com.graphium.scenarios.ui;

import android.Manifest;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerValue;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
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

public class ContactPickerBottomSheet extends BottomSheetDialogFragment {

    public static class ContactItem {
        public String name;
        public String number;

        public ContactItem(String name, String number) {
            this.name = name;
            this.number = number;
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

    private ContactAdapter mAdapter;

    private final ActivityResultLauncher<String> mPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (isGranted) {
                    refreshContactsList();
                }
            });

    public ContactPickerBottomSheet(OnActionValueListener listener, ActionInfo actionInfo) {
        this.mActionListener = listener;
        this.mActionInfo = actionInfo;
    }

    public ContactPickerBottomSheet(OnTriggerValueListener listener, TriggerInfo triggerInfo) {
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

        tvTitle.setText("Select Contact / Number");
        tvSubtitle.setText("Choose a real contact from list or type a phone number");
        etSearch.setHint("Type contact name or phone number...");

        btnCancel.setOnClickListener(v -> dismiss());

        btnGrantPermission.setText("Grant Contacts Permission");
        btnGrantPermission.setOnClickListener(v -> mPermissionLauncher.launch(Manifest.permission.READ_CONTACTS));

        rvList.setLayoutManager(new LinearLayoutManager(getContext()));
        mAdapter = new ContactAdapter(new ArrayList<>(), item -> selectNumber(item.name + " (" + item.number + ")", item.number));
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
                selectNumber(text, text);
            }
        });

        refreshContactsList();
    }

    private void refreshContactsList() {
        if (getContext() == null) return;

        boolean hasPermission = ContextCompat.checkSelfPermission(getContext(), Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED;

        if (hasPermission) {
            btnGrantPermission.setVisibility(View.GONE);
            List<ContactItem> contacts = loadRealContacts();
            mAdapter.updateData(contacts);
            if (contacts.isEmpty()) {
                tvSubtitle.setText("No contacts found on device. Type phone number below.");
            } else {
                tvSubtitle.setText("Showing " + contacts.size() + " contacts from device.");
            }
        } else {
            btnGrantPermission.setVisibility(View.VISIBLE);
            tvSubtitle.setText("Permission required to read device contacts.");
        }
    }

    private void selectNumber(String label, String number) {
        if (mActionInfo != null && mActionListener != null) {
            mActionInfo.setValue(new ActionValue(label, number));
            mActionListener.onActionValue(mActionInfo);
        } else if (mTriggerInfo != null && mTriggerListener != null) {
            mTriggerInfo.setValue(new TriggerValue(label, number));
            mTriggerListener.onTriggerValue(mTriggerInfo);
        }
        dismiss();
    }

    private List<ContactItem> loadRealContacts() {
        List<ContactItem> list = new ArrayList<>();
        if (getContext() == null) return list;

        try {
            Cursor cursor = getContext().getContentResolver().query(
                    ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
                    new String[]{
                            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                            ContactsContract.CommonDataKinds.Phone.NUMBER
                    },
                    null, null,
                    ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"
            );
            if (cursor != null) {
                int nameIdx = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME);
                int numIdx = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER);
                while (cursor.moveToNext()) {
                    String name = nameIdx >= 0 ? cursor.getString(nameIdx) : "Contact";
                    String num = numIdx >= 0 ? cursor.getString(numIdx) : "";
                    if (num != null && !num.trim().isEmpty()) {
                        list.add(new ContactItem(name, num.trim()));
                    }
                }
                cursor.close();
            }
        } catch (Throwable ignored) {}

        return list;
    }

    private static class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {
        interface OnContactClickListener {
            void onContactClick(ContactItem item);
        }

        private List<ContactItem> mAll;
        private List<ContactItem> mFiltered;
        private final OnContactClickListener mListener;

        ContactAdapter(List<ContactItem> list, OnContactClickListener listener) {
            this.mAll = new ArrayList<>(list);
            this.mFiltered = new ArrayList<>(list);
            this.mListener = listener;
        }

        void updateData(List<ContactItem> list) {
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
                for (ContactItem item : mAll) {
                    if (item.name.toLowerCase().contains(lower) || item.number.contains(lower)) {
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
            ContactItem item = mFiltered.get(position);
            holder.tvTitle.setText(item.name);
            holder.tvSubtitle.setText(item.number);
            holder.imgIcon.setImageResource(R.drawable.ic_phone);

            holder.itemView.setOnClickListener(v -> {
                if (mListener != null) {
                    mListener.onContactClick(item);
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
