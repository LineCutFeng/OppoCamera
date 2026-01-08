package com.oplus.aiunit.vision;

/* compiled from: LimitRule.kt */
/* loaded from: classes8.dex */
public final class btk extends jnb<Long> {

    /* renamed from: a  reason: collision with root package name */
    public final long f2516a;

    public btk(long j) {
        this.f2516a = j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jnb
    public final boolean a(Long l) {
        if (l.longValue() <= this.f2516a) {
            return true;
        }
        return false;
    }
}
