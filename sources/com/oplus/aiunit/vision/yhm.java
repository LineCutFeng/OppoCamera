package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintTitleElement.kt */
/* loaded from: classes8.dex */
public final class yhm extends bz1 {
    public final COUIToolbar l;
    public final float m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yhm(COUIToolbar cOUIToolbar, gnb gnb, boolean z) {
        super(gnb);
        float f;
        Intrinsics.checkNotNullParameter(cOUIToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.l = cOUIToolbar;
        if (z) {
            f = 0.5f;
        } else {
            f = this.c;
        }
        this.m = f;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final float b() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void j(int i) {
        this.l.setTitleTextColor(i);
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        this.l.setTitleTextColor(i);
    }
}
