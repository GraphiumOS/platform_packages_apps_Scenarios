package com.graphium.scenarios;

import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerType;

public class TriggerHelper {

    public static String getTriggerValue(TriggerInfo info) {
        if (info.getType() == null) return "UNKNOWN";
        if (info.getValue()==null) return "";

        String base;

        switch (info.getType()) {

            // ON
            case TriggerType.SCREEN_ON:
            case TriggerType.WIFI_ON:
            case TriggerType.BLUETOOTH_ON:
            case TriggerType.FLIGHT_MODE_ON:
            case TriggerType.HOTSPOT_ON:
                base = "ON";
                break;

            // OFF
            case TriggerType.SCREEN_OFF:
            case TriggerType.WIFI_OFF:
            case TriggerType.BLUETOOTH_OFF:
            case TriggerType.FLIGHT_MODE_OFF:
            case TriggerType.HOTSPOT_OFF:
                base = "OFF";
                break;

            // CONNECTED
            case TriggerType.WIFI_CONNECTED:
            case TriggerType.BLUETOOTH_CONNECTED:
                base = "CONNECTED";
                break;

            case TriggerType.WIFI_CONNECTED_TO:
            case TriggerType.BLUETOOTH_CONNECTED_TO:
                base = "CONNECTED TO";
                return appendString(base, info.getValue().getStrVal1());

            case TriggerType.WIFI_DISCONNECTED:
            case TriggerType.BLUETOOTH_DISCONNECTED:
                base = "DISCONNECTED";
                break;

            case TriggerType.WIFI_DISCONNECTED_FROM:
            case TriggerType.BLUETOOTH_DISCONECTED_FROM:
                base = "DISCONNECTED FROM";
                return appendString(base, info.getValue().getStrVal1());

            // CALL
            case TriggerType.INCOMING_CALL:
                base = "INCOMING";
                break;

            case TriggerType.INCOMING_CALL_FROM:
                base = "INCOMING FROM";
                return appendString(base, info.getValue().getStrVal1());

            case TriggerType.OUTGOING_CALL:
                base = "OUTGOING";
                break;

            case TriggerType.OUTGOING_CALL_TO:
                base = "OUTGOING TO";
                return appendString(base, info.getValue().getStrVal1());

            // SMS
            case TriggerType.SMS_RECEIVED:
                base = "RECEIVED";
                break;

            case TriggerType.SMS_RECEIVED_FROM:
                base = "RECEIVED FROM";
                return appendString(base, info.getValue().getStrVal1());

            case TriggerType.SMS_SENT:
                base = "SENT";
                break;

            case TriggerType.SMS_SENT_TO:
                base = "SENT TO";
                return appendString(base, info.getValue().getStrVal1());

            case TriggerType.SMS_RECEIVED_WITH_KEYWORD:
                base = "RECEIVED KEYWORD";
                return appendString(base, info.getValue().getStrVal1());

            case TriggerType.SMS_SENT_WITH_KEYWORD:
                base = "SENT KEYWORD";
                return appendString(base, info.getValue().getStrVal1());

            // VALUES (INT)
            case TriggerType.BATTERY_PERCENTAGE_CHANGED:
                return "BATTERY " + info.getValue().getIntVal1() + "%";

            case TriggerType.MUSIC_VOLUME_CHANGED:
            case TriggerType.RING_VOLUME_CHANGED:
            case TriggerType.ALARM_VOLUME_CHANGED:
            case TriggerType.NOTIFICATION_VOLUME_CHANGED:
            case TriggerType.CALL_VOLUME_CHANGED:
                return "VOLUME " + info.getValue().getIntVal1();

            case TriggerType.BRIGHTNESS_LEVEL:
                return "BRIGHTNESS " + info.getValue().getIntVal1();

            // MODES
            case TriggerType.RINGER_MODE_NORMAL:
                return "NORMAL";

            case TriggerType.RINGER_MODE_SILENT:
                return "SILENT";

            case TriggerType.RINGER_MODE_VIBRATION:
                return "VIBRATE";

            default:
                base = "UNKNOWN";
        }

        return base;
    }

