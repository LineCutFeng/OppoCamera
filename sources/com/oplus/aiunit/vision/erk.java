package com.oplus.aiunit.vision;

/* compiled from: SimpleXmpContainer.kt */
/* loaded from: classes9.dex */
public final class erk implements a7o {

    /* renamed from: a  reason: collision with root package name */
    public final i6o f3820a;

    public erk(m6o m6o) {
        this.f3820a = m6o;
    }

    @Override // com.oplus.aiunit.vision.a7o
    public final u6o a(d7o d7o) {
        if (d7o == null) {
            return null;
        }
        String str = d7o.b;
        try {
            return this.f3820a.G5(d7o.f3149a, str);
        } catch (Throwable th) {
            kg8.o("SimpleXmpContainer", "getXmpProperty, error getting property: " + str, th);
            return null;
        }
    }
}
