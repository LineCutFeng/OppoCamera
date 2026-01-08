package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ga1;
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

/* compiled from: GifForOliveThumbnailLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifForOliveThumbnailLoader$onCreateLoadJob$1$call$1$1", f = "GifForOliveThumbnailLoader.kt", i = {0}, l = {51}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class l19 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ n19 this$0;

    /* compiled from: GifForOliveThumbnailLoader.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ n19 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(n19 n19) {
            super(0);
            this.this$0 = n19;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] failed to get bitmap, timeMs=" + this.this$0.h.b;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l19(n19 n19, Continuation<? super l19> continuation) {
        super(2, continuation);
        this.this$0 = n19;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        l19 l19 = new l19(this.this$0, continuation);
        l19.L$0 = obj;
        return l19;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            n19 n19 = this.this$0;
            ga1.e eVar = n19.h;
            t3e t3e = eVar.c;
            if (t3e != null) {
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = t3e.a(n19.f2179a, eVar.b, n19.g);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            kg8.u("GifForOliveThumbnailLoader", null, new a(this.this$0), 2);
            return null;
        } else if (i == 1) {
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            return bitmap;
        }
        kg8.u("GifForOliveThumbnailLoader", null, new a(this.this$0), 2);
        return null;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((l19) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
