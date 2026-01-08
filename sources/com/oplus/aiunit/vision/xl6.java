package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class xl6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fm6 f12170a;

    public /* synthetic */ xl6(fm6 fm6) {
        this.f12170a = fm6;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        fm6 fm6 = this.f12170a;
        LinearLayout linearLayout = fm6.P;
        if (linearLayout != null && i4 - i2 != i8 - i6) {
            if (fm6.R) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) fm6.a0.getLayoutParams();
                int B0 = fm6.B0();
                if (fm6.g0) {
                    i9 = B0 + layoutParams.topMargin;
                } else {
                    i9 = B0 + layoutParams.getMarginStart();
                }
                fm6.N0(i9);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) fm6.a0.getLayoutParams();
                int C0 = fm6.C0();
                if (fm6.g0) {
                    layoutParams2.topMargin = C0;
                } else {
                    layoutParams2.setMarginStart(C0);
                }
                fm6.a0.requestLayout();
                return;
            }
            fm6.g.removeView(linearLayout);
            fm6.P = null;
            fm6.J0();
        }
    }
}
