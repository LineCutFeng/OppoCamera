package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.heytap.cloudkit.libpay.R$string;
import com.heytap.cloudkit.libpay.coui.core.CloudEmptyStateView;
import com.heytap.cloudkit.libpay.upgrade.http.response.PayResultResponse;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayResultPanelFragment;
import com.oplus.aiunit.vision.fp3;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.photo_page.ui.section.brighten.a;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ep3 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3789a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ep3(Object obj, int i) {
        this.f3789a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f3789a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                CloudPayResultPanelFragment cloudPayResultPanelFragment = (CloudPayResultPanelFragment) obj2;
                fp3 fp3 = (fp3) obj;
                int i2 = CloudPayResultPanelFragment.q;
                cloudPayResultPanelFragment.getClass();
                if (fp3 instanceof fp3.b) {
                    cloudPayResultPanelFragment.O1();
                    return;
                } else if (fp3 instanceof fp3.a) {
                    fl2 fl2 = new fl2(cloudPayResultPanelFragment, 1);
                    cloudPayResultPanelFragment.e.setVisibility(4);
                    cloudPayResultPanelFragment.f.setVisibility(0);
                    CloudEmptyStateView cloudEmptyStateView = cloudPayResultPanelFragment.f;
                    cloudEmptyStateView.f1513a.setVisibility(8);
                    boolean a2 = cf3.a(cloudEmptyStateView.getContext());
                    EffectiveAnimationView effectiveAnimationView = cloudEmptyStateView.c;
                    if (a2) {
                        effectiveAnimationView.setAnimation("cloudkit_no_network_connection_night.json");
                    } else {
                        effectiveAnimationView.setAnimation("cloudkit_no_network_connection.json");
                    }
                    effectiveAnimationView.setVisibility(0);
                    cloudEmptyStateView.setTitle(cloudEmptyStateView.getContext().getString(R$string.cloudkit_service_abnormality_please_try_again_later));
                    cloudEmptyStateView.setSubtitle(null);
                    cloudEmptyStateView.a(cloudEmptyStateView.getContext().getString(R$string.cloudkit_click_refash), fl2);
                    return;
                } else {
                    cloudPayResultPanelFragment.e.setVisibility(0);
                    cloudPayResultPanelFragment.f.setVisibility(8);
                    if (fp3 instanceof fp3.d) {
                        if (cf3.a(cloudPayResultPanelFragment.requireContext())) {
                            cloudPayResultPanelFragment.g.setAnimation("cloudkit_waiting_night.json");
                        } else {
                            cloudPayResultPanelFragment.g.setAnimation("cloudkit_waiting.json");
                        }
                        cloudPayResultPanelFragment.h.setText(R$string.cloudkit_waiting);
                        cloudPayResultPanelFragment.j.setVisibility(8);
                        cloudPayResultPanelFragment.k.setVisibility(8);
                        return;
                    }
                    PayResultResponse payResultResponse = ((fp3.c) fp3).f4230a;
                    if (cf3.a(cloudPayResultPanelFragment.requireContext())) {
                        cloudPayResultPanelFragment.g.setAnimation("cloudkit_success_night.json");
                    } else {
                        cloudPayResultPanelFragment.g.setAnimation("cloudkit_success.json");
                    }
                    cloudPayResultPanelFragment.h.setText(R$string.cloudkit_cloud_storage_capacity_upgrade_successful);
                    cloudPayResultPanelFragment.i.setText(payResultResponse.getUpgradeDesc());
                    cloudPayResultPanelFragment.l.setText(payResultResponse.getProductName());
                    cloudPayResultPanelFragment.m.setText(payResultResponse.getHeadTitle());
                    cloudPayResultPanelFragment.j.setVisibility(0);
                    cloudPayResultPanelFragment.k.setVisibility(0);
                    return;
                }
            case 1:
                o7f.a((a) obj2, (PhotoPageManagementViewModel.FirstFrameRenderingStatus) obj);
                return;
            default:
                mcf mcf = (mcf) obj2;
                ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(mcf, "this$0");
                mcf.c.T().q("cloud", true);
                return;
        }
    }
}
