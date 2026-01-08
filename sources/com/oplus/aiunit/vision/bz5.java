package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicDistinctPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class bz5 extends Lambda implements Function2<vz5.b, Throwable, Unit> {
    final /* synthetic */ xy5.c<xy5.e<Object>> $task;
    final /* synthetic */ xy5.e<Object> $taskData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bz5(xy5.e<Object> eVar, xy5.c<xy5.e<Object>> cVar) {
        super(2);
        this.$taskData = eVar;
        this.$task = cVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(vz5.b bVar, Throwable th) {
        invoke(bVar, th);
        return Unit.INSTANCE;
    }

    public final void invoke(vz5.b bVar, Throwable th) {
        Intrinsics.checkNotNullParameter(bVar, "reply");
        Intrinsics.checkNotNullParameter(th, "throwable");
        kg8.l("DynamicDistinctPriorityRateLimiter", 3, "[send] exec failed, task.taskData = " + this.$taskData + ", id=" + bVar.b() + ", error=" + th, th);
        this.$task.getClass();
    }
}
