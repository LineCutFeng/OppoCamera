package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import java.util.Map;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuGifActionRule.kt */
/* loaded from: classes8.dex */
public final class bag extends Lambda implements Function0<Unit> {
    final /* synthetic */ int $convertToGifThreshold;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ gag this$0;

    /* compiled from: PhotoMenuGifActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<OlivePhotoEditChecker.CheckResult, Unit> {
        final /* synthetic */ int $convertToGifThreshold;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ gag this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gag gag, int i, Function0<Unit> function0) {
            super(1);
            this.this$0 = gag;
            this.$convertToGifThreshold = i;
            this.$onDone = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OlivePhotoEditChecker.CheckResult checkResult) {
            invoke(checkResult);
            return Unit.INSTANCE;
        }

        public final void invoke(OlivePhotoEditChecker.CheckResult checkResult) {
            Intrinsics.checkNotNullParameter(checkResult, "it");
            if (checkResult == OlivePhotoEditChecker.CheckResult.OVERTIME) {
                Resources resources = this.this$0.l.getResources();
                int i = R$plurals.gif_synthesis_corrupted_file_cannot_convert;
                int i2 = this.$convertToGifThreshold;
                kim.h(resources.getQuantityString(i, i2, Integer.valueOf(i2)));
            } else {
                kim.g(R$string.gif_synthesis_corrupted_file_cannot_save);
            }
            this.$onDone.invoke();
        }
    }

    /* compiled from: PhotoMenuGifActionRule.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ gag this$0;

        /* compiled from: PhotoMenuGifActionRule.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules.PhotoMenuGifActionRule$doGifSynthesisEdit$4$2$1", f = "PhotoMenuGifActionRule.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ Function0<Unit> $onDone;
            int label;
            final /* synthetic */ gag this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gag gag, qlc qlc, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = gag;
                this.$mediaItem = qlc;
                this.$onDone = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$mediaItem, this.$onDone, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    gag gag = this.this$0;
                    qlc qlc = this.$mediaItem;
                    this.label = 1;
                    obj = gag.t(gag, qlc, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gag.r((Map) obj, this.$onDone, this.this$0);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gag gag, qlc qlc, Function0<Unit> function0) {
            super(0);
            this.this$0 = gag;
            this.$mediaItem = qlc;
            this.$onDone = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.this$0.c), tfj.i(Dispatchers.INSTANCE), null, new a(this.this$0, this.$mediaItem, this.$onDone, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bag(gag gag, qlc qlc, int i, Function0<Unit> function0) {
        super(0);
        this.this$0 = gag;
        this.$mediaItem = qlc;
        this.$convertToGifThreshold = i;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
        gag gag = this.this$0;
        BaseActivity baseActivity = gag.l;
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(gag.c);
        VideoEditSpecHelper videoEditSpecHelper = (VideoEditSpecHelper) this.this$0.o.getValue();
        qlc qlc = this.$mediaItem;
        a aVar = new a(this.this$0, this.$convertToGifThreshold, this.$onDone);
        b bVar = new b(this.this$0, this.$mediaItem, this.$onDone);
        gifSynthesisSpecificationChecker.getClass();
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(viewModelScope, "scope");
        Intrinsics.checkNotNullParameter(videoEditSpecHelper, "specHelper");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(aVar, "onFail");
        Intrinsics.checkNotNullParameter(bVar, "onSuccess");
        Job unused = BuildersKt__Builders_commonKt.launch$default(viewModelScope, Dispatchers.getIO(), null, new r49(qlc, videoEditSpecHelper, baseActivity, aVar, bVar, null), 2, null);
    }
}
