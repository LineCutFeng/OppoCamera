package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BackupDataResult.kt */
/* loaded from: classes7.dex */
public final class xj1 extends Lambda implements Function1<Integer, List<wn<?>>> {
    public static final xj1 INSTANCE = new xj1();

    public xj1() {
        super(1);
    }

    public final List<wn<?>> invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new ArrayList();
    }
}
