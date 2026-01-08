package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$subscribeStatesFromViewModel$1", f = "PhotoMenuControlViewModel.kt", i = {}, l = {809}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class x5g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoMenuControlViewModel f11982a;

        public a(PhotoMenuControlViewModel photoMenuControlViewModel) {
            this.f11982a = photoMenuControlViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            jj5 jj5 = (jj5) obj;
            qi8.c(v5g.INSTANCE, new w5g(this.f11982a));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x5g(PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super x5g> continuation) {
        super(2, continuation);
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new x5g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            j H = this.this$0.c.H();
            Intrinsics.checkNotNullParameter(H, "<this>");
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u38.b((Flow) H.r().f.getValue(), aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((x5g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
