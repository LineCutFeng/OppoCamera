package com.oplus.aiunit.vision;

/* compiled from: RecordsSolution.kt */
/* loaded from: classes8.dex */
public final class lhi implements vn4 {

    /* renamed from: a  reason: collision with root package name */
    public final bo4 f6774a;

    /* compiled from: RecordsSolution.kt */
    /* loaded from: classes8.dex */
    public static final class a extends mm1 {
    }

    public lhi(mhi mhi, int i) {
        this.f6774a = mhi.f7188a.c.get(i);
        new a();
    }

    @Override // com.oplus.aiunit.vision.vn4
    public final nn4<?> a() {
        yn4<?> yn4 = this.f6774a.d;
        if (yn4 != null) {
            return yn4.f();
        }
        return null;
    }
}
