package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel$subscribeStatesFromViewModel$9", f = "PhotoPlaybackViewModel.kt", i = {}, l = {761}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class usg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPlaybackViewModel this$0;

    /* compiled from: PhotoPlaybackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPlaybackViewModel f10962a;

        public a(PhotoPlaybackViewModel photoPlaybackViewModel) {
            this.f10962a = photoPlaybackViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            qi8.c(ssg.INSTANCE, new tsg((jj5) obj, this.f10962a));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public usg(PhotoPlaybackViewModel photoPlaybackViewModel, Continuation<? super usg> continuation) {
        super(2, continuation);
        this.this$0 = photoPlaybackViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new usg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u38.b((Flow) this.this$0.B.getValue(), aVar, this) == coroutine_suspended) {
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
        return ((usg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
