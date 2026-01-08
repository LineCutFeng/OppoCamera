package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaExpandUtils.kt */
/* loaded from: classes9.dex */
public final class mkc extends Lambda implements Function1<Object, Boolean> {
    public static final mkc INSTANCE = new mkc();

    public mkc() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(obj, (Object) 0));
    }
}
