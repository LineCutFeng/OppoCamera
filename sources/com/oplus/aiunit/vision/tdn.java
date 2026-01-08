package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import android.view.View;
import android.view.Window;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: RefreshRateUpdater.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.abilities.brighten.VideoEditorRefreshRateUpdater$isKeepingRefreshRateEnabled$1", f = "RefreshRateUpdater.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class tdn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $curRefreshRate;
    final /* synthetic */ IScreen $screenAbility;
    final /* synthetic */ Window $window;
    int label;
    final /* synthetic */ sdn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tdn(Window window, IScreen iScreen, sdn sdn, int i, Continuation<? super tdn> continuation) {
        super(2, continuation);
        this.$window = window;
        this.$screenAbility = iScreen;
        this.this$0 = sdn;
        this.$curRefreshRate = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tdn(this.$window, this.$screenAbility, this.this$0, this.$curRefreshRate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            View decorView = this.$window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            SurfaceControl c = wx6.c(decorView);
            if (c == null) {
                return Unit.INSTANCE;
            }
            this.$screenAbility.b(c);
            this.this$0.d = this.$curRefreshRate;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tdn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
