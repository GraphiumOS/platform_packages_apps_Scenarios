package com.graphium.scenarios.model;

import android.app.scenario.ActionInfo;
import android.app.scenario.TriggerInfo;

public class SuggestedScenario {
    private String title;
    private String description;
    private String badge;
    private TriggerInfo triggerInfo;
    private ActionInfo actionInfo;

    public SuggestedScenario(String title, String description, String badge, TriggerInfo triggerInfo, ActionInfo actionInfo) {
        this.title = title;
        this.description = description;
        this.badge = badge;
        this.triggerInfo = triggerInfo;
        this.actionInfo = actionInfo;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getBadge() {
        return badge;
    }

    public TriggerInfo getTriggerInfo() {
        return triggerInfo;
    }

    public ActionInfo getActionInfo() {
        return actionInfo;
    }
}
