package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: DataAccess.java */
/* loaded from: classes9.dex */
public final class j35 {
    public static final j35 b = new j35();

    /* renamed from: a  reason: collision with root package name */
    public final ufi f5733a;

    public j35() {
        Context context = zt4.f13129a;
        w65.e(context, "context must not be null");
        this.f5733a = new ufi(context);
    }

    public final oz1[] a(nz1 nz1) {
        ufi ufi = this.f5733a;
        ufi.getClass();
        return ufi.a(nz1.f6622a).j(nz1);
    }

    public final int b(ld5 ld5) {
        ufi ufi = this.f5733a;
        ufi.getClass();
        return ufi.a(ld5.f6622a).d(ld5);
    }

    public final <Result> Result c(ebi<Result> ebi) {
        ufi ufi = this.f5733a;
        ufi.getClass();
        return (Result) ufi.a(ebi.f6622a).i(ebi);
    }

    public final <Result> Result d(gfi<Result> gfi) {
        ufi ufi = this.f5733a;
        ufi.getClass();
        return (Result) ufi.a(gfi.f6622a).a(gfi);
    }
}
