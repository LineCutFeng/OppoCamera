package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisViewModel.kt */
/* loaded from: classes10.dex */
public final class f69 extends Lambda implements Function1<List<? extends GifSynthesisDataManager.b>, Unit> {
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ List<GifSynthesisDataManager.b> $resource;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updatePreviewResDataForOlive$2$1", f = "GifSynthesisViewModel.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<GifSynthesisDataManager.b> $it;
        final /* synthetic */ List<GifSynthesisDataManager.b> $resource;
        final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisViewModel gifSynthesisViewModel, List<GifSynthesisDataManager.b> list, List<GifSynthesisDataManager.b> list2, Function1<? super Boolean, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$it = list;
            this.$resource = list2;
            this.$resultCallback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$it, this.$resource, this.$resultCallback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = GifSynthesisViewModel.D(this.this$0, (GifSynthesisDataManager.b) CollectionsKt.first((List<? extends Object>) this.$it), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                List<GifSynthesisDataManager.b> list = this.$resource;
                Function1<Boolean, Unit> function1 = this.$resultCallback;
                gifSynthesisViewModel.g = xsk.h(new Size(bitmap.getWidth(), bitmap.getHeight()));
                gifSynthesisViewModel.n.postValue(list);
                if (function1 != null) {
                    function1.invoke(Boxing.boxBoolean(true));
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f69(OperateMode operateMode, GifSynthesisViewModel gifSynthesisViewModel, List<GifSynthesisDataManager.b> list, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$mode = operateMode;
        this.this$0 = gifSynthesisViewModel;
        this.$resource = list;
        this.$resultCallback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends GifSynthesisDataManager.b> list) {
        invoke((List<GifSynthesisDataManager.b>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<GifSynthesisDataManager.b> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        if (this.$mode != OperateMode.EDIT) {
            this.this$0.h = true;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0, Dispatchers.getIO(), null, new a(this.this$0, list, this.$resource, this.$resultCallback, null), 2, null);
    }
}
