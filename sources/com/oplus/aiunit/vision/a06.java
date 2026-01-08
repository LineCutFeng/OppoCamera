package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class a06 extends Lambda implements Function1<vz5.f<Comparable<Object>>, Boolean> {
    final /* synthetic */ vz5.b $taskReply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a06(vz5.b bVar) {
        super(1);
        this.$taskReply = bVar;
    }

    public final Boolean invoke(vz5.f<Comparable<Object>> fVar) {
        Intrinsics.checkNotNullParameter(fVar, "it");
        return Boolean.valueOf(fVar.a() == this.$taskReply.b());
    }
}
