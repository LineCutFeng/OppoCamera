package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.oplus.gallery.framework.abilities.graphiceditor.R$color;
import com.oplus.gallery.framework.abilities.graphiceditor.R$dimen;
import com.oplus.gallery.framework.abilities.graphiceditor.R$drawable;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalBgColor;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: SpringFestivalWatermarkDrawEngineImpl.kt */
/* loaded from: classes9.dex */
public final class l4l extends sb8 {
    public float q;
    public float r;
    public float s;
    public final PointF m = new PointF();
    public final PointF n = new PointF();
    public final TextPaint o = new TextPaint();
    public final TextPaint p = new TextPaint();
    public final int t = 2;
    public final Lazy u = LazyKt.lazy(new c(this));
    public final Lazy v = LazyKt.lazy(new b(this));

    /* compiled from: SpringFestivalWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6616a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SpringFestivalBgColor.values().length];
            try {
                iArr[SpringFestivalBgColor.RED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpringFestivalBgColor.GOLD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6616a = iArr;
            int[] iArr2 = new int[SpringFestivalStyle.values().length];
            try {
                iArr2[SpringFestivalStyle.GREETING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SpringFestivalStyle.LOTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SpringFestivalStyle.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            b = iArr2;
        }
    }

    /* compiled from: SpringFestivalWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<int[]> {
        final /* synthetic */ l4l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(l4l l4l) {
            super(0);
            this.this$0 = l4l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_black_color_1), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_black_color_2), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_black_color_3), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_black_color_4)};
        }
    }

    /* compiled from: SpringFestivalWatermarkDrawEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<int[]> {
        final /* synthetic */ l4l this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(l4l l4l) {
            super(0);
            this.this$0 = l4l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return new int[]{this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_gold_color_1), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_gold_color_2), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_gold_color_3), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_gold_color_4), this.this$0.d().getColor(R$color.graphiceditorability_spring_festival_words_progress_gold_color_5)};
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0239  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0244  */
    @Override // com.oplus.aiunit.vision.ub8, com.oplus.aiunit.vision.dqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pqn a(android.content.Context r18, android.graphics.Bitmap r19, int r20, com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle r21) {
        /*
        // Method dump skipped, instructions count: 719
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l4l.a(android.content.Context, android.graphics.Bitmap, int, com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle):com.oplus.aiunit.vision.pqn");
    }

    @Override // com.oplus.aiunit.vision.sb8, com.oplus.aiunit.vision.cqa
    public final void b(jsn jsn, float f, Canvas canvas, int i, int i2) {
        String str;
        String str2;
        Canvas canvas2;
        int i3;
        int i4;
        Drawable drawable;
        boolean z;
        boolean z2;
        float f2;
        SpringFestivalStyle springFestivalStyle;
        float f3;
        float f4;
        float f5;
        SpringFestivalBgColor springFestivalBgColor;
        SpringFestivalBgColor springFestivalBgColor2;
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.f10738a = getWatermarkHeight(d(), f);
        this.s = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_text_size_min) * f;
        TextPaint textPaint = this.o;
        textPaint.reset();
        textPaint.setFlags(1);
        textPaint.setLetterSpacing(0.05f);
        Resources resources = d().getResources();
        int i5 = R$dimen.graphiceditorability_spring_festival_text_size;
        float f6 = resources.getFloat(i5) * f;
        this.q = f6;
        textPaint.setTextSize(f6);
        textPaint.setTypeface(c2n.a("'wght' 1000"));
        TextPaint textPaint2 = this.p;
        textPaint2.reset();
        textPaint2.setFlags(1);
        textPaint2.setLetterSpacing(0.05f);
        float f7 = d().getResources().getFloat(i5) * f;
        this.r = f7;
        textPaint2.setTextSize(f7);
        textPaint2.setTypeface(jsn.i);
        opn opn = jsn.e;
        if (opn != null) {
            str = opn.b;
        } else {
            str = null;
        }
        k4l k4l = jsn.h;
        if (k4l != null) {
            str2 = k4l.c;
        } else {
            str2 = null;
        }
        PointF pointF = this.n;
        if (str != null) {
            if (str2 == null || !(!StringsKt.isBlank(str2))) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                textPaint.getTextBounds(str, 0, str.length(), rect);
                textPaint2.getTextBounds(str2, 0, str2.length(), rect2);
                PointF pointF2 = this.m;
                float f8 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_phone_model_margin_left) * f;
                pointF2.x = f8;
                float width = f8 + ((float) rect.width());
                if (k4l != null) {
                    springFestivalStyle = k4l.f6150a;
                    f2 = width;
                } else {
                    f2 = width;
                    springFestivalStyle = null;
                }
                if (springFestivalStyle == SpringFestivalStyle.LOTS) {
                    float f9 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_round_width) * f;
                    f3 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_round_margin) * f;
                    f4 = f9;
                } else {
                    f4 = 0.0f;
                    f3 = 0.0f;
                }
                float f10 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_text_margin) * f;
                float f11 = (float) i;
                float f12 = f11 - (d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_margin_end) * f);
                float width2 = f12 - ((float) rect2.width());
                pointF.x = width2;
                float f13 = ((width2 - f4) - f3) - f10;
                while (true) {
                    if (f13 >= f2) {
                        f5 = f11;
                        break;
                    }
                    float f14 = this.q;
                    f5 = f11;
                    if (f14 <= this.s) {
                        break;
                    }
                    float f15 = (float) this.t;
                    float f16 = f14 - f15;
                    this.q = f16;
                    this.r -= f15;
                    textPaint.setTextSize(f16);
                    textPaint2.setTextSize(this.r);
                    textPaint.getTextBounds(str, 0, str.length(), rect);
                    textPaint2.getTextBounds(str2, 0, str2.length(), rect2);
                    float width3 = pointF2.x + ((float) rect.width());
                    float width4 = f12 - ((float) rect2.width());
                    pointF.x = width4;
                    f13 = ((width4 - f4) - f3) - f10;
                    f11 = f5;
                    f2 = width3;
                }
                if (k4l != null) {
                    k4l = k4l;
                    springFestivalBgColor = k4l.b;
                } else {
                    k4l = k4l;
                    springFestivalBgColor = null;
                }
                textPaint.getTextBounds(str, 0, str.length(), rect);
                textPaint.setShader(e((float) rect.width(), springFestivalBgColor));
                int height = rect.height();
                float f17 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_phone_model_margin_left) * f;
                float f18 = (this.f10738a - ((float) height)) / ((float) 2);
                pointF2.x = f17;
                i3 = i2;
                float f19 = ((float) i3) - f18;
                pointF2.y = f19;
                pointF.y = f19;
                canvas2 = canvas;
                canvas2.drawText(str, f17, pointF2.y, textPaint);
                textPaint2.getTextBounds(str2, 0, str2.length(), rect2);
                float width5 = (float) rect2.width();
                pointF.x = (f5 - (d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_margin_end) * f)) - width5;
                if (k4l != null) {
                    springFestivalBgColor2 = k4l.b;
                } else {
                    springFestivalBgColor2 = null;
                }
                textPaint2.setShader(e(width5, springFestivalBgColor2));
                canvas2.drawText(str2, pointF.x, pointF.y, textPaint2);
                if (k4l == null && k4l.f6150a == SpringFestivalStyle.LOTS) {
                    SpringFestivalBgColor springFestivalBgColor3 = k4l.b;
                    if (springFestivalBgColor3 == null) {
                        i4 = -1;
                    } else {
                        i4 = a.f6616a[springFestivalBgColor3.ordinal()];
                    }
                    if (i4 == 1) {
                        drawable = d().getDrawable(R$drawable.ic_gold_words);
                    } else if (i4 != 2) {
                        drawable = d().getDrawable(R$drawable.ic_gold_words);
                    } else {
                        drawable = d().getDrawable(R$drawable.ic_black_words);
                    }
                    float f20 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_round_margin) * f;
                    float f21 = d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_round_width) * f;
                    float f22 = (this.f10738a - f21) / ((float) 2);
                    float f23 = (pointF.x - f20) - f21;
                    float f24 = (((float) i3) - f22) - f21;
                    float f25 = (((float) i) - (d().getResources().getFloat(R$dimen.graphiceditorability_spring_festival_words_margin_end) * f)) + f20;
                    if (drawable != null) {
                        drawable.setBounds((int) f23, (int) f24, (int) (f23 + f21), (int) (f24 + f21));
                    }
                    if (drawable != null) {
                        drawable.draw(canvas2);
                    }
                    if (drawable != null) {
                        drawable.setBounds((int) f25, (int) f24, (int) (f25 + f21), (int) (f24 + f21));
                    }
                    if (drawable != null) {
                        drawable.draw(canvas2);
                        return;
                    }
                    return;
                }
            }
        }
        i3 = i2;
        canvas2 = canvas;
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.K("SpringFestivalWatermarkDrawEngineImpl", "addWatermarkText: word is empty", null);
        } else {
            kg8.K("SpringFestivalWatermarkDrawEngineImpl", "addWatermarkText: deviceName is empty", null);
        }
        if (k4l == null) {
        }
    }

    public final LinearGradient e(float f, SpringFestivalBgColor springFestivalBgColor) {
        int i;
        int[] iArr;
        if (springFestivalBgColor == null) {
            i = -1;
        } else {
            i = a.f6616a[springFestivalBgColor.ordinal()];
        }
        Lazy lazy = this.u;
        if (i == 1) {
            iArr = (int[]) lazy.getValue();
        } else if (i != 2) {
            iArr = (int[]) lazy.getValue();
        } else {
            iArr = (int[]) this.v.getValue();
        }
        return new LinearGradient(0.0f, 0.0f, f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
    }
}
