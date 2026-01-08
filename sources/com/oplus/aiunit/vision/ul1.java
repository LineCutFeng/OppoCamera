package com.oplus.aiunit.vision;

import android.view.MenuItem;
import com.oplus.gallery.basebiz.R$string;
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
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$onReceiveAlbumHideOnTimeLinePageResult$1", f = "BaseAlbumFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ul1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isAlbumHide;
    int label;
    final /* synthetic */ BaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ul1(BaseAlbumFragment baseAlbumFragment, boolean z, Continuation<? super ul1> continuation) {
        super(2, continuation);
        this.this$0 = baseAlbumFragment;
        this.$isAlbumHide = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ul1(this.this$0, this.$isAlbumHide, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MenuItem menuItem = this.this$0.O1;
            if (menuItem != null) {
                menuItem.setChecked(this.$isAlbumHide);
            }
            kim.g(R$string.base_album_hide_on_album_home_page_success);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ul1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
