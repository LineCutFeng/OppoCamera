package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$refreshPaintViewIfNeed$1", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ir5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ir5(DoodleSection doodleSection, Continuation<? super ir5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ir5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        gmd<Unit> gmd;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DoodleSection doodleSection = this.this$0;
            doj doj = DoodleSection.D;
            tr5 tr5 = (tr5) han.b(doodleSection.j, "DoodleVM/UiState");
            if (tr5 != null) {
                z = tr5.g;
            } else {
                z = false;
            }
            if (z && (gmd = this.this$0.z) != null) {
                gmd.a(new tr5(DoodleBeanId.REFRESH_PAINT_VIEW, false, null, false, null, false, 4094));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ir5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
