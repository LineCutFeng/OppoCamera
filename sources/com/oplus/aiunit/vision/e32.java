package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.result.ocr.OCRItem;
import com.oplus.aiunit.vision.result.ocr.OCRResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapCompressor.kt */
@SourceDebugExtension({"SMAP\nBitmapCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapCompressor.kt\ncom/oplus/supertext/core/compressor/BitmapCompressor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,120:1\n1#2:121\n13309#3:122\n13434#3,3:123\n13434#3,3:126\n13434#3,3:129\n13374#3,2:132\n13434#3,3:134\n13376#3:137\n13374#3,2:138\n13434#3,3:140\n13376#3:143\n13310#3:144\n*S KotlinDebug\n*F\n+ 1 BitmapCompressor.kt\ncom/oplus/supertext/core/compressor/BitmapCompressor\n*L\n98#1:122\n99#1:123,3\n102#1:126,3\n105#1:129,3\n108#1:132,2\n109#1:134,3\n108#1:137\n113#1:138,2\n114#1:140,3\n113#1:143\n98#1:144\n*E\n"})
/* loaded from: classes5.dex */
public final class e32 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f3524a;
    public final String b;
    public float c;
    public final float d;
    public Bitmap e;
    public final float f;

    /* JADX WARNING: Removed duplicated region for block: B:12:0x006f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e32(android.content.Context r5, java.lang.String r6, float r7, boolean r8) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r1 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            r4.<init>()
            r2 = 1065353216(0x3f800000, float:1.0)
            r4.c = r2
            r4.d = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "start load bitmap file: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r3 = " ,angle: "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "SuperText.BitmapCompressor"
            com.oplus.aiunit.vision.c0c.c(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L_0x003d
            goto L_0x005e
        L_0x003d:
            java.lang.String r0 = "content"
            boolean r0 = kotlin.text.StringsKt.K(r6, r0)
            if (r0 == 0) goto L_0x0053
            android.net.Uri r6 = android.net.Uri.parse(r6)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            kotlin.Pair r5 = com.oplus.aiunit.vision.f52.a(r5, r6)
            goto L_0x006d
        L_0x0053:
            java.io.File r0 = new java.io.File
            r0.<init>(r6)
            boolean r6 = r0.exists()
            if (r6 != 0) goto L_0x0060
        L_0x005e:
            r5 = r1
            goto L_0x006d
        L_0x0060:
            android.net.Uri r6 = android.net.Uri.fromFile(r0)
            java.lang.String r0 = "fromFile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            kotlin.Pair r5 = com.oplus.aiunit.vision.f52.a(r5, r6)
        L_0x006d:
            if (r5 == 0) goto L_0x0083
            java.lang.Object r6 = r5.getFirst()
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            r4.f3524a = r6
            java.lang.Object r5 = r5.getSecond()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r4.d = r5
        L_0x0083:
            r4.f = r7
            r4.b = r1
            java.lang.String r5 = "finished load bitmap file"
            com.oplus.aiunit.vision.c0c.c(r3, r5)
            r4.a(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e32.<init>(android.content.Context, java.lang.String, float, boolean):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r11) {
        /*
            r10 = this;
            java.lang.String r0 = "SuperText.BitmapCompressor"
            android.graphics.Bitmap r1 = r10.f3524a
            if (r11 != 0) goto L_0x000e
            r10.e = r1
            java.lang.String r10 = " bitmap compress is not enable"
            com.oplus.aiunit.vision.c0c.c(r0, r10)
            return
        L_0x000e:
            if (r1 == 0) goto L_0x00c7
            int r4 = r1.getWidth()
            int r5 = r1.getHeight()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "before compress bitmap size("
            r11.<init>(r2)
            r11.append(r4)
            r8 = 44
            r11.append(r8)
            r11.append(r5)
            java.lang.String r2 = "), read file scaleSize("
            r11.append(r2)
            float r2 = r10.d
            r11.append(r2)
            r9 = 41
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            com.oplus.aiunit.vision.c0c.c(r0, r11)
            float r11 = (float) r4
            r2 = 1149763584(0x44880000, float:1088.0)
            int r3 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x004b
            float r2 = r2 / r11
            r10.c = r2
            goto L_0x0055
        L_0x004b:
            float r11 = (float) r5
            r2 = 1156579328(0x44f00000, float:1920.0)
            int r3 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0055
            float r2 = r2 / r11
            r10.c = r2
        L_0x0055:
            float r11 = r10.c
            r2 = 1065353216(0x3f800000, float:1.0)
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r3 = 1
            r6 = 0
            if (r11 != 0) goto L_0x0061
            r11 = r3
            goto L_0x0062
        L_0x0061:
            r11 = r6
        L_0x0062:
            float r7 = r10.f
            if (r11 == 0) goto L_0x0072
            r11 = 0
            int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r11 != 0) goto L_0x006c
            goto L_0x006d
        L_0x006c:
            r3 = r6
        L_0x006d:
            if (r3 == 0) goto L_0x0072
            r10.c = r2
            goto L_0x0086
        L_0x0072:
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            float r11 = r10.c
            r6.setScale(r11, r11)
            r6.postRotate(r7)
            r2 = 0
            r3 = 0
            r7 = 1
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r2, r3, r4, r5, r6, r7)
        L_0x0086:
            r10.e = r1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "after compressed bitmap size("
            r11.<init>(r1)
            android.graphics.Bitmap r1 = r10.e
            r2 = 0
            if (r1 == 0) goto L_0x009d
            int r1 = r1.getWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L_0x009e
        L_0x009d:
            r1 = r2
        L_0x009e:
            r11.append(r1)
            r11.append(r8)
            android.graphics.Bitmap r1 = r10.e
            if (r1 == 0) goto L_0x00b0
            int r1 = r1.getHeight()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
        L_0x00b0:
            r11.append(r2)
            java.lang.String r1 = "), compress scaleSize("
            r11.append(r1)
            float r10 = r10.c
            r11.append(r10)
            r11.append(r9)
            java.lang.String r10 = r11.toString()
            com.oplus.aiunit.vision.c0c.c(r0, r10)
        L_0x00c7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e32.a(boolean):void");
    }

    public final void b(xud xud) {
        OCRItem[] oCRItemArr;
        double[][] dArr;
        double[][] dArr2;
        double[] dArr3;
        double[] dArr4;
        double[] dArr5;
        Intrinsics.checkNotNullParameter(xud, "ocrResult");
        float f = 1.0f / (this.c * this.d);
        c0c.c("SuperText.BitmapCompressor", "revert scale ocr result size:(" + f + ')');
        OCRResult oCRResult = xud.f12276a;
        if (oCRResult != null && (oCRItemArr = oCRResult.items) != null) {
            int length = oCRItemArr.length;
            int i = 0;
            while (i < length) {
                OCRItem oCRItem = oCRItemArr[i];
                if (!(oCRItem == null || (dArr5 = oCRItem.probabilities) == null)) {
                    Intrinsics.checkNotNull(dArr5);
                    int length2 = dArr5.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < length2) {
                        oCRItem.probabilities[i3] = dArr5[i2] * ((double) f);
                        i2++;
                        i3++;
                    }
                }
                if (!(oCRItem == null || (dArr4 = oCRItem.polygon) == null)) {
                    Intrinsics.checkNotNull(dArr4);
                    int length3 = dArr4.length;
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < length3) {
                        oCRItem.polygon[i5] = dArr4[i4] * ((double) f);
                        i4++;
                        i5++;
                    }
                }
                if (!(oCRItem == null || (dArr3 = oCRItem.rect) == null)) {
                    Intrinsics.checkNotNull(dArr3);
                    int length4 = dArr3.length;
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < length4) {
                        oCRItem.rect[i7] = dArr3[i6] * ((double) f);
                        i6++;
                        i7++;
                    }
                }
                if (!(oCRItem == null || (dArr2 = oCRItem.charBoxes) == null)) {
                    Intrinsics.checkNotNull(dArr2);
                    int length5 = dArr2.length;
                    int i8 = 0;
                    int i9 = 0;
                    while (i8 < length5) {
                        double[] dArr6 = dArr2[i8];
                        int i10 = i9 + 1;
                        if (dArr6 != null) {
                            Intrinsics.checkNotNull(dArr6);
                            int length6 = dArr6.length;
                            int i11 = 0;
                            int i12 = 0;
                            while (i11 < length6) {
                                oCRItem.charBoxes[i9][i12] = dArr6[i11] * ((double) f);
                                i11++;
                                oCRItemArr = oCRItemArr;
                                i12++;
                                length = length;
                            }
                        }
                        i8++;
                        oCRItemArr = oCRItemArr;
                        i9 = i10;
                        length = length;
                    }
                }
                if (!(oCRItem == null || (dArr = oCRItem.charBoxesRect) == null)) {
                    Intrinsics.checkNotNull(dArr);
                    int length7 = dArr.length;
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < length7) {
                        double[] dArr7 = dArr[i13];
                        int i15 = i14 + 1;
                        if (dArr7 != null) {
                            Intrinsics.checkNotNull(dArr7);
                            int length8 = dArr7.length;
                            int i16 = 0;
                            int i17 = 0;
                            while (i16 < length8) {
                                oCRItem.charBoxesRect[i14][i17] = dArr7[i16] * ((double) f);
                                i16++;
                                i17++;
                                dArr = dArr;
                                length7 = length7;
                            }
                        }
                        i13++;
                        i14 = i15;
                        dArr = dArr;
                        length7 = length7;
                    }
                }
                i++;
                oCRItemArr = oCRItemArr;
                length = length;
            }
        }
    }

    public e32(boolean z, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.c = 1.0f;
        this.d = 1.0f;
        c0c.c("SuperText.BitmapCompressor", "bitmap size(" + bitmap.getWidth() + ", " + bitmap.getHeight() + ')');
        this.f3524a = bitmap;
        this.b = null;
        a(z);
    }
}
