package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class pzf extends Lambda implements Function0<String> {
    final /* synthetic */ float $maxLength;
    final /* synthetic */ float $scale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzf(float f, float f2) {
        super(0);
        this.$scale = f;
        this.$maxLength = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[startDragAnimator], scale = ");
        sb.append(this.$scale);
        sb.append(", maxLength= ");
        Rect rect = ogj.f8043a;
        sb.append(ogj.p(this.$maxLength));
        sb.append("dp, limit=200dp");
        return sb.toString();
    }
}
