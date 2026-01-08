package com.oplus.gallery.videoeditorpage.video.business.transition;

import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorTransitionVM.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionVM$onLoadFileListener$2$1$onError$1$1", f = "EditorTransitionVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionItem $it;
    int label;
    final /* synthetic */ EditorTransitionVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(EditorTransitionVM editorTransitionVM, TransitionItem transitionItem, Continuation<? super d> continuation) {
        super(2, continuation);
        this.this$0 = editorTransitionVM;
        this.$it = transitionItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.f.setValue(this.$it.toEntity());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
