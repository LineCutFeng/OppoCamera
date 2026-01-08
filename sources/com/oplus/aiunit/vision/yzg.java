package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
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

/* compiled from: PhotoThumbLineSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection$subscribeLiveDataFromViewModel$1", f = "PhotoThumbLineSection.kt", i = {}, l = {698}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class yzg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* compiled from: PhotoThumbLineSection.kt */
    /* loaded from: classes9.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoThumbLineSection f12779a;

        public a(PhotoThumbLineSection photoThumbLineSection) {
            this.f12779a = photoThumbLineSection;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            qxc qxc = (qxc) obj;
            this.f12779a.e0();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzg(PhotoThumbLineSection photoThumbLineSection, Continuation<? super yzg> continuation) {
        super(2, continuation);
        this.this$0 = photoThumbLineSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yzg(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<qxc> p = PhotoThumbLineSection.b0(this.this$0).L().p();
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
        return ((yzg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
