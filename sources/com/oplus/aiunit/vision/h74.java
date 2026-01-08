package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.oplus.gallery.collagepage.R$anim;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.ui.CollageActivity;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.CollageActivity$collageFragmentState$1$1$1$1", f = "CollageActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class h74 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollageViewModel.FragmentState $it;
    int label;
    final /* synthetic */ CollageActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h74(CollageActivity collageActivity, CollageViewModel.FragmentState fragmentState, Continuation<? super h74> continuation) {
        super(2, continuation);
        this.this$0 = collageActivity;
        this.$it = fragmentState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h74(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CollageActivity collageActivity = this.this$0;
            CollageViewModel.FragmentState fragmentState = this.$it;
            int i = CollageActivity.F;
            collageActivity.getClass();
            kg8.c("CollageActivity", 3, new l74(fragmentState));
            FragmentManager supportFragmentManager = collageActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
            beginTransaction.setCustomAnimations(R$anim.fragment_fade_in_anim, R$anim.fragment_fade_out_anim);
            collageActivity.o0(beginTransaction, fragmentState.getPreviewVisible(), R$id.container_preview, m74.INSTANCE);
            collageActivity.o0(beginTransaction, fragmentState.getCollageMenuVisible(), R$id.container_menu, n74.INSTANCE);
            collageActivity.o0(beginTransaction, fragmentState.getDetailsMenuVisible(), R$id.container_details, o74.INSTANCE);
            beginTransaction.commitNowAllowingStateLoss();
            if (fragmentState.getShowStatusBar()) {
                collageActivity.J();
            } else {
                collageActivity.t();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h74) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
