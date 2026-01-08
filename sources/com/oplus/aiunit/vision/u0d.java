package com.oplus.aiunit.vision;

/* compiled from: LimitRule.kt */
/* loaded from: classes8.dex */
public final class u0d extends jnb<Long> {

    /* renamed from: a  reason: collision with root package name */
    public final long f10604a;

    public u0d(long j) {
        this.f10604a = j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jnb
    public final boolean a(Long l) {
        if (l.longValue() >= this.f10604a) {
            return true;
        }
        return false;
    }
}
