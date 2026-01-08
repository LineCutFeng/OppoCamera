package com.oplus.gallery.business_lib.viewmodel;

import com.oplus.aiunit.vision.dh0;
import com.oplus.aiunit.vision.fh0;
import com.oplus.aiunit.vision.shc;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: AlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$setAlbumOrderType$1$1", f = "AlbumViewModel.kt", i = {}, l = {EventType.SCENE_MODE_VIDEO_CALL, EventType.SCENE_MODE_BT_DEVICE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isPositive;
    final /* synthetic */ int $orderType;
    final /* synthetic */ dh0 $this_apply;
    int label;
    final /* synthetic */ AlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(dh0 dh0, int i, boolean z, AlbumViewModel albumViewModel, Continuation<? super a> continuation) {
        super(2, continuation);
        this.$this_apply = dh0;
        this.$orderType = i;
        this.$isPositive = z;
        this.this$0 = albumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.$this_apply, this.$orderType, this.$isPositive, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        shc shc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            dh0 dh0 = this.$this_apply;
            int i2 = this.$orderType;
            boolean z2 = this.$isPositive;
            this.label = 1;
            shc mediaSet = dh0.getMediaSet();
            if (mediaSet == null || !mediaSet.f0(i2)) {
                z = false;
            } else {
                if (mediaSet instanceof shc) {
                    shc = mediaSet;
                } else {
                    shc = null;
                }
                if (shc != null) {
                    shc.D0(fh0.a(i2, z2));
                    shc.X(false);
                }
                z = true;
            }
            obj = Boxing.boxBoolean(z);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            AlbumViewModel albumViewModel = this.this$0;
            AlbumViewModel.ThumbReuseType thumbReuseType = AlbumViewModel.ThumbReuseType.REUSE_BY_ID;
            albumViewModel.getClass();
            Intrinsics.checkNotNullParameter(thumbReuseType, "<set-?>");
            albumViewModel.b = thumbReuseType;
            this.this$0.setDiffEnable(true);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            this.this$0.f13727a.postValue(new Pair<>(Boxing.boxBoolean(true), Boxing.boxInt(this.$orderType)));
            this.$this_apply.forceDirty();
            AlbumViewModel albumViewModel2 = this.this$0;
            AlbumViewModel.ThumbReuseType thumbReuseType2 = AlbumViewModel.ThumbReuseType.REUSE_BY_POSITION;
            albumViewModel2.getClass();
            Intrinsics.checkNotNullParameter(thumbReuseType2, "<set-?>");
            albumViewModel2.b = thumbReuseType2;
            this.this$0.setDiffEnable(false);
            com.oplus.gallery.framework.abilities.data.model.a.notifyContentChanged$default(this.$this_apply, null, 1, null);
            this.label = 2;
            if (DelayKt.delay(1000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AlbumViewModel albumViewModel = this.this$0;
            AlbumViewModel.ThumbReuseType thumbReuseType = AlbumViewModel.ThumbReuseType.REUSE_BY_ID;
            albumViewModel.getClass();
            Intrinsics.checkNotNullParameter(thumbReuseType, "<set-?>");
            albumViewModel.b = thumbReuseType;
            this.this$0.setDiffEnable(true);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
