package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TintDrawableAnimationElement.kt */
/* loaded from: classes9.dex */
public class ohm extends bz1 {
    public final Drawable l;
    public final float m;
    public final Lazy n;

    /* compiled from: TintDrawableAnimationElement.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ boolean $isDark;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isDark = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (!this.$isDark) {
                i = bz1.j.getValue().intValue();
            } else {
                i = bz1.h.getValue().intValue();
            }
            return Integer.valueOf(i);
        }
    }

    public /* synthetic */ ohm(Drawable drawable, gja gja, boolean z, int i) {
        this(drawable, (gja<Boolean>) gja, (i & 4) != 0 ? false : z, false);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public int h() {
        return ((Number) this.n.getValue()).intValue();
    }

    @Override // com.oplus.aiunit.vision.bz1
    public void j(int i) {
        Drawable drawable = this.l;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        DrawableCompat.setTint(drawable, i);
    }

    @Override // com.oplus.aiunit.vision.bz1
    public void k(int i) {
        Drawable drawable = this.l;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        DrawableCompat.setTint(drawable, i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ohm(Drawable drawable, gja<Boolean> gja, boolean z, boolean z2) {
        super(gja);
        float f;
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(gja, "changer");
        this.l = drawable;
        if (z2) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.m = f;
        this.n = LazyKt.lazy(new a(z));
    }
}
