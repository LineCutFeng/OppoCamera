package com.oplus.gallery.business_lib.gifsynthesis;

import android.annotation.SuppressLint;
import android.os.Bundle;
import com.google.common.annotations.VisibleForTesting;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.oya;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.y45;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisSpecificationChecker.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisSpecificationChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisSpecificationChecker.kt\ncom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisSpecificationChecker\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,474:1\n1855#2,2:475\n17#3,5:477\n22#3:483\n1#4:482\n*S KotlinDebug\n*F\n+ 1 GifSynthesisSpecificationChecker.kt\ncom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisSpecificationChecker\n*L\n147#1:475,2\n303#1:477,5\n303#1:483\n*E\n"})
/* loaded from: classes8.dex */
public final class GifSynthesisSpecificationChecker {

    /* renamed from: a  reason: collision with root package name */
    public static final GifSynthesisSpecificationChecker f13557a = new GifSynthesisSpecificationChecker();
    public static final IntRange b = new IntRange(2, 50);
    public static final LongRange c = new LongRange(1, 200000000);

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/business_lib/gifsynthesis/GifSynthesisSpecificationChecker$ResultCode;", "", "(Ljava/lang/String;I)V", "FAILED_IMG_NUMBER_NOT_ENOUGH", "FAILED_NOT_ENOUGH_SPACE", "FAILED_NO_RES", "FAILED_HAS_VIDEO", "FAILED_PICTURE_COUNT_INVALID", "FAILED_PICTURE_FORMAT_INVALID", "FAILED_PICTURE_PIXEL_INVALID", "SUCCEED", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ResultCode extends Enum<ResultCode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResultCode[] $VALUES;
        public static final ResultCode FAILED_IMG_NUMBER_NOT_ENOUGH = new ResultCode("FAILED_IMG_NUMBER_NOT_ENOUGH", 0);
        public static final ResultCode FAILED_NOT_ENOUGH_SPACE = new ResultCode("FAILED_NOT_ENOUGH_SPACE", 1);
        public static final ResultCode FAILED_NO_RES = new ResultCode("FAILED_NO_RES", 2);
        public static final ResultCode FAILED_HAS_VIDEO = new ResultCode("FAILED_HAS_VIDEO", 3);
        public static final ResultCode FAILED_PICTURE_COUNT_INVALID = new ResultCode("FAILED_PICTURE_COUNT_INVALID", 4);
        public static final ResultCode FAILED_PICTURE_FORMAT_INVALID = new ResultCode("FAILED_PICTURE_FORMAT_INVALID", 5);
        public static final ResultCode FAILED_PICTURE_PIXEL_INVALID = new ResultCode("FAILED_PICTURE_PIXEL_INVALID", 6);
        public static final ResultCode SUCCEED = new ResultCode("SUCCEED", 7);

        private static final /* synthetic */ ResultCode[] $values() {
            return new ResultCode[]{FAILED_IMG_NUMBER_NOT_ENOUGH, FAILED_NOT_ENOUGH_SPACE, FAILED_NO_RES, FAILED_HAS_VIDEO, FAILED_PICTURE_COUNT_INVALID, FAILED_PICTURE_FORMAT_INVALID, FAILED_PICTURE_PIXEL_INVALID, SUCCEED};
        }

        static {
            ResultCode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ResultCode(String str, int i) {
        }

        public static EnumEntries<ResultCode> getEntries() {
            return $ENTRIES;
        }

        public static ResultCode valueOf(String str) {
            return (ResultCode) Enum.valueOf(ResultCode.class, str);
        }

        public static ResultCode[] values() {
            return (ResultCode[]) $VALUES.clone();
        }
    }

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ResultCode f13558a;
        public final int b;
        public final List<fue> c;

