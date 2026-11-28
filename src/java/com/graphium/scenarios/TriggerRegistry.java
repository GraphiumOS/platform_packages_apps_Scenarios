package com.graphium.scenarios;

import android.app.scenario.TriggerCategory;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerType;
import android.app.scenario.TriggerValue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TriggerRegistry {

    public static List<TriggerInfo> getAllTriggers() {
        List<TriggerInfo> list = new ArrayList<>();

        // 1. CONNECTIVITY
        list.add(new TriggerInfo(TriggerType.WIFI_CONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "When Connected to Wi-Fi", null));
        list.add(new TriggerInfo(TriggerType.WIFI_DISCONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "When Disconnected from Wi-Fi", null));
        list.add(new TriggerInfo(TriggerType.WIFI_CONNECTED_TO, TriggerCategory.CATEGORY_CONNECTIVITY, "When Connected to Specific Wi-Fi...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_DEVICE_NAME, "Wi-Fi Name (SSID)", null)))));
        list.add(new TriggerInfo(TriggerType.WIFI_DISCONNECTED_FROM, TriggerCategory.CATEGORY_CONNECTIVITY, "When Disconnected from Specific Wi-Fi...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_DEVICE_NAME, "Wi-Fi Name (SSID)", null)))));
        list.add(new TriggerInfo(TriggerType.WIFI_ON, TriggerCategory.CATEGORY_CONNECTIVITY, "When Wi-Fi Turned On", null));
        list.add(new TriggerInfo(TriggerType.WIFI_OFF, TriggerCategory.CATEGORY_CONNECTIVITY, "When Wi-Fi Turned Off", null));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_CONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "When Bluetooth Device Connected", null));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_DISCONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "When Bluetooth Device Disconnected", null));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_CONNECTED_TO, TriggerCategory.CATEGORY_CONNECTIVITY, "When Connected to Specific Bluetooth Device...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_DEVICE_NAME, "Device Name", null), new TriggerValue(TriggerType.EXTRA_DEVICE_ADDRESS, "Device Address", null)))));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_DISCONECTED_FROM, TriggerCategory.CATEGORY_CONNECTIVITY, "When Disconnected from Specific Bluetooth Device...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_DEVICE_NAME, "Device Name", null)))));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_ON, TriggerCategory.CATEGORY_CONNECTIVITY, "When Bluetooth Turned On", null));
        list.add(new TriggerInfo(TriggerType.BLUETOOTH_OFF, TriggerCategory.CATEGORY_CONNECTIVITY, "When Bluetooth Turned Off", null));
        list.add(new TriggerInfo(TriggerType.MOBILE_DATA_AVAILABLE, TriggerCategory.CATEGORY_CONNECTIVITY, "When Mobile Data Available", null));
        list.add(new TriggerInfo(TriggerType.MOBILE_DATA_UNAVAILABLE, TriggerCategory.CATEGORY_CONNECTIVITY, "When Mobile Data Unavailable", null));
        list.add(new TriggerInfo(TriggerType.FLIGHT_MODE_ON, TriggerCategory.CATEGORY_CONNECTIVITY, "When Airplane Mode Enabled", null));
        list.add(new TriggerInfo(TriggerType.FLIGHT_MODE_OFF, TriggerCategory.CATEGORY_CONNECTIVITY, "When Airplane Mode Disabled", null));
        list.add(new TriggerInfo(TriggerType.HOTSPOT_ON, TriggerCategory.CATEGORY_CONNECTIVITY, "When Hotspot Turned On", null));
        list.add(new TriggerInfo(TriggerType.HOTSPOT_OFF, TriggerCategory.CATEGORY_CONNECTIVITY, "When Hotspot Turned Off", null));

        // 2. SOUND
        list.add(new TriggerInfo(TriggerType.EARPHONE_PLUGGED_IN, TriggerCategory.CATEGORY_DEVICE, "When Earphones Plugged In", null));
        list.add(new TriggerInfo(TriggerType.EARPHONE_PLUGGED_OUT, TriggerCategory.CATEGORY_DEVICE, "When Earphones Removed", null));
        list.add(new TriggerInfo(TriggerType.RINGER_MODE_NORMAL, TriggerCategory.CATEGORY_DEVICE, "When Ringer Changed to Normal", null));
        list.add(new TriggerInfo(TriggerType.RINGER_MODE_SILENT, TriggerCategory.CATEGORY_DEVICE, "When Ringer Changed to Silent", null));
        list.add(new TriggerInfo(TriggerType.RINGER_MODE_VIBRATION, TriggerCategory.CATEGORY_DEVICE, "When Ringer Changed to Vibrate", null));
        list.add(new TriggerInfo(TriggerType.MUSIC_VOLUME_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Media / Music Volume Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_VOLUME, "Music Volume", 50)))));
        list.add(new TriggerInfo(TriggerType.RING_VOLUME_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Ring Volume Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_VOLUME, "Ring Volume", 50)))));
        list.add(new TriggerInfo(TriggerType.ALARM_VOLUME_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Alarm Volume Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_VOLUME, "Alarm Volume", 50)))));
        list.add(new TriggerInfo(TriggerType.NOTIFICATION_VOLUME_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Notification Volume Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_VOLUME, "Notification Volume", 50)))));
        list.add(new TriggerInfo(TriggerType.CALL_VOLUME_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Voice Call Volume Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_VOLUME, "Call Volume", 50)))));

        // 3. BATTERY & POWER
        list.add(new TriggerInfo(TriggerType.BATTERY_PERCENTAGE_CHANGED, TriggerCategory.CATEGORY_DEVICE, "When Battery Level Reaches...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_BATTERY_PERCENTAGE, "Battery Level (%)", 20)))));
        list.add(new TriggerInfo(TriggerType.POWER_CONNECTED, TriggerCategory.CATEGORY_DEVICE, "When Charger Connected", null));
        list.add(new TriggerInfo(TriggerType.POWER_DISCONNECTED, TriggerCategory.CATEGORY_DEVICE, "When Charger Disconnected", null));
        list.add(new TriggerInfo(TriggerType.BATTERY_SAVER_ON, TriggerCategory.CATEGORY_DEVICE, "When Battery Saver Enabled", null));
        list.add(new TriggerInfo(TriggerType.BATTERY_SAVER_OFF, TriggerCategory.CATEGORY_DEVICE, "When Battery Saver Disabled", null));

        // 4. DEVICE
        list.add(new TriggerInfo(TriggerType.SCREEN_ON, TriggerCategory.CATEGORY_DEVICE, "When Screen Turns On", null));
        list.add(new TriggerInfo(TriggerType.SCREEN_OFF, TriggerCategory.CATEGORY_DEVICE, "When Screen Turns Off", null));
        list.add(new TriggerInfo(TriggerType.SCREEN_LOCK_UNLOCKED, TriggerCategory.CATEGORY_DEVICE, "When Device Unlocked", null));
        list.add(new TriggerInfo(TriggerType.DARK_MODE_ON, TriggerCategory.CATEGORY_DEVICE, "When Dark Mode Enabled", null));
        list.add(new TriggerInfo(TriggerType.DARK_MODE_OFF, TriggerCategory.CATEGORY_DEVICE, "When Dark Mode Disabled", null));
        list.add(new TriggerInfo(TriggerType.FLASH_LIGHT_ON, TriggerCategory.CATEGORY_DEVICE, "When Flashlight Turned On", null));
        list.add(new TriggerInfo(TriggerType.FLASH_LIGHT_OFF, TriggerCategory.CATEGORY_DEVICE, "When Flashlight Turned Off", null));
        list.add(new TriggerInfo(TriggerType.BRIGHTNESS_LEVEL, TriggerCategory.CATEGORY_DEVICE, "When Screen Brightness Level Changed",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_BRIGHTNESS, "Brightness (%)", 50)))));
        list.add(new TriggerInfo(TriggerType.BRIGHTNESS_MODE_AUTO, TriggerCategory.CATEGORY_DEVICE, "When Auto Brightness Enabled", null));
        list.add(new TriggerInfo(TriggerType.BRIGHTNESS_MODE_MANNUAL, TriggerCategory.CATEGORY_DEVICE, "When Manual Brightness Enabled", null));

        // 5. CALL & SMS
        list.add(new TriggerInfo(TriggerType.INCOMING_CALL, TriggerCategory.CATEGORY_CALL_SMS, "When Incoming Call Received", null));
        list.add(new TriggerInfo(TriggerType.INCOMING_CALL_FROM, TriggerCategory.CATEGORY_CALL_SMS, "When Incoming Call from Contact...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_NUMBER, "Phone Number", null)))));
        list.add(new TriggerInfo(TriggerType.OUTGOING_CALL, TriggerCategory.CATEGORY_CALL_SMS, "When Outgoing Call Placed", null));
        list.add(new TriggerInfo(TriggerType.OUTGOING_CALL_TO, TriggerCategory.CATEGORY_CALL_SMS, "When Outgoing Call to Contact...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_NUMBER, "Phone Number", null)))));
        list.add(new TriggerInfo(TriggerType.DURING_CALL, TriggerCategory.CATEGORY_CALL_SMS, "When Call In Progress", null));
        list.add(new TriggerInfo(TriggerType.SMS_RECEIVED, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Received", null));
        list.add(new TriggerInfo(TriggerType.SMS_RECEIVED_FROM, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Received from Contact...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_NUMBER, "Phone Number", null)))));
        list.add(new TriggerInfo(TriggerType.SMS_RECEIVED_WITH_KEYWORD, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Received with Keyword...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_KEYWORD, "Keyword", null)))));
        list.add(new TriggerInfo(TriggerType.SMS_SENT, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Sent", null));
        list.add(new TriggerInfo(TriggerType.SMS_SENT_TO, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Sent to Contact...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_NUMBER, "Phone Number", null)))));
        list.add(new TriggerInfo(TriggerType.SMS_SENT_WITH_KEYWORD, TriggerCategory.CATEGORY_CALL_SMS, "When SMS Sent with Keyword...",
                new ArrayList<>(Arrays.asList(new TriggerValue(TriggerType.EXTRA_KEYWORD, "Keyword", null)))));

        // 6. TIME
        list.add(new TriggerInfo(TriggerType.BOOT_COMPLETED, TriggerCategory.CATEGORY_DEVICE, "When Device Boot / Startup Finished", null));

        return list;
    }
}
