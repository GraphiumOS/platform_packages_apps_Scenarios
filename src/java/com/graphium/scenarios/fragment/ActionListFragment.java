package com.graphium.scenarios.fragment;

import android.annotation.SuppressLint;
import android.app.scenario.ActionInfo;
import android.app.scenario.ActionType;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.graphium.scenarios.ActionHelper;
import com.graphium.scenarios.ActionPresentationAdapter;
import com.graphium.scenarios.ActionRegistry;
import com.graphium.scenarios.R;
import com.graphium.scenarios.interfaces.OnActionItemSelectedListener;
import com.graphium.scenarios.interfaces.OnActionValueListener;
import com.graphium.scenarios.ui.ActionValueDualStringBottomSheet;
import com.graphium.scenarios.ui.ActionValueIntBottomSheet;
import com.graphium.scenarios.ui.ActionValueStringBottomSheet;
import com.graphium.scenarios.ui.AppPickerBottomSheet;
import com.graphium.scenarios.ui.BluetoothPickerBottomSheet;
import com.graphium.scenarios.ui.ContactPickerBottomSheet;
import com.graphium.scenarios.ui.WifiPickerBottomSheet;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class ActionListFragment extends Fragment implements OnActionItemSelectedListener,
        OnActionValueListener {
    private LinearLayout back;
    private RecyclerView mDeviceRecycler;
    private ActionPresentationAdapter mDeviceAdapter;
    private OnActionItemSelectedListener mOnActionItemSelectedListener;

    public ActionListFragment(OnActionItemSelectedListener listener){
        this.mOnActionItemSelectedListener = listener;
        mDeviceAdapter = new ActionPresentationAdapter(getContext(),this);
    }

    @SuppressLint("WrongConstant")
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list_action, container, false);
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
        mDeviceAdapter.updateOrSet(ActionRegistry.getAllActions());
    }

    private void backPressed() {
        requireActivity().getSupportFragmentManager().popBackStack();
    }

    @Override
    public void onActionSelected(ActionInfo actionInfo) {
        if (actionInfo == null || actionInfo.getType() == null) return;
        String type = actionInfo.getType();

        if (ActionType.OPEN_APP.equals(type)) {
            AppPickerBottomSheet bottomSheet = new AppPickerBottomSheet(this, actionInfo);
            bottomSheet.show(getParentFragmentManager(), "AppPicker");
            return;
        }

        if (ActionType.CALL_TO.equals(type) || ActionType.SMS_SENT_TO_WITH_KEYWORD.equals(type)) {
            ContactPickerBottomSheet bottomSheet = new ContactPickerBottomSheet(this, actionInfo);
            bottomSheet.show(getParentFragmentManager(), "ContactPicker");
            return;
        }

        if (ActionType.WIFI_CONNECT_TO.equals(type) || ActionType.WIFI_DISCONNECT_FROM.equals(type)) {
            WifiPickerBottomSheet bottomSheet = new WifiPickerBottomSheet(this, actionInfo);
            bottomSheet.show(getParentFragmentManager(), "WifiPicker");
            return;
        }

        if (ActionType.BLUETOOTH_CONNECT_TO.equals(type) || ActionType.BLUETOOTH_DISCONECT_FROM.equals(type)) {
            BluetoothPickerBottomSheet bottomSheet = new BluetoothPickerBottomSheet(this, actionInfo);
            bottomSheet.show(getParentFragmentManager(), "BtPicker");
            return;
        }

        switch (ActionHelper.getActionValueType(actionInfo)){
            case 0:
                mOnActionItemSelectedListener.onActionSelected(actionInfo);
                backPressed();
                break;
            case 1: {
                ActionValueStringBottomSheet bottomSheet = new ActionValueStringBottomSheet(this ,actionInfo);
                bottomSheet.show(getParentFragmentManager(),"");
                break;
            }
            case 2: {
                ActionValueIntBottomSheet bottomSheet = new ActionValueIntBottomSheet(getContext(),this,actionInfo);
                bottomSheet.show(getParentFragmentManager(),"");
                break;
            }
            case 3: {
                ActionValueDualStringBottomSheet bottomSheet = new ActionValueDualStringBottomSheet(this,actionInfo);
                bottomSheet.show(getParentFragmentManager(),"");
                break;
            }
        }
    }

    @Override
    public void onActionValue(ActionInfo actionInfo) {
        mOnActionItemSelectedListener.onActionSelected(actionInfo);
        backPressed();
    }
}
