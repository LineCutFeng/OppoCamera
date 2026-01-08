package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: CoBoxImageLoader.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.solution.imageloader.CoBoxImageLoader$asyncLoadingImage$job$1", f = "CoBoxImageLoader.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class h24 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Bitmap, Unit> $onResultCallback;
    final /* synthetic */ Uri $uri;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ l24 this$0;

    /* compiled from: CoBoxImageLoader.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.solution.imageloader.CoBoxImageLoader$asyncLoadingImage$job$1$1$1", f = "CoBoxImageLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $it;
        final /* synthetic */ Function1<Bitmap, Unit> $onResultCallback;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Bitmap, Unit> function1, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$onResultCallback = function1;
            this.$it = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$onResultCallback, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onResultCallback.invoke(this.$it);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CoBoxImageLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[asyncLoadingImage] onFailure, errorMessage: " + this.$it.getMessage() + ",suggestion: Need to check if the file exists And Is the resource loading method correct";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h24(l24 l24, Uri uri, Function1<? super Bitmap, Unit> function1, Continuation<? super h24> continuation) {
        super(2, continuation);
        this.this$0 = l24;
        this.$uri = uri;
        this.$onResultCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h24 h24 = new h24(this.this$0, this.$uri, this.$onResultCallback, continuation);
        h24.L$0 = obj;
        return h24;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Bitmap bitmap;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            l24 l24 = this.this$0;
            Uri uri = this.$uri;
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.m99constructorimpl(l24.a(l24, uri));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            l24 l242 = this.this$0;
            Uri uri2 = this.$uri;
            if (Result.m106isSuccessimpl(obj2) && (bitmap = (Bitmap) obj2) != null) {
                synchronized (l242) {
                    l242.c.put(uri2.toString(), bitmap);
                }
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                kg8.P("ImageLoaderWithCacheImpl", null, new b(r1), 2);
            }
            if (Result.m105isFailureimpl(obj2)) {
                obj2 = null;
            }
            Bitmap bitmap2 = (Bitmap) obj2;
            if (bitmap2 != null) {
                Function1<Bitmap, Unit> function1 = this.$onResultCallback;
                MainCoroutineDispatcher main = Dispatchers.getMain();
                a aVar = new a(function1, bitmap2, null);
                this.label = 1;
                if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h24) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