        public a(ResultCode resultCode, int i, List<fue> list) {
            Intrinsics.checkNotNullParameter(resultCode, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
            Intrinsics.checkNotNullParameter(list, "validImagePaths");
            this.f13558a = resultCode;
            this.b = i;
            this.c = list;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13558a == (aVar = (a) obj).f13558a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, this.f13558a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CheckResult(resultCode=");
            sb.append(this.f13558a);
            sb.append(", invalidImageCount=");
            sb.append(this.b);
            sb.append(", validImagePaths=");
            return irl.a(sb, this.c, ')');
        }
    }

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkCShotItemMatchGifRule$1", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.IntRef $cShotCount;
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<qlc> $model;
        final /* synthetic */ Function0<Unit> $resultCallback;
        int label;

        /* compiled from: GifSynthesisSpecificationChecker.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker$checkCShotItemMatchGifRule$1$1", f = "GifSynthesisSpecificationChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.IntRef $cShotCount;
            final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<qlc> $model;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, Ref.IntRef intRef, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$model = aVar;
                this.$cShotCount = intRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$model, this.$cShotCount, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$model.reload();
                    this.$cShotCount.element = this.$model.getCount();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar, Ref.IntRef intRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$resultCallback = function0;
            this.$model = aVar;
            this.$cShotCount = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$resultCallback, this.$model, this.$cShotCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                a aVar = new a(this.$model, this.$cShotCount, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.$resultCallback.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisSpecificationChecker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef $cShotCount;
        final /* synthetic */ Function0<Unit> $onFail;
        final /* synthetic */ Function0<Unit> $onSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef, Function0<Unit> function0, Function0<Unit> function02) {
            super(0);
            this.$cShotCount = intRef;
            this.$onFail = function0;
            this.$onSuccess = function02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            if (this.$cShotCount.element < 2) {
                this.$onFail.invoke();
            } else {
                this.$onSuccess.invoke();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x010a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker r10, android.content.Context r11, com.oplus.aiunit.vision.xod r12, com.oplus.aiunit.vision.npd r13, com.oplus.aiunit.vision.qlc r14, kotlin.coroutines.Continuation r15) {
        /*
        // Method dump skipped, instructions count: 304
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker.a(com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker, android.content.Context, com.oplus.aiunit.vision.xod, com.oplus.aiunit.vision.npd, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @SuppressLint({"WrongConstant"})
    public static void b(CoroutineScope coroutineScope, long j, Function0 function0, Function0 function02) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(function0, "onFail");
        Intrinsics.checkNotNullParameter(function02, "onSuccess");
        if (!m65.I(j)) {
            kg8.K("GifSynthesisSpecificationChecker", "[checkCshotItemMatchGifRule] cShotID is invalid!", null);
            function0.invoke();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("path_str", t1l.z0.d(j).toString());
        com.oplus.gallery.framework.abilities.data.model.a c2 = y45.c(bundle, "/Local/CshotDetailAlbum");
        Ref.IntRef intRef = new Ref.IntRef();
        c cVar = new c(intRef, function0, function02);
        if (s6o.j()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new b(cVar, c2, intRef, null), 3, null);
            return;
        }
        c2.reload();
        intRef.element = c2.getCount();
        cVar.invoke();
    }

    @VisibleForTesting
    public static boolean c(String str) {
        Intrinsics.checkNotNullParameter(str, "mimeType");
        if (t0d.k(str) || t0d.i(str) || t0d.l(str) || t0d.o(str) || t0d.f(str)) {
            return true;
        }
        return false;
    }

    public static boolean d(qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        String H = qlc.H();
        Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
        if (!c(H) || !e(qlc) || !f(qlc)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003d A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(com.oplus.aiunit.vision.qlc r6) {
        /*
            int r0 = r6.D()
            r1 = 8
            kotlin.ranges.LongRange r2 = com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker.c
            if (r0 != r1) goto L_0x0025
            long r0 = r2.getFirst()
            long r2 = r2.getLast()
            int r4 = r6.R()
            int r6 = r6.y()
            int r6 = r6 * r4
            long r4 = (long) r6
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x003d
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x003d
            goto L_0x003b
        L_0x0025:
            long r0 = r2.getFirst()
            long r2 = r2.getLast()
            int r4 = r6.Q
            int r6 = r6.R
            int r4 = r4 * r6
            long r4 = (long) r4
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x003d
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x003d
        L_0x003b:
            r6 = 1
            goto L_0x003e
        L_0x003d:
            r6 = 0
        L_0x003e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker.e(com.oplus.aiunit.vision.qlc):boolean");
    }

    public static boolean f(qlc qlc) {
        float f;
        if (qlc.D() == 8) {
            f = oya.d(qlc.R(), qlc.y());
        } else {
            f = oya.d(qlc.Q, qlc.R);
        }
        if (f > 10.0f || f <= 0.0f) {
            return false;
        }
        return true;
    }
}
