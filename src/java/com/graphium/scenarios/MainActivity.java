package com.graphium.scenarios;

import android.annotation.SuppressLint;
import android.app.scenario.ActionInfo;
import android.app.scenario.ScenarioInstance;
import android.app.scenario.ScenarioManager;
import android.app.scenario.TriggerInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.graphium.scenarios.fragment.ActionListFragment;
import com.graphium.scenarios.fragment.CreateScenarioFragment;
import com.graphium.scenarios.fragment.ScenarioListFragment;
import com.graphium.scenarios.fragment.TriggerListFragment;
import com.graphium.scenarios.interfaces.OnActionItemSelectedListener;
import com.graphium.scenarios.interfaces.OnItemAddListener;
import com.graphium.scenarios.interfaces.OnScenarioEventListener;
import com.graphium.scenarios.interfaces.OnScenarioSaveListener;
import com.graphium.scenarios.interfaces.OnTriggerItemSelectedListener;
import com.graphium.scenarios.viewmodel.ScenarioViewModel;

import kotlin.TuplesKt;

public class MainActivity extends AppCompatActivity implements OnItemAddListener,
        OnTriggerItemSelectedListener, OnActionItemSelectedListener, OnScenarioSaveListener,
        OnScenarioEventListener {
    private ScenarioViewModel mScenarioViewModel;
    private ScenarioManager mScenarioManager;

    @SuppressLint("WrongConstant")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        try {
            mScenarioManager = (ScenarioManager) this.getSystemService("scenario");
        } catch (Exception e) {
          //  mScenarioManager = ScenarioManager.getInstance(this);
        }
        if (mScenarioManager == null) {
           // mScenarioManager = ScenarioManager.getInstance(this);
        }
        //mScenarioManager = ScenarioManager.getInstance(this);
        mScenarioViewModel = new ViewModelProvider(this).get(ScenarioViewModel.class);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, new ScenarioListFragment(MainActivity.this, this))
                .commit();
    }

    private void openFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack("")
                .commit();
    }

    @Override
    public void onTriggerAdded() {
        openFragment(new TriggerListFragment(this));
    }

    @Override
    public void onActionAdded() {
        openFragment(new ActionListFragment(this));
    }

    @Override
    public void onTriggerSelected(TriggerInfo triggerInfo) {
        Toast.makeText(this, "Condition selected: " + triggerInfo.getDisplayName(), Toast.LENGTH_SHORT).show();
        mScenarioViewModel.addTriggerInfo(triggerInfo);
    }

    @Override
    public void onActionSelected(ActionInfo actionInfo) {
        Toast.makeText(this, "Action selected: " + actionInfo.getDisplayName(), Toast.LENGTH_SHORT).show();
        mScenarioViewModel.addActionInfo(actionInfo);
    }

    @Override
    public void onScenarioInstanceSaved() {
        if (mScenarioManager != null && mScenarioViewModel.getScenarioInstance().getValue() != null) {
            ScenarioInstance instance = mScenarioViewModel.getScenarioInstance().getValue();
            Log.d("JITTU", "onScenarioInstanceSaved: "+instance.toString());
            mScenarioManager.registerScenario(instance);
            Toast.makeText(this, "Scenario Saved!", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onScenarioAdded() {
        mScenarioViewModel.clear();
        openFragment(new CreateScenarioFragment(this, this, mScenarioViewModel));
    }

    @Override
    public void onScenarioClicked(ScenarioInstance scenario) {
        if (scenario != null) {
            mScenarioViewModel.setScenarioInstance(scenario);
            openFragment(new CreateScenarioFragment(this, this, mScenarioViewModel));
        }
    }

    @Override
    public void onScenarioRemoved(int id) {
        Log.i("ScenarioDebug", "removed activity " + id);
    }
}
