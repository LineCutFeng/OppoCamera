package com.oplus.aiunit.vision;

import android.view.View;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class cqk implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i4 - i2;
        int g = kw6.g(i3 - i);
        int e = kw6.e();
        if (i9 < ((Number) kw6.o.getValue()).intValue()) {
            e = 0;
        }
        view.setPadding(g, e, g, e);
    }
}
