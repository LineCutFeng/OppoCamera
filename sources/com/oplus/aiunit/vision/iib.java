package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphModelConfig.kt */
/* loaded from: classes9.dex */
public final class iib extends y1d {
    public final Context j;
    public final String k = jib.f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iib(Context context) {
        super("LabelGraphSource");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
        jib.f5908a.getClass();
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return jib.f5908a.j(this.j);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String g() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        jib.f5908a.getClass();
        if (!a(jib.g) || !a("libcv_label_graph.so") || !a("libsqlcipher.so")) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        jib.f5908a.q(i, this.j);
    }
}
