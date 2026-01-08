package com.oplus.aiunit.vision;

import androidx.lifecycle.AndroidViewModel;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: BaseAlbumFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment$updateThumbReuseType$1", f = "BaseAlbumFragment.kt", i = {0}, l = {2490}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class em1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ BaseAlbumFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public em1(BaseAlbumFragment baseAlbumFragment, Continuation<? super em1> continuation) {
        super(2, continuation);
        this.this$0 = baseAlbumFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new em1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AlbumViewModel albumViewModel;
        AlbumViewModel albumViewModel2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AndroidViewModel androidViewModel = this.this$0.k0;
            if (androidViewModel instanceof AlbumViewModel) {
                albumViewModel2 = (AlbumViewModel) androidViewModel;
            } else {
                albumViewModel2 = null;
            }
            if (albumViewModel2 != null) {
                AlbumViewModel.ThumbReuseType thumbReuseType = AlbumViewModel.ThumbReuseType.REUSE_BY_POSITION;
                Intrinsics.checkNotNullParameter(thumbReuseType, "<set-?>");
                albumViewModel2.b = thumbReuseType;
                this.L$0 = albumViewModel2;
                this.label = 1;
                if (DelayKt.delay(1000, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                albumViewModel = albumViewModel2;
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            albumViewModel = (AlbumViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AlbumViewModel.ThumbReuseType thumbReuseType2 = AlbumViewModel.ThumbReuseType.REUSE_BY_ID;
        albumViewModel.getClass();
        Intrinsics.checkNotNullParameter(thumbReuseType2, "<set-?>");
        albumViewModel.b = thumbReuseType2;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((em1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
