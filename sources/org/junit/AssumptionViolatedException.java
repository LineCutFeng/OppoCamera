package org.junit;

import com.oplus.aiunit.vision.ybc;

/* loaded from: classes3.dex */
public class AssumptionViolatedException extends org.junit.internal.AssumptionViolatedException {
    private static final long serialVersionUID = 1;

    public <T> AssumptionViolatedException(T t, ybc<T> ybc) {
        super((Object) t, (ybc<?>) ybc);
    }

    public <T> AssumptionViolatedException(String str, T t, ybc<T> ybc) {
        super(str, t, ybc);
    }

    public AssumptionViolatedException(String str) {
        super(str);
    }

    public AssumptionViolatedException(String str, Throwable th) {
        super(str, th);
    }
}
