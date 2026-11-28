package com.graphium.scenarios;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.model.SuggestedScenario;

import java.util.List;

public class SuggestedScenarioAdapter extends RecyclerView.Adapter<SuggestedScenarioAdapter.ViewHolder> {

    public interface OnSuggestedClickListener {
        void onSuggestedClick(SuggestedScenario suggestion);
    }

    private final List<SuggestedScenario> mList;
    private final OnSuggestedClickListener mListener;

    public SuggestedScenarioAdapter(List<SuggestedScenario> list, OnSuggestedClickListener listener) {
        this.mList = list;
        this.mListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_suggested_scenario, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SuggestedScenario item = mList.get(position);
        holder.tvTitle.setText(item.getTitle());
        holder.tvDescription.setText(item.getDescription());
        holder.tvBadge.setText(item.getBadge());

        View.OnClickListener clickListener = v -> {
            if (mListener != null) {
                mListener.onSuggestedClick(item);
            }
        };

        holder.itemView.setOnClickListener(clickListener);
        holder.btnUse.setOnClickListener(clickListener);
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvBadge;
        Button btnUse;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvBadge = itemView.findViewById(R.id.tv_badge);
            btnUse = itemView.findViewById(R.id.btn_use_suggestion);
        }
    }
}
