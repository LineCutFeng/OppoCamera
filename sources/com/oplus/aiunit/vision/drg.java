package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: PhotoPlaybackSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection$subscribeLiveDataFromViewModel$6", f = "PhotoPlaybackSection.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class drg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoPlaybackSection this$0;

    /* compiled from: PhotoPlaybackSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoPlaybackSection f3387a;

        public a(PhotoPlaybackSection photoPlaybackSection) {
            this.f3387a = photoPlaybackSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            qxc qxc = (qxc) obj;
            int i = PhotoPlaybackSection.B;
            this.f3387a.c0();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public drg(PhotoPlaybackSection photoPlaybackSection, Continuation<? super drg> continuation) {
        super(2, continuation);
        this.this$0 = photoPlaybackSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new drg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<qxc> p = PhotoPlaybackSection.a0(this.this$0).L().p();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (u38.b(p, aVar, this) == coroutine_suspended) {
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
        return ((drg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
