package com.graphium.scenarios;

import android.app.scenario.ActionCategory;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionType;
import android.app.scenario.ActionValue;

import java.util.ArrayList;
import java.util.List;

public class ActionRegistry {

    public static List<ActionInfo> getAllActions() {
        List<ActionInfo> list = new ArrayList<>();

        // 1. CONNECTIVITY
        list.add(new ActionInfo(ActionType.WIFI_ON, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Wi-Fi On", null));
        list.add(new ActionInfo(ActionType.WIFI_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Wi-Fi Off", null));
        list.add(new ActionInfo(ActionType.WIFI_CONNECT_TO, ActionCategory.CATEGORY_CONNECTIVITY, "Connect to Specific Wi-Fi...", new ActionValue("Wi-Fi Name", "")));
        list.add(new ActionInfo(ActionType.WIFI_DISCONNECT_FROM, ActionCategory.CATEGORY_CONNECTIVITY, "Disconnect from Specific Wi-Fi...", new ActionValue("Wi-Fi Name", "")));
        list.add(new ActionInfo(ActionType.WIFI_DISCONNECT, ActionCategory.CATEGORY_CONNECTIVITY, "Disconnect Wi-Fi", null));
        list.add(new ActionInfo(ActionType.BLUETOOTH_ON, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Bluetooth On", null));
        list.add(new ActionInfo(ActionType.BLUETOOTH_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Bluetooth Off", null));
        list.add(new ActionInfo(ActionType.BLUETOOTH_CONNECT_TO, ActionCategory.CATEGORY_CONNECTIVITY, "Connect Bluetooth Device...", new ActionValue("Device Name", "", "")));
        list.add(new ActionInfo(ActionType.BLUETOOTH_DISCONECT_FROM, ActionCategory.CATEGORY_CONNECTIVITY, "Disconnect Bluetooth Device...", new ActionValue("Device Name", "")));
        list.add(new ActionInfo(ActionType.BLUETOOTH_DISCONNECT, ActionCategory.CATEGORY_CONNECTIVITY, "Disconnect All Bluetooth", null));
        list.add(new ActionInfo(ActionType.MOBILE_DATA_ON, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Mobile Data On", null));
        list.add(new ActionInfo(ActionType.MOBILE_DATA_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Mobile Data Off", null));
        list.add(new ActionInfo(ActionType.FLIGHT_MODE_ON, ActionCategory.CATEGORY_CONNECTIVITY, "Enable Airplane Mode", null));
        list.add(new ActionInfo(ActionType.FLIGHT_MODE_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Disable Airplane Mode", null));
        list.add(new ActionInfo(ActionType.HOTSPOT_ON, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Hotspot On", null));
        list.add(new ActionInfo(ActionType.HOTSPOT_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Hotspot Off", null));

        // 2. SOUND
        list.add(new ActionInfo(ActionType.RINGER_MODE_NORMAL, ActionCategory.CATEGOTY_DEVICE, "Set Ringer: Normal", null));
        list.add(new ActionInfo(ActionType.RINGER_MODE_SILENT, ActionCategory.CATEGOTY_DEVICE, "Set Ringer: Silent", null));
        list.add(new ActionInfo(ActionType.RINGER_MODE_VIBRATION, ActionCategory.CATEGOTY_DEVICE, "Set Ringer: Vibrate", null));
        list.add(new ActionInfo(ActionType.MUSIC_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Media / Music Volume", new ActionValue("Music Volume", 50)));
        list.add(new ActionInfo(ActionType.RING_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Ring Volume", new ActionValue("Ring Volume", 50)));
        list.add(new ActionInfo(ActionType.ALARM_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Alarm Volume", new ActionValue("Alarm Volume", 50)));
        list.add(new ActionInfo(ActionType.NOTIFICATION_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Notification Volume", new ActionValue("Notification Volume", 50)));
        list.add(new ActionInfo(ActionType.CALL_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Voice Call Volume", new ActionValue("Call Volume", 50)));

        // 3. BATTERY & POWER
        list.add(new ActionInfo(ActionType.BATTERY_SAVER_ON, ActionCategory.CATEGOTY_DEVICE, "Enable Battery Saver", null));
        list.add(new ActionInfo(ActionType.BATTERY_SAVER_OFF, ActionCategory.CATEGOTY_DEVICE, "Disable Battery Saver", null));

        // 4. DEVICE
        list.add(new ActionInfo(ActionType.SCREEN_ON, ActionCategory.CATEGOTY_DEVICE, "Turn Screen On", null));
        list.add(new ActionInfo(ActionType.SCREEN_OFF, ActionCategory.CATEGOTY_DEVICE, "Turn Screen Off", null));
        list.add(new ActionInfo(ActionType.DARK_MODE_ON, ActionCategory.CATEGOTY_DEVICE, "Enable Dark Mode", null));
        list.add(new ActionInfo(ActionType.DARK_MODE_OFF, ActionCategory.CATEGOTY_DEVICE, "Disable Dark Mode", null));
        list.add(new ActionInfo(ActionType.FLASH_LIGHT_ON, ActionCategory.CATEGOTY_DEVICE, "Turn Flashlight On", null));
        list.add(new ActionInfo(ActionType.FLASH_LIGHT_OFF, ActionCategory.CATEGOTY_DEVICE, "Turn Flashlight Off", null));
        list.add(new ActionInfo(ActionType.BRIGHTNESS_LEVEL, ActionCategory.CATEGOTY_DEVICE, "Set Screen Brightness Level", new ActionValue("Brightness", 50)));
        list.add(new ActionInfo(ActionType.BRIGHTNESS_MODE_AUTO, ActionCategory.CATEGOTY_DEVICE, "Set Brightness: Auto", null));
        list.add(new ActionInfo(ActionType.BRIGHTNESS_MODE_MANNUAL, ActionCategory.CATEGOTY_DEVICE, "Set Brightness: Manual", null));

        // 5. CALL & SMS
        list.add(new ActionInfo(ActionType.CALL_TO, ActionCategory.CATEGORY_CALL_SMS, "Make Phone Call...", new ActionValue("Phone Number", "")));
        list.add(new ActionInfo(ActionType.SMS_SENT_TO_WITH_KEYWORD, ActionCategory.CATEGORY_CALL_SMS, "Send SMS Message...", new ActionValue("Mobile No / Keyword", "", "")));

        // 6. APPS
        list.add(new ActionInfo(ActionType.OPEN_APP, ActionCategory.CATEGOTY_DEVICE, "Launch Installed Application...", new ActionValue("App Package", "")));

        return list;
    }
}
