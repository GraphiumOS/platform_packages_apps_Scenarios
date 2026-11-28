package com.graphium.scenarios.ui;

import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerValue;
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
import com.graphium.scenarios.interfaces.OnTriggerValueListener;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class TriggerValueStringBottomSheet extends BottomSheetDialogFragment {

    private EditText editText;
    private Button btnSave, btnCancel;
    private TextView title;
    private OnTriggerValueListener listener;
    private TriggerInfo mTriggerInfo;
    public TriggerValueStringBottomSheet(OnTriggerValueListener listener , TriggerInfo triggerInfo) {
        this.listener = listener;
        this.mTriggerInfo = triggerInfo;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.trigger_selection_bottom_sheet, container, false);

        editText = view.findViewById(R.id.id_trigger_value);
        btnSave = view.findViewById(R.id.btn_save);
        btnCancel = view.findViewById(R.id.btn_cancel);

        title = view.findViewById(R.id.id_trigger_title);
        title.setText(mTriggerInfo.getDisplayName());
        enableSaveButton(false);


        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean isValid = s != null && !s.toString().trim().isEmpty();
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
            String stringValue = editText.getText().toString();
            mTriggerInfo.setValue(new TriggerValue("",stringValue));
            listener.onTriggerValue(mTriggerInfo);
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
