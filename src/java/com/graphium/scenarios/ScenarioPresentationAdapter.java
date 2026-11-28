package com.graphium.scenarios;

import android.app.scenario.ScenarioInstance;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.interfaces.OnScenarioEventListener;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ScenarioPresentationAdapter extends RecyclerView.Adapter<ScenarioPresentationAdapter.MyViewHolder> {

    public interface OnSelectionModeListener {
        void onSelectionChanged(int selectedCount);
    }

    private List<ScenarioInstance> mScenarioInstances = new ArrayList<>();
    private final Set<Integer> mSelectedIds = new HashSet<>();
    private boolean mSelectionMode = false;

    private OnScenarioEventListener mListener;
    private OnSelectionModeListener mSelectionListener;
    private Context mContext;

    public ScenarioPresentationAdapter(Context context, OnScenarioEventListener listener) {
        this.mContext = context;
        this.mListener = listener;
    }

    public void setOnSelectionModeListener(OnSelectionModeListener listener) {
        this.mSelectionListener = listener;
    }

    public void updateOrSet(List<ScenarioInstance> list) {
        this.mScenarioInstances = new ArrayList<>(list != null ? list : new ArrayList<>());
        notifyDataSetChanged();
    }

    public boolean isSelectionMode() {
        return mSelectionMode;
    }

    public void setSelectionMode(boolean active) {
        if (this.mSelectionMode != active) {
            this.mSelectionMode = active;
            if (!active) {
                mSelectedIds.clear();
            }
            notifyDataSetChanged();
            if (mSelectionListener != null) {
                mSelectionListener.onSelectionChanged(mSelectedIds.size());
            }
        }
    }

    public void toggleSelection(int id) {
        if (mSelectedIds.contains(id)) {
            mSelectedIds.remove(id);
        } else {
            mSelectedIds.add(id);
        }
        notifyDataSetChanged();
        if (mSelectionListener != null) {
            mSelectionListener.onSelectionChanged(mSelectedIds.size());
        }
    }

    public void selectAll() {
        mSelectedIds.clear();
        for (ScenarioInstance instance : mScenarioInstances) {
            mSelectedIds.add(instance.getId());
        }
        notifyDataSetChanged();
        if (mSelectionListener != null) {
            mSelectionListener.onSelectionChanged(mSelectedIds.size());
        }
    }

    public Set<Integer> getSelectedIds() {
        return new HashSet<>(mSelectedIds);
    }

    public void clearSelection() {
        mSelectedIds.clear();
        setSelectionMode(false);
    }

    @Override
    public @NonNull ScenarioPresentationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.scenario_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ScenarioInstance instance = mScenarioInstances.get(position);
        holder.title.setText(instance.getDisplayName());
        holder.subtitle.setText(getSubTitle(position));

        if (mSelectionMode) {
            holder.checkbox.setVisibility(View.VISIBLE);
            holder.remove.setVisibility(View.GONE);
            holder.checkbox.setChecked(mSelectedIds.contains(instance.getId()));
        } else {
            holder.checkbox.setVisibility(View.GONE);
            holder.remove.setVisibility(View.VISIBLE);
        }
    }

    private String getSubTitle(int position) {
        StringBuilder sb = new StringBuilder();
        ScenarioInstance instance = mScenarioInstances.get(position);
        if (instance.getTriggerInfo() != null) {
            sb.append("IF: ").append(instance.getTriggerInfo().getDisplayName());
        }
        if (!instance.getAllActions().isEmpty()) {
            if (!sb.isEmpty()) {
                sb.append("  ➔  ");
            }
            sb.append("THEN: ").append(instance.getAllActions().get(0).getDisplayName());
        }
        return sb.toString();
    }

    @Override
    public int getItemCount() {
        return mScenarioInstances.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView title, subtitle;
        private ImageView remove;
        private CheckBox checkbox;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.id_trigger_title);
            subtitle = itemView.findViewById(R.id.id_trigger_subtitle);
            remove = itemView.findViewById(R.id.id_remove);
            checkbox = itemView.findViewById(R.id.cb_select);

            itemView.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos == RecyclerView.NO_POSITION || pos >= mScenarioInstances.size()) return;
                ScenarioInstance instance = mScenarioInstances.get(pos);

                if (mSelectionMode) {
                    toggleSelection(instance.getId());
                } else {
                    if (mListener != null) {
                        mListener.onScenarioClicked(instance);
                    }
                }
            });

            itemView.setOnLongClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos == RecyclerView.NO_POSITION || pos >= mScenarioInstances.size()) return false;
                ScenarioInstance instance = mScenarioInstances.get(pos);

                if (!mSelectionMode) {
                    setSelectionMode(true);
                    toggleSelection(instance.getId());
                }
                return true;
            });

            remove.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && pos < mScenarioInstances.size()) {
                    Log.i("ScenarioDebug", "removed adapter ");
                    mListener.onScenarioRemoved(mScenarioInstances.get(pos).getId());
                }
            });
        }
    }
}
