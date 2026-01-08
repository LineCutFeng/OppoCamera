package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: OliveSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$showOliveMaterialTooLargeTip$2", f = "OliveSection.kt", i = {}, l = {1540}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection$showOliveMaterialTooLargeTip$2\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1906:1\n262#2,2:1907\n*S KotlinDebug\n*F\n+ 1 OliveSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection$showOliveMaterialTooLargeTip$2\n*L\n1544#1:1907,2\n*E\n"})
/* loaded from: classes10.dex */
public final class i2e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i2e(OliveSection oliveSection, Continuation<? super i2e> continuation) {
        super(2, continuation);
        this.this$0 = oliveSection;
    }

    public static final void invokeSuspend$lambda$0(OliveSection oliveSection) {
        doj doj = OliveSection.j0;
        View H0 = oliveSection.H0();
        Intrinsics.checkNotNullExpressionValue(H0, "access$getTooLargeTipsLayout(...)");
        H0.setVisibility(8);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i2e(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(2000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OliveSection oliveSection = this.this$0;
        doj doj = OliveSection.j0;
        nd6.e(oliveSection.H0(), false, 300, new s8n(this.this$0));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i2e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
