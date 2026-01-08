package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiIDPhotoManager.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.AiIDPhotoManager$preCrop$1", f = "AiIDPhotoManager.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class e50 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ q2a $callback;
    final /* synthetic */ Bitmap $originalBitmap;
    int label;
    final /* synthetic */ c50 this$0;

    /* compiled from: AiIDPhotoManager.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[callbackByResultIDInfo] failed! bitmap or cropRect is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e50(c50 c50, Bitmap bitmap, q2a q2a, Continuation<? super e50> continuation) {
        super(2, continuation);
        this.this$0 = c50;
        this.$originalBitmap = bitmap;
        this.$callback = q2a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new e50(this.this$0, this.$originalBitmap, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        vy4 vy4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c50 c50 = this.this$0;
            Bitmap bitmap = this.$originalBitmap;
            this.label = 1;
            obj = c50.c(bitmap, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        q2a q2a = this.$callback;
        vkh vkh = (vkh) obj;
        e60 e60 = vkh.f11309a;
        int i2 = e60.c;
        if (i2 != -1) {
            if (!e60.d) {
                q2a.a(i2);
            } else {
                Bitmap bitmap2 = vkh.b;
                if (bitmap2 == null || (vy4 = vkh.c) == null) {
                    kg8.s("AiIDPhotoManager", 3, null, a.INSTANCE, 4);
                    q2a.a(ErrorCode.REASON_DS_SCHEME);
                } else {
                    q2a.b(bitmap2, vy4, i2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((e50) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
