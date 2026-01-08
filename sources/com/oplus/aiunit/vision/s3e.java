package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveThumbnailParser.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.OliveThumbnailParser$getThumbnailBitmap$2$frameBitmap$1", f = "OliveThumbnailParser.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class s3e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ int $targetSize;
    final /* synthetic */ long $timeUs;
    int label;
    final /* synthetic */ t3e this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3e(t3e t3e, long j, int i, Continuation<? super s3e> continuation) {
        super(2, continuation);
        this.this$0 = t3e;
        this.$timeUs = j;
        this.$targetSize = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s3e(this.this$0, this.$timeUs, this.$targetSize, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fga fga = this.this$0.b;
            long j = this.$timeUs;
            int i2 = this.$targetSize;
            this.label = 1;
            obj = fga.a(j, i2, null, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Pair) obj).getSecond();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((s3e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
