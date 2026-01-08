package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.android.providers.downloads.Downloads;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.BackgroundConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiIDPhotoManager.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager$adjustForPrint$1", f = "AiIDPhotoManager.kt", i = {}, l = {Downloads.Impl.STATUS_PENDING}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b50 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BackgroundConfig $backgroundConfig;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ r2a $callback;
    Object L$0;
    int label;
    final /* synthetic */ c50 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b50(r2a r2a, c50 c50, Bitmap bitmap, BackgroundConfig backgroundConfig, Continuation<? super b50> continuation) {
        super(2, continuation);
        this.$callback = r2a;
        this.this$0 = c50;
        this.$bitmap = bitmap;
        this.$backgroundConfig = backgroundConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b50(this.$callback, this.this$0, this.$bitmap, this.$backgroundConfig, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        r2a r2a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            r2a r2a2 = this.$callback;
            c50 c50 = this.this$0;
            Bitmap bitmap = this.$bitmap;
            BackgroundConfig backgroundConfig = this.$backgroundConfig;
            this.L$0 = r2a2;
            this.label = 1;
            Object a2 = c50.a(bitmap, backgroundConfig, this);
            if (a2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = a2;
            r2a = r2a2;
        } else if (i == 1) {
            r2a = (r2a) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r2a.a((d60) obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b50) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
