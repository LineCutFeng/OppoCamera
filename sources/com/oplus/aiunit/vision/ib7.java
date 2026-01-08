package com.oplus.aiunit.vision;

import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class ib7 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        if ((((Integer) obj).intValue() & 61440) > 0) {
            return true;
        }
        return false;
    }
}
