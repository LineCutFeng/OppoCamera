package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.aiunit.vision.jq5;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class pt6 implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qt6 f8684a;

    public /* synthetic */ pt6(qt6 qt6) {
        this.f8684a = qt6;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        boolean z;
        kq5 kq5;
        vnb vnb;
        qt6 qt6 = this.f8684a;
        Intrinsics.checkNotNullParameter(qt6, "this$0");
        if (i4 - i2 != i8 - i6) {
            qt6.G0();
        }
        mq5 mq5 = qt6.E;
        if (mq5 == null || (kq5 = mq5.c) == null || (vnb = ((jq5.a) kq5.h.getValue()).f5998a) == null) {
            z = false;
        } else {
            z = vnb.f();
        }
        if (z) {
            if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                qt6.g0(new e31(qt6, 7));
            }
        }
    }
}
