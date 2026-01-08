package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicDistinctPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class zy5 extends Lambda implements Function1<vz5.b, Unit> {
    final /* synthetic */ xy5.c<xy5.e<Object>> $task;
    final /* synthetic */ xy5.e<Object> $taskData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zy5(xy5.c<xy5.e<Object>> cVar, xy5.e<Object> eVar) {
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

    public final void invoke(final vz5.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "reply");
        this.$task.f12321a.invoke(this.$taskData, Boolean.valueOf(bVar.isCanceled()), new Object() { // from class: com.oplus.aiunit.vision.zy5.a
            @Override // com.oplus.aiunit.vision.xy5.a
            public final void a() {
                vz5.b.this.a();
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof xy5.a) || !(obj instanceof FunctionAdapter)) {
                    return false;
                }
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(0, vz5.b.this, vz5.b.class, "reply", "reply()V", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        });
    }
}
