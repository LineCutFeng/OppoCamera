package com.oplus.aiunit.vision;

import com.oplus.anim.EffectiveAnimationView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollagePresentationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.presention.CollagePresentationViewBinder$bind$2$1$2$1$1", f = "CollagePresentationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollagePresentationViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollagePresentationViewBinder.kt\ncom/oplus/gallery/collagepage/ui/presention/CollagePresentationViewBinder$bind$2$1$2$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,116:1\n304#2,2:117\n*S KotlinDebug\n*F\n+ 1 CollagePresentationViewBinder.kt\ncom/oplus/gallery/collagepage/ui/presention/CollagePresentationViewBinder$bind$2$1$2$1$1\n*L\n58#1:117,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vf4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $it;
    final /* synthetic */ EffectiveAnimationView $presentationView;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vf4(EffectiveAnimationView effectiveAnimationView, boolean z, Continuation<? super vf4> continuation) {
        super(2, continuation);
        this.$presentationView = effectiveAnimationView;
        this.$it = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vf4(this.$presentationView, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EffectiveAnimationView effectiveAnimationView = this.$presentationView;
            if (!this.$it) {
                i = 8;
            } else {
                i = 0;
            }
            effectiveAnimationView.setVisibility(i);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vf4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
