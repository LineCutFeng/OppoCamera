package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLabelGraphModelConfig.kt */
/* loaded from: classes9.dex */
public final class u87 extends y1d {
    public final Context j;
    public final String k = v87.f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u87(Context context) {
        super("EnglishLabelGraphSource");
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = context;
        v87.f11134a.getClass();
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final int e() {
        return v87.f11134a.j(this.j);
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final String g() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final boolean m() {
        v87.f11134a.getClass();
        if (!a(v87.g) || !a("libcv_label_graph.so") || !a("libsqlcipher.so")) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y1d
    public final void q(int i) {
        v87.f11134a.q(i, this.j);
    }
}
