package com.oplus.gallery.foundation.cvimageprocess.autocrop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.cv.imageapi.crop.CvCrop;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.vp1;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AutoCropImpl.kt */
@SourceDebugExtension({"SMAP\nAutoCropImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCropImpl.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/AutoCropImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,318:1\n1#2:319\n1#2:330\n1#2:345\n11383#3,9:320\n13309#3:329\n13310#3:331\n11392#3:332\n11383#3,9:335\n13309#3:344\n13310#3:346\n11392#3:347\n11065#3:350\n11400#3,3:351\n37#4,2:333\n37#4,2:348\n*S KotlinDebug\n*F\n+ 1 AutoCropImpl.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/AutoCropImpl\n*L\n129#1:330\n209#1:345\n129#1:320,9\n129#1:329\n129#1:331\n129#1:332\n209#1:335,9\n209#1:344\n209#1:346\n209#1:347\n253#1:350\n253#1:351,3\n133#1:333,2\n213#1:348,2\n*E\n"})
/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final CvCrop f13969a = new CvCrop();
    public boolean b;

    /* compiled from: AutoCropImpl.kt */
    @SourceDebugExtension({"SMAP\nAutoCropImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoCropImpl.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/AutoCropImpl$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,318:1\n13374#2,3:319\n*S KotlinDebug\n*F\n+ 1 AutoCropImpl.kt\ncom/oplus/gallery/foundation/cvimageprocess/autocrop/AutoCropImpl$Companion\n*L\n310#1:319,3\n*E\n"})
    /* renamed from: com.oplus.gallery.foundation.cvimageprocess.autocrop.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0762a {
        public static final String a(CropRatio[] cropRatioArr, Rect[] rectArr) {
            Rect rect;
            float f;
            StringBuilder sb = new StringBuilder("inRatio|outRatio|outRect:");
            int length = cropRatioArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                CropRatio cropRatio = cropRatioArr[i];
                int i3 = i2 + 1;
                if (rectArr == null || (rect = (Rect) ArraysKt.getOrNull(rectArr, i2)) == null) {
                    rect = new Rect();
                }
                if (rect.height() > 0) {
                    f = ((float) rect.width()) / ((float) rect.height());
                } else {
                    f = -1.0f;
                }
                sb.append(" [" + cropRatio.getAspectRatio() + '|' + f + '|' + rect + ']');
                i++;
                i2 = i3;
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return sb2;
        }
    }

    /* compiled from: AutoCropImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $bitmapHeight;
        final /* synthetic */ int $bitmapWidth;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2) {
            super(0);
            this.$bitmapWidth = i;
            this.$bitmapHeight = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("getOptimalCropRect. Width#");
            sb.append(this.$bitmapWidth);
            sb.append(" or height#");
            return cic.a(sb, this.$bitmapHeight, " is 0. Skip.");
        }
    }

    /* compiled from: AutoCropImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $bitmapHeight;
        final /* synthetic */ int $bitmapWidth;
        final /* synthetic */ Rect $ratio1x1Rect;
        final /* synthetic */ Rect $result;
        final /* synthetic */ CropRatio $targetRatio;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, int i2, CropRatio cropRatio, Rect rect, Rect rect2) {
            super(0);
            this.$bitmapWidth = i;
            this.$bitmapHeight = i2;
            this.$targetRatio = cropRatio;
            this.$ratio1x1Rect = rect;
            this.$result = rect2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getOptimalCropRect. Reverse cropping has occurred! wh=" + this.$bitmapWidth + 'x' + this.$bitmapHeight + ", targetRatio=" + this.$targetRatio.getTypeName() + ", ratio1x1Rect=" + this.$ratio1x1Rect + ", result=" + this.$result;
        }
    }

    /* compiled from: AutoCropImpl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getOptimalCropRect. Can't get 1x1 cropRect when reverse cropping occurred. Skip.";
        }
    }

    /* compiled from: AutoCropImpl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ a $this_runCatching;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(a aVar) {
            super(0);
            this.$this_runCatching = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initIfNeed version:" + this.$this_runCatching.f13969a.getVersion();
        }
    }

    /* compiled from: AutoCropImpl.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.IntRef intRef) {
            super(0);
            this.$resultCode = intRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initIfNeed, failed! resultCode=" + this.$resultCode.element;
        }
    }

    static {
        new C0762a();
    }

    public static void a(Context context, String str) {
        tt7 tt7 = new tt7(context.getFilesDir().getAbsolutePath(), str);
        if (tt7.e()) {
            tt7.d();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004e A[Catch: all -> 0x005c, LOOP:0: B:9:0x0041->B:15:0x004e, LOOP_END, TryCatch #2 {all -> 0x005c, blocks: (B:8:0x003d, B:10:0x0043, B:15:0x004e, B:16:0x0052), top: B:38:0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0076 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #1 {all -> 0x00a5, blocks: (B:22:0x0066, B:23:0x0070, B:25:0x0076), top: B:36:0x0066 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0052 A[EDGE_INSN: B:42:0x0052->B:16:0x0052 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String f(android.content.Context r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "crop"
            com.oplus.aiunit.vision.tt7 r1 = new com.oplus.aiunit.vision.tt7
            java.io.File r2 = r10.getFilesDir()
            java.lang.String r2 = r2.getAbsolutePath()
            r1.<init>(r2, r11)
            boolean r2 = r1.e()
            if (r2 != 0) goto L_0x00b0
            r2 = 2
            r3 = 0
            r4 = 1
            r5 = 0
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x0062
            android.content.res.AssetManager r10 = r10.getAssets()     // Catch: all -> 0x0062
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0062
            r6.<init>(r0)     // Catch: all -> 0x0062
            java.lang.String r0 = com.oplus.aiunit.vision.tt7.c     // Catch: all -> 0x0062
            r6.append(r0)     // Catch: all -> 0x0062
            r6.append(r11)     // Catch: all -> 0x0062
            java.lang.String r0 = r6.toString()     // Catch: all -> 0x0062
            java.io.InputStream r10 = r10.open(r0)     // Catch: all -> 0x0062
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: all -> 0x005e
            java.io.File r6 = r1.b     // Catch: all -> 0x005e
            r0.<init>(r6)     // Catch: all -> 0x005e
            r6 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r6]     // Catch: all -> 0x005c
            r7 = -1
            r8 = r7
        L_0x0041:
            if (r10 == 0) goto L_0x004b
            int r8 = r10.read(r6)     // Catch: all -> 0x005c
            if (r8 != r7) goto L_0x004b
            r9 = r4
            goto L_0x004c
        L_0x004b:
            r9 = r5
        L_0x004c:
            if (r9 != 0) goto L_0x0052
            r0.write(r6, r5, r8)     // Catch: all -> 0x005c
            goto L_0x0041
        L_0x0052:
            r0.flush()     // Catch: all -> 0x005c
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005c
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x005c
            goto L_0x0070
        L_0x005c:
            r6 = move-exception
            goto L_0x0066
        L_0x005e:
            r0 = move-exception
            r6 = r0
            r0 = r3
            goto L_0x0066
        L_0x0062:
            r10 = move-exception
            r6 = r10
            r10 = r3
            r0 = r10
        L_0x0066:
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch: all -> 0x00a5
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)     // Catch: all -> 0x00a5
            java.lang.Object r6 = kotlin.Result.m99constructorimpl(r6)     // Catch: all -> 0x00a5
        L_0x0070:
            java.lang.Throwable r6 = kotlin.Result.m102exceptionOrNullimpl(r6)     // Catch: all -> 0x00a5
            if (r6 == 0) goto L_0x009b
            java.lang.String r1 = "AutoCropImpl"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x00a5
            r7.<init>()     // Catch: all -> 0x00a5
            java.lang.String r8 = "loadModel "
            r7.append(r8)     // Catch: all -> 0x00a5
            r7.append(r11)     // Catch: all -> 0x00a5
            java.lang.String r11 = " fail, error"
            r7.append(r11)     // Catch: all -> 0x00a5
            java.lang.String r11 = r7.toString()     // Catch: all -> 0x00a5
            com.oplus.aiunit.vision.kg8.o(r1, r11, r6)     // Catch: all -> 0x00a5
            java.io.Closeable[] r11 = new java.io.Closeable[r2]
            r11[r5] = r10
            r11[r4] = r0
            com.oplus.aiunit.vision.yfa.c(r11)
            return r3
        L_0x009b:
            java.io.Closeable[] r11 = new java.io.Closeable[r2]
            r11[r5] = r10
            r11[r4] = r0
            com.oplus.aiunit.vision.yfa.c(r11)
            goto L_0x00b0
        L_0x00a5:
            r11 = move-exception
            java.io.Closeable[] r1 = new java.io.Closeable[r2]
            r1[r5] = r10
            r1[r4] = r0
            com.oplus.aiunit.vision.yfa.c(r1)
            throw r11
        L_0x00b0:
            java.lang.String r10 = r1.f()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.cvimageprocess.autocrop.a.f(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Rect b(byte[] r17, int r18, int r19, com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio r20, android.graphics.Rect[] r21) {
        /*
            r16 = this;
            r0 = r16
            com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio[] r5 = new com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio[]{r20}
            boolean r1 = r0.b
            r7 = 0
            r8 = 0
            java.lang.String r9 = "AutoCropImpl"
            if (r1 != 0) goto L_0x0014
            java.lang.String r0 = "getCropRectArrayInternal, init failed! return null"
            com.oplus.aiunit.vision.kg8.o(r9, r0, r8)
            goto L_0x005f
        L_0x0014:
            long r1 = java.lang.System.currentTimeMillis()
            com.cv.imageapi.crop.CvCrop r10 = r0.f13969a
            java.util.ArrayList r0 = new java.util.ArrayList
            r3 = 1
            r0.<init>(r3)
            r4 = r5[r7]
            float r4 = r4.getAspectRatio()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r0.add(r4)
            float[] r14 = kotlin.collections.CollectionsKt.toFloatArray(r0)
            r11 = r17
            r12 = r18
            r13 = r19
            r15 = r21
            android.graphics.Rect[] r10 = r10.getCropRegions(r11, r12, r13, r14, r15)
            r11 = 2
            if (r10 == 0) goto L_0x0053
            int r0 = r10.length
            if (r0 == r3) goto L_0x0044
            goto L_0x0053
        L_0x0044:
            com.oplus.gallery.foundation.cvimageprocess.autocrop.c r12 = new com.oplus.gallery.foundation.cvimageprocess.autocrop.c
            r0 = r12
            r3 = r18
            r4 = r19
            r6 = r10
            r0.<init>(r1, r3, r4, r5, r6)
            com.oplus.aiunit.vision.kg8.i(r9, r12, r11)
            goto L_0x0060
        L_0x0053:
            com.oplus.gallery.foundation.cvimageprocess.autocrop.b r0 = new com.oplus.gallery.foundation.cvimageprocess.autocrop.b
            r1 = r18
            r2 = r19
            r0.<init>(r1, r2, r5, r10)
            com.oplus.aiunit.vision.kg8.u(r9, r8, r0, r11)
        L_0x005f:
            r10 = r8
        L_0x0060:
            if (r10 == 0) goto L_0x0069
            java.lang.Object r0 = kotlin.collections.ArraysKt.getOrNull(r10, r7)
            r8 = r0
            android.graphics.Rect r8 = (android.graphics.Rect) r8
        L_0x0069:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.cvimageprocess.autocrop.a.b(byte[], int, int, com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio, android.graphics.Rect[]):android.graphics.Rect");
    }

    public final Rect[] c(Bitmap bitmap, CropRatio[] cropRatioArr, Map<CropRatio, Rect> map, Rect[] rectArr) {
        Rect[] rectArr2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(cropRatioArr, "types");
        Intrinsics.checkNotNullParameter(map, "existCropRects");
        try {
            Result.Companion companion = Result.Companion;
            byte[] t = a42.t(bitmap);
            Map<CropRatio, Rect> mutableMap = MapsKt.toMutableMap(map);
            synchronized (this) {
                ArrayList arrayList = new ArrayList();
                for (CropRatio cropRatio : cropRatioArr) {
                    Rect d2 = d(t, bitmap.getWidth(), bitmap.getHeight(), cropRatio, mutableMap, rectArr);
                    if (d2 != null) {
                        mutableMap.put(cropRatio, d2);
                    } else {
                        d2 = null;
                    }
                    if (d2 != null) {
                        arrayList.add(d2);
                    }
                }
                rectArr2 = (Rect[]) arrayList.toArray(new Rect[0]);
            }
            return rectArr2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 == null) {
                return null;
            }
            kg8.o("AutoCropImpl", "getCropRects. Failed!", c2);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x003a, code lost:
        if (com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio.b.c(r1, r4) != false) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Rect d(byte[] r21, int r22, int r23, com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio r24, java.util.Map<com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio, android.graphics.Rect> r25, android.graphics.Rect[] r26) {
        /*
        // Method dump skipped, instructions count: 502
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.cvimageprocess.autocrop.a.d(byte[], int, int, com.oplus.gallery.foundation.cvimageprocess.autocrop.CropRatio, java.util.Map, android.graphics.Rect[]):android.graphics.Rect");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.content.Context r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "crop_backbone.opnn"
            java.lang.String r0 = f(r10, r0)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.lang.String r2 = "dest.opnn"
            java.lang.String r2 = f(r10, r2)
            if (r2 != 0) goto L_0x0013
            return r1
        L_0x0013:
            java.lang.String r3 = "crop_task.opnn"
            java.lang.String r3 = f(r10, r3)
            if (r3 != 0) goto L_0x001c
            return r1
        L_0x001c:
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef
            r4.<init>()
            r5 = -1
            r4.element = r5
            r5 = 3
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x007a
            monitor-enter(r9)     // Catch: all -> 0x007a
            boolean r6 = com.oplus.aiunit.vision.bi8.f2380a     // Catch: all -> 0x0075
            if (r6 == 0) goto L_0x0039
            kotlin.Lazy r6 = com.oplus.aiunit.vision.ci8.S     // Catch: all -> 0x0075
            java.lang.Object r6 = r6.getValue()     // Catch: all -> 0x0075
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: all -> 0x0075
            boolean r6 = r6.booleanValue()     // Catch: all -> 0x0075
            goto L_0x003a
        L_0x0039:
            r6 = r1
        L_0x003a:
            if (r6 == 0) goto L_0x004c
            com.cv.imageapi.crop.CvCrop r6 = r9.f13969a     // Catch: all -> 0x0075
            r6.setDebug()     // Catch: all -> 0x0075
            java.lang.String r6 = "AutoCropImpl"
            com.oplus.gallery.foundation.cvimageprocess.autocrop.a$e r7 = new com.oplus.gallery.foundation.cvimageprocess.autocrop.a$e     // Catch: all -> 0x0075
            r7.<init>(r9)     // Catch: all -> 0x0075
            r8 = 5
            com.oplus.aiunit.vision.kg8.c(r6, r8, r7)     // Catch: all -> 0x0075
        L_0x004c:
            com.cv.imageapi.crop.CvCrop r6 = r9.f13969a     // Catch: all -> 0x0075
            int r0 = r6.init(r0, r3, r2)     // Catch: all -> 0x0075
            r4.element = r0     // Catch: all -> 0x0075
            if (r0 != 0) goto L_0x0058
            r0 = 1
            goto L_0x0059
        L_0x0058:
            r0 = r1
        L_0x0059:
            r9.b = r0     // Catch: all -> 0x0073
            if (r0 != 0) goto L_0x0069
            java.lang.String r2 = "AutoCropImpl"
            com.oplus.gallery.foundation.cvimageprocess.autocrop.a$f r3 = new com.oplus.gallery.foundation.cvimageprocess.autocrop.a$f     // Catch: all -> 0x0073
            r3.<init>(r4)     // Catch: all -> 0x0073
            r4 = 4
            r6 = 0
            com.oplus.aiunit.vision.kg8.s(r2, r5, r6, r3, r4)     // Catch: all -> 0x0073
        L_0x0069:
            monitor-exit(r9)     // Catch: all -> 0x0071
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0071
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x0071
            goto L_0x0087
        L_0x0071:
            r2 = move-exception
            goto L_0x007d
        L_0x0073:
            r2 = move-exception
            goto L_0x0078
        L_0x0075:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L_0x0078:
            monitor-exit(r9)     // Catch: all -> 0x0071
            throw r2     // Catch: all -> 0x0071
        L_0x007a:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L_0x007d:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x0087:
            java.lang.Throwable r2 = kotlin.Result.m102exceptionOrNullimpl(r2)
            if (r2 == 0) goto L_0x00ba
            java.lang.String r3 = "AutoCropImpl"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "initIfNeed isNeedRetry:"
            r4.<init>(r6)
            r4.append(r11)
            java.lang.String r6 = " error:"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            com.oplus.aiunit.vision.kg8.l(r3, r5, r4, r2)
            if (r11 == 0) goto L_0x00ba
            java.lang.String r11 = "crop_backbone.opnn"
            a(r10, r11)
            java.lang.String r11 = "dest.opnn"
            a(r10, r11)
            java.lang.String r11 = "crop_task.opnn"
            a(r10, r11)
            boolean r0 = r9.e(r10, r1)
        L_0x00ba:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.cvimageprocess.autocrop.a.e(android.content.Context, boolean):boolean");
    }

    public final void g() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            synchronized (this) {
                this.f13969a.release();
                this.b = false;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("AutoCropImpl", "releaseSdk error:", r2);
        }
    }
}
