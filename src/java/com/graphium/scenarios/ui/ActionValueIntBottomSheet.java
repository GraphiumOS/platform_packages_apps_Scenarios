package com.graphium.scenarios.ui;

import android.app.scenario.ActionInfo;
import android.app.scenario.ActionValue;
import android.app.scenario.TriggerType;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.graphium.scenarios.R;
import com.graphium.scenarios.interfaces.OnActionValueListener;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.slider.Slider;

public class ActionValueIntBottomSheet extends BottomSheetDialogFragment {

    private Slider mSlider;
    private Button btnSave, btnCancel;
    private TextView title, tvLiveValue;
    private OnActionValueListener listener;
    private ActionInfo mActionInfo;
    private AudioManager mAudioManager;

    public ActionValueIntBottomSheet(Context context, OnActionValueListener listener, ActionInfo actionInfo) {
        this.listener = listener;
        this.mActionInfo = actionInfo;
        this.mAudioManager = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.action_selection_bottom_sheet2, container, false);

        mSlider = view.findViewById(R.id.id_seekbar);
        btnSave = view.findViewById(R.id.btn_save);
        btnCancel = view.findViewById(R.id.btn_cancel);
        title = view.findViewById(R.id.id_trigger_title);
        tvLiveValue = view.findViewById(R.id.tv_live_value);

        title.setText(mActionInfo.getDisplayName());
        readySlider();
        updateLiveValueDisplay((int) mSlider.getValue());

        mSlider.addOnChangeListener((slider, value, fromUser) -> updateLiveValueDisplay((int) value));

        btnCancel.setOnClickListener(v -> dismiss());

        btnSave.setOnClickListener(v -> {
            int value = (int) mSlider.getValue();
            mActionInfo.setValue(new ActionValue("", value));
            listener.onActionValue(mActionInfo);
            dismiss();
        });

        return view;
    }

    private void updateLiveValueDisplay(int value) {
        if (tvLiveValue != null) {
            if (TriggerType.BRIGHTNESS_LEVEL.equals(mActionInfo.getType())) {
                int percentage = (value * 100) / 255;
                tvLiveValue.setText("Selected Brightness: " + percentage + "%");
            } else if (TriggerType.BATTERY_PERCENTAGE_CHANGED.equals(mActionInfo.getType())) {
                tvLiveValue.setText("Selected Battery Level: " + value + "%");
            } else {
                tvLiveValue.setText("Selected Volume Level: " + value);
            }
        }
    }

    private void readySlider() {
        switch (mActionInfo.getType()) {
            case TriggerType.BRIGHTNESS_LEVEL:
                readyForBrightness();
                break;
            case TriggerType.BATTERY_PERCENTAGE_CHANGED:
                readyForPercentage();
                break;
            case TriggerType.MUSIC_VOLUME_CHANGED:
                prepareForMusic();
                break;
            case TriggerType.RING_VOLUME_CHANGED:
                prepareForRing();
                break;
            case TriggerType.ALARM_VOLUME_CHANGED:
                prepareForAlarm();
                break;
            case TriggerType.CALL_VOLUME_CHANGED:
                prepareForCall();
                break;
            case TriggerType.NOTIFICATION_VOLUME_CHANGED:
                prepareForNotification();
                break;
        }
    }

    private int getMinVolume(int streamType) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            return mAudioManager.getStreamMinVolume(streamType);
        }
        return 0;
    }

    private void prepareForNotification() {
        mSlider.setValueTo(mAudioManager.getStreamMaxVolume(AudioManager.STREAM_NOTIFICATION));
        mSlider.setValueFrom(getMinVolume(AudioManager.STREAM_NOTIFICATION));
        mSlider.setValue(1);
    }

    private void prepareForCall() {
        mSlider.setValueTo(mAudioManager.getStreamMaxVolume(AudioManager.STREAM_VOICE_CALL));
        mSlider.setValueFrom(getMinVolume(AudioManager.STREAM_VOICE_CALL));
        mSlider.setValue(1);
    }

    private void prepareForAlarm() {
        mSlider.setValueTo(mAudioManager.getStreamMaxVolume(AudioManager.STREAM_ALARM));
        mSlider.setValueFrom(getMinVolume(AudioManager.STREAM_ALARM));
        mSlider.setValue(1);
    }

    private void prepareForRing() {
        mSlider.setValueTo(mAudioManager.getStreamMaxVolume(AudioManager.STREAM_RING));
        mSlider.setValueFrom(getMinVolume(AudioManager.STREAM_RING));
        mSlider.setValue(1);
    }

    private void prepareForMusic() {
        mSlider.setValueTo(mAudioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC));
        mSlider.setValueFrom(getMinVolume(AudioManager.STREAM_MUSIC));
        mSlider.setValue(1);
    }

    private void readyForPercentage() {
        mSlider.setValue(20);
        mSlider.setValueFrom(1);
        mSlider.setValueTo(100);
    }

    private void readyForBrightness() {
        mSlider.setValueTo(255);
        mSlider.setValueFrom(0);
        mSlider.setValue(50);
    }
}
