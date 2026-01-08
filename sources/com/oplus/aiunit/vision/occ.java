package com.oplus.aiunit.vision;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class occ implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7984a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ occ(Fragment fragment, int i) {
        this.f7984a = i;
        this.b = fragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f7984a;
        Fragment fragment = this.b;
        switch (i) {
            case 0:
                MaterialDatePicker.M1((MaterialDatePicker) fragment, view);
                return;
            case 1:
                int i2 = CloudPayRecommendedPanelFragment.q;
                ((CloudPayRecommendedPanelFragment) fragment).dismiss();
                return;
            default:
                BaseFragment baseFragment = (BaseFragment) fragment;
                int[] iArr = BaseFragment.B;
                Intrinsics.checkNotNullParameter(baseFragment, "this$0");
                kg8.c("BaseFragment", 3, new BaseFragment.d(baseFragment));
                return;
        }
    }
}
