package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$getBitmapResFromDisCache$2", f = "GifSynthesisViewModel.kt", i = {0}, l = {1044}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class i59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ long $timeMs;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmapResFromDisCache] failed to get bitmap.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i59(Ref.ObjectRef<Bitmap> objectRef, GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, long j, Continuation<? super i59> continuation) {
        super(2, continuation);
        this.$bitmap = objectRef;
        this.this$0 = gifSynthesisViewModel;
        this.$mediaItem = qlc;
        this.$timeMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        i59 i59 = new i59(this.$bitmap, this.this$0, this.$mediaItem, this.$timeMs, continuation);
        i59.L$0 = obj;
        return i59;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        T t;
        Ref.ObjectRef<Bitmap> objectRef;
        Ref.ObjectRef<Bitmap> objectRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            objectRef2 = this.$bitmap;
            t3e t3e = this.this$0.r;
            if (t3e != null) {
                qlc qlc = this.$mediaItem;
                long j = this.$timeMs;
                this.L$0 = coroutineScope;
                this.L$1 = objectRef2;
                this.label = 1;
                obj = t3e.a(qlc, j, 14);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            }
            kg8.u("GifSynthesisViewModel", null, a.INSTANCE, 2);
            t = 0;
            objectRef = objectRef2;
            objectRef.element = t;
            return Unit.INSTANCE;
        } else if (i == 1) {
            objectRef = (Ref.ObjectRef) this.L$1;
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) obj;
        t = bitmap;
        if (bitmap == null) {
            objectRef2 = objectRef;
            kg8.u("GifSynthesisViewModel", null, a.INSTANCE, 2);
            t = 0;
            objectRef = objectRef2;
        }
        objectRef.element = t;
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
