package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker;
import com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisSpecificationChecker.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkOliveItemValid$1", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {274, 276, 282}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGifSynthesisSpecificationChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisSpecificationChecker.kt\ncom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisSpecificationChecker$checkOliveItemValid$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,474:1\n1#2:475\n*E\n"})
/* loaded from: classes8.dex */
public final class r49 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Function1<OlivePhotoEditChecker.CheckResult, Unit> $onFail;
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ VideoEditSpecHelper $specHelper;
    int label;

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkOliveItemValid$1$1", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<OlivePhotoEditChecker.CheckResult, Unit> $onFail;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super OlivePhotoEditChecker.CheckResult, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$onFail = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$onFail, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$onFail.invoke(OlivePhotoEditChecker.CheckResult.Error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkOliveItemValid$1$2", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<OlivePhotoEditChecker.CheckResult, Unit> $onFail;
        final /* synthetic */ Function0<Unit> $onSuccess;
        final /* synthetic */ OlivePhotoEditChecker.CheckResult $result;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OlivePhotoEditChecker.CheckResult checkResult, Function0<Unit> function0, Function1<? super OlivePhotoEditChecker.CheckResult, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$result = checkResult;
            this.$onSuccess = function0;
            this.$onFail = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$result, this.$onSuccess, this.$onFail, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OlivePhotoEditChecker.CheckResult checkResult = this.$result;
                if (checkResult == OlivePhotoEditChecker.CheckResult.Pass) {
                    this.$onSuccess.invoke();
                } else {
                    this.$onFail.invoke(checkResult);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r49(qlc qlc, VideoEditSpecHelper videoEditSpecHelper, Context context, Function1<? super OlivePhotoEditChecker.CheckResult, Unit> function1, Function0<Unit> function0, Continuation<? super r49> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
        this.$specHelper = videoEditSpecHelper;
        this.$context = context;
        this.$onFail = function1;
        this.$onSuccess = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r49(this.$mediaItem, this.$specHelper, this.$context, this.$onFail, this.$onSuccess, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005f, code lost:
        if (((java.lang.Boolean) r12).booleanValue() == true) goto L_0x0063;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r4) goto L_0x0022
            if (r1 == r3) goto L_0x001e
            if (r1 != r2) goto L_0x0016
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x00a2
        L_0x0016:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x001e:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x007a
        L_0x0022:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x0059
        L_0x0026:
            kotlin.ResultKt.throwOnFailure(r12)
            com.oplus.aiunit.vision.qlc r12 = r11.$mediaItem
            java.lang.String r12 = r12.w()
            java.lang.String r1 = "getFilePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            java.lang.String r1 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            com.oplus.aiunit.vision.xod r7 = new com.oplus.aiunit.vision.xod
            com.oplus.aiunit.vision.tv7 r1 = new com.oplus.aiunit.vision.tv7
            r1.<init>(r12)
            r7.<init>(r1)
            com.oplus.aiunit.vision.npd r8 = r7.b()
            if (r8 == 0) goto L_0x0062
            android.content.Context r6 = r11.$context
            com.oplus.aiunit.vision.qlc r9 = r11.$mediaItem
            com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker r5 = com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker.f13557a
            r11.label = r4
            r10 = r11
            java.lang.Object r12 = com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker.a(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L_0x0059
            return r0
        L_0x0059:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r4) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r4 = 0
        L_0x0063:
            r12 = 0
            if (r4 != 0) goto L_0x007d
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.aiunit.vision.r49$a r2 = new com.oplus.aiunit.vision.r49$a
            kotlin.jvm.functions.Function1<com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult, kotlin.Unit> r4 = r11.$onFail
            r2.<init>(r4, r12)
            r11.label = r3
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r1, r2, r11)
            if (r11 != r0) goto L_0x007a
            return r0
        L_0x007a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L_0x007d:
            com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker r1 = new com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker
            r1.<init>()
            com.oplus.gallery.business_lib.videoedit.VideoEditSpecHelper r1 = r11.$specHelper
            com.oplus.aiunit.vision.qlc r3 = r11.$mediaItem
            android.content.Context r4 = r11.$context
            com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult r1 = com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker.a(r1, r3, r4)
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.oplus.aiunit.vision.r49$b r4 = new com.oplus.aiunit.vision.r49$b
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r11.$onSuccess
            kotlin.jvm.functions.Function1<com.oplus.gallery.business_lib.olive.OlivePhotoEditChecker$CheckResult, kotlin.Unit> r6 = r11.$onFail
            r4.<init>(r1, r5, r6, r12)
            r11.label = r2
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r11)
            if (r11 != r0) goto L_0x00a2
            return r0
        L_0x00a2:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r49.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r49) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
