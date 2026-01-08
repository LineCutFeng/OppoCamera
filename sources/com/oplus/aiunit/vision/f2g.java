package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.Lazy;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$saveLnsToStickerResult$3$1", f = "PhotoLnSViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class f2g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $cancelContentLoadingShow;
    final /* synthetic */ Bitmap $composedBitmap;
    final /* synthetic */ Function1<rrb, Unit> $onResult;
    int label;
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<rrb, Unit> {
        final /* synthetic */ Function0<Unit> $cancelContentLoadingShow;
        final /* synthetic */ Function1<rrb, Unit> $onResult;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.rrb, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Function1<? super rrb, Unit> function1) {
            super(1);
            this.$cancelContentLoadingShow = function0;
            this.$onResult = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(rrb rrb) {
            invoke(rrb);
            return Unit.INSTANCE;
        }

        public final void invoke(rrb rrb) {
            Intrinsics.checkNotNullParameter(rrb, "it");
            this.$cancelContentLoadingShow.invoke();
            this.$onResult.invoke(rrb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.rrb, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f2g(b bVar, Bitmap bitmap, Function0<Unit> function0, Function1<? super rrb, Unit> function1, Continuation<? super f2g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$composedBitmap = bitmap;
        this.$cancelContentLoadingShow = function0;
        this.$onResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f2g(this.this$0, this.$composedBitmap, this.$cancelContentLoadingShow, this.$onResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            b bVar = this.this$0;
            Bitmap bitmap = this.$composedBitmap;
            a aVar = new a(this.$cancelContentLoadingShow, this.$onResult);
            Lazy<String> lazy = b.D;
            bVar.getClass();
            ucj ucj = new ucj();
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            ucj.e = bitmap;
            jxc.f(46, ucj.a(), new g1g(aVar), 8);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((f2g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
