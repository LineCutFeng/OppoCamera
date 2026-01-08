package com.oplus.aiunit.vision;

import java.io.Serializable;

/* compiled from: SerializableMatcherDescription.java */
/* loaded from: classes3.dex */
public final class nyj<T> extends xr1<T> implements Serializable {
    private final String matcherDescription;

    private nyj(ybc<T> ybc) {
        this.matcherDescription = cel.f(ybc);
    }

    public static <T> ybc<T> asSerializableMatcher(ybc<T> ybc) {
        if (ybc == null || (ybc instanceof Serializable)) {
            return ybc;
        }
        return new nyj(ybc);
    }

    @Override // com.oplus.aiunit.vision.bvj
    public void describeTo(pd5 pd5) {
        ((cel) pd5).b(this.matcherDescription);
    }

    public boolean matches(Object obj) {
        throw new UnsupportedOperationException("This Matcher implementation only captures the description");
    }
}
