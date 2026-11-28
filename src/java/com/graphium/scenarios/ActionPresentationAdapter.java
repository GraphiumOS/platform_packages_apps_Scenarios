package com.graphium.scenarios;

import android.app.scenario.ActionInfo;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.interfaces.OnActionItemSelectedListener;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class ActionPresentationAdapter extends RecyclerView.Adapter<ActionPresentationAdapter.MyViewHolder> {
    private List<ActionInfo> mTargetInfoList = new ArrayList<>();
    private OnActionItemSelectedListener mListener;
    private Context mContext;

    public ActionPresentationAdapter(Context context, OnActionItemSelectedListener listener) {
        this.mContext = context;
        this.mListener = listener;
    }

    public void updateOrSet(List<ActionInfo> list) {
        this.mTargetInfoList = new ArrayList<>(list != null ? list : new ArrayList<>());
        notifyDataSetChanged();
    }

    @Override
    public @NonNull ActionPresentationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.action_trigger_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        ActionInfo info = mTargetInfoList.get(position);
        holder.title.setText(info.getDisplayName());
        if (holder.badge != null) {
            String cat = info.getCategory() != null ? info.getCategory().toUpperCase() : "DEVICE";
            holder.badge.setText(cat);
        }
        if (holder.imgIcon != null) {
            holder.imgIcon.setImageResource(IconHelper.getActionIcon(info));
        }
    }

    @Override
    public int getItemCount() {
        return mTargetInfoList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView title, badge;
        private ImageView imgIcon;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.id_trigger_title);
            badge = itemView.findViewById(R.id.tv_category_badge);
            imgIcon = itemView.findViewById(R.id.img_icon);

            itemView.setOnClickListener(v -> {
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && pos < mTargetInfoList.size()) {
                    mListener.onActionSelected(mTargetInfoList.get(pos));
                }
            });
        }
    }
}
