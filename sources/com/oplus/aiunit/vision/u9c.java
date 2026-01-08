package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MaskAllMask.kt */
/* loaded from: classes9.dex */
public final class u9c extends tni {

    /* renamed from: a  reason: collision with root package name */
    public static final u9c f10706a = new u9c();

    @Override // com.oplus.aiunit.vision.tni
    public final List<Pair<Integer, Integer>> b(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        return CollectionsKt.listOf(new Pair(0, Integer.valueOf(str.length())));
    }
}
