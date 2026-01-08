package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicDistinctPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class az5 extends Lambda implements Function1<vz5.b, Unit> {
    final /* synthetic */ xy5.c<xy5.e<Object>> $task;
    final /* synthetic */ xy5.e<Object> $taskData;

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ vz5.b $reply;
        final /* synthetic */ xy5.e<Object> $taskData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xy5.e<Object> eVar, vz5.b bVar) {
            super(0);
            this.$taskData = eVar;
            this.$reply = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[send] exec canceled, task.taskData = " + this.$taskData + ", id=" + this.$reply + ".taskId, isExecuted=" + this.$reply.c();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public az5(xy5.c<xy5.e<Object>> cVar, xy5.e<Object> eVar) {
        super(1);
        this.$task = cVar;
        this.$taskData = eVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vz5.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vz5.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reply");
        kg8.c("DynamicDistinctPriorityRateLimiter", 3, new a(this.$taskData, bVar));
        Function1<? super xy5.e<Object>, Unit> function1 = this.$task.c;
        if (function1 != null) {
            function1.invoke(this.$taskData);
        }
    }
}
