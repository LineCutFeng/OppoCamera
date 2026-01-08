package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TalkBackHelper.kt */
/* loaded from: classes8.dex */
public final class js4 {

    /* renamed from: a  reason: collision with root package name */
    public volatile LinkedHashMap f6019a = new LinkedHashMap();
    public int b = 28;

    public final void a() {
        LinkedHashMap linkedHashMap = this.f6019a;
        Intrinsics.checkNotNullParameter(linkedHashMap, "descriptionRequestMap");
        if (!linkedHashMap.isEmpty()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nsl(linkedHashMap, new LinkedHashMap(), null), 2, null);
        }
        this.f6019a = new LinkedHashMap();
    }
}
