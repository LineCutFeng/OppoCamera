package com.oplus.aiunit.vision;

import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onReceiveAlbumRenameResult$1", f = "BaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class wl1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $customName;
    int label;
    final /* synthetic */ BaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wl1(BaseAlbumFragment baseAlbumFragment, String str, Continuation<? super wl1> continuation) {
        super(2, continuation);
        this.this$0 = baseAlbumFragment;
        this.$customName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wl1(this.this$0, this.$customName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BaseAlbumFragment baseAlbumFragment = this.this$0;
            int i = BaseAlbumFragment.R1;
            COUIToolbar cOUIToolbar = baseAlbumFragment.F;
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(this.$customName);
            }
            this.this$0.j1 = this.$customName;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wl1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
