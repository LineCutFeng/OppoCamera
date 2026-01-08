package com.oplus.aiunit.vision;

import android.graphics.Insets;
import android.graphics.Rect;
import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ScreenUtils.kt */
/* loaded from: classes9.dex */
public final class pgj extends Lambda implements Function0<String> {
    final /* synthetic */ Rect $bounds;
    final /* synthetic */ boolean $isFloatingWindowMode;
    final /* synthetic */ Size $legacySize;
    final /* synthetic */ Insets $this_apply;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pgj(boolean z, Insets insets, Rect rect, Size size, long j) {
        super(0);
        this.$isFloatingWindowMode = z;
        this.$this_apply = insets;
        this.$bounds = rect;
        this.$legacySize = size;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateInfoAndroidS,isFloatingWindowMode = ");
        sb.append(this.$isFloatingWindowMode);
        sb.append(", insets.right = ");
        sb.append(this.$this_apply.right);
        sb.append(", insets.left = ");
        sb.append(this.$this_apply.left);
        sb.append(", insets.top = ");
        sb.append(this.$this_apply.top);
        sb.append(", insets.bottom = ");
        sb.append(this.$this_apply.bottom);
        sb.append(", bounds.right = ");
        sb.append(this.$bounds.right);
        sb.append(", bounds.left = ");
        sb.append(this.$bounds.left);
        sb.append(", bounds.top = ");
        sb.append(this.$bounds.top);
        sb.append(", bounds.bottom = ");
        sb.append(this.$bounds.bottom);
        sb.append(", bounds.height = ");
        sb.append(this.$bounds.height());
        sb.append(", bounds.width = ");
        sb.append(this.$bounds.width());
        sb.append(", legacySize.width = ");
        sb.append(this.$legacySize.getWidth());
        sb.append(", pixelDensity = ");
        Rect rect = ogj.f8043a;
        sb.append(ogj.i);
        sb.append(", displayScreenWidth = ");
        sb.append(ogj.c);
        sb.append(", displayScreenHeight = ");
        sb.append(ogj.b);
        sb.append(", realScreenHeight = ");
        sb.append(ogj.d);
        sb.append(", cost time = ");
        return lh0.a(System.currentTimeMillis(), this.$time, sb, " ms");
    }
}
