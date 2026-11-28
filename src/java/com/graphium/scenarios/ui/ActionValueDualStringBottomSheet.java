package com.graphium.scenarios.ui;

import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.graphium.scenarios.R;
import com.graphium.scenarios.interfaces.OnActionValueListener;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class ActionValueDualStringBottomSheet extends BottomSheetDialogFragment {

    private EditText address , message;
    private Button btnSave, btnCancel;
    private TextView title;
    private OnActionValueListener listener;
    private ActionInfo mActionInfo;
    public ActionValueDualStringBottomSheet(OnActionValueListener listener , ActionInfo actionInfo) {
        this.listener = listener;
        this.mActionInfo = actionInfo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.action_dual_selection_bottom_sheet, container, false);

        address = view.findViewById(R.id.id_address);
        message = view.findViewById(R.id.id_address2);
        btnSave = view.findViewById(R.id.btn_save);
        btnCancel = view.findViewById(R.id.btn_cancel);

        title = view.findViewById(R.id.id_trigger_title);
        title.setText(mActionInfo.getDisplayName());
        enableSaveButton(false);


        address.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean isValid = s != null && !s.toString().trim().isEmpty() && (!message.getText().isEmpty());
                enableSaveButton(isValid);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        message.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean isValid = s != null && !s.toString().trim().isEmpty() && (!address.getText().isEmpty());
                enableSaveButton(isValid);
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });

        btnSave.setOnClickListener(v -> {
            String stringAddress = address.getText().toString();
            String stringMessage = message.getText().toString();
            mActionInfo.setValue(new ActionValue("",stringAddress , stringMessage));
            listener.onActionValue(mActionInfo);
            dismiss();
        });

        return view;
    }

    private void enableSaveButton(boolean isValid) {
        if (btnSave!=null){
            btnSave.setEnabled(isValid);
            btnSave.setAlpha(isValid?1.0f:0.5f);
        }
    }
}
