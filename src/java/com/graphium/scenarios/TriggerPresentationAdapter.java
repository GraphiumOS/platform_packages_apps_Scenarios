package com.graphium.scenarios;

import android.app.scenario.TriggerInfo;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.interfaces.OnTriggerItemSelectedListener;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class TriggerPresentationAdapter extends RecyclerView.Adapter<TriggerPresentationAdapter.MyViewHolder> {
    private List<TriggerInfo> mTargetInfoList = new ArrayList<>();
    private OnTriggerItemSelectedListener mListener;
    private Context mContext;

    public TriggerPresentationAdapter(Context context, OnTriggerItemSelectedListener listener) {
        this.mContext = context;
        this.mListener = listener;
    }

    public void updateOrSet(List<TriggerInfo> list) {
        this.mTargetInfoList = new ArrayList<>(list != null ? list : new ArrayList<>());
        notifyDataSetChanged();
    }

    @Override
    public @NonNull TriggerPresentationAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.action_trigger_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        TriggerInfo info = mTargetInfoList.get(position);
        holder.title.setText(info.getDisplayName());
        if (holder.badge != null) {
            String cat = info.getCategory() != null ? info.getCategory().toUpperCase() : "DEVICE";
            holder.badge.setText(cat);
        }
        if (holder.imgIcon != null) {
            holder.imgIcon.setImageResource(IconHelper.getTriggerIcon(info));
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
                    mListener.onTriggerSelected(mTargetInfoList.get(pos));
                }
            });
        }
    }
}
