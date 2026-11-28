package com.graphium.scenarios.interfaces;

import android.app.scenario.ScenarioInstance;

public interface OnScenarioEventListener {
    void onScenarioAdded();
    void onScenarioRemoved(int id);

    default void onScenarioClicked(ScenarioInstance scenario) {
    }
}
