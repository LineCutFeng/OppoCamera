package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.widget.MainTabToolbar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ToolbarSubTextElement.kt */
/* loaded from: classes8.dex */
public final class zim extends bz1 {
    public final MainTabToolbar l;
    public final float m = this.c;
    public final int n;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zim(Context context, MainTabToolbar mainTabToolbar, gnb gnb) {
        super(gnb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainTabToolbar, "toolbar");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.l = mainTabToolbar;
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
        MainTabToolbar.d(this.l, i);
    }

    @Override // com.oplus.aiunit.vision.bz1
    public final void k(int i) {
        MainTabToolbar.d(this.l, i);
    }
}
