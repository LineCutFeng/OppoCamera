package com.oplus.aiunit.vision;

import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class hqj implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Integer num = (Integer) obj;
        if ((num.intValue() & 15) > 0 || (num.intValue() & 3840) > 0) {
            return true;
        }
        return false;
    }
}
