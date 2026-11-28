package com.graphium.scenarios;

import android.app.scenario.ActionInfo;
import android.app.scenario.ActionType;

public class ActionHelper {

    public static String getActionValue(ActionInfo info) {
        if (info.getType() == null) return "UNKNOWN";
        if (info.getValue() == null) return "";

        String base;

        switch (info.getType()) {

            // ON
            case ActionType.WIFI_ON:
            case ActionType.BLUETOOTH_ON:
            case ActionType.FLIGHT_MODE_ON:
            case ActionType.HOTSPOT_ON:
            case ActionType.MOBILE_DATA_ON:
            case ActionType.FLASH_LIGHT_ON:
            case ActionType.BATTERY_SAVER_ON:
            case ActionType.DARK_MODE_ON:
                base = "ON";
                break;

            // OFF
            case ActionType.WIFI_OFF:
            case ActionType.BLUETOOTH_OFF:
            case ActionType.FLIGHT_MODE_OFF:
            case ActionType.HOTSPOT_OFF:
            case ActionType.MOBILE_DATA_OFF:
            case ActionType.FLASH_LIGHT_OFF:
            case ActionType.BATTERY_SAVER_OFF:
            case ActionType.DARK_MODE_OFF:
                base = "OFF";
                break;

            // WIFI
            case ActionType.WIFI_CONNECT_TO:
                base = "CONNECT TO";
                return appendString(base, info.getValue().getStrVal1());

            case ActionType.WIFI_DISCONNECT_FROM:
                base = "DISCONNECT FROM";
                return appendString(base, info.getValue().getStrVal1());

            case ActionType.WIFI_DISCONNECT:
                base = "DISCONNECT";
                break;

            // BLUETOOTH
            case ActionType.BLUETOOTH_CONNECT_TO:
                base = "CONNECT TO";
                return appendString(base, info.getValue().getStrVal1());

            case ActionType.BLUETOOTH_DISCONECT_FROM:
                base = "DISCONNECT FROM";
                return appendString(base, info.getValue().getStrVal1());

            case ActionType.BLUETOOTH_DISCONNECT:
                base = "DISCONNECT";
                break;

            // CALL
            case ActionType.CALL_TO:
                base = "CALL";
                return appendString(base, info.getValue().getStrVal1());

            // SMS
            case ActionType.SMS_SENT_TO_WITH_KEYWORD:
                base = "SEND SMS";
                return appendTwo(base,
                        info.getValue().getStrVal1(),
                        info.getValue().getStrVal2());

            // APP
            case ActionType.OPEN_APP:
                base = "OPEN";
                return appendString(base, info.getValue().getStrVal1());

            // INT VALUES
            case ActionType.BRIGHTNESS_LEVEL:
                return "BRIGHTNESS " + info.getValue().getIntVal1() + "%";

            case ActionType.MUSIC_VOLUME:
            case ActionType.RING_VOLUME:
            case ActionType.ALARM_VOLUME:
            case ActionType.NOTIFICATION_VOLUME:
            case ActionType.CALL_VOLUME:
                return "VOLUME " + info.getValue().getIntVal1();

            // MODES
            case ActionType.RINGER_MODE_NORMAL:
                return "NORMAL";

            case ActionType.RINGER_MODE_SILENT:
                return "SILENT";

            case ActionType.RINGER_MODE_VIBRATION:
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

    private static String appendTwo(String base, String v1, String v2) {
        String result = base;
        if (v1 != null && !v1.isEmpty()) result += " " + v1;
        if (v2 != null && !v2.isEmpty()) result += " : " + v2;
        return result;
    }


    // ---------------- VALUE TYPE ----------------

    public static int getActionValueType(ActionInfo action) {

        switch (action.getType()) {

            // ---------- NO VALUE ----------
            case ActionType.SCREEN_ON:
            case ActionType.SCREEN_OFF:
            case ActionType.BATTERY_SAVER_ON:
            case ActionType.BATTERY_SAVER_OFF:
            case ActionType.DARK_MODE_ON:
            case ActionType.DARK_MODE_OFF:
            case ActionType.RINGER_MODE_NORMAL:
            case ActionType.RINGER_MODE_SILENT:
            case ActionType.RINGER_MODE_VIBRATION:
            case ActionType.FLASH_LIGHT_ON:
            case ActionType.FLASH_LIGHT_OFF:
            case ActionType.BRIGHTNESS_MODE_AUTO:
            case ActionType.BRIGHTNESS_MODE_MANNUAL:
            case ActionType.MOBILE_DATA_ON:
            case ActionType.MOBILE_DATA_OFF:
            case ActionType.WIFI_ON:
            case ActionType.WIFI_OFF:
            case ActionType.WIFI_DISCONNECT:
            case ActionType.BLUETOOTH_ON:
            case ActionType.BLUETOOTH_OFF:
            case ActionType.BLUETOOTH_DISCONNECT:
            case ActionType.FLIGHT_MODE_ON:
            case ActionType.FLIGHT_MODE_OFF:
            case ActionType.HOTSPOT_ON:
            case ActionType.HOTSPOT_OFF:
                return 0;

            // ---------- SINGLE STRING ----------
            case ActionType.WIFI_CONNECT_TO:
            case ActionType.WIFI_DISCONNECT_FROM:
            case ActionType.BLUETOOTH_CONNECT_TO:
            case ActionType.BLUETOOTH_DISCONECT_FROM:
            case ActionType.CALL_TO:
            case ActionType.OPEN_APP:
                return 1;

            // ---------- SINGLE INT ----------
            case ActionType.BRIGHTNESS_LEVEL:
            case ActionType.MUSIC_VOLUME:
            case ActionType.RING_VOLUME:
            case ActionType.ALARM_VOLUME:
            case ActionType.NOTIFICATION_VOLUME:
            case ActionType.CALL_VOLUME:
                return 2;

            // ---------- MULTIPLE VALUES ----------
            case ActionType.SMS_SENT_TO_WITH_KEYWORD:
                return 3;

            default:
                return 0;
        }
    }
}