    private static String appendString(String base, String value) {
        if (value == null || value.isEmpty()) return base;
        return base + " " + value;
    }

    public static int getTriggerValueType(TriggerInfo trigger) {

        switch (trigger.getType()) {

            // ---------- NO VALUE ----------
            case TriggerType.SCREEN_ON:
            case TriggerType.SCREEN_OFF:
            case TriggerType.SCREEN_LOCK_UNLOCKED:
            case TriggerType.BOOT_COMPLETED:
            case TriggerType.POWER_CONNECTED:
            case TriggerType.POWER_DISCONNECTED:
            case TriggerType.BATTERY_SAVER_ON:
            case TriggerType.BATTERY_SAVER_OFF:
            case TriggerType.EARPHONE_PLUGGED_IN:
            case TriggerType.EARPHONE_PLUGGED_OUT:
            case TriggerType.DARK_MODE_ON:
            case TriggerType.DARK_MODE_OFF:
            case TriggerType.RINGER_MODE_NORMAL:
            case TriggerType.RINGER_MODE_SILENT:
            case TriggerType.RINGER_MODE_VIBRATION:
            case TriggerType.FLASH_LIGHT_ON:
            case TriggerType.FLASH_LIGHT_OFF:
            case TriggerType.BRIGHTNESS_MODE_AUTO:
            case TriggerType.BRIGHTNESS_MODE_MANNUAL:
            case TriggerType.MOBILE_DATA_AVAILABLE:
            case TriggerType.MOBILE_DATA_UNAVAILABLE:
            case TriggerType.WIFI_ON:
            case TriggerType.WIFI_OFF:
            case TriggerType.WIFI_CONNECTED:
            case TriggerType.WIFI_DISCONNECTED:
            case TriggerType.BLUETOOTH_ON:
            case TriggerType.BLUETOOTH_OFF:
            case TriggerType.BLUETOOTH_CONNECTED:
            case TriggerType.BLUETOOTH_DISCONNECTED:
            case TriggerType.FLIGHT_MODE_ON:
            case TriggerType.FLIGHT_MODE_OFF:
            case TriggerType.HOTSPOT_ON:
            case TriggerType.HOTSPOT_OFF:
            case TriggerType.INCOMING_CALL:
            case TriggerType.DURING_CALL:
            case TriggerType.OUTGOING_CALL:
            case TriggerType.SMS_RECEIVED:
            case TriggerType.SMS_SENT:
                return 0;

            // ---------- SINGLE STRING ----------
            case TriggerType.WIFI_CONNECTED_TO:
            case TriggerType.WIFI_DISCONNECTED_FROM:
            case TriggerType.INCOMING_CALL_FROM:
            case TriggerType.OUTGOING_CALL_TO:
            case TriggerType.SMS_RECEIVED_FROM:
            case TriggerType.SMS_RECEIVED_WITH_KEYWORD:
            case TriggerType.SMS_SENT_TO:
            case TriggerType.SMS_SENT_WITH_KEYWORD:
            case TriggerType.BLUETOOTH_DISCONECTED_FROM:
            case TriggerType.BLUETOOTH_CONNECTED_TO:
                return 1;

            // ---------- SINGLE INT ----------
            case TriggerType.BRIGHTNESS_LEVEL:
            case TriggerType.BATTERY_PERCENTAGE_CHANGED:
            case TriggerType.MUSIC_VOLUME_CHANGED:
            case TriggerType.RING_VOLUME_CHANGED:
            case TriggerType.ALARM_VOLUME_CHANGED:
            case TriggerType.NOTIFICATION_VOLUME_CHANGED:
            case TriggerType.CALL_VOLUME_CHANGED:
                return 2;

            default:
                return 0;
        }
    }
}
