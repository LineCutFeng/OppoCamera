package com.heytap.cloudkit.libpay.coui.panel;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.lq3;

/* loaded from: classes6.dex */
public class CloudBottomSheetDialogFragment extends AppCompatDialogFragment implements DialogInterface.OnKeyListener {
    public CloudBottomSheetDialog d;
    public CloudPayPanelFragment e;
    public int f;

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CloudBottomSheetDialog cloudBottomSheetDialog = this.d;
        if (cloudBottomSheetDialog != null) {
            cloudBottomSheetDialog.getClass();
            el3.d("CloudBottomSheetDialog", "onConfigurationChanged");
            CloudPanelPercentFrameLayout cloudPanelPercentFrameLayout = cloudBottomSheetDialog.c;
            if (cloudPanelPercentFrameLayout != null) {
                cloudPanelPercentFrameLayout.onConfigurationChanged(configuration);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f = requireActivity().getRequestedOrientation();
        if (lq3.a(requireContext())) {
            requireActivity().setRequestedOrientation(1);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        CloudBottomSheetDialog cloudBottomSheetDialog = new CloudBottomSheetDialog(requireContext());
        this.d = cloudBottomSheetDialog;
        cloudBottomSheetDialog.setCancelable(false);
        this.d.setCanceledOnTouchOutside(false);
        this.d.setOnKeyListener(this);
        return this.d;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R$layout.cloudkit_bottom_sheet_dialog_fragment, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (lq3.a(requireContext())) {
            requireActivity().setRequestedOrientation(this.f);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        CloudPayPanelFragment cloudPayPanelFragment = this.e;
        if (cloudPayPanelFragment == null || !cloudPayPanelFragment.M1()) {
            dismissAllowingStateLoss();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.e != null && bundle == null) {
            getChildFragmentManager().beginTransaction().replace(R$id.panel_container, this.e).commitAllowingStateLoss();
        }
    }
}
