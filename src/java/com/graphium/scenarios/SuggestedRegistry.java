package com.graphium.scenarios;

import android.app.scenario.ActionCategory;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionType;
import android.app.scenario.ActionValue;
import android.app.scenario.TriggerCategory;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerType;
import android.app.scenario.TriggerValue;

import com.graphium.scenarios.model.SuggestedScenario;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SuggestedRegistry {

    public static List<SuggestedScenario> getSuggestedScenarios() {
        List<SuggestedScenario> list = new ArrayList<>();

        // 1. Bedtime Low Brightness
        list.add(new SuggestedScenario(
                "Bedtime Dim Screen",
                "Dim screen brightness to 15% when Dark Mode turns on",
                "DISPLAY",
                new TriggerInfo(TriggerType.DARK_MODE_ON, TriggerCategory.CATEGORY_DEVICE, "Dark Mode Enabled", new ArrayList<>()),
                new ActionInfo(ActionType.BRIGHTNESS_LEVEL, ActionCategory.CATEGOTY_DEVICE, "Set Brightness Level", new ActionValue("Brightness", 15))
        ));

        // 2. Battery Protection
        list.add(new SuggestedScenario(
                "Battery Power Guard",
                "Turn on battery saver automatically when power reaches 20%",
                "POWER",
                new TriggerInfo(TriggerType.BATTERY_PERCENTAGE_CHANGED, TriggerCategory.CATEGORY_DEVICE, "Battery Level Reaches 20%", new ArrayList<>(List.of(new TriggerValue(TriggerType.EXTRA_BATTERY_PERCENTAGE, "Battery Level", 20)))),
                new ActionInfo(ActionType.BATTERY_SAVER_ON, ActionCategory.CATEGOTY_DEVICE, "Enable Battery Saver", null)
        ));

        // 3. Headphones Safe Hearing
        list.add(new SuggestedScenario(
                "Earphones Safe Vol",
                "Set media volume to 30% when earphones plugged in",
                "AUDIO",
                new TriggerInfo(TriggerType.EARPHONE_PLUGGED_IN, TriggerCategory.CATEGORY_DEVICE, "Earphones Plugged In", null),
                new ActionInfo(ActionType.MUSIC_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Music Volume", new ActionValue("Music Volume", 30))
        ));

        // 4. Meeting Silent Mode
        list.add(new SuggestedScenario(
                "Silent Meeting Mode",
                "Silence ringer when connected to office Wi-Fi",
                "RINGER",
                new TriggerInfo(TriggerType.WIFI_CONNECTED_TO, TriggerCategory.CATEGORY_CONNECTIVITY, "Connected to Wi-Fi",
                        new ArrayList<>(List.of(new  TriggerValue(TriggerType.EXTRA_DEVICE_NAME, "Wi-Fi Name", null)))),
                new ActionInfo(ActionType.RINGER_MODE_SILENT, ActionCategory.CATEGOTY_DEVICE, "Set Ringer to Silent", null)
        ));

        // 5. Charger Clock Launcher
        list.add(new SuggestedScenario(
                "Desk Dock Clock",
                "Launch settings/clock application when charging starts",
                "APPS",
                new TriggerInfo(TriggerType.POWER_CONNECTED, TriggerCategory.CATEGORY_DEVICE, "Charger Connected", null),
                new ActionInfo(ActionType.OPEN_APP, ActionCategory.CATEGOTY_DEVICE, "Open Settings", new ActionValue("Open Settings", "com.android.settings"))
        ));

        // 6. Network Disconnect Power Saver
        list.add(new SuggestedScenario(
                "Auto Wi-Fi Off",
                "Turn off Wi-Fi when leaving wireless coverage",
                "NETWORK",
                new TriggerInfo(TriggerType.WIFI_DISCONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "Disconnected from Wi-Fi", null),
                new ActionInfo(ActionType.WIFI_OFF, ActionCategory.CATEGORY_CONNECTIVITY, "Turn Wi-Fi Off", null)
        ));

        // 7. Flight Mode Torch Saver
        list.add(new SuggestedScenario(
                "Flight Torch Saver",
                "Turn off flashlight automatically when entering Flight Mode",
                "CONNECTIVITY",
                new TriggerInfo(TriggerType.FLIGHT_MODE_ON, TriggerCategory.CATEGORY_CONNECTIVITY, "Airplane Mode Enabled", null),
                new ActionInfo(ActionType.FLASH_LIGHT_OFF, ActionCategory.CATEGOTY_DEVICE, "Turn Flashlight Off", null)
        ));

        // 8. Meeting Vibrate Call
        list.add(new SuggestedScenario(
                "Call Vibrate Guard",
                "Switch ringer to vibrate during incoming phone call",
                "CALLS",
                new TriggerInfo(TriggerType.INCOMING_CALL, TriggerCategory.CATEGORY_CALL_SMS, "Incoming Call Received", null),
                new ActionInfo(ActionType.RINGER_MODE_VIBRATION, ActionCategory.CATEGOTY_DEVICE, "Set Ringer to Vibrate", null)
        ));

        // 9. Bluetooth Car Audio
        list.add(new SuggestedScenario(
                "Bluetooth Car Vol",
                "Set media volume to 80% when Bluetooth device connects",
                "BLUETOOTH",
                new TriggerInfo(TriggerType.BLUETOOTH_CONNECTED, TriggerCategory.CATEGORY_CONNECTIVITY, "Bluetooth Connected", null),
                new ActionInfo(ActionType.MUSIC_VOLUME, ActionCategory.CATEGOTY_DEVICE, "Set Music Volume", new ActionValue("Music Volume", 80))
        ));

        // 10. Night Screen Torch
        list.add(new SuggestedScenario(
                "Screen Torch Assist",
                "Turn on flashlight when screen turns on",
                "UTILITY",
                new TriggerInfo(TriggerType.SCREEN_ON, TriggerCategory.CATEGORY_DEVICE, "Screen Turned On", null),
                new ActionInfo(ActionType.FLASH_LIGHT_ON, ActionCategory.CATEGOTY_DEVICE, "Turn Flashlight On", null)
        ));

        return list;
    }
}
