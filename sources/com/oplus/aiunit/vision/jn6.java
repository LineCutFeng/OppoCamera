package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditorOliveUIController.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$showOliveView$1", f = "EditorOliveUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEditorOliveUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorOliveUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/EditorOliveUIController$showOliveView$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,928:1\n260#2:929\n262#2,2:930\n*S KotlinDebug\n*F\n+ 1 EditorOliveUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/olive/EditorOliveUIController$showOliveView$1\n*L\n397#1:929\n399#1:930,2\n*E\n"})
/* loaded from: classes10.dex */
public final class jn6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditorOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jn6(EditorOliveUIController editorOliveUIController, Continuation<? super jn6> continuation) {
        super(2, continuation);
        this.this$0 = editorOliveUIController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jn6(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.C0().getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                kg8.A("EditorOliveUIController", "[showOliveView] set OliveView visible");
                this.this$0.C0().setVisibility(0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jn6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
