package com.oplus.gallery.business_lib.supertext;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.ahl;
import com.oplus.aiunit.vision.c0c;
import com.oplus.aiunit.vision.chl;
import com.oplus.aiunit.vision.cjl;
import com.oplus.aiunit.vision.client.OcrServiceApi;
import com.oplus.aiunit.vision.cwb;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.dil;
import com.oplus.aiunit.vision.e32;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.ftd;
import com.oplus.aiunit.vision.ghl;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.ibn;
import com.oplus.aiunit.vision.inb;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kf8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.lhl;
import com.oplus.aiunit.vision.lu2;
import com.oplus.aiunit.vision.m0d;
import com.oplus.aiunit.vision.mu2;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.mw1;
import com.oplus.aiunit.vision.n4c;
import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.oil;
import com.oplus.aiunit.vision.qhl;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sud;
import com.oplus.aiunit.vision.t8d;
import com.oplus.aiunit.vision.tb5;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w85;
import com.oplus.aiunit.vision.whl;
import com.oplus.aiunit.vision.wy5;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.xud;
import com.oplus.aiunit.vision.yil;
import com.oplus.aiunit.vision.z2c;
import com.oplus.aiunit.vision.zgl;
import com.oplus.aiunit.vision.zil;
import com.oplus.aiunit.vision.zr2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.supertext.SuperTextOcrAbility;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt;
import com.oplus.supertext.ostatic.SuperTextStatic;
import com.youtu.ocr.ximage.DocDetector;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class a {
    public static final C0667a h = new C0667a();

    /* renamed from: a  reason: collision with root package name */
    public final Context f13600a;
    public SuperTextOcrAbility b;
    public lhl c;
    public qhl d;
    public whl e;
    public iwh f;
    public final Lazy g = LazyKt.lazy(new c(this));

    /* compiled from: SuperTextAbility.kt */
    /* renamed from: com.oplus.gallery.business_lib.supertext.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0667a {
        @JvmStatic
        public static float a(int i, int i2, int i3, int i4) {
            int max = Math.max(i3, i4);
            if (max != 0) {
                return ((float) Math.max(i, i2)) / ((float) max);
            }
            kg8.o("SuperTextAbility", "getScaleFactor, maxThumbLength is zero, return NO_SCALE", null);
            return 1.0f;
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Bitmap> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int[] $vertexArray;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, Bitmap bitmap, int[] iArr) {
            super(0);
            this.this$0 = aVar;
            this.$bitmap = bitmap;
            this.$vertexArray = iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Bitmap invoke() {
            DocDetector docDetector;
            lhl lhl = this.this$0.c;
            if (lhl == null) {
                return null;
            }
            Bitmap bitmap = this.$bitmap;
            int[] iArr = this.$vertexArray;
            if (!lhl.c || (docDetector = lhl.b) == null || bitmap == null) {
                return null;
            }
            return docDetector.xnnQuad(bitmap, new Point[]{new Point(iArr[0], iArr[1]), new Point(iArr[2], iArr[3]), new Point(iArr[4], iArr[5]), new Point(iArr[6], iArr[7])});
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            C0667a aVar = a.h;
            Context context = this.this$0.f13600a;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                i = context.getPackageManager().getPackageInfo("com.oplus.aiunit", 0).versionCode;
            } catch (Exception unused) {
                i = -1;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $startTime;
        final /* synthetic */ oil $superTextImageInfo;
        final /* synthetic */ a this$0;

        /* compiled from: SuperTextAbility.kt */
        /* renamed from: com.oplus.gallery.business_lib.supertext.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0668a extends Lambda implements Function0<Unit> {
            final /* synthetic */ boolean $hasText;
            final /* synthetic */ oil $superTextImageInfo;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0668a(a aVar, oil oil, boolean z) {
                super(0);
                this.this$0 = aVar;
                this.$superTextImageInfo = oil;
                this.$hasText = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                if (this.this$0.d == null) {
                    return null;
                }
                qhl.e(CollectionsKt.arrayListOf(this.$superTextImageInfo), !this.$hasText);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: SuperTextAbility.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ boolean $hasText;
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j, boolean z, Bitmap bitmap) {
                super(0);
                this.$startTime = j;
                this.$hasText = z;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("detectImageText: consume=");
                mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, hasText=");
                sb.append(this.$hasText);
                sb.append(", bitmap");
                zgl.a(this.$bitmap, sb, 'x');
                sb.append(this.$bitmap.getHeight());
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap, a aVar, oil oil, long j) {
            super(0);
            this.$bitmap = bitmap;
            this.this$0 = aVar;
            this.$superTextImageInfo = oil;
            this.$startTime = j;
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
                r9 = this;
                android.graphics.Bitmap r0 = r9.$bitmap
                boolean r0 = r0.isRecycled()
                r1 = 0
                r2 = 3
                java.lang.String r3 = "SuperTextAbility"
                if (r0 == 0) goto L_0x0014
                java.lang.String r9 = "[detectImageText] bitmap is Recycled"
                com.oplus.aiunit.vision.kg8.l(r3, r2, r9, r1)
                java.lang.Boolean r9 = java.lang.Boolean.FALSE
                return r9
            L_0x0014:
                com.oplus.gallery.business_lib.supertext.a r0 = r9.this$0
                com.oplus.gallery.business_lib.supertext.SuperTextOcrAbility r0 = r0.b
                r4 = 0
                if (r0 == 0) goto L_0x0089
                android.graphics.Bitmap r5 = r9.$bitmap
                java.lang.String r6 = "bitmap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
                java.lang.String r7 = "SuperTextOcrAbility"
                java.lang.String r8 = "preClassify"
                com.oplus.aiunit.vision.kg8.e(r7, r8, r1)
                com.oplus.supertext.ostatic.SuperTextStatic r0 = r0.f13599a
                r0.getClass()
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r6)
                r1 = 1
                if (r5 == 0) goto L_0x003e
                boolean r6 = r5.isRecycled()
                if (r6 == 0) goto L_0x003c
                goto L_0x003e
            L_0x003c:
                r6 = r4
                goto L_0x003f
            L_0x003e:
                r6 = r1
            L_0x003f:
                java.lang.String r7 = "SuperTextStatic"
                if (r6 == 0) goto L_0x004a
                java.lang.String r0 = "preClassify bitmap isInvalid"
                com.oplus.aiunit.vision.c0c.b(r7, r0)
                goto L_0x0085
            L_0x004a:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r8 = "<Pre Classify> start, bitmap size("
                r6.<init>(r8)
                int r8 = r5.getWidth()
                r6.append(r8)
                java.lang.String r8 = ", "
                r6.append(r8)
                int r8 = r5.getHeight()
                r6.append(r8)
                r8 = 41
                r6.append(r8)
                java.lang.String r6 = r6.toString()
                com.oplus.aiunit.vision.c0c.c(r7, r6)
                kotlin.Lazy r0 = r0.d
                java.lang.Object r0 = r0.getValue()
                com.oplus.aiunit.vision.ukh r0 = (com.oplus.aiunit.vision.ukh) r0
                java.lang.Object r0 = r0.d(r5)
                java.lang.Integer r0 = (java.lang.Integer) r0
                if (r0 == 0) goto L_0x0085
                int r0 = r0.intValue()
                goto L_0x0086
            L_0x0085:
                r0 = -1
            L_0x0086:
                if (r0 != r1) goto L_0x0089
                r4 = r1
            L_0x0089:
                com.oplus.aiunit.vision.oil r0 = r9.$superTextImageInfo
                r0.f = r4
                com.oplus.gallery.business_lib.supertext.a r1 = r9.this$0
                com.oplus.gallery.business_lib.supertext.a$d$a r5 = new com.oplus.gallery.business_lib.supertext.a$d$a
                r5.<init>(r1, r0, r4)
                r1.l(r5)
                com.oplus.gallery.business_lib.supertext.a$d$b r0 = new com.oplus.gallery.business_lib.supertext.a$d$b
                long r5 = r9.$startTime
                android.graphics.Bitmap r9 = r9.$bitmap
                r0.<init>(r5, r4, r9)
                com.oplus.aiunit.vision.kg8.c(r3, r2, r0)
                java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.supertext.a.d.invoke():java.lang.Boolean");
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<o90> {
        final /* synthetic */ lu2 $cacheKey;
        final /* synthetic */ oil $superTextImageInfo;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar, lu2 lu2, oil oil) {
            super(0);
            this.this$0 = aVar;
            this.$cacheKey = lu2;
            this.$superTextImageInfo = oil;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o90 invoke() {
            o90 b;
            qhl qhl = this.this$0.d;
            if (qhl == null || (b = qhl.b(this.$cacheKey)) == null) {
                return null;
            }
            a aVar = this.this$0;
            oil oil = this.$superTextImageInfo;
            if (b.c == null) {
                kg8.e("SuperTextAbility", "getOcrResultFromCache, isEditable is null ,checkIfEditable and saveResult", null);
                b.a(oil.j * oil.k);
                oil.d = new inb(b);
                qhl qhl2 = aVar.d;
                if (qhl2 != null) {
                    qhl2.d(CollectionsKt.arrayListOf(oil));
                    Unit unit = Unit.INSTANCE;
                }
            }
            return b;
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<o90> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ SuperTextOcrAbility.EngineDeviceType $engineDetectType;
        final /* synthetic */ SuperTextOcrAbility.EngineDeviceType $engineRecognizeType;
        final /* synthetic */ int $imageAreaInPixel;
        final /* synthetic */ boolean $isHighPriority;
        final /* synthetic */ float $scale;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(a aVar, Bitmap bitmap, SuperTextOcrAbility.EngineDeviceType engineDeviceType, SuperTextOcrAbility.EngineDeviceType engineDeviceType2, boolean z, float f, int i) {
            super(0);
            this.this$0 = aVar;
            this.$bitmap = bitmap;
            this.$engineDetectType = engineDeviceType;
            this.$engineRecognizeType = engineDeviceType2;
            this.$isHighPriority = z;
            this.$scale = f;
            this.$imageAreaInPixel = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o90 invoke() {
            Object obj;
            SuperTextOcrAbility superTextOcrAbility = this.this$0.b;
            if (superTextOcrAbility == null) {
                return null;
            }
            Bitmap bitmap = this.$bitmap;
            SuperTextOcrAbility.EngineDeviceType engineDeviceType = this.$engineDetectType;
            SuperTextOcrAbility.EngineDeviceType engineDeviceType2 = this.$engineRecognizeType;
            boolean z = this.$isHighPriority;
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(engineDeviceType, "engineDetectType");
            Intrinsics.checkNotNullParameter(engineDeviceType2, "engineRecognizeType");
            kg8.e("SuperTextOcrAbility", "ocrBitmapSync: ", null);
            qi8.d("SuperTextOcrAbility.ocrBitmapSync");
            long currentTimeMillis = System.currentTimeMillis();
            superTextOcrAbility.b(engineDeviceType, engineDeviceType2);
            try {
                Result.Companion companion = Result.Companion;
                SuperTextStatic superTextStatic = superTextOcrAbility.f13599a;
                superTextStatic.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                obj = Result.m99constructorimpl(superTextStatic.b(new e32(superTextStatic.b, bitmap), z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                n4c.b(r2, new StringBuilder("ocrBitmapSync, fail:"), "SuperTextOcrAbility", null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            xud xud = (xud) obj;
            qi8.g();
            StringBuilder sb = new StringBuilder("ocrBitmapSync engineDetectType = ");
            sb.append(engineDeviceType.name());
            sb.append(",  engineRecognizeType = ");
            sb.append(engineDeviceType2.name());
            sb.append(" cost time = ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            zr2.e(sb, " ms", "SuperTextOcrAbility", null);
            if (xud == null) {
                return null;
            }
            float f = this.$scale;
            int i = this.$imageAreaInPixel;
            o90 o90 = new o90(xud);
            eil.b(o90, f, f);
            o90.a(i);
            return o90;
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ yil $callback;
        final /* synthetic */ float $scale;
        final /* synthetic */ long $startTime;
        final /* synthetic */ oil $superTextImageInfo;
        final /* synthetic */ a $this_run;

        /* compiled from: SuperTextAbility.kt */
        /* renamed from: com.oplus.gallery.business_lib.supertext.a$g$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0669a implements SuperTextStatic.a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ yil f13601a;
            public final /* synthetic */ float b;
            public final /* synthetic */ oil c;
            public final /* synthetic */ a d;
            public final /* synthetic */ long e;

            /* compiled from: SuperTextAbility.kt */
            /* renamed from: com.oplus.gallery.business_lib.supertext.a$g$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0670a extends Lambda implements Function0<Future<Unit>> {
                final /* synthetic */ o90 $aiUnitOcrResultWrap;
                final /* synthetic */ xud $ocrResultWrap;
                final /* synthetic */ oil $superTextImageInfo;
                final /* synthetic */ a $this_run;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0670a(a aVar, oil oil, o90 o90, xud xud) {
                    super(0);
                    this.$this_run = aVar;
                    this.$superTextImageInfo = oil;
                    this.$aiUnitOcrResultWrap = o90;
                    this.$ocrResultWrap = xud;
                }

                /* access modifiers changed from: private */
                public static final Unit invoke$lambda$0(oil oil, o90 o90, xud xud, a aVar, fcb fcb) {
                    Intrinsics.checkNotNullParameter(oil, "$superTextImageInfo");
                    Intrinsics.checkNotNullParameter(o90, "$aiUnitOcrResultWrap");
                    Intrinsics.checkNotNullParameter(xud, "$ocrResultWrap");
                    Intrinsics.checkNotNullParameter(aVar, "$this_run");
                    Intrinsics.checkNotNullParameter(fcb, "it");
                    oil.d = new inb(o90);
                    String str = xud.b;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    oil.e = str;
                    C0667a aVar2 = a.h;
                    oil.l = aVar.d();
                    aVar.n(CollectionsKt.listOf(oil));
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Future<Unit> invoke() {
                    a aVar = this.$this_run;
                    iwh iwh = aVar.f;
                    if (iwh != null) {
                        return iwh.h(new ghl(aVar, this.$superTextImageInfo, this.$aiUnitOcrResultWrap, this.$ocrResultWrap));
                    }
                    return null;
                }
            }

            public C0669a(yil yil, float f, oil oil, a aVar, long j) {
                this.f13601a = yil;
                this.b = f;
                this.c = oil;
                this.d = aVar;
                this.e = j;
            }

            @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
            public final void a(xud xud) {
                Intrinsics.checkNotNullParameter(xud, "ocrResultWrap");
                o90 o90 = new o90(xud);
                float f = this.b;
                eil.b(o90, f, f);
                oil oil = this.c;
                o90.a(oil.k * oil.j);
                this.f13601a.a(o90);
                a aVar = this.d;
                C0670a aVar2 = new C0670a(aVar, oil, o90, xud);
                if (aVar.f == null) {
                    aVar.f = hwh.d(tb5.f10271a, 0, "SuperTextAbility", 1);
                }
                aVar2.invoke();
                kg8.e("SuperTextAbility", "ocrBitmapWithCache, ocr cost time = " + (System.currentTimeMillis() - this.e) + "ms", null);
            }

            @Override // com.oplus.supertext.ostatic.SuperTextStatic.a
            public final void onError(int i) {
                z2c.a("ocrBitmapWithCache, onError, errorCode = ", i, "SuperTextAbility", null);
                this.f13601a.onError(i);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(a aVar, Bitmap bitmap, yil yil, float f, oil oil, long j) {
            super(0);
            this.$this_run = aVar;
            this.$bitmap = bitmap;
            this.$callback = yil;
            this.$scale = f;
            this.$superTextImageInfo = oil;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a aVar = this.$this_run;
            SuperTextOcrAbility superTextOcrAbility = aVar.b;
            if (superTextOcrAbility == null) {
                return null;
            }
            Bitmap bitmap = this.$bitmap;
            SuperTextOcrAbility.EngineDeviceType engineDeviceType = SuperTextOcrAbility.EngineDeviceType.CPU;
            superTextOcrAbility.a(bitmap, engineDeviceType, engineDeviceType, new C0669a(this.$callback, this.$scale, this.$superTextImageInfo, aVar, this.$startTime));
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<oil> $superTextImageInfoList;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(a aVar, List<oil> list) {
            super(0);
            this.this$0 = aVar;
            this.$superTextImageInfoList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Object obj;
            qhl qhl = this.this$0.d;
            if (qhl == null) {
                return null;
            }
            List<oil> list = this.$superTextImageInfoList;
            Intrinsics.checkNotNullParameter(list, "superTextImageInfoList");
            qhl.d(list);
            List<oil> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (oil oil : list2) {
                arrayList.add(oil.f8074a);
            }
            sud.b(arrayList);
            Intrinsics.checkNotNullParameter(list, "insertList");
            if (list.isEmpty()) {
                kg8.K("OcrPagesDBHelper", "bulkInsertImageTextInfo, insetList is empty!", null);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (oil oil2 : list2) {
                    oil2.getClass();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_data", oil2.f8074a);
                    contentValues.put("invalid", Integer.valueOf(oil2.b ? 1 : 0));
                    contentValues.put("is_recycled", Integer.valueOf(oil2.c ? 1 : 0));
                    contentValues.put("content", oil2.e);
                    contentValues.put("model_version", Integer.valueOf(oil2.l));
                    arrayList2.add(contentValues);
                }
                ContentValues[] contentValuesArr = (ContentValues[]) arrayList2.toArray(new ContentValues[0]);
                try {
                    Result.Companion companion = Result.Companion;
                    tg2.a aVar = new tg2.a();
                    aVar.f6623a = 0;
                    aVar.b = 15;
                    aVar.f = new t8d(contentValuesArr, 1);
                    obj = Result.m99constructorimpl(new tg2(aVar).a());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kk.c("bulkInsertImageTextInfo, failed to insert ocr_pages table, Exception is ", r0, "OcrPagesDBHelper", null);
                }
                wy5.a(currentTimeMillis, new StringBuilder("bulkInsertImageTextInfo, cost time: "), "ms", "OcrPagesDBHelper", null);
            }
            qhl.e(list, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ lu2 $newKey;
        final /* synthetic */ lu2 $oldKey;
        final /* synthetic */ Function1<o90, Unit> $transformFuc;
        final /* synthetic */ a this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.o90, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(a aVar, lu2 lu2, lu2 lu22, Function1<? super o90, Unit> function1) {
            super(0);
            this.this$0 = aVar;
            this.$oldKey = lu2;
            this.$newKey = lu22;
            this.$transformFuc = function1;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit invoke() {
            /*
                r6 = this;
                com.oplus.gallery.business_lib.supertext.a r0 = r6.this$0
                com.oplus.aiunit.vision.qhl r0 = r0.d
                r1 = 0
                if (r0 == 0) goto L_0x0065
                com.oplus.aiunit.vision.lu2 r2 = r6.$oldKey
                com.oplus.aiunit.vision.lu2 r3 = r6.$newKey
                kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.o90, kotlin.Unit> r6 = r6.$transformFuc
                java.lang.String r4 = "oldKey"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
                java.lang.String r4 = "newKey"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
                com.oplus.aiunit.vision.o90 r4 = r0.b(r2)
                if (r4 == 0) goto L_0x0053
                com.oplus.aiunit.vision.g5a$c r5 = r0.a()
                if (r5 == 0) goto L_0x0028
                r5.b(r2)
            L_0x0028:
                if (r6 == 0) goto L_0x002d
                r6.invoke(r4)
            L_0x002d:
                com.oplus.aiunit.vision.g5a$c r0 = r0.a()
                if (r0 == 0) goto L_0x0053
                com.oplus.aiunit.vision.inb r2 = new com.oplus.aiunit.vision.inb
                r2.<init>(r4)
                java.lang.String r2 = com.oplus.aiunit.vision.ydb.h(r2)
                java.lang.String r4 = "toJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                java.nio.charset.Charset r4 = kotlin.text.Charsets.UTF_8
                byte[] r2 = r2.getBytes(r4)
                java.lang.String r4 = "getBytes(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                r0.a(r3, r2)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                goto L_0x0054
            L_0x0053:
                r0 = r1
            L_0x0054:
                if (r0 != 0) goto L_0x0063
                if (r6 == 0) goto L_0x005b
                r6.invoke(r1)
            L_0x005b:
                java.lang.String r6 = "SuperTextCacheAbility"
                java.lang.String r0 = "updateOcrResultCache, old result is empty"
                com.oplus.aiunit.vision.kg8.e(r6, r0, r1)
            L_0x0063:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
            L_0x0065:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.supertext.a.i.invoke():kotlin.Unit");
        }
    }

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13600a = context;
    }

    public final Bitmap a(Bitmap bitmap, int[] iArr) {
        if (bitmap == null || iArr == null) {
            return null;
        }
        return (Bitmap) k(new b(this, bitmap, iArr));
    }

    public final boolean b(oil oil, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Boolean bool = (Boolean) m(new d(bitmap, this, oil, System.currentTimeMillis()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Bitmap c(int i2, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return (Bitmap) k(new ahl(this, bitmap, i2));
    }

    public final int d() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final o90 e(oil oil) {
        Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
        long currentTimeMillis = System.currentTimeMillis();
        o90 o90 = (o90) l(new e(this, mu2.e(oil.h, oil.g, oil.i, oil.f8074a), oil));
        xn.c(currentTimeMillis, new StringBuilder("[getOcrResultFromCache] get ocr result from cache cost time:"), "SuperTextAbility", null);
        return o90;
    }

    public final boolean f(m0d m0d) {
        long j;
        boolean z;
        tt7 tt7;
        String str;
        Bitmap bitmap;
        boolean z2;
        String str2;
        boolean z3;
        tt7 tt72;
        Intrinsics.checkNotNullParameter(m0d, "migrateImageInfo");
        long currentTimeMillis = System.currentTimeMillis();
        tt7 tt73 = m0d.f6994a;
        String f2 = tt73.f();
        Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
        boolean n = e65.b(f2, m0d.f, 4).n();
        boolean z4 = false;
        tt7 tt74 = m0d.b;
        if (n) {
            String f3 = tt74.f();
            Intrinsics.checkNotNullExpressionValue(f3, "getAbsolutePath(...)");
            FileExtendedContainerExt.eraseExtensionData$default(this.f13600a, f3, null, 4, null);
            b.c u = com.oplus.gallery.foundation.exif.raw.b.u(f3);
            if (u != null) {
                long j2 = m0d.e;
                if (j2 != -1) {
                    StringBuilder sb = new StringBuilder();
                    String lowerCase = "Oplus_".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb.append(lowerCase);
                    sb.append(j2 & -29818881);
                    u.F = sb.toString();
                    com.oplus.gallery.foundation.exif.raw.b.C(u, f3);
                }
            }
            String f4 = tt73.f();
            Intrinsics.checkNotNullExpressionValue(f4, "getAbsolutePath(...)");
            String f5 = tt74.f();
            Intrinsics.checkNotNullExpressionValue(f5, "getAbsolutePath(...)");
            cjl cjl = new cjl(0);
            zil zil = new zil(cjl);
            zil.f13017a = true;
            e65.b(f4, 0, 6).d(zil);
            cjl cjl2 = new cjl(0);
            zil zil2 = new zil(cjl2);
            mw1 b2 = e65.b(f5, 0, 6);
            if (b2.n()) {
                b2.d(zil2);
                bitmap = cjl2.d;
            } else {
                bitmap = w85.g(f5);
            }
            if (bitmap == null) {
                kg8.e("SuperTextAbility", "createTargetOptions, originalBitmap is null", null);
                zil2 = null;
            } else {
                Bitmap a2 = a(bitmap, dil.b(cjl.c, bitmap.getWidth(), bitmap.getHeight()));
                int i2 = cjl.e;
                if (i2 != 0) {
                    a2 = c(i2, a2);
                    cjl2.e = cjl.e;
                }
                cjl2.f2823a = a2;
                cjl2.d = bitmap;
                float[] fArr = cjl.c;
                Intrinsics.checkNotNullParameter(fArr, "<set-?>");
                cjl2.c = fArr;
            }
            if (zil2 != null) {
                long currentTimeMillis2 = System.currentTimeMillis();
                tt7 tt75 = new tt7(f5);
                b.c u2 = com.oplus.gallery.foundation.exif.raw.b.u(f5);
                cjl cjl3 = zil2.c;
                Bitmap bitmap2 = cjl3.f2823a;
                if (bitmap2 == null || u2 == null) {
                    j = currentTimeMillis;
                    tt72 = tt74;
                } else {
                    tt72 = tt74;
                    byte[] bArr = u2.I;
                    if (bArr != null) {
                        Intrinsics.checkNotNull(bArr);
                        j = currentTimeMillis;
                        Charset charset = StandardCharsets.US_ASCII;
                        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
                        u2.F = StringsKt.trim((CharSequence) new String(bArr, charset)).toString();
                    } else {
                        j = currentTimeMillis;
                    }
                    u2.h = String.valueOf(bitmap2.getWidth());
                    u2.g = String.valueOf(bitmap2.getHeight());
                }
                if (!cjl3.b) {
                    cjl3.a((int) tt75.b.length());
                }
                z2 = false;
                z3 = e65.b(f5, 0, 6).i(null, zil2);
                if (z3) {
                    com.oplus.gallery.foundation.exif.raw.b.C(u2, f5);
                }
                tt7 = tt72;
                str2 = "SuperTextAbility";
                wy5.a(currentTimeMillis2, ddo.a("saveSuperTextDataToFile, isSuccess = ", z3, ", cost time = "), "ms", "SuperTextAbility", null);
                w52.r(cjl3.f2823a);
                w52.r(cjl3.d);
                cjl3.f2823a = null;
                cjl3.d = null;
            } else {
                j = currentTimeMillis;
                tt7 = tt74;
                str2 = "SuperTextAbility";
                z3 = false;
                z2 = false;
            }
            z = z3;
            str = str2;
            z4 = z2;
        } else {
            j = currentTimeMillis;
            tt7 = tt74;
            str = "SuperTextAbility";
            z = false;
        }
        String f6 = tt73.f();
        Intrinsics.checkNotNullExpressionValue(f6, "getAbsolutePath(...)");
        cwb e2 = mu2.e(tt73.r() / 1000, tt73.t(), m0d.c, f6);
        Intrinsics.checkNotNullParameter(e2, "cacheKey");
        Boolean bool = (Boolean) l(new chl(this, e2));
        if (bool != null) {
            z4 = bool.booleanValue();
        }
        if (z4) {
            String f7 = tt73.f();
            Intrinsics.checkNotNullExpressionValue(f7, "getAbsolutePath(...)");
            cwb e3 = mu2.e(tt73.r() / 1000, tt7.t(), m0d.c, f7);
            String f8 = tt73.f();
            Intrinsics.checkNotNullExpressionValue(f8, "getAbsolutePath(...)");
            String f9 = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f9, "getAbsolutePath(...)");
            if (Intrinsics.areEqual(e2, e3)) {
                kg8.e(str, "updateOcrResultCacheWithScale, oldKey equal newKey return", null);
            } else {
                l(new e(this, e2, e3, f9, f8));
            }
        }
        xn.c(j, new StringBuilder("migrateInfoToDestFile, cost time = "), str, null);
        return z;
    }

    @WorkerThread
    public final synchronized o90 g(Bitmap bitmap, float f2, SuperTextOcrAbility.EngineDeviceType engineDeviceType, SuperTextOcrAbility.EngineDeviceType engineDeviceType2, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(engineDeviceType, "engineDetectType");
        Intrinsics.checkNotNullParameter(engineDeviceType2, "engineRecognizeType");
        return (o90) m(new f(this, bitmap, engineDeviceType, engineDeviceType2, z, f2, i2));
    }

    @WorkerThread
    public final o90 h(Bitmap bitmap, oil oil, float f2) {
        o90 o90;
        Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (Reflection.getOrCreateKotlinClass(a.class)) {
            kg8.e("SuperTextAbility", "ocrBitmapSync, do ocr", null);
            if (bitmap != null && !bitmap.isRecycled()) {
                SuperTextOcrAbility.EngineDeviceType engineDeviceType = SuperTextOcrAbility.EngineDeviceType.CPU;
                o90 = g(bitmap, f2, engineDeviceType, engineDeviceType, oil.k * oil.j, true);
                if (o90 == null) {
                    kg8.e("SuperTextAbility", "ocrBitmapSync, no result ", null);
                    return null;
                }
                oil.d = new inb(o90);
                String str = o90.f7944a;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                oil.e = str;
                oil.l = d();
                n(CollectionsKt.listOf(oil));
                kg8.e("SuperTextAbility", "ocrBitmapSync, isEditable = " + o90.c + "ocr cost time = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
                return o90;
            }
            kg8.e("SuperTextAbility", "ocrBitmapSync, bitmap is null or is recycled , ocr with file path", null);
            String str2 = oil.f8074a;
            float f3 = (float) oil.i;
            int i2 = oil.k * oil.j;
            synchronized (this) {
                o90 = (o90) m(new c(this, str2, f3, i2));
            }
            if (o90 == null) {
                kg8.e("SuperTextAbility", "ocrBitmapSync, no result", null);
                return null;
            }
            oil.d = new inb(o90);
            String str = o90.f7944a;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            oil.e = str;
            oil.l = d();
            n(CollectionsKt.listOf(oil));
            kg8.e("SuperTextAbility", "ocrBitmapSync, isEditable = " + o90.c + "ocr cost time = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
            return o90;
        }
    }

    public final void i(Bitmap bitmap, oil oil, float f2, yil yil) {
        Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
        Intrinsics.checkNotNullParameter(yil, Constants.METHOD_CALLBACK);
        long currentTimeMillis = System.currentTimeMillis();
        o90 e2 = e(oil);
        if (e2 != null) {
            kg8.e("SuperTextAbility", "ocrBitmapWithCache, get cache cost = " + (System.currentTimeMillis() - currentTimeMillis) + "ms", null);
            yil.a(e2);
        } else if (bitmap == null || bitmap.isRecycled()) {
            synchronized (this) {
                Intrinsics.checkNotNullParameter(oil, "superTextImageInfo");
                Intrinsics.checkNotNullParameter(yil, Constants.METHOD_CALLBACK);
                long currentTimeMillis2 = System.currentTimeMillis();
                o90 e3 = e(oil);
                if (e3 != null) {
                    yil.a(e3);
                    kg8.e("SuperTextAbility", "ocrPathWithCache, get cache cost = " + (System.currentTimeMillis() - currentTimeMillis2) + "ms", null);
                } else {
                    Unit unit = (Unit) m(new d(this, oil, yil, currentTimeMillis2));
                }
            }
            kg8.K("SuperTextAbility", "ocrBitmapWithCache , bitmap is null or is recycled! ocr with path", null);
        } else {
            Unit unit2 = (Unit) m(new g(this, bitmap, yil, f2, oil, currentTimeMillis));
        }
    }

    public final void j() {
        DocDetector docDetector;
        kg8.e("SuperTextAbility", "release", null);
        whl whl = this.e;
        if (whl != null) {
            whl.f11701a.close();
        }
        SuperTextOcrAbility superTextOcrAbility = this.b;
        if (superTextOcrAbility != null) {
            kg8.e("SuperTextOcrAbility", "close: ", null);
            qi8.d("SuperTextOcrAbility.engine.release");
            SuperTextStatic superTextStatic = superTextOcrAbility.f13599a;
            superTextStatic.getClass();
            try {
                c0c.c("SuperTextStatic", "static release state=" + superTextStatic.k + " isDestroyAiUnitConnection=false");
                if (!superTextStatic.k) {
                    superTextStatic.k = true;
                    c0c.a("SuperTextStatic", "release ");
                    superTextStatic.h.removeCallbacksAndMessages(null);
                    Handler handler = superTextStatic.g;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    if (ibn.a(superTextStatic.f16027a)) {
                        Handler handler2 = superTextStatic.g;
                        if (handler2 != null) {
                            handler2.post(new kf8(superTextStatic, 9));
                        }
                    } else {
                        ((OcrServiceApi) ((ftd) superTextStatic.e.getValue()).b.getValue()).shutdown();
                    }
                    superTextStatic.f.quitSafely();
                    superTextStatic.g = null;
                }
            } catch (Exception e2) {
                c0c.b("SuperTextStatic", "release, " + e2.getMessage());
            }
            qi8.g();
        }
        lhl lhl = this.c;
        if (!(lhl == null || !lhl.c || (docDetector = lhl.b) == null)) {
            docDetector.xnnReleaseGLSource();
        }
        iwh iwh = this.f;
        if (iwh != null) {
            iwh.k();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c7 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00bd A[EDGE_INSN: B:48:0x00bd->B:40:0x00bd ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> T k(kotlin.jvm.functions.Function0<? extends T> r11) {
        /*
            r10 = this;
            com.oplus.aiunit.vision.lhl r0 = r10.c
            if (r0 != 0) goto L_0x00c8
            com.oplus.aiunit.vision.lhl r0 = new com.oplus.aiunit.vision.lhl
            android.content.Context r1 = r10.f13600a
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.<init>(r1)
            com.youtu.ocr.ximage.DocDetector r1 = com.youtu.ocr.ximage.DocDetector.f16338a
            android.content.Context r1 = r0.f6775a
            java.lang.String r2 = "doc_license.lic"
            byte[] r3 = com.oplus.aiunit.vision.w52.p(r1, r2)
            com.oplus.aiunit.vision.k71 r4 = com.oplus.aiunit.vision.k71.f()
            r4.getClass()
            android.content.res.AssetManager r4 = r1.getAssets()
            com.oplus.gallery.business_lib.model.data.config.IniEditor r4 = com.oplus.aiunit.vision.k71.g(r4)
            r5 = 0
            if (r4 != 0) goto L_0x0031
            goto L_0x0040
        L_0x0031:
            java.lang.String r6 = "EncodeSecret"
            java.lang.String r2 = r4.a(r6, r2)
            if (r2 == 0) goto L_0x0040
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r2 = r2.getBytes(r4)
            goto L_0x0041
        L_0x0040:
            r2 = r5
        L_0x0041:
            r4 = 1
            java.lang.String r6 = "SuperTextAdjustAbility"
            r7 = 0
            if (r2 != 0) goto L_0x004d
            java.lang.String r2 = "getSecret, can't get encodeSecret from assets"
            com.oplus.aiunit.vision.kg8.o(r6, r2, r5)
            goto L_0x0069
        L_0x004d:
            byte[] r2 = com.oplus.decoder.CommonCodec.decodeByteArray(r2)
            if (r2 == 0) goto L_0x0069
            int r8 = r2.length
            if (r8 != 0) goto L_0x0058
            r8 = r4
            goto L_0x0059
        L_0x0058:
            r8 = r7
        L_0x0059:
            r8 = r8 ^ r4
            if (r8 == 0) goto L_0x0069
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r9 = "UTF_8"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            java.lang.String r9 = new java.lang.String
            r9.<init>(r2, r8)
            goto L_0x006a
        L_0x0069:
            r9 = r5
        L_0x006a:
            if (r3 == 0) goto L_0x00c0
            if (r9 != 0) goto L_0x006f
            goto L_0x00c0
        L_0x006f:
            java.util.Base64$Encoder r2 = java.util.Base64.getEncoder()
            java.lang.String r2 = r2.encodeToString(r3)
            com.tencent.youtu.ximage.YTCommonInterface.a(r2, r9)
            com.youtu.ocr.ximage.DocDetector r2 = com.youtu.ocr.ximage.DocDetector.f16338a
            r0.b = r2
            r3 = r5
            r2 = r7
        L_0x0080:
            r8 = 3
            if (r2 > r8) goto L_0x00bd
            if (r3 != 0) goto L_0x008b
            java.lang.String r3 = "DocDetectV15.xbin"
            byte[] r3 = com.oplus.aiunit.vision.w52.p(r1, r3)
        L_0x008b:
            if (r3 == 0) goto L_0x00a0
            com.youtu.ocr.ximage.DocDetector r8 = r0.b
            if (r8 == 0) goto L_0x0096
            boolean r8 = r8.xnnInitedByByteGPU(r3, r5)
            goto L_0x009c
        L_0x0096:
            java.lang.String r8 = "can't get model"
            com.oplus.aiunit.vision.kg8.K(r6, r8, r5)
            r8 = r7
        L_0x009c:
            if (r8 == 0) goto L_0x00a0
            r8 = r4
            goto L_0x00a1
        L_0x00a0:
            r8 = r7
        L_0x00a1:
            r0.c = r8
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "tryInit, hasInit = "
            r8.<init>(r9)
            boolean r9 = r0.c
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.oplus.aiunit.vision.kg8.e(r6, r8, r5)
            int r2 = r2 + 1
            boolean r8 = r0.c
            if (r8 == 0) goto L_0x0080
        L_0x00bd:
            boolean r7 = r0.c
            goto L_0x00c2
        L_0x00c0:
            r0.c = r7
        L_0x00c2:
            if (r7 == 0) goto L_0x00c7
            r10.c = r0
            goto L_0x00c8
        L_0x00c7:
            return r5
        L_0x00c8:
            java.lang.Object r10 = r11.invoke()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.supertext.a.k(kotlin.jvm.functions.Function0):java.lang.Object");
    }

    public final <T> T l(Function0<? extends T> function0) {
        if (this.d == null) {
            Context applicationContext = this.f13600a.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.d = new qhl(applicationContext);
        }
        return (T) function0.invoke();
    }

    public final <T> T m(Function0<? extends T> function0) {
        if (this.b == null) {
            this.b = new SuperTextOcrAbility(this.f13600a);
        }
        return (T) function0.invoke();
    }

    public final void n(List<oil> list) {
        Intrinsics.checkNotNullParameter(list, "superTextImageInfoList");
        if (!list.isEmpty()) {
            l(new h(this, list));
        }
    }

    public final void o(lu2 lu2, lu2 lu22, Function1<? super o90, Unit> function1) {
        Intrinsics.checkNotNullParameter(lu2, "oldKey");
        Intrinsics.checkNotNullParameter(lu22, "newKey");
        if (!Intrinsics.areEqual(lu2, lu22) || function1 != null) {
            l(new i(this, lu2, lu22, function1));
        } else {
            kg8.e("SuperTextAbility", "updateOcrResultCache, oldKey equal newKey and no transformation return", null);
        }
    }
}
