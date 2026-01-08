package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.hm4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateModelDownloadDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class lt5 implements hm4.a {

    /* renamed from: a  reason: collision with root package name */
    public k2d f6910a;
    public u2d b;
    public Integer c = 0;

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void a() {
        k2d k2d = this.f6910a;
        if (k2d != null) {
            new s2c();
            k2d.b(s2c.j());
        }
    }

    @Override // com.oplus.aiunit.vision.hm4.a
    public final void b(c5i c5i) {
        Intrinsics.checkNotNullParameter(c5i, "result");
        k2d k2d = this.f6910a;
        if (k2d != null) {
            k2d.e(c5i.f2652a.ordinal());
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void c(c5i c5i) {
        long j;
        Intrinsics.checkNotNullParameter(c5i, "result");
        kg8.e("NormalEliminateEntranceHelper", "onSourceCheckFail->" + this.b, null);
        if (this.b == null) {
            j = 1000;
        } else {
            j = 0;
        }
        t3c.a().postDelayed(new wlg(1, this, c5i), j);
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onProgress(int i) {
        k2d k2d = this.f6910a;
        if (k2d != null) {
            k2d.d((long) i, 100);
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onSuccess() {
        u2d u2d = this.b;
        if (u2d != null) {
            u2d.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onCancel() {
    }

    @Override // com.oplus.aiunit.vision.rn.a
    public final void onStart() {
    }
}
