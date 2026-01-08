package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.ocs.ipu.watermark.R$color;
import com.ocs.ipu.watermark.R$dimen;
import com.ocs.ipu.watermark.R$drawable;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;
import com.oplus.ocs.ipu.watermark.beans.WatermarkShotInfo;
import com.oplus.ocs.ipu.watermark.beans.WatermarkUserConfigure;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* compiled from: RMBorderColorWatermarkCreator.java */
/* loaded from: classes11.dex */
public final class tdi {

    /* renamed from: a  reason: collision with root package name */
    public static Typeface f10301a;
    public static Typeface b;

    /* compiled from: RMBorderColorWatermarkCreator.java */
    /* loaded from: classes11.dex */
    public static class a {
        public static final int[] v = {R$color.color_1, R$color.color_2, R$color.color_3, R$color.color_4, R$color.color_5};

        /* renamed from: a  reason: collision with root package name */
        public final int f10302a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final int f;
        public final float g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;
        public final int m;
        public final int n;
        public final int o;
        public final float p;
        public final float q;
        public final int r;
        public final float s;
        public final float t;
        public final float u;

        public a(float f, Resources resources) {
            this.f10302a = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_water_mark_height)) * f);
            this.b = ((float) resources.getDimensionPixelSize(R$dimen.color_device_text_size)) * f;
            this.c = ((float) resources.getDimensionPixelSize(R$dimen.color_shot_text_size)) * f;
            this.d = ((float) resources.getDimensionPixelSize(R$dimen.color_device_text_line_y)) * f;
            this.e = ((float) resources.getDimensionPixelSize(R$dimen.color_shot_text_line_y)) * f;
            this.f = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_padding)) * f);
            this.g = ((float) resources.getDimensionPixelSize(R$dimen.color_card_text_line_y)) * f;
            this.h = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_card_distance)) * f);
            this.i = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_card_circle_radius)) * f);
            this.j = (int) (((float) resources.getDimensionPixelSize(R$dimen.color_card_start_y)) * f);
            this.p = ((float) resources.getDimensionPixelSize(R$dimen.tol_title_text_size)) * f;
            this.q = ((float) resources.getDimensionPixelSize(R$dimen.tol_shot_text_size)) * f;
            this.k = (int) (((float) resources.getDimensionPixelSize(R$dimen.tol_first_divider_padding)) * f);
            this.n = (int) (((float) resources.getDimensionPixelSize(R$dimen.tol_second_divider_padding)) * f);
            this.l = (int) (((float) resources.getDimensionPixelSize(R$dimen.tol_first_divider_stroke_width)) * f);
            this.m = (int) (((float) resources.getDimensionPixelSize(R$dimen.tol_first_divider_height)) * f);
            this.o = (int) (((float) resources.getDimensionPixelSize(R$dimen.tol_second_divider_radius)) * f);
            int i = R$dimen.hyper_image_height;
            this.s = ((float) resources.getDimensionPixelSize(i)) * f;
            this.r = (int) (((float) resources.getDimensionPixelSize(i)) * f);
            this.t = ((float) resources.getDimensionPixelSize(R$dimen.hyper_image_interval)) * f;
            this.u = ((float) resources.getDimensionPixelSize(R$dimen.hyper_image_padding_top)) * f;
        }
    }

    public static WatermarkBitmapHold a(Context context, WatermarkYuvInfo watermarkYuvInfo) {
        boolean z;
        int i;
        String str;
        Bitmap bitmap;
        String str2;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        a aVar;
        int i4;
        WatermarkBitmapHold watermarkBitmapHold;
        float f;
        int i5;
        Bitmap bitmap2;
        int i6;
        a aVar2;
        int i7;
        List<Integer> list;
        WatermarkBitmapHold watermarkBitmapHold2 = new WatermarkBitmapHold();
        boolean z4 = watermarkYuvInfo.mbTolFilter;
        if (!watermarkYuvInfo.mIsColorEnable || z4) {
            z = false;
        } else {
            z = true;
        }
        boolean z5 = watermarkYuvInfo.mIsUseBlackBackground;
        float c = fsn.c(watermarkYuvInfo.mPictureSize);
        if (watermarkYuvInfo.isFromVisual) {
            watermarkBitmapHold2.setBorderY(watermarkYuvInfo.mPictureSize.getHeight());
            c *= 1.5f;
        }
        a aVar3 = new a(c, context.getResources());
        m0c.f("RMBorderColorWatermark", new Supplier(z, z5) { // from class: com.oplus.aiunit.vision.qdi
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                StringBuilder sb = new StringBuilder("createWatermarkColorBitmapHold, isFromVisual: ");
                WatermarkYuvInfo watermarkYuvInfo2 = WatermarkYuvInfo.this;
                sb.append(watermarkYuvInfo2.isFromVisual);
                sb.append(", pictureSize: Width x Height = ");
                sb.append(watermarkYuvInfo2.mPictureSize);
                sb.append(",isColorEnable:");
                sb.append(this.b);
                sb.append(",isUseBlackBackground:");
                sb.append(this.c);
                sb.append(",mSubWatermarkType:");
                sb.append(watermarkYuvInfo2.mSubWatermarkType);
                return sb.toString();
            }
        });
        int width = watermarkYuvInfo.mPictureSize.getWidth();
        if (width % 2 != 0) {
            width++;
        }
        int i8 = aVar3.f10302a;
        if (i8 % 2 != 0) {
            i = i8 + 1;
        } else {
            i = i8;
        }
        Bitmap b2 = gon.b(width, i, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(b2);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        boolean z6 = !"com.oplus.camera".equals(context.getPackageName());
        if (z && watermarkYuvInfo.isFromVisual) {
            b(aVar3, i, canvas, (List) Arrays.stream(a.v).map(new IntUnaryOperator(context) { // from class: com.oplus.aiunit.vision.rdi

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f9387a;

                {
                    this.f9387a = r1;
                }

                @Override // java.util.function.IntUnaryOperator
                public final int applyAsInt(int i9) {
                    return this.f9387a.getColor(i9);
                }
            }).boxed().collect(Collectors.toList()));
        } else if (z && (list = watermarkYuvInfo.mBorderWaterMarkColors) != null && z6) {
            b(aVar3, i, canvas, list);
        }
        if (!z6 || TextUtils.isEmpty(watermarkYuvInfo.marketName)) {
            str = s9c.a();
        } else {
            str = watermarkYuvInfo.marketName;
        }
        WatermarkUserConfigure watermarkUserConfigure = watermarkYuvInfo.mWatermarkUserConfigure;
        WatermarkShotInfo watermarkShotInfo = watermarkUserConfigure.mShotInfo;
        if (watermarkShotInfo != null) {
            bitmap = b2;
            str2 = watermarkShotInfo.getShotInfoText(false, true, false);
        } else {
            bitmap = b2;
            if (watermarkYuvInfo.isFromVisual) {
                watermarkUserConfigure.mShotInfo = new WatermarkShotInfo.Builder().build();
                str2 = watermarkYuvInfo.mWatermarkUserConfigure.mShotInfo.getShotInfoText(true, true, false);
            } else {
                str2 = "";
            }
        }
        Paint paint = new Paint();
        paint.setTypeface(c());
        if (z5) {
            i2 = -1;
        } else {
            i2 = -16777216;
        }
        paint.setColor(i2);
        paint.setTextSize(aVar3.b);
        int i9 = aVar3.f;
        float f2 = (float) i9;
        float f3 = aVar3.g;
        if (!z) {
            f3 = aVar3.d;
        }
        canvas.drawText(str, f2, f3, paint);
        if (z4) {
            String str3 = watermarkYuvInfo.mWatermarkUserConfigure.mWatermarkEffectKey;
            float f4 = aVar3.p;
            paint.setTextSize(f4);
            int i10 = aVar3.m;
            float f5 = ((float) (i8 - i10)) / 2.0f;
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            z3 = z;
            paint.measureText(str3);
            float f6 = (fontMetrics.descent - fontMetrics.ascent) / 2.0f;
            float f7 = (f4 / 2.0f) + f5 + (f6 - fontMetrics.descent);
            Paint paint2 = new Paint();
            paint2.setTypeface(c());
            if (z5) {
                i6 = -1;
            } else {
                i6 = -16777216;
            }
            paint2.setColor(i6);
            float f8 = aVar3.q;
            paint2.setTextSize(f8);
            Paint.FontMetrics fontMetrics2 = paint2.getFontMetrics();
            z2 = z5;
            float f9 = fontMetrics2.descent;
            float f10 = ((((float) i8) - f5) - (f8 / 2.0f)) + (((f9 - fontMetrics2.ascent) / 2.0f) - f9);
            Paint paint3 = new Paint();
            boolean isEmpty = TextUtils.isEmpty(str3);
            int i11 = aVar3.k;
            int i12 = aVar3.l;
            if (isEmpty) {
                paint.setTypeface(d());
                paint2.setTypeface(d());
                aVar2 = aVar3;
                String replace = str2.replace("  ", "    ");
                float max = ((float) (width - i9)) - Math.max(paint.measureText(watermarkYuvInfo.mTolTitleText), paint2.measureText(replace));
                canvas.drawText(watermarkYuvInfo.mTolTitleText, max, f7, paint);
                canvas.drawText(replace, max, f10, paint2);
                float f11 = (float) i12;
                paint3.setStrokeWidth(f11);
                paint3.setColor(context.getColor(R$color.color_tol_line));
                float f12 = (max - ((float) i11)) - f11;
                i4 = i9;
                canvas.drawLine(f12, f5, f12, f5 + ((float) i10), paint3);
            } else {
                float measureText = ((float) (width - i9)) - paint.measureText(str3);
                canvas.drawText(str3, measureText, f7, paint);
                float f13 = (float) aVar3.o;
                paint3.setStrokeWidth(f13);
                if (z2) {
                    i7 = -1;
                } else {
                    i7 = -16777216;
                }
                paint3.setColor(i7);
                float f14 = (float) aVar3.n;
                float f15 = (measureText - f14) - f13;
                aVar2 = aVar3;
                canvas.drawCircle(f15, f5 + f6, f13, paint3);
                float measureText2 = (f15 - f14) - paint.measureText(watermarkYuvInfo.mTolTitleText);
                canvas.drawText(watermarkYuvInfo.mTolTitleText, measureText2, f7, paint);
                float f16 = (float) i12;
                paint3.setStrokeWidth(f16);
                paint3.setColor(context.getColor(R$color.color_tol_line));
                float f17 = (measureText2 - ((float) i11)) - f16;
                i4 = i9;
                canvas.drawLine(f17, f5, f17, f5 + ((float) i10), paint3);
                canvas.drawText(str2, measureText2, f10, paint2);
            }
            i3 = i;
            aVar = aVar2;
        } else {
            z3 = z;
            z2 = z5;
            i4 = i9;
            if (1 != watermarkYuvInfo.mSubWatermarkType || watermarkYuvInfo.isFromQuick) {
                aVar = aVar3;
                paint.setTextSize(aVar.c);
                float measureText3 = ((float) (width - i4)) - paint.measureText(str2);
                if (z3) {
                    f = f3;
                } else {
                    f = aVar.e;
                }
                canvas.drawText(str2, measureText3, f, paint);
            } else {
                int i13 = R$drawable.hyper_image_icon;
                if (z2) {
                    i5 = R$color.color_white;
                } else {
                    i5 = R$color.color_black;
                }
                Drawable drawable = eab.f3601a.getDrawable(i13);
                if (drawable == null) {
                    bitmap2 = null;
                    aVar = aVar3;
                } else {
                    drawable.setTint(eab.f3601a.getColor(i5));
                    aVar = aVar3;
                    bitmap2 = gon.d(aVar.r, drawable);
                }
                if (bitmap2 == null) {
                    return null;
                }
                paint.setTextSize(aVar.s);
                float max2 = ((float) (width - i4)) - Math.max((float) bitmap2.getWidth(), paint.measureText(str2));
                float f18 = aVar.u;
                canvas.drawBitmap(bitmap2, max2, f18, (Paint) null);
                canvas.drawText(str2, max2, ((f18 + ((float) bitmap2.getHeight())) + aVar.t) - paint.getFontMetrics().ascent, paint);
            }
            i3 = i;
        }
        watermarkYuvInfo.finalJpegBottomHeight = (float) i3;
        if (z3) {
            watermarkBitmapHold = watermarkBitmapHold2;
            watermarkBitmapHold.setColorRadius(aVar.i);
            watermarkBitmapHold.setColorBlurScope(3);
            watermarkBitmapHold.setColorCount(5);
            watermarkBitmapHold.setColorDistance(aVar.h);
            watermarkBitmapHold.setColorX(i4);
            watermarkBitmapHold.setColorY(aVar.j);
        } else {
            watermarkBitmapHold = watermarkBitmapHold2;
        }
        watermarkBitmapHold.setColorEnable(z3);
        watermarkBitmapHold.setColorUseBlackBackground(z2);
        watermarkBitmapHold.setMakeupImageWidth(watermarkYuvInfo.mPictureSize.getWidth());
        watermarkBitmapHold.setMakeupImageHeight(watermarkYuvInfo.mPictureSize.getHeight() + ((int) watermarkYuvInfo.finalJpegBottomHeight));
        watermarkBitmapHold.setBitmap(bitmap);
        watermarkBitmapHold.setYuvInfo(watermarkYuvInfo);
        watermarkBitmapHold.setWatermarkType(7);
        return watermarkBitmapHold;
    }

    public static void b(a aVar, int i, Canvas canvas, List<Integer> list) {
        Paint paint = new Paint();
        int i2 = aVar.f;
        int i3 = aVar.i;
        int i4 = i2 + i3;
        int i5 = (i - aVar.j) - i3;
        for (Integer num : list) {
            paint.setColor(num.intValue());
            canvas.drawCircle((float) i4, (float) i5, (float) i3, paint);
            i4 += (i3 * 2) + aVar.h;
        }
    }

    public static Typeface c() {
        Typeface typeface = f10301a;
        if (typeface != null) {
            return typeface;
        }
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            builder.setFontVariationSettings("'wght' 700");
            f10301a = builder.build();
            m0c.f("RMBorderColorWatermark", new sdi(0));
        } catch (Exception unused) {
            f10301a = Typeface.DEFAULT;
            m0c.c("RMBorderColorWatermark", "create LonelyPlanet,/system/fonts/SysSans-En-Regular.ttf typeface fail");
        }
        return f10301a;
    }

    public static Typeface d() {
        Typeface typeface = b;
        if (typeface != null) {
            return typeface;
        }
        try {
            Typeface.Builder builder = new Typeface.Builder("/system/fonts/SysSans-En-Regular.ttf");
            builder.setFontVariationSettings("'wght' 600");
            b = builder.build();
            m0c.f("RMBorderColorWatermark", new ri4(2));
        } catch (Exception unused) {
            b = Typeface.DEFAULT;
            m0c.c("RMBorderColorWatermark", "create Regular,/system/fonts/SysSans-En-Regular.ttf typeface fail");
        }
        return b;
    }
}
