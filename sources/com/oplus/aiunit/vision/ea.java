package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.z9;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateDebug.kt */
/* loaded from: classes10.dex */
public final class ea extends Lambda implements Function1<Integer, List<z9.a>> {
    public static final ea INSTANCE = new ea();

    public ea() {
        super(1);
    }

    public final List<z9.a> invoke(Integer num) {
        Intrinsics.checkNotNullParameter(num, "it");
        return new ArrayList();
    }
}
