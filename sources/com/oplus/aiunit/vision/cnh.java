package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class cnh extends he1 {
    public final Context e;
    public final o9a f;

    public cnh(Context context, o9a o9a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(o9a, "sourceDownloader");
        this.e = context;
        this.f = o9a;
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        super.a(ofi, y2a, z2a, vn0);
        if (z2a != null) {
            z2a.a(4);
        }
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        o9a o9a = this.f;
        boolean c = o9a.c();
        boolean b = o9a.b();
        if (!c || b) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new p67(4);
    }
}
