package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;

/* compiled from: PickedYearPresentation.kt */
/* loaded from: classes10.dex */
public final class a7h extends ozk {
    public final /* synthetic */ z6h f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a7h(z6h z6h, Context context) {
        super(context);
        this.f = z6h;
    }

    @Override // com.oplus.aiunit.vision.ozk, com.coui.appcompat.scroll.COUIIOverScroller
    public final void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        setInterpolator(z6h.c0);
        super.fling(i, i2, i3, i4, i5, i6, Integer.MIN_VALUE, Integer.MAX_VALUE);
        Rect rect = new Rect();
        z6h z6h = this.f;
        q6h q6h = (q6h) z6h.i();
        int i9 = q6h.i;
        int i10 = q6h.j;
        int b = kk.b(i9 - i10, q6h.k, 2, i10);
        int Z = ((q6h) z6h.i()).Z(this.c.c + b, rect);
        int Z2 = ((q6h) z6h.i()).Z(i2 + b, null);
        String str = z6h.R;
        if (Z != Z2) {
            setFinalY(rect.centerY() - b);
            StringBuilder sb = new StringBuilder("fling. Fling success. finalIndex=");
            sb.append(Z);
            sb.append(", velocityY=");
            d3c.a(sb, i4, str, null);
            return;
        }
        setFinalY(i2);
        kg8.e(str, "fling. velocity too low. snap to center. velocityY=" + i4, null);
        z6h.d0(-1);
    }
}
