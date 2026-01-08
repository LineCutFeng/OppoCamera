package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.teb;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RenderExt.kt */
/* loaded from: classes12.dex */
public final class hri {
    public static final void a(joa joa, fri fri) {
        Intrinsics.checkNotNullParameter(joa, "<this>");
        Intrinsics.checkNotNullParameter(fri, "renderArgs");
        teb.m mVar = teb.d;
        Set set = (Set) fri.d(teb.g.getValue());
        if (set != null) {
            set.add(joa);
        }
    }
}
