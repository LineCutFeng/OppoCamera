package com.oplus.aiunit.vision;

/* compiled from: LimitRule.kt */
/* loaded from: classes8.dex */
public final class hhc extends jnb<Long> {

    /* renamed from: a  reason: collision with root package name */
    public final long f5076a;

    public hhc(long j) {
        this.f5076a = j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.jnb
    public final boolean a(Long l) {
        if (l.longValue() <= this.f5076a) {
            return true;
        }
        return false;
    }
}
