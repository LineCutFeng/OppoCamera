package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorSuperTextState.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.supertext.recognize.EditorSuperTextState$onAnimationFinished$1", f = "EditorSuperTextState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class mt6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ jt6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mt6(jt6 jt6, Continuation<? super mt6> continuation) {
        super(2, continuation);
        this.this$0 = jt6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mt6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.a0();
            jt6 jt6 = this.this$0;
            if (jt6.z) {
                jt6.O.b(true);
                jt6.Y(this.this$0);
                this.this$0.z = false;
            }
            jt6 jt62 = this.this$0;
            if (jt62.A) {
                if (jt62.c.h0 == PhotoEditorView.a.ENDED) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && !jt62.E) {
                    jt62.O.b(true);
                }
                this.this$0.A = false;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mt6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
