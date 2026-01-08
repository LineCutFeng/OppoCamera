package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: MultiThumbnailTask.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.loader.MultiThumbnailTask$requestBlurAsyncIfNeed$1", f = "MultiThumbnailTask.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class mdd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    int label;
    final /* synthetic */ kdd this$0;

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ kdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kdd kdd) {
            super(0);
            this.this$0 = kdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "requestBlur#" + this.this$0.hashCode();
        }
    }

    /* compiled from: MultiThumbnailTask.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.loader.MultiThumbnailTask$requestBlurAsyncIfNeed$1$2$1", f = "MultiThumbnailTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ kdd this$0;

        /* compiled from: MultiThumbnailTask.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ kdd this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(kdd kdd) {
                super(0);
                this.this$0 = kdd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "requestBlurAsyncIfNeed session Terminated," + this.this$0.hashCode();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(kdd kdd, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = kdd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.o.i) {
                    kg8.c("MultiThumbnailTask", 3, new a(this.this$0));
                    return Unit.INSTANCE;
                }
                kdd kdd = this.this$0;
                Function1<? super Drawable, Unit> function1 = kdd.e;
                if (function1 != null) {
                    function1.invoke(kdd.d());
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mdd(kdd kdd, Bitmap bitmap, Continuation<? super mdd> continuation) {
        super(2, continuation);
        this.this$0 = kdd;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mdd(this.this$0, this.$bitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.o.i) {
                return Unit.INSTANCE;
            }
            qi8.e(new a(this.this$0));
            Bitmap bitmap = this.$bitmap;
            int i2 = this.this$0.q;
            Bitmap k = w52.k(i2, i2, bitmap);
            if (k != null) {
                kdd kdd = this.this$0;
                mr7.a(45, k);
                kdd.r = k;
                if (!Intrinsics.areEqual(k, k)) {
                    k.recycle();
                }
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                b bVar = new b(kdd, null);
                this.label = 1;
                if (BuildersKt.withContext(immediate, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        qi8.g();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((mdd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
