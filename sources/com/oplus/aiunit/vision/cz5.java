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
public final class cz5 extends Lambda implements Function1<vz5.b, Unit> {
    final /* synthetic */ xy5.c<xy5.e<Object>> $task;
    final /* synthetic */ xy5.e<Object> $taskData;
    final /* synthetic */ xy5<xy5.e<Object>> this$0;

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
            return "[send] exec finished, task.taskData = " + this.$taskData + ", id=" + this.$reply.b() + ", isExecuted=" + this.$reply.c();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cz5(xy5<xy5.e<Object>> xy5, xy5.e<Object> eVar, xy5.c<xy5.e<Object>> cVar) {
        super(1);
        this.this$0 = xy5;
        this.$taskData = eVar;
        this.$task = cVar;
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
        this.this$0.f12320a.remove(this.$taskData.f12323a, Long.valueOf(bVar.b()));
        this.$task.getClass();
    }
}
