package com.graphium.scenarios.fragment;

import android.annotation.SuppressLint;
import android.app.scenario.ScenarioEventListener;
import android.app.scenario.ScenarioInstance;
import android.app.scenario.ScenarioManager;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.graphium.scenarios.R;
import com.graphium.scenarios.ScenarioPresentationAdapter;
import com.graphium.scenarios.SuggestedRegistry;
import com.graphium.scenarios.SuggestedScenarioAdapter;
import com.graphium.scenarios.interfaces.OnScenarioEventListener;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Set;

public class ScenarioListFragment extends Fragment implements OnScenarioEventListener {
    private Button create;
    private RecyclerView mDeviceRecycler;
    private ScenarioPresentationAdapter mDeviceAdapter;
    private OnScenarioEventListener mOnScenarioEventListener;
    private Context mContext;
    private ScenarioManager mScenarioManager;

    private LinearLayout layoutNormalHeader;
    private LinearLayout layoutSelectionHeader;
    private ImageView btnCloseSelection;
    private TextView tvSelectionCount;
    private MaterialButton btnSelectAll;
    private MaterialButton btnDeleteSelected;

    private TextView tvEmptyActiveMsg;
    private RecyclerView rvSuggestedScenarios;

    private ScenarioEventListener mListener = new ScenarioEventListener.Stub() {
        @Override
        public void onScenarioAdded() throws RemoteException {
            refreshList();
        }

        @Override
        public void onScenarioRemoved() throws RemoteException {
            Log.i("ScenarioDebug", "removed fragment interface ");
            refreshList();
        }
    };

    @SuppressLint("WrongConstant")
    public ScenarioListFragment(Context context, OnScenarioEventListener listener) {
        this.mContext = context;
        this.mOnScenarioEventListener = listener;
        try {
            mScenarioManager = (ScenarioManager) context.getSystemService("scenario");
        } catch (Exception e) {
          //  mScenarioManager = ScenarioManager.getInstance(context);
        }
        if (mScenarioManager == null) {
          //  mScenarioManager = ScenarioManager.getInstance(context);
        }
        mScenarioManager.registerEventListener(mListener);
        mDeviceAdapter = new ScenarioPresentationAdapter(getContext(), this);
    }

    @SuppressLint("WrongConstant")
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        return inflater.inflate(R.layout.active_fragment_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        create = view.findViewById(R.id.btn_create);
        create.setOnClickListener(v -> mOnScenarioEventListener.onScenarioAdded());

        layoutNormalHeader = view.findViewById(R.id.layout_normal_header);
        layoutSelectionHeader = view.findViewById(R.id.layout_selection_header);
        btnCloseSelection = view.findViewById(R.id.btn_close_selection);
        tvSelectionCount = view.findViewById(R.id.tv_selection_count);
        btnSelectAll = view.findViewById(R.id.btn_select_all);
        btnDeleteSelected = view.findViewById(R.id.btn_delete_selected);

        tvEmptyActiveMsg = view.findViewById(R.id.tv_empty_active_msg);
        rvSuggestedScenarios = view.findViewById(R.id.rv_suggested_scenarios);

        // Setup 2-column Grid of Suggested Intelligent Scenarios
        rvSuggestedScenarios.setLayoutManager(new GridLayoutManager(getContext(), 2));
        SuggestedScenarioAdapter suggestedAdapter = new SuggestedScenarioAdapter(
                SuggestedRegistry.getSuggestedScenarios(),
                suggestion -> {
                    ScenarioInstance instance = new ScenarioInstance();
                    instance.setDisplayName(suggestion.getTitle());
                    instance.setTriggerInfo(suggestion.getTriggerInfo());
                    instance.addActionInfo(suggestion.getActionInfo());
                    mOnScenarioEventListener.onScenarioClicked(instance);
                }
        );
        rvSuggestedScenarios.setAdapter(suggestedAdapter);

        btnCloseSelection.setOnClickListener(v -> mDeviceAdapter.clearSelection());
        btnSelectAll.setOnClickListener(v -> mDeviceAdapter.selectAll());
        btnDeleteSelected.setOnClickListener(v -> deleteSelectedScenarios());

        mDeviceAdapter.setOnSelectionModeListener(selectedCount -> {
            if (selectedCount > 0 || mDeviceAdapter.isSelectionMode()) {
                layoutNormalHeader.setVisibility(View.GONE);
                layoutSelectionHeader.setVisibility(View.VISIBLE);
                tvSelectionCount.setText(selectedCount + " Selected");
                btnDeleteSelected.setEnabled(selectedCount > 0);
                btnDeleteSelected.setAlpha(selectedCount > 0 ? 1.0f : 0.5f);
            } else {
                layoutNormalHeader.setVisibility(View.VISIBLE);
                layoutSelectionHeader.setVisibility(View.GONE);
            }
        });

        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(),
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        if (mDeviceAdapter.isSelectionMode()) {
                            mDeviceAdapter.clearSelection();
                        } else {
                            backPressed();
                        }
                    }
                });

        mDeviceRecycler = view.findViewById(R.id.rv_device);
        mDeviceRecycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        mDeviceRecycler.setAdapter(mDeviceAdapter);

        refreshList();
    }

    private void refreshList() {
        if (mScenarioManager == null || mDeviceAdapter == null) return;

        List<ScenarioInstance> activeList = mScenarioManager.getActiveScenarioList();
        mDeviceAdapter.updateOrSet(activeList);

        if (activeList == null || activeList.isEmpty()) {
            mDeviceRecycler.setVisibility(View.GONE);
            if (tvEmptyActiveMsg != null) {
                tvEmptyActiveMsg.setVisibility(View.VISIBLE);
            }
        } else {
            mDeviceRecycler.setVisibility(View.VISIBLE);
            if (tvEmptyActiveMsg != null) {
                tvEmptyActiveMsg.setVisibility(View.GONE);
            }
        }
    }

    private void deleteSelectedScenarios() {
        Set<Integer> selectedIds = mDeviceAdapter.getSelectedIds();
        if (selectedIds.isEmpty() || getContext() == null) return;

        int count = selectedIds.size();
        new MaterialAlertDialogBuilder(getContext())
                .setTitle("Delete " + count + (count == 1 ? " Scenario?" : " Scenarios?"))
                .setMessage("Are you sure you want to delete " + count + (count == 1 ? " selected scenario?" : " selected scenarios?"))
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> {
                    if (mScenarioManager != null) {
                        for (Integer id : selectedIds) {
                            mScenarioManager.removeScenario(id);
                        }
                    }
                    mDeviceAdapter.clearSelection();
                    refreshList();
                })
                .show();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshList();
    }

    private void backPressed() {
        requireActivity().getSupportFragmentManager().popBackStack();
    }

    @Override
    public void onScenarioAdded() {
        mOnScenarioEventListener.onScenarioAdded();
        refreshList();
    }

    @Override
    public void onScenarioClicked(ScenarioInstance scenario) {
        mOnScenarioEventListener.onScenarioClicked(scenario);
    }

    @Override
    public void onScenarioRemoved(int id) {
        if (getContext() == null) return;
        new MaterialAlertDialogBuilder(getContext())
                .setTitle("Delete Scenario?")
                .setMessage("Are you sure you want to delete this automation scenario?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> {
                    Log.i("ScenarioDebug", "removed fragment " + id);
                    if (mScenarioManager != null) {
                        mScenarioManager.removeScenario(id);
                    }
                    mOnScenarioEventListener.onScenarioRemoved(id);
                    refreshList();
                })
                .show();
    }
}
