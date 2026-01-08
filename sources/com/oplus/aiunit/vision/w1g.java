package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSMenuAction;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import com.oplus.gallery.standard_lib.file.UriType;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$notifySaveSelectedSubjects$1", f = "PhotoLnSViewModel.kt", i = {}, l = {Const.CODE_LOAD_LIBRARY_FAIL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class w1g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
            this.this$0.u.postValue(new mrb(LnSMenuAction.SAVE, rrb.b, rrb.f9591a));
            Uri uri = rrb.b;
            if (uri != null) {
                b bVar = this.this$0;
                bVar.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(bVar, Dispatchers.getIO(), null, new a2g(uri, bVar, null), 2, null);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w1g(b bVar, isb isb, List<Integer> list, Continuation<? super w1g> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$viewFrameExtractor = isb;
        this.$selectedSubIndexes = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w1g(this.this$0, this.$viewFrameExtractor, this.$selectedSubIndexes, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            b bVar = this.this$0;
            isb isb = this.$viewFrameExtractor;
            List<Integer> list = this.$selectedSubIndexes;
            UriType uriType = UriType.FILE_URI;
            a aVar = new a(bVar);
            this.label = 1;
            if (b.w(bVar, isb, null, list, uriType, false, aVar, this, 70) == coroutine_suspended) {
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
        return ((w1g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
