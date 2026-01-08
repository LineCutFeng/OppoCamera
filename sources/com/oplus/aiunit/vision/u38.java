package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: FlowExt.kt */
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt\n+ 2 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt\n*L\n1#1,122:1\n250#2,3:123\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\ncom/oplus/gallery/foundation/util/ext/FlowExtKt\n*L\n116#1:123,3\n*E\n"})
/* loaded from: classes9.dex */
public final class u38 {

    /* compiled from: FlowExt.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ FlowCollector<T> f10633a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.flow.FlowCollector<? super T> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(FlowCollector<? super T> flowCollector) {
            this.f10633a = flowCollector;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            if (t == null) {
                return Unit.INSTANCE;
            }
            Object emit = this.f10633a.emit(t, continuation);
            if (emit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return emit;
            }
            return Unit.INSTANCE;
        }
    }

    public static final void a(Flow flow, LifecycleOwner lifecycleOwner, FlowCollector flowCollector) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(flowCollector, "collector");
        LifecycleOwnerKt.getLifecycleScope(lifecycleOwner).launchWhenStarted(new t38(flow, flowCollector, null));
    }

    public static final <T> Object b(Flow<? extends T> flow, FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
        Object collect = flow.collect(new a(flowCollector), continuation);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
}
