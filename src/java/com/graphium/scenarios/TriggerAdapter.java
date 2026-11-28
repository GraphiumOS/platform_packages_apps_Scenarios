package com.graphium.scenarios;

import android.app.scenario.TriggerInfo;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.interfaces.OnItemRemovedListener;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class TriggerAdapter extends RecyclerView.Adapter<TriggerAdapter.MyViewHolder> {
    private List<TriggerInfo> mTargetInfoList = new ArrayList<>();
    private OnItemRemovedListener mListener;
    private Context mContext;

    public TriggerAdapter(Context context , OnItemRemovedListener listener){
        this.mContext = context;
        this.mListener = listener;
    }

    public void updateOrSet(List<TriggerInfo> list){
        this.mTargetInfoList = new ArrayList<>(list != null ? list : new ArrayList<>());
        notifyDataSetChanged();
    }

    public void clearAdapter(){
        mTargetInfoList.clear();
        notifyDataSetChanged();
    }

    @Override
    public @NonNull TriggerAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.trigger_selected_item,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.title.setText(mTargetInfoList.get(position).getDisplayName()+"");
        holder.subtitle.setText(TriggerHelper.getTriggerValue(mTargetInfoList.get(position))+"");
    }

    @Override
    public int getItemCount() {
        return mTargetInfoList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private TextView title,subtitle;
        private ImageView remove;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.id_trigger_title);
            subtitle = itemView.findViewById(R.id.id_trigger_subtitle);
            remove = itemView.findViewById(R.id.id_remove);
            remove.setOnClickListener(view->{
                int pos = getBindingAdapterPosition();
                if (pos != RecyclerView.NO_POSITION && pos < mTargetInfoList.size()) {
                    mListener.onTriggerRemoved(mTargetInfoList.get(pos));
                }
            });
        }
    }
}
