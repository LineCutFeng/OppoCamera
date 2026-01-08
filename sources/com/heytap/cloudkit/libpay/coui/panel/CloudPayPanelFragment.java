package com.heytap.cloudkit.libpay.coui.panel;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.heytap.cloudkit.libpay.R$id;
import com.heytap.cloudkit.libpay.R$layout;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.coui.core.CloudEmptyStateView;
import com.heytap.cloudkit.libpay.coui.core.CloudToolbar;
import com.oplus.aiunit.vision.cf3;
import com.oplus.anim.EffectiveAnimationView;

/* loaded from: classes6.dex */
public class CloudPayPanelFragment extends Fragment {
    public CloudToolbar d;
    public ViewGroup e;
    public CloudEmptyStateView f;

    public boolean M1() {
        return false;
    }

    public final void N1(CloudPayPanelFragment cloudPayPanelFragment) {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof CloudBottomSheetDialogFragment) {
            CloudBottomSheetDialogFragment cloudBottomSheetDialogFragment = (CloudBottomSheetDialogFragment) parentFragment;
            cloudBottomSheetDialogFragment.getClass();
            if (!cloudPayPanelFragment.isAdded()) {
                cloudBottomSheetDialogFragment.e = cloudPayPanelFragment;
                cloudBottomSheetDialogFragment.getChildFragmentManager().beginTransaction().replace(R$id.panel_container, cloudPayPanelFragment).commitAllowingStateLoss();
            }
        }
    }

    public final void O1() {
        this.e.setVisibility(4);
        this.f.setVisibility(0);
        CloudEmptyStateView cloudEmptyStateView = this.f;
        cloudEmptyStateView.c.setVisibility(8);
        boolean a2 = cf3.a(cloudEmptyStateView.getContext());
        EffectiveAnimationView effectiveAnimationView = cloudEmptyStateView.b;
        if (a2) {
            effectiveAnimationView.setAnimation("cloudkit_loading_night.json");
        } else {
            effectiveAnimationView.setAnimation("cloudkit_loading.json");
        }
        cloudEmptyStateView.f1513a.setVisibility(0);
        cloudEmptyStateView.setTitle(null);
        cloudEmptyStateView.setSubtitle(cloudEmptyStateView.getContext().getString(R$string.cloudkit_enter_load));
        cloudEmptyStateView.a(null, null);
    }

    public final void dismiss() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof CloudBottomSheetDialogFragment) {
            CloudBottomSheetDialogFragment cloudBottomSheetDialogFragment = (CloudBottomSheetDialogFragment) parentFragment;
            CloudPayPanelFragment cloudPayPanelFragment = cloudBottomSheetDialogFragment.e;
            if (cloudPayPanelFragment == null || !cloudPayPanelFragment.M1()) {
                cloudBottomSheetDialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R$layout.cloudkit_fragment_pay_panel, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.d = (CloudToolbar) view.findViewById(R$id.toolbar);
        this.e = (ViewGroup) view.findViewById(R$id.list_container);
        this.f = (CloudEmptyStateView) view.findViewById(R$id.empty_view);
    }
}
