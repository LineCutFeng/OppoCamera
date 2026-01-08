package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSMenuAction;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.gallery.standard_lib.file.UriType;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$notifyShareSelectedSubjects$1", f = "PhotoLnSViewModel.kt", i = {}, l = {798}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class y1g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Integer> $selectedSubIndexes;
    final /* synthetic */ isb $viewFrameExtractor;
    int label;
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function2<Bitmap, rrb, Unit> {
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar) {
            super(2);
            this.this$0 = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rrb rrb) {
            invoke(bitmap, rrb);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap, rrb rrb) {
            Intrinsics.checkNotNullParameter(rrb, "lnSSaveResult");
            this.this$0.u.postValue(new mrb(LnSMenuAction.SHARE, rrb.b, rrb.f9591a));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y1g(b bVar, isb isb, List<Integer> list, Continuation<? super y1g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$viewFrameExtractor = isb;
        this.$selectedSubIndexes = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y1g(this.this$0, this.$viewFrameExtractor, this.$selectedSubIndexes, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Integer> list = this.$selectedSubIndexes;
            UriType uriType = UriType.CONTENT_URI;
            a aVar = new a(this.this$0);
            this.label = 1;
            if (b.w(this.this$0, this.$viewFrameExtractor, b.D.getValue(), list, uriType, false, aVar, this, 68) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y1g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
