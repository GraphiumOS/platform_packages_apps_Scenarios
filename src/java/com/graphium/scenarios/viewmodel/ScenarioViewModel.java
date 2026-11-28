package com.graphium.scenarios.viewmodel;

import android.app.scenario.ActionInfo;
import android.app.scenario.ScenarioInstance;
import android.app.scenario.TriggerInfo;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ScenarioViewModel extends ViewModel {

    private MutableLiveData<ScenarioInstance> mScenarioInstanceMutableLiveData = new MutableLiveData<>();

    public ScenarioViewModel() {
        this.mScenarioInstanceMutableLiveData.setValue(new ScenarioInstance());
    }

    public LiveData<ScenarioInstance> getScenarioInstance() {
        return mScenarioInstanceMutableLiveData;
    }

    public void setScenarioInstance(ScenarioInstance instance) {
        if (instance != null) {
            Log.e("JITTU", "setScenarioInstance: "+instance.toString() );
            this.mScenarioInstanceMutableLiveData.setValue(instance);
        } else {
            clear();
        }
    }

    public void addTriggerInfo(TriggerInfo triggerInfo) {
        Log.d("JITTU", "addTriggerInfo: "+triggerInfo.toString());
        ScenarioInstance scenarioInstance = mScenarioInstanceMutableLiveData.getValue();
        if (scenarioInstance != null) {
            scenarioInstance.setTriggerInfo(triggerInfo);
            mScenarioInstanceMutableLiveData.setValue(scenarioInstance);
        }
    }

    public void addActionInfo(ActionInfo actionInfo) {
        Log.d("JITTU", "addActionInfo: " + actionInfo.toString());
        ScenarioInstance scenarioInstance = mScenarioInstanceMutableLiveData.getValue();
        if (scenarioInstance != null) {
            scenarioInstance.addActionInfo(actionInfo);
            mScenarioInstanceMutableLiveData.setValue(scenarioInstance);
        }
    }

    public void removeTriggerInfo() {
        ScenarioInstance scenarioInstance = mScenarioInstanceMutableLiveData.getValue();
        if (scenarioInstance != null) {
            scenarioInstance.setTriggerInfo(null);
            mScenarioInstanceMutableLiveData.setValue(scenarioInstance);
        }
    }

    public void removeActionInfo(ActionInfo actionInfo) {
        ScenarioInstance scenarioInstance = mScenarioInstanceMutableLiveData.getValue();
        if (scenarioInstance != null) {
            scenarioInstance.removeActionInfo(actionInfo);
            mScenarioInstanceMutableLiveData.setValue(scenarioInstance);
        }
    }

    public void clear() {
        this.mScenarioInstanceMutableLiveData.setValue(new ScenarioInstance());
    }
}
