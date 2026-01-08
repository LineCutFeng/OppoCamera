package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheDataLoader;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: XqipCacheProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.caching.xqip.XqipDiskCacheProcessor$loadMediaItems$1$1$1", f = "XqipCacheProcessor.kt", i = {}, l = {CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super XqipCacheDataLoader.a>, Object> {
    final /* synthetic */ XqipCacheDataLoader $xqipItemDataLoader;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m(XqipCacheDataLoader xqipCacheDataLoader, Continuation<? super m> continuation) {
        super(2, continuation);
        this.$xqipItemDataLoader = xqipCacheDataLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m(this.$xqipItemDataLoader, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferred<XqipCacheDataLoader.a> completableDeferred = this.$xqipItemDataLoader.p;
            this.label = 1;
            obj = completableDeferred.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super XqipCacheDataLoader.a> continuation) {
        return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
