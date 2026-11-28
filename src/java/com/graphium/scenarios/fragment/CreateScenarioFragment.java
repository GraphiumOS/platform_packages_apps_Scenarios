package com.graphium.scenarios.fragment;

import android.annotation.SuppressLint;
import android.app.scenario.ActionInfo;
import android.app.scenario.ScenarioInstance;
import android.app.scenario.TriggerInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.graphium.scenarios.ActionAdapter;
import com.graphium.scenarios.interfaces.OnItemAddListener;
import com.graphium.scenarios.interfaces.OnItemRemovedListener;
import com.graphium.scenarios.R;
import com.graphium.scenarios.TriggerAdapter;
import com.graphium.scenarios.interfaces.OnSaveScenarioListener;
import com.graphium.scenarios.interfaces.OnScenarioSaveListener;
import com.graphium.scenarios.ui.SaveScenario;
import com.graphium.scenarios.viewmodel.ScenarioViewModel;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CreateScenarioFragment extends Fragment implements OnItemRemovedListener,
        OnSaveScenarioListener {

    private LinearLayout addTrigger, addAction;
    private Button save;

    private OnItemAddListener mOnItemAddListener;
    private OnScenarioSaveListener mOnScenarioSaveListener;
    private ScenarioViewModel mScenarioViewModel;
    private RecyclerView mTriggerRecyclerView;
    private RecyclerView mActionRecyclerView;
    private TriggerAdapter mTriggerAdapter;
    private ActionAdapter mActionAdapter;

    @SuppressLint("WrongConstant")
    public CreateScenarioFragment(OnItemAddListener listener, OnScenarioSaveListener onScenarioSaveListener, ScenarioViewModel scenarioViewModel) {
        this.mOnItemAddListener = listener;
        this.mOnScenarioSaveListener = onScenarioSaveListener;
        this.mScenarioViewModel = scenarioViewModel;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mTriggerAdapter = new TriggerAdapter(getContext(), this);
        mActionAdapter = new ActionAdapter(getContext(), this);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_create_scenario, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        save = view.findViewById(R.id.btn_save);
        addTrigger = view.findViewById(R.id.add_trigger);
        addAction = view.findViewById(R.id.add_action);
        save.setOnClickListener(v -> save());
        addTrigger.setOnClickListener(v -> addTrigger());
        addAction.setOnClickListener(v -> addAction());

        mScenarioViewModel.getScenarioInstance().observe(getViewLifecycleOwner(), scenarioInstance -> {
            updateTriggers(scenarioInstance.getTriggerInfo());
            updateActions(scenarioInstance.getAllActions());
            updateSaveButtonState(scenarioInstance);
        });
        mTriggerRecyclerView = view.findViewById(R.id.rv_trigger);
        mActionRecyclerView = view.findViewById(R.id.rv_action);
        mActionRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        mTriggerRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        mTriggerRecyclerView.setAdapter(mTriggerAdapter);
        mActionRecyclerView.setAdapter(mActionAdapter);
    }

    private void updateSaveButtonState(ScenarioInstance instance) {
        boolean state = instance.getTriggerInfo() != null && !instance.getAllActions().isEmpty();
        save.setEnabled(state);
        save.setAlpha(state ? 1f : 0.5f);
    }

    private void save() {
        SaveScenario saveScenario = new SaveScenario(this);
        saveScenario.show(getActivity().getSupportFragmentManager(), "");
    }

    @Override
    public void onSave(String name) {
        mScenarioViewModel.getScenarioInstance().getValue().setDisplayName(name);
        mOnScenarioSaveListener.onScenarioInstanceSaved();
        requireActivity()
                .getSupportFragmentManager()
                .popBackStack();
    }

    private void addTrigger() {
        if (mOnItemAddListener != null) {
            mOnItemAddListener.onTriggerAdded();
        }
    }

    private void addAction() {
        if (mOnItemAddListener != null) {
            mOnItemAddListener.onActionAdded();
        }
    }

    private void updateActions(List<ActionInfo> allActions) {
        if (allActions == null || allActions.isEmpty()) {
            mActionAdapter.clearAdapter();
            return;
        }
        mActionAdapter.updateOrSet(allActions);
    }

    private void updateTriggers(TriggerInfo triggerInfo) {
        if (triggerInfo == null) {
            mTriggerAdapter.clearAdapter();
            return;
        }
        List<TriggerInfo> triggerInfos = new ArrayList<>();
        triggerInfos.add(triggerInfo);
        mTriggerAdapter.updateOrSet(triggerInfos);
    }

    @Override
    public void onTriggerRemoved(TriggerInfo info) {
        if (getContext() == null) return;
        new MaterialAlertDialogBuilder(getContext())
                .setTitle("Remove Condition?")
                .setMessage("Are you sure you want to remove this condition?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (dialog, which) -> {
                    mScenarioViewModel.removeTriggerInfo();
                })
                .show();
    }

    @Override
    public void onActionRemoved(ActionInfo info) {
        if (getContext() == null) return;
        new MaterialAlertDialogBuilder(getContext())
                .setTitle("Remove Action?")
                .setMessage("Are you sure you want to remove this action?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (dialog, which) -> {
                    mScenarioViewModel.removeActionInfo(info);
                })
                .show();
    }
}
