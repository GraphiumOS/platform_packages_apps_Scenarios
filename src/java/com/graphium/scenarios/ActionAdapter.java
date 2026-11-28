package com.graphium.scenarios;

import android.app.scenario.ActionInfo;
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

public class ActionAdapter extends RecyclerView.Adapter<ActionAdapter.MyViewHolder> {
    private List<ActionInfo> mActionInfoList = new ArrayList<>();
    private OnItemRemovedListener mListener;
    private Context mContext;

    public ActionAdapter(Context context , OnItemRemovedListener listener){
        this.mContext = context;
        this.mListener = listener;
    }

    public void updateOrSet(List<ActionInfo> list){
        this.mActionInfoList = new ArrayList<>(list != null ? list : new ArrayList<>());
        notifyDataSetChanged();
    }

    public void clearAdapter(){
        mActionInfoList.clear();
        notifyDataSetChanged();
    }

    @Override
    public @NonNull ActionAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.action_selected_item,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.title.setText(mActionInfoList.get(position).getDisplayName()+"");
        holder.subtitle.setText(ActionHelper.getActionValue(mActionInfoList.get(position))+"");
    }

    @Override
    public int getItemCount() {
        return mActionInfoList.size();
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
                if (pos != RecyclerView.NO_POSITION && pos < mActionInfoList.size()) {
                    mListener.onActionRemoved(mActionInfoList.get(pos));
                }
            });
        }
    }
}
