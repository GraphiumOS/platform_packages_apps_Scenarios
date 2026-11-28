package com.graphium.scenarios.fragment;

import android.annotation.SuppressLint;
import android.app.scenario.TriggerInfo;
import android.app.scenario.TriggerType;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.R;
import com.graphium.scenarios.TriggerHelper;
import com.graphium.scenarios.TriggerPresentationAdapter;
import com.graphium.scenarios.TriggerRegistry;
import com.graphium.scenarios.interfaces.OnTriggerItemSelectedListener;
import com.graphium.scenarios.interfaces.OnTriggerValueListener;
import com.graphium.scenarios.ui.BluetoothPickerBottomSheet;
import com.graphium.scenarios.ui.ContactPickerBottomSheet;
import com.graphium.scenarios.ui.TriggerValueIntBottomSheet;
import com.graphium.scenarios.ui.TriggerValueStringBottomSheet;
import com.graphium.scenarios.ui.WifiPickerBottomSheet;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class TriggerListFragment extends Fragment implements OnTriggerItemSelectedListener,
        OnTriggerValueListener   {
    private LinearLayout back;
    private RecyclerView mDeviceRecycler;
    private TriggerPresentationAdapter mDeviceAdapter;
    private OnTriggerItemSelectedListener mOnItemSelectedListener;

    public TriggerListFragment(OnTriggerItemSelectedListener listener){
        this.mOnItemSelectedListener = listener;
        mDeviceAdapter = new TriggerPresentationAdapter(getContext(),this);
    }

    @SuppressLint("WrongConstant")
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        back = view.findViewById(R.id.id_back);
        back.setOnClickListener(v->{backPressed();});
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(),
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        backPressed();
                    }
                });
        mDeviceRecycler = view.findViewById(R.id.rv_device);
        mDeviceRecycler.setLayoutManager(new GridLayoutManager(getContext(), 2));
        mDeviceRecycler.setAdapter(mDeviceAdapter);
        mDeviceAdapter.updateOrSet(TriggerRegistry.getAllTriggers());
    }

    @Override
    public void onTriggerSelected(TriggerInfo triggerInfo) {
        if (triggerInfo == null || triggerInfo.getType() == null) return;
        String type = triggerInfo.getType();

        if (TriggerType.INCOMING_CALL_FROM.equals(type) || TriggerType.OUTGOING_CALL_TO.equals(type)
                || TriggerType.SMS_RECEIVED_FROM.equals(type) || TriggerType.SMS_SENT_TO.equals(type)) {
            ContactPickerBottomSheet bottomSheet = new ContactPickerBottomSheet(this, triggerInfo);
            bottomSheet.show(getParentFragmentManager(), "ContactPicker");
            return;
        }

        if (TriggerType.WIFI_CONNECTED_TO.equals(type) || TriggerType.WIFI_DISCONNECTED_FROM.equals(type)) {
            WifiPickerBottomSheet bottomSheet = new WifiPickerBottomSheet(this, triggerInfo);
            bottomSheet.show(getParentFragmentManager(), "WifiPicker");
            return;
        }

        if (TriggerType.BLUETOOTH_CONNECTED_TO.equals(type) || TriggerType.BLUETOOTH_DISCONECTED_FROM.equals(type)) {
            BluetoothPickerBottomSheet bottomSheet = new BluetoothPickerBottomSheet(this, triggerInfo);
            bottomSheet.show(getParentFragmentManager(), "BtPicker");
            return;
        }

        switch (TriggerHelper.getTriggerValueType(triggerInfo)){
            case 0:
                mOnItemSelectedListener.onTriggerSelected(triggerInfo);
                backPressed();
                break;
            case 1: {
                TriggerValueStringBottomSheet bottomSheet = new TriggerValueStringBottomSheet(this ,triggerInfo);
                bottomSheet.show(getParentFragmentManager(),"");
                break;
            }
            case 2: {
                TriggerValueIntBottomSheet bottomSheet = new TriggerValueIntBottomSheet(getContext(),this,triggerInfo);
                bottomSheet.show(getParentFragmentManager(),"");
                break;
            }
        }
    }

    @Override
    public void onTriggerValue(TriggerInfo triggerInfo) {
        mOnItemSelectedListener.onTriggerSelected(triggerInfo);
        backPressed();
    }

    private void backPressed() {
        requireActivity().getSupportFragmentManager().popBackStack();
    }
}
