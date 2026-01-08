package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminatePenModelLoadingTemplate.kt */
/* loaded from: classes10.dex */
public final class y17 extends ls5 {
    public final String u = "EliminatePenModelLoadingTemplate";
    public final String v = "EliminatePenSourceV2";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y17(Context context, w17 w17) {
        super(context, w17);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(w17, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.u;
    }

    @Override // com.oplus.aiunit.vision.ls5, com.oplus.aiunit.vision.rn
    public final void f() {
        super.f();
        StringBuilder sb = new StringBuilder();
        tt7 tt7 = this.m;
        sb.append(tt7.f());
        String str = tt7.c;
        sb.append(str);
        sb.append("EliminatePenSource");
        pv7.p(sb.toString());
        pv7.p(this.h.f() + str + "EliminatePenSource");
        pv7.p(tt7.f() + str + "EliminatePenSource_sub");
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.v;
    }
}
