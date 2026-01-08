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
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.transition.EditorTransitionVM$onLoadFileListener$2$1$onProgress$1", f = "EditorTransitionVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransitionItem $item;
    int label;
    final /* synthetic */ EditorTransitionVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(EditorTransitionVM editorTransitionVM, TransitionItem transitionItem, Continuation<? super f> continuation) {
        super(2, continuation);
        this.this$0 = editorTransitionVM;
        this.$item = transitionItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.this$0, this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.f.setValue(this.$item.toEntity());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
