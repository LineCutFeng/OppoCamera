package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import com.ocs.ipu.watermark.R$color;
import com.ocs.ipu.watermark.R$dimen;
import com.oplus.aiunit.vision.gon;
import com.oplus.ocs.ipu.watermark.beans.HasselbladXpanCropRegion;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Supplier;

/* compiled from: HSNormalWatermarkCreator.java */
/* loaded from: classes11.dex */
public final class ym9 extends ny1 {
    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @NonNull
    public static WatermarkBitmapHold c(Context context, WatermarkYuvInfo watermarkYuvInfo, @NonNull HasselbladXpanCropRegion hasselbladXpanCropRegion) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        String str;
        char c;
        Bitmap bitmap;
        WatermarkBitmapHold watermarkBitmapHold;
        WatermarkYuvInfo watermarkYuvInfo2;
        float f;
        float f2;
        Paint paint;
        float f3;
        float f4;
        int i10;
        a0o a0o;
        b0o b0o;
        Canvas canvas;
        String str2;
        String str3;
        float f5;
        String str4;
        float f6;
        float f7;
        float f8;
        a0o a0o2;
        String str5;
        float f9;
        float f10;
        float f11;
        a0o a0o3;
        String str6;
        Paint paint2;
        Canvas canvas2;
        float f12;
        float f13;
        Paint paint3;
        Bitmap bitmap2;
        float f14;
        WatermarkBitmapHold watermarkBitmapHold2;
        Canvas canvas3;
        float f15 = watermarkYuvInfo.scaleRatio;
        b0o a2 = b0o.a(f15, watermarkYuvInfo.mWatermarkUserConfigure.mTextSizeType);
        HashMap a3 = ny1.a(context, f15, watermarkYuvInfo, true);
        a0o a0o4 = (a0o) a3.get("key_watermark_part_a_line");
        a0o a0o5 = (a0o) a3.get("key_watermark_part_b_line");
        boolean containsKey = a3.containsKey("key_watermark_part_a_premium_line");
        a0o a0o6 = containsKey ? (a0o) a3.get("key_watermark_part_a_premium_line") : null;
        if (a0o4 == null) {
            m0c.f("HSNormalWatermarkCreator", new vm5(1));
            return null;
        }
        boolean z = a0o4.r;
        TextPaint textPaint = a0o4.n;
        if (z && !containsKey) {
            textPaint.setLetterSpacing(0.175f);
        }
        int i11 = watermarkYuvInfo.mImageRatioType;
        if (i11 == 0) {
            i = a2.h;
        } else if (i11 == 1) {
            i = a2.i;
        } else if (i11 != 5) {
            i = a2.g;
        } else {
            i = a2.j;
        }
        if (i == a2.h && a0o4.r && !containsKey) {
            textPaint.setLetterSpacing(0.13f);
        }
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.FILL);
        float f16 = a0o4.e;
        paint4.setStrokeWidth(f16);
        int i12 = R$color.color_white_with_full_percent_transparency;
        paint4.setColor(context.getColor(i12));
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.FILL);
        float f17 = a0o4.f;
        paint5.setStrokeWidth(f17);
        paint5.setColor(context.getColor(i12));
        float a4 = eab.a(R$dimen.slogan_text_shadow_radius) * 1.0f;
        float a5 = eab.a(R$dimen.slogan_text_shadow_x) * 1.0f;
        float a6 = eab.a(R$dimen.slogan_text_shadow_y) * 1.0f;
        int color = context.getColor(R$color.color_black_with_20_percent_transparency);
        paint4.setShadowLayer(a4, a5, a6, color);
        paint5.setShadowLayer(a4, a5, a6, color);
        int c2 = a0o4.c() + 0;
        if (containsKey) {
            if (a0o6 != null && !TextUtils.isEmpty(a0o6.a())) {
                c2 += a0o6.c();
            }
        }
        int width = watermarkYuvInfo.mXpanCropSize.getWidth();
        int height = watermarkYuvInfo.mXpanCropSize.getHeight();
        int i13 = width - (a2.f2172a * 2);
        fsn.a(a0o4, i13, watermarkYuvInfo.mWatermarkUserConfigure.mWatermarkAuthor);
        if (a0o5 == null || TextUtils.isEmpty(a0o5.a())) {
            i2 = a0o4.d();
            i3 = 0;
        } else {
            fsn.a(a0o5, i13, watermarkYuvInfo.mWatermarkUserConfigure.mWatermarkAuthor);
            i3 = a0o5.b() + 0;
            i2 = a0o5.d() + a0o4.d() + a2.b;
        }
        int max = Math.max(c2, i3);
        if (max == 0) {
            max = 0;
        } else {
            if (16 > max) {
                max = 16;
            }
            if (max % 2 != 0) {
                max++;
            }
        }
        if (max == 0) {
            return null;
        }
        int i14 = i2 % 2 != 0 ? i2 + 1 : i2;
        Size size = new Size(max, i14);
        Integer valueOf = Integer.valueOf(i2);
        Paint paint6 = paint5;
        Log.v(m0c.e("HSNormalWatermarkCreator"), "createWatermarkBitmapHold, watermarkSize: " + size + ", displayPosition: " + watermarkYuvInfo.mWatermarkUserConfigure.displayPosition + ", scale: " + watermarkYuvInfo.scaleRatio + ", pictureSize: " + watermarkYuvInfo.mPictureSize + ", watermarkTextHeight: " + valueOf);
        if (watermarkYuvInfo.isHasselbladXpanType()) {
            i9 = hasselbladXpanCropRegion.getCropCoordinate().x;
            i8 = hasselbladXpanCropRegion.getCropCoordinate().y;
            i7 = (watermarkYuvInfo.mPictureSize.getWidth() - width) - i9;
            i6 = (watermarkYuvInfo.mPictureSize.getHeight() - height) - i8;
            i5 = i6;
            i4 = (!watermarkYuvInfo.isFolderOpened || !watermarkYuvInfo.mIsXPanPortraitMode) ? i9 : a2.q;
        } else {
            i9 = 0;
            i8 = 0;
            i7 = 0;
            i6 = 0;
            i5 = 0;
            i4 = 0;
        }
        Bitmap b = gon.b(max, i14, Bitmap.Config.ARGB_8888);
        Canvas canvas4 = new Canvas(b);
        Bitmap bitmap3 = b;
        canvas4.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        WatermarkBitmapHold watermarkBitmapHold3 = new WatermarkBitmapHold();
        int i15 = (i14 - i2) / 2;
        String str7 = watermarkYuvInfo.mWatermarkUserConfigure.displayPosition;
        str7.getClass();
        WatermarkBitmapHold watermarkBitmapHold4 = watermarkBitmapHold3;
        switch (str7.hashCode()) {
            case -1580828439:
                if (str7.equals("bottom_center")) {
                    str = "upper_left_corner";
                    c = 0;
                    break;
                }
                c = 65535;
                str = "upper_left_corner";
                break;
            case -1297425040:
                if (str7.equals("upper_left_corner")) {
                    str = "upper_left_corner";
                    c = 1;
                    break;
                }
                c = 65535;
                str = "upper_left_corner";
                break;
            case -1027670443:
                if (str7.equals("upper_right_corner")) {
                    str = "upper_left_corner";
                    c = 2;
                    break;
                }
                c = 65535;
                str = "upper_left_corner";
                break;
            case -994491540:
                if (str7.equals("bottom_right_corner")) {
                    str = "upper_left_corner";
                    c = 3;
                    break;
                }
                c = 65535;
                str = "upper_left_corner";
                break;
            case 643307897:
                if (str7.equals("bottom_left_corner")) {
                    str = "upper_left_corner";
                    c = 4;
                    break;
                }
                c = 65535;
                str = "upper_left_corner";
                break;
            default:
                c = 65535;
                str = "upper_left_corner";
                break;
        }
        ArrayList<String> arrayList = a0o4.m;
        float f18 = a0o4.p;
        float f19 = a0o4.o;
        String str8 = "bottom_right_corner";
        float f20 = a0o4.h;
        float f21 = a0o4.g;
        float f22 = a0o4.l;
        float f23 = a0o4.i;
        float f24 = a0o4.j;
        if (c != 0) {
            if (c == 1) {
                bitmap = bitmap3;
                f3 = f18;
                f = f22;
                f2 = f16;
                paint = paint6;
                watermarkBitmapHold = watermarkBitmapHold4;
                str2 = str7;
                b0o = a2;
                a0o = a0o5;
                f4 = f19;
                canvas = canvas4;
                i10 = i15;
            } else if (c == 2 || c == 3) {
                bitmap = bitmap3;
                watermarkBitmapHold = watermarkBitmapHold4;
                textPaint.setTextAlign(Paint.Align.RIGHT);
                float f25 = (float) max;
                a0o a0o7 = a0o5;
                float d = ((float) i15) + 0.0f + ((float) a0o4.d());
                if (a0o4.r) {
                    Bitmap bitmap4 = a0o4.t;
                    if (bitmap4 != null) {
                        f9 = f25 - ((float) bitmap4.getWidth());
                        canvas4.drawBitmap(bitmap4, f9, ((a0o4.k * 0.17741895f) / 2.0f) + ((d - ((float) a0o4.g())) - ((float) bitmap4.getHeight())), (Paint) null);
                    } else {
                        f9 = f25;
                    }
                    int size2 = arrayList.size() - 1;
                    while (size2 >= 0) {
                        canvas4.drawText(arrayList.get(size2), f9, d - ((float) a0o4.g()), textPaint);
                        f9 -= (float) a0o4.f(size2);
                        if (size2 == 0 || size2 > 2) {
                            f10 = f25;
                            str6 = str8;
                            f11 = f18;
                            a0o3 = a0o7;
                        } else {
                            float f26 = f16 / 2.0f;
                            float f27 = (f9 - f18) - f26;
                            float f28 = f23 / 2.0f;
                            f10 = f25;
                            str6 = str8;
                            f11 = f18;
                            a0o3 = a0o7;
                            canvas4.drawLine(f27, ((d - (((float) a0o4.d()) / 2.0f)) - f28) + f22, f27, (d - (((float) a0o4.d()) / 2.0f)) + f28 + f22, paint4);
                            f9 = (f27 - f26) - f19;
                        }
                        size2--;
                        a0o7 = a0o3;
                        f18 = f11;
                        str8 = str6;
                        f25 = f10;
                    }
                    f8 = f25;
                    str5 = str8;
                    a0o2 = a0o7;
                } else {
                    f8 = f25;
                    str5 = str8;
                    a0o2 = a0o7;
                    float f29 = f8;
                    for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                        canvas4.drawText(arrayList.get(size3), f29, d - ((float) a0o4.g()), textPaint);
                        f29 -= (float) a0o4.f(size3);
                        if (size3 != 0 && size3 <= 2) {
                            float f30 = f17 / 2.0f;
                            float f31 = (f29 - f21) - f30;
                            float f32 = f24 / 2.0f;
                            canvas4.drawLine(f31, (d - (((float) a0o4.d()) / 2.0f)) - f32, f31, (d - (((float) a0o4.d()) / 2.0f)) + f32, paint6);
                            f29 = (f31 - f30) - f20;
                        }
                    }
                }
                if (a0o2 != null) {
                    Paint.Align align = Paint.Align.RIGHT;
                    TextPaint textPaint2 = a0o2.n;
                    textPaint2.setTextAlign(align);
                    float d2 = d + ((float) a2.b) + ((float) a0o2.d());
                    ArrayList<String> arrayList2 = a0o2.m;
                    float f33 = f8;
                    for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                        canvas4.drawText(arrayList2.get(size4), f33, d2 - ((float) a0o2.g()), textPaint2);
                        f33 -= (float) a0o2.f(size4);
                        if (size4 != 0 && size4 <= 2) {
                            float f34 = f33 - a0o2.g;
                            float f35 = a0o2.f;
                            float f36 = f34 - (f35 / 2.0f);
                            canvas4.drawLine(f36, (d2 - (((float) a0o2.d()) / 2.0f)) - (a0o2.j / 2.0f), f36, (a0o2.j / 2.0f) + (d2 - (((float) a0o2.d()) / 2.0f)), paint6);
                            f33 = (f36 - (f35 / 2.0f)) - a0o2.h;
                        }
                    }
                }
                watermarkBitmapHold.setBorderX(((watermarkYuvInfo.mPictureSize.getWidth() - max) - a2.l) - i7);
                if (watermarkYuvInfo.isVideoWaterMarkMirror) {
                    watermarkBitmapHold.setBorderX(a2.l + i9);
                }
                if (str5.equals(str7)) {
                    watermarkBitmapHold.setBorderY(a2.f + i6);
                } else {
                    watermarkBitmapHold.setBorderY(((watermarkYuvInfo.mPictureSize.getHeight() - i14) - a2.f) - i8);
                }
                watermarkYuvInfo2 = watermarkYuvInfo;
            } else if (c != 4) {
                float d3 = ((float) a0o4.d()) + 0.0f;
                if (a0o4.r) {
                    float c3 = (float) ((max - a0o4.c()) / 2);
                    int i16 = 0;
                    while (i16 < arrayList.size()) {
                        canvas4.drawText(arrayList.get(i16), c3, d3 - ((float) a0o4.g()), textPaint);
                        c3 += (float) a0o4.f(i16);
                        if (i16 <= arrayList.size() - 2) {
                            float f37 = f16 / 2.0f;
                            float f38 = c3 + f19 + f37;
                            float f39 = f23 / 2.0f;
                            float d4 = ((d3 - (((float) a0o4.d()) / 2.0f)) - f39) + f22;
                            float d5 = (d3 - (((float) a0o4.d()) / 2.0f)) + f39 + f22;
                            bitmap2 = bitmap3;
                            f12 = f22;
                            paint3 = paint6;
                            watermarkBitmapHold2 = watermarkBitmapHold4;
                            f14 = f19;
                            canvas3 = canvas4;
                            f13 = f16;
                            canvas4.drawLine(f38, d4, f38, d5, paint4);
                            c3 = f37 + f38 + f18;
                        } else {
                            bitmap2 = bitmap3;
                            f12 = f22;
                            f13 = f16;
                            paint3 = paint6;
                            watermarkBitmapHold2 = watermarkBitmapHold4;
                            f14 = f19;
                            canvas3 = canvas4;
                        }
                        i16++;
                        canvas4 = canvas3;
                        f19 = f14;
                        paint6 = paint3;
                        f16 = f13;
                        watermarkBitmapHold4 = watermarkBitmapHold2;
                        f22 = f12;
                        bitmap3 = bitmap2;
                    }
                    bitmap = bitmap3;
                    canvas2 = canvas4;
                    paint2 = paint6;
                    watermarkBitmapHold = watermarkBitmapHold4;
                    d(a0o4, c3, d3, canvas2);
                } else {
                    bitmap = bitmap3;
                    canvas2 = canvas4;
                    paint2 = paint6;
                    watermarkBitmapHold = watermarkBitmapHold4;
                    float b2 = (float) ((max - a0o4.b()) / 2);
                    for (int i17 = 0; i17 < arrayList.size(); i17++) {
                        canvas2.drawText(arrayList.get(i17), b2, d3 - ((float) a0o4.g()), textPaint);
                        b2 += (float) a0o4.f(i17);
                        if (i17 <= arrayList.size() - 2) {
                            float f40 = f17 / 2.0f;
                            float f41 = b2 + f21 + f40;
                            float f42 = f24 / 2.0f;
                            canvas2.drawLine(f41, (d3 - (((float) a0o4.d()) / 2.0f)) - f42, f41, (d3 - (((float) a0o4.d()) / 2.0f)) + f42, paint2);
                            b2 = f40 + f41 + f20;
                        }
                    }
                }
                if (a0o5 != null) {
                    float d6 = d3 + ((float) a2.b) + ((float) a0o5.d());
                    float b3 = (float) ((max - a0o5.b()) / 2);
                    int i18 = 0;
                    while (true) {
                        ArrayList<String> arrayList3 = a0o5.m;
                        if (i18 < arrayList3.size()) {
                            canvas2.drawText(arrayList3.get(i18), b3, d6 - ((float) a0o5.g()), a0o5.n);
                            b3 += (float) a0o5.f(i18);
                            if (i18 <= arrayList3.size() - 2) {
                                float f43 = b3 + a0o5.g;
                                float f44 = a0o5.f;
                                float f45 = (f44 / 2.0f) + f43;
                                float f46 = a0o5.j;
                                canvas2.drawLine(f45, (d6 - (((float) a0o5.d()) / 2.0f)) - (f46 / 2.0f), f45, (f46 / 2.0f) + (d6 - (((float) a0o5.d()) / 2.0f)), paint2);
                                b3 = (f44 / 2.0f) + f45 + a0o5.h;
                            }
                            i18++;
                        }
                    }
                }
                watermarkBitmapHold.setBorderX(((width - max) / 2) + i4);
                watermarkBitmapHold.setBorderY(((height - i14) / 2) + i5);
                watermarkYuvInfo2 = watermarkYuvInfo;
            } else {
                bitmap = bitmap3;
                f = f22;
                f2 = f16;
                paint = paint6;
                watermarkBitmapHold = watermarkBitmapHold4;
                b0o = a2;
                f4 = f19;
                canvas = canvas4;
                f3 = f18;
                i10 = i15;
                str2 = str7;
                a0o = a0o5;
            }
            float d7 = ((float) a0o4.d()) + ((float) i10) + 0.0f;
            if (a0o4.r) {
                float f47 = 0.0f;
                int i19 = 0;
                while (i19 < arrayList.size()) {
                    canvas.drawText(arrayList.get(i19), f47, d7 - ((float) a0o4.g()), textPaint);
                    f47 += (float) a0o4.f(i19);
                    if (i19 <= arrayList.size() - 2) {
                        float f48 = f2 / 2.0f;
                        float f49 = f48 + f47 + f4;
                        float f50 = f23 / 2.0f;
                        str4 = str2;
                        f6 = f23;
                        f7 = d7;
                        canvas.drawLine(f49, ((d7 - (((float) a0o4.d()) / 2.0f)) - f50) + f, f49, (d7 - (((float) a0o4.d()) / 2.0f)) + f50 + f, paint4);
                        f47 = f48 + f49 + f3;
                    } else {
                        str4 = str2;
                        f6 = f23;
                        f7 = d7;
                    }
                    i19++;
                    d7 = f7;
                    f23 = f6;
                    str2 = str4;
                }
                watermarkYuvInfo2 = watermarkYuvInfo;
                str3 = str2;
                f5 = d7;
                d(a0o4, f47, f5, canvas);
            } else {
                watermarkYuvInfo2 = watermarkYuvInfo;
                str3 = str2;
                f5 = d7;
                float f51 = 0.0f;
                int i20 = 0;
                while (i20 < arrayList.size()) {
                    canvas.drawText(arrayList.get(i20), f51, f5 - ((float) a0o4.g()), textPaint);
                    f51 += (float) a0o4.f(i20);
                    if (i20 <= arrayList.size() - 2) {
                        float f52 = f17 / 2.0f;
                        float f53 = f51 + f21 + f52;
                        float f54 = f24 / 2.0f;
                        canvas.drawLine(f53, (f5 - (((float) a0o4.d()) / 2.0f)) - f54, f53, (f5 - (((float) a0o4.d()) / 2.0f)) + f54, paint);
                        f51 = f52 + f53 + f20;
                    }
                    i20++;
                    max = max;
                }
            }
            if (a0o != null) {
                float d8 = f5 + ((float) b0o.b) + ((float) a0o.d());
                float f55 = 0.0f;
                int i21 = 0;
                while (true) {
                    ArrayList<String> arrayList4 = a0o.m;
                    if (i21 < arrayList4.size()) {
                        canvas.drawText(arrayList4.get(i21), f55, d8 - ((float) a0o.g()), a0o.n);
                        f55 += (float) a0o.f(i21);
                        if (i21 <= arrayList4.size() - 2) {
                            float f56 = f55 + a0o.g;
                            float f57 = a0o.f;
                            float f58 = (f57 / 2.0f) + f56;
                            float f59 = a0o.j;
                            canvas.drawLine(f58, (d8 - (((float) a0o.d()) / 2.0f)) - (f59 / 2.0f), f58, (f59 / 2.0f) + (d8 - (((float) a0o.d()) / 2.0f)), paint);
                            f55 = (f57 / 2.0f) + f58 + a0o.h;
                        }
                        i21++;
                    }
                }
            }
            watermarkBitmapHold.setBorderX(b0o.l + i9);
            if (watermarkYuvInfo2.isVideoWaterMarkMirror) {
                watermarkBitmapHold.setBorderX(((width - max) - b0o.l) - i7);
            }
            if (str.equals(str3)) {
                watermarkBitmapHold.setBorderY(((watermarkYuvInfo2.mPictureSize.getHeight() - i14) - b0o.f) - i8);
            } else {
                watermarkBitmapHold.setBorderY(b0o.f + i6);
            }
        } else {
            bitmap = bitmap3;
            watermarkBitmapHold = watermarkBitmapHold4;
            watermarkYuvInfo2 = watermarkYuvInfo;
            float d9 = ((float) i15) + 0.0f + ((float) a0o4.d());
            if (a0o4.r) {
                float c4 = (float) ((max - a0o4.c()) / 2);
                for (int i22 = 0; i22 < arrayList.size(); i22++) {
                    canvas4.drawText(arrayList.get(i22), c4, d9 - ((float) a0o4.g()), textPaint);
                    c4 += (float) a0o4.f(i22);
                    if (i22 <= arrayList.size() - 2) {
                        float f60 = f16 / 2.0f;
                        float f61 = c4 + f19 + f60;
                        float f62 = f23 / 2.0f;
                        canvas4.drawLine(f61, ((d9 - (((float) a0o4.d()) / 2.0f)) - f62) + f22, f61, (d9 - (((float) a0o4.d()) / 2.0f)) + f62 + f22, paint4);
                        c4 = f60 + f61 + f18;
                    }
                }
                d(a0o4, c4, d9, canvas4);
            } else {
                float c5 = (float) ((max - a0o4.c()) / 2);
                for (int i23 = 0; i23 < arrayList.size(); i23++) {
                    canvas4.drawText(arrayList.get(i23), c5, d9 - ((float) a0o4.g()), textPaint);
                    c5 += (float) a0o4.f(i23);
                    if (i23 <= arrayList.size() - 2) {
                        float f63 = f17 / 2.0f;
                        float f64 = c5 + f21 + f63;
                        float f65 = f24 / 2.0f;
                        canvas4.drawLine(f64, (d9 - (((float) a0o4.d()) / 2.0f)) - f65, f64, (d9 - (((float) a0o4.d()) / 2.0f)) + f65, paint6);
                        c5 = f63 + f64 + f20;
                    }
                }
            }
            if (a0o5 != null) {
                float d10 = d9 + ((float) a2.b) + ((float) a0o5.d());
                float b4 = (float) ((max - a0o5.b()) / 2);
                int i24 = 0;
                while (true) {
                    ArrayList<String> arrayList5 = a0o5.m;
                    if (i24 < arrayList5.size()) {
                        canvas4.drawText(arrayList5.get(i24), b4, d10 - ((float) a0o5.g()), a0o5.n);
                        b4 += (float) a0o5.f(i24);
                        if (i24 <= arrayList5.size() - 2) {
                            float f66 = b4 + a0o5.g;
                            float f67 = a0o5.f;
                            float f68 = (f67 / 2.0f) + f66;
                            float f69 = a0o5.j;
                            canvas4.drawLine(f68, (d10 - (((float) a0o5.d()) / 2.0f)) - (f69 / 2.0f), f68, (f69 / 2.0f) + (d10 - (((float) a0o5.d()) / 2.0f)), paint6);
                            b4 = (f67 / 2.0f) + f68 + a0o5.h;
                        }
                        i24++;
                    }
                }
            }
            watermarkBitmapHold.setBorderX(((width - max) / 2) + i4);
            watermarkBitmapHold.setBorderY(i + i6);
        }
        Bitmap g = (!watermarkYuvInfo2.isVideoWaterMarkMirror || watermarkYuvInfo2.mbIsFromSetting) ? bitmap : gon.g(bitmap);
        m0c.f("HSNormalWatermarkCreator", new Supplier(g.getWidth() + " x " + g.getHeight()) { // from class: com.oplus.aiunit.vision.xm9
            public final /* synthetic */ String b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                StringBuilder sb = new StringBuilder("createWatermarkBitmapHold:is10bitEnable:");
                WatermarkYuvInfo watermarkYuvInfo3 = WatermarkYuvInfo.this;
                sb.append(watermarkYuvInfo3.is10bitEnable);
                sb.append(" , isFromVisual:");
                sb.append(watermarkYuvInfo3.isFromVisual);
                sb.append(" , size:");
                sb.append(this.b);
                return sb.toString();
            }
        });
        gon.a a7 = gon.a(g, watermarkBitmapHold, watermarkYuvInfo2);
        Bitmap bitmap5 = a7.f4687a;
        if (bitmap5 != null) {
            watermarkBitmapHold.setBorderX(a7.b);
            watermarkBitmapHold.setBorderY(a7.c);
            g = bitmap5;
        }
        watermarkBitmapHold.setBitmap(g);
        watermarkBitmapHold.setYuvInfo(watermarkYuvInfo2);
        watermarkBitmapHold.setWatermarkType(3);
        return watermarkBitmapHold;
    }

    public static void d(a0o a0o, float f, float f2, Canvas canvas) {
        Bitmap bitmap = a0o.t;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, f, ((f2 - ((float) a0o.g())) - ((float) bitmap.getHeight())) + ((a0o.k * 0.17741895f) / 2.0f), (Paint) null);
        }
    }
}
