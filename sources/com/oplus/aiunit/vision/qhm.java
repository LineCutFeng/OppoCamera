package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.ui.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TintMainTabIconDrawableElement.kt */
/* loaded from: classes8.dex */
public final class qhm extends ohm {
    public static final Lazy<Integer> p = LazyKt.lazy(a.INSTANCE);
    public final Function0<Boolean> o;

    /* compiled from: TintMainTabIconDrawableElement.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getColor(R$color.tint_color_disable));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qhm(Drawable drawable, gnb gnb, boolean z, brl brl) {
        super(drawable, (gja<Boolean>) gnb, z, false);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.o = brl;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r0.invoke().booleanValue() == true) goto L_0x0013;
     */
    @Override // com.oplus.aiunit.vision.ohm, com.oplus.aiunit.vision.bz1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(int r3) {
        /*
            r2 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r2.o
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            if (r1 == 0) goto L_0x0021
            kotlin.Lazy<java.lang.Integer> r3 = com.oplus.aiunit.vision.qhm.p
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
        L_0x0021:
            super.j(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qhm.j(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r0.invoke().booleanValue() == true) goto L_0x0013;
     */
    @Override // com.oplus.aiunit.vision.ohm, com.oplus.aiunit.vision.bz1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r3) {
        /*
            r2 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r2.o
            if (r0 == 0) goto L_0x0012
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != r1) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            if (r1 == 0) goto L_0x0021
            kotlin.Lazy<java.lang.Integer> r3 = com.oplus.aiunit.vision.qhm.p
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
        L_0x0021:
            super.k(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qhm.k(int):void");
    }
}
