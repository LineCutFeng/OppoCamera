package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LocalAudioFragment.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.music.source.local.LocalAudioFragment$gotoGallerySelection$2$1$1$1", f = "LocalAudioFragment.kt", i = {}, l = {704}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class zub extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $it;
    int label;
    final /* synthetic */ LocalAudioFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zub(LocalAudioFragment localAudioFragment, qlc qlc, Continuation<? super zub> continuation) {
        super(2, continuation);
        this.this$0 = localAudioFragment;
        this.$it = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zub(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            laa W1 = this.this$0.W1();
            String w = this.$it.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            this.label = 1;
            if (((xb1) this.this$0.m.getValue()).a(W1, w, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        di5 di5 = this.this$0.o;
        if (di5 != null) {
            di5.c();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zub) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
