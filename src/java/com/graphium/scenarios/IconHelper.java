package com.graphium.scenarios;

import android.app.scenario.ActionInfo;
import android.app.scenario.ActionType;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerType;

public class IconHelper {

    public static int getTriggerIcon(TriggerInfo info) {
        if (info == null || info.getType() == null) return R.drawable.ic_display;
        String type = info.getType();

        if (type.contains("battery") || TriggerType.BATTERY_PERCENTAGE_CHANGED.equals(type) || TriggerType.BATTERY_SAVER_ON.equals(type) || TriggerType.POWER_CONNECTED.equals(type)) {
            return R.drawable.ic_battery;
        } else if (type.contains("wifi") || TriggerType.WIFI_ON.equals(type) || TriggerType.WIFI_CONNECTED.equals(type) || TriggerType.WIFI_CONNECTED_TO.equals(type)) {
            return R.drawable.ic_wifi;
        } else if (type.contains("bluetooth") || TriggerType.BLUETOOTH_ON.equals(type) || TriggerType.BLUETOOTH_CONNECTED.equals(type)) {
            return R.drawable.ic_bluetooth;
        } else if (type.contains("call") || TriggerType.INCOMING_CALL.equals(type) || TriggerType.OUTGOING_CALL.equals(type)) {
            return R.drawable.ic_phone;
        } else if (type.contains("sms") || TriggerType.SMS_RECEIVED.equals(type) || TriggerType.SMS_SENT.equals(type)) {
            return R.drawable.ic_sms;
        } else if (type.contains("volume") || TriggerType.MUSIC_VOLUME_CHANGED.equals(type) || TriggerType.EARPHONE_PLUGGED_IN.equals(type) || TriggerType.RINGER_MODE_SILENT.equals(type)) {
            return R.drawable.ic_volume;
        } else if (type.contains("flash") || TriggerType.FLASH_LIGHT_ON.equals(type)) {
            return R.drawable.ic_flashlight;
        } else if (type.contains("flight") || TriggerType.FLIGHT_MODE_ON.equals(type)) {
            return R.drawable.ic_airplane;
        }

        return R.drawable.ic_display;
    }

    public static int getActionIcon(ActionInfo info) {
        if (info == null || info.getType() == null) return R.drawable.ic_display;
        String type = info.getType();

        if (type.contains("battery") || ActionType.BATTERY_SAVER_ON.equals(type)) {
            return R.drawable.ic_battery;
        } else if (type.contains("wifi") || ActionType.WIFI_ON.equals(type) || ActionType.WIFI_CONNECT_TO.equals(type)) {
            return R.drawable.ic_wifi;
        } else if (type.contains("bluetooth") || ActionType.BLUETOOTH_ON.equals(type) || ActionType.BLUETOOTH_CONNECT_TO.equals(type)) {
            return R.drawable.ic_bluetooth;
        } else if (type.contains("call") || ActionType.CALL_TO.equals(type)) {
            return R.drawable.ic_phone;
        } else if (type.contains("sms") || ActionType.SMS_SENT_TO_WITH_KEYWORD.equals(type)) {
            return R.drawable.ic_sms;
        } else if (type.contains("volume") || ActionType.MUSIC_VOLUME.equals(type) || ActionType.RING_VOLUME.equals(type) || ActionType.RINGER_MODE_SILENT.equals(type)) {
            return R.drawable.ic_volume;
        } else if (type.contains("flash") || ActionType.FLASH_LIGHT_ON.equals(type) || ActionType.FLASH_LIGHT_OFF.equals(type)) {
            return R.drawable.ic_flashlight;
        } else if (type.contains("app") || ActionType.OPEN_APP.equals(type)) {
            return R.drawable.ic_app;
        } else if (type.contains("flight") || ActionType.FLIGHT_MODE_ON.equals(type)) {
            return R.drawable.ic_airplane;
        }

        return R.drawable.ic_display;
    }
}
