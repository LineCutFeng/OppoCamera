package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.tui;
import com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OLiveEditViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel$updateCoverItem$1", f = "OLiveEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class apd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $coverBitmap;
    final /* synthetic */ long $coverTimeMs;
    final /* synthetic */ int $limitHeight;
    final /* synthetic */ int $limitWidth;
    final /* synthetic */ Function0<Unit> $onCompleted;
    int label;
    final /* synthetic */ OLiveEditViewModel this$0;

    /* compiled from: OLiveEditViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.olive.OLiveEditViewModel$updateCoverItem$1$1", f = "OLiveEditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $coverBitmap;
        final /* synthetic */ long $coverTimeMs;
        final /* synthetic */ Function0<Unit> $onCompleted;
        final /* synthetic */ Bitmap $oriBitmap;
        int label;
        final /* synthetic */ OLiveEditViewModel this$0;

        /* compiled from: OLiveEditViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.apd$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0095a extends Lambda implements Function2<Bitmap, Long, Unit> {
            final /* synthetic */ long $coverTimeMs;
            final /* synthetic */ Function0<Unit> $onCompleted;
            final /* synthetic */ OLiveEditViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0095a(OLiveEditViewModel oLiveEditViewModel, long j, Function0<Unit> function0) {
                super(2);
                this.this$0 = oLiveEditViewModel;
                this.$coverTimeMs = j;
                this.$onCompleted = function0;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Long l) {
                invoke(bitmap, l.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Bitmap bitmap, long j) {
                Intrinsics.checkNotNullParameter(bitmap, "resultBitmap");
                bd2.f(this.this$0.c, new vod(bitmap, this.$coverTimeMs));
                Function0<Unit> function0 = this.$onCompleted;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OLiveEditViewModel oLiveEditViewModel, long j, Bitmap bitmap, Bitmap bitmap2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = oLiveEditViewModel;
            this.$coverTimeMs = j;
            this.$oriBitmap = bitmap;
            this.$coverBitmap = bitmap2;
            this.$onCompleted = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$coverTimeMs, this.$oriBitmap, this.$coverBitmap, this.$onCompleted, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OLiveEditViewModel oLiveEditViewModel = this.this$0;
                j0e j0e = oLiveEditViewModel.f15310a;
                if (j0e != null) {
                    long j = this.$coverTimeMs;
                    Bitmap bitmap = this.$oriBitmap;
                    Bitmap bitmap2 = this.$coverBitmap;
                    C0095a aVar = new C0095a(oLiveEditViewModel, j, this.$onCompleted);
                    Intrinsics.checkNotNullParameter(bitmap, "originalBitmap");
                    Intrinsics.checkNotNullParameter(bitmap2, "inputBitmap");
                    Intrinsics.checkNotNullParameter(aVar, "resultCallback");
                    j0e.c(tui.a(new tui(j, new g0e(bitmap2, aVar), new tui.a(bitmap, null, null), bitmap2, j0e.f5710a, false, 66), null));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public apd(long j, OLiveEditViewModel oLiveEditViewModel, int i, int i2, Bitmap bitmap, Function0<Unit> function0, Continuation<? super apd> continuation) {
        super(2, continuation);
        this.$coverTimeMs = j;
        this.this$0 = oLiveEditViewModel;
        this.$limitWidth = i;
        this.$limitHeight = i2;
        this.$coverBitmap = bitmap;
        this.$onCompleted = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new apd(this.$coverTimeMs, this.this$0, this.$limitWidth, this.$limitHeight, this.$coverBitmap, this.$onCompleted, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            x63.b(kj1.b(obj, "[updateCoverItem] start upScaleBitmap TimeMs: "), this.$coverTimeMs, "OLiveEditViewModel", null);
            vod value = this.this$0.d.getValue();
            if (!(value == null || (bitmap = value.f11359a) == null)) {
                if (!bitmap.isRecycled()) {
                    bitmap2 = bitmap;
                } else {
                    bitmap2 = null;
                }
                if (bitmap2 != null) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), Dispatchers.getMain(), null, new a(this.this$0, this.$coverTimeMs, bitmap2, this.$coverBitmap, this.$onCompleted, null), 2, null);
                    return Unit.INSTANCE;
                }
            }
            this.this$0.getClass();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((apd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
