package com.oplus.aiunit.vision;

import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.oplus.aiunit.vision.cd4;
import com.oplus.gallery.collagepage.ui.widget.PopoutCapsuleProgressView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollagePopoutAnimationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.popout.CollagePopoutAnimationViewBinder$bind$1$1$1$1", f = "CollagePopoutAnimationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class vc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Group $hiddenWhenPopout;
    final /* synthetic */ hd4 $popoutDisturbanceAnimation;
    final /* synthetic */ PopoutCapsuleProgressView $popoutProgress;
    final /* synthetic */ cd4.a $state;
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ bd4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vc4(cd4.a aVar, bd4 bd4, View view, Group group, PopoutCapsuleProgressView popoutCapsuleProgressView, hd4 hd4, Continuation<? super vc4> continuation) {
        super(2, continuation);
        this.$state = aVar;
        this.this$0 = bd4;
        this.$view = view;
        this.$hiddenWhenPopout = group;
        this.$popoutProgress = popoutCapsuleProgressView;
        this.$popoutDisturbanceAnimation = hd4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vc4(this.$state, this.this$0, this.$view, this.$hiddenWhenPopout, this.$popoutProgress, this.$popoutDisturbanceAnimation, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0089, code lost:
        if ((!r13) == true) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x014b, code lost:
        if ((!r13) == true) goto L_0x014f;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
        // Method dump skipped, instructions count: 412
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vc4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
