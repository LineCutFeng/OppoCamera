package com.oplus.aiunit.vision;

import android.content.Context;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.basebiz.R$color;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintSubtitleElement.kt */
/* loaded from: classes8.dex */
public final class uhm extends bz1 {
    public final COUIToolbar l;
    public final float m;
    public final int n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uhm(Context context, COUIToolbar cOUIToolbar, gnb gnb, boolean z) {
        super(gnb);
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.l = cOUIToolbar;
        if (z) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.m = f;
        this.n = context.getColor(R$color.base_toolbar_subtitle_color);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final int h() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void j(int i) {
        this.l.setSubtitleTextColor(i);
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        this.l.setSubtitleTextColor(i);
    }
}
