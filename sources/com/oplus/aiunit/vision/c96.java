package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingLogExt.kt */
/* loaded from: classes9.dex */
public final class c96 extends Lambda implements Function1<Integer, List<tkm>> {
    public static final c96 INSTANCE = new c96();

    public c96() {
        super(1);
    }

    public final List<tkm> invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new ArrayList();
    }
}
