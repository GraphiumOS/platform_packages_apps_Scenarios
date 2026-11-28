package com.graphium.scenarios.interfaces;

import android.app.scenario.ActionInfo;
import android.app.scenario.TriggerInfo;

public interface OnItemRemovedListener {
    void onTriggerRemoved(TriggerInfo info);
    void onActionRemoved(ActionInfo info);
}
