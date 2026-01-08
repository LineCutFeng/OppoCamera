package com.oplus.tbluniformeditor.plugins.watermark.engine.springfestival;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalBgColor;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalParams;
import com.oplus.tbluniformeditor.plugins.watermark.data.SpringFestivalStyle;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkCode;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkEditResult;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkDrawEngineImpl;

/* loaded from: classes4.dex */
public class SpringFestivalWatermarkDrawEngineImpl extends FrameWatermarkDrawEngineImpl {
    private static final float DRAGON_BITMAP_BOTTOM_RADIO_GREETING = 0.85f;
    private static final float DRAGON_BITMAP_BOTTOM_RADIO_LOTS = 0.5f;
    private static final float DRAGON_BITMAP_LEFT_RADIO_LOTS = 0.17f;
    private static final float DRAGON_BITMAP_RIGHT_RADIO_LOTS = 0.82f;
    private static final float DRAGON_BITMAP_TOP_RADIO_GREETING = 3.0f;
    private static final float DRAGON_BITMAP_TOP_RADIO_LOTS = 0.13f;
    private static final float DRAGON_BITMAP_WIDTH_RADIO = 0.55f;
    private static final String TAG = e93.d("SpringFestivalWatermarkDrawEngineImpl");
    private static final float TEXT_LETTER_SPACING = 0.05f;
    private int[] blackColors;
    private int[] goldColors;
    private PointF photoModelStartPoint = new PointF();
    private PointF wordsStartPoint = new PointF();
    private TextPaint deviceNamePaint = new TextPaint();
    private TextPaint springFestivalWordsPaint = new TextPaint();
    private float deviceNameSize = 0.0f;
    private float blessWordSize = 0.0f;
    private float minDeviceNameSize = 0.0f;
    private int sizeStep = 2;

    /* renamed from: com.oplus.tbluniformeditor.plugins.watermark.engine.springfestival.SpringFestivalWatermarkDrawEngineImpl$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle;

        static {
            int[] iArr = new int[SpringFestivalStyle.values().length];
            $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle = iArr;
            try {
                iArr[SpringFestivalStyle.LOTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle[SpringFestivalStyle.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle[SpringFestivalStyle.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void addWatermarkText(WatermarkInfo watermarkInfo, float f, Canvas canvas, int i, int i2) {
        SpringFestivalParams springFestivalParams;
        drawContent(f, canvas, i, i2, watermarkInfo);
        if (watermarkInfo != null && (springFestivalParams = watermarkInfo.getSpringFestivalParams()) != null && springFestivalParams.getStyle() == SpringFestivalStyle.LOTS) {
            addWordsRoundPoint(i, i2, f, canvas, springFestivalParams.getBgColor());
        }
    }

    private void addWordsRoundPoint(int i, int i2, float f, Canvas canvas, SpringFestivalBgColor springFestivalBgColor) {
        Drawable drawable;
        if (springFestivalBgColor == SpringFestivalBgColor.GOLD) {
            drawable = this.context.getDrawable(R.drawable.ic_black_words);
        } else {
            drawable = this.context.getDrawable(R.drawable.ic_gold_words);
        }
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_margin_end) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_round_margin) * f;
        float f4 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_round_width) * f;
        float f5 = (this.wordsStartPoint.x - f3) - f4;
        float f6 = (((float) i2) - ((this.watermarkHeight - f4) / 2.0f)) - f4;
        float f7 = (((float) i) - f2) + f3;
        if (drawable != null) {
            int i3 = (int) f6;
            int i4 = (int) (f6 + f4);
            drawable.setBounds((int) f5, i3, (int) (f5 + f4), i4);
            drawable.draw(canvas);
            drawable.setBounds((int) f7, i3, (int) (f7 + f4), i4);
            drawable.draw(canvas);
        }
    }

    private void drawBackground(SpringFestivalStyle springFestivalStyle, int i, Rect rect, Canvas canvas) {
        Bitmap bitmap;
        int i2 = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle[springFestivalStyle.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.bg_spring_festival_greeting);
            } else {
                bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.bg_spring_festival_custom);
            }
        } else if (i == SpringFestivalBgColor.RED.ordinal()) {
            bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.bg_spring_festival_lots_red);
        } else {
            bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.bg_spring_festival_lots_glod);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, (Paint) null);
        bitmap.recycle();
    }

    private void drawContent(float f, Canvas canvas, int i, int i2, WatermarkInfo watermarkInfo) {
        String str;
        String str2;
        SpringFestivalStyle springFestivalStyle;
        float f2;
        float f3;
        SpringFestivalBgColor springFestivalBgColor = null;
        if (watermarkInfo == null || watermarkInfo.getContent() == null) {
            str = null;
        } else {
            str = watermarkInfo.getContent().getDeviceName();
        }
        if (watermarkInfo == null || watermarkInfo.getSpringFestivalParams() == null) {
            str2 = null;
        } else {
            str2 = watermarkInfo.getSpringFestivalParams().getContent();
        }
        if (str != null && !iyl.a(str2) && str2 != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            this.deviceNamePaint.getTextBounds(str, 0, str.length(), rect);
            this.springFestivalWordsPaint.getTextBounds(str2, 0, str2.length(), rect2);
            this.photoModelStartPoint.x = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_phone_model_margin_left) * f;
            float width = this.photoModelStartPoint.x + ((float) rect.width());
            SpringFestivalParams springFestivalParams = watermarkInfo.getSpringFestivalParams();
            if (springFestivalParams != null) {
                springFestivalStyle = springFestivalParams.getStyle();
            } else {
                springFestivalStyle = null;
            }
            if (springFestivalStyle == SpringFestivalStyle.LOTS) {
                f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_round_width) * f;
                f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_round_margin) * f;
            } else {
                f3 = 0.0f;
                f2 = 0.0f;
            }
            PointF pointF = this.wordsStartPoint;
            float f4 = ((float) i) - (this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_margin_end) * f);
            pointF.x = f4 - ((float) rect2.width());
            float f5 = ((this.wordsStartPoint.x - f3) - f2) - (this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_text_margin) * f);
            while (f5 < width) {
                float f6 = this.deviceNameSize;
                if (f6 <= this.minDeviceNameSize) {
                    break;
                }
                int i3 = this.sizeStep;
                float f7 = f6 - ((float) i3);
                this.deviceNameSize = f7;
                this.blessWordSize -= (float) i3;
                this.deviceNamePaint.setTextSize(f7);
                this.springFestivalWordsPaint.setTextSize(this.blessWordSize);
                this.deviceNamePaint.getTextBounds(str, 0, str.length(), rect);
                this.springFestivalWordsPaint.getTextBounds(str2, 0, str2.length(), rect2);
                width = this.photoModelStartPoint.x + ((float) rect.width());
                this.wordsStartPoint.x = f4 - ((float) rect2.width());
            }
            if (springFestivalParams != null) {
                springFestivalBgColor = springFestivalParams.getBgColor();
            }
            drawDeviceName(str, f, canvas, i2, springFestivalBgColor, rect);
            drawSpringFestivalWords(str2, f, canvas, i, watermarkInfo, rect2);
        } else if (iyl.a(str2)) {
            cj0.m(TAG, "addWatermarkText: word is empty", null);
        } else {
            cj0.m(TAG, "addWatermarkText: deviceName is empty", null);
        }
    }

    private void drawDeviceName(String str, float f, Canvas canvas, int i, SpringFestivalBgColor springFestivalBgColor, Rect rect) {
        this.deviceNamePaint.getTextBounds(str, 0, str.length(), rect);
        this.deviceNamePaint.setShader(getPaintShader((float) rect.width(), springFestivalBgColor));
        int height = rect.height();
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_phone_model_margin_left) * f;
        PointF pointF = this.photoModelStartPoint;
        pointF.x = f2;
        float f3 = ((float) i) - ((this.watermarkHeight - ((float) height)) / 2.0f);
        pointF.y = f3;
        this.wordsStartPoint.y = f3;
        canvas.drawText(str, f2, pointF.y, this.deviceNamePaint);
    }

    private void drawDragonBitmap(Rect rect, int i, Canvas canvas, SpringFestivalStyle springFestivalStyle) {
        Rect rect2;
        Bitmap bitmap;
        int i2 = AnonymousClass1.$SwitchMap$com$oplus$tbluniformeditor$plugins$watermark$data$SpringFestivalStyle[springFestivalStyle.ordinal()];
        if (i2 == 1) {
            if (i == SpringFestivalBgColor.GOLD.ordinal()) {
                bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_dragon_lots_glod);
            } else {
                bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_dragon_lots_red);
            }
            rect2 = new Rect((int) (((float) bitmap.getWidth()) * DRAGON_BITMAP_LEFT_RADIO_LOTS), (int) (((float) bitmap.getHeight()) * DRAGON_BITMAP_TOP_RADIO_LOTS), (int) (((float) bitmap.getWidth()) * DRAGON_BITMAP_RIGHT_RADIO_LOTS), (int) (((float) bitmap.getHeight()) * 0.5f));
        } else if (i2 == 2) {
            bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_dragon_custom);
            rect2 = new Rect(0, (int) (((float) bitmap.getHeight()) / 3.0f), bitmap.getWidth(), (int) (((float) bitmap.getHeight()) * DRAGON_BITMAP_BOTTOM_RADIO_GREETING));
        } else if (i2 != 3) {
            bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_dragon_greeting);
            rect2 = null;
        } else {
            bitmap = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_dragon_greeting);
            rect2 = new Rect(0, (int) (((float) bitmap.getHeight()) / 3.0f), bitmap.getWidth(), (int) (((float) bitmap.getHeight()) * DRAGON_BITMAP_BOTTOM_RADIO_GREETING));
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
            bitmap.recycle();
            return;
        }
        cj0.f(TAG, "drawDragonBitmap: dragonBitmap is null", null);
    }

    private void drawFortuneBitmap(int i, int i2, float f, Canvas canvas) {
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_fortune_icon_height) * f;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_fortune_icon_margin_end) * f;
        float f4 = (float) i;
        float f5 = ((float) i2) + (this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_fortune_icon_margin_top) * f);
        Rect rect = new Rect((int) ((f4 - (this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_fortune_icon_width) * f)) - f3), (int) f5, (int) (f4 - f3), (int) (f2 + f5));
        Bitmap decodeResource = BitmapFactory.decodeResource(this.context.getResources(), R.drawable.ic_fortune);
        canvas.drawBitmap(decodeResource, (Rect) null, rect, (Paint) null);
        decodeResource.recycle();
    }

    private void drawSpringFestivalWords(String str, float f, Canvas canvas, int i, WatermarkInfo watermarkInfo, Rect rect) {
        SpringFestivalBgColor springFestivalBgColor;
        this.springFestivalWordsPaint.getTextBounds(str, 0, str.length(), rect);
        float width = (float) rect.width();
        this.wordsStartPoint.x = (((float) i) - (this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_words_margin_end) * f)) - width;
        if (watermarkInfo == null || watermarkInfo.getSpringFestivalParams() == null) {
            springFestivalBgColor = null;
        } else {
            springFestivalBgColor = watermarkInfo.getSpringFestivalParams().getBgColor();
        }
        this.springFestivalWordsPaint.setShader(getPaintShader(width, springFestivalBgColor));
        PointF pointF = this.wordsStartPoint;
        canvas.drawText(str, pointF.x, pointF.y, this.springFestivalWordsPaint);
    }

    private Rect getDragonDstRect(int i, int i2, SpringFestivalStyle springFestivalStyle, float f, int i3) {
        float f2;
        float f3 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_dragon_icon_margin_end) * f;
        float f4 = (float) i;
        float min = Math.min(this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_dragon_icon_width) * f, DRAGON_BITMAP_WIDTH_RADIO * f4);
        SpringFestivalStyle springFestivalStyle2 = SpringFestivalStyle.LOTS;
        if (springFestivalStyle == springFestivalStyle2) {
            f2 = f4 - min;
        } else {
            f2 = (f4 - f3) - min;
        }
        if (springFestivalStyle != springFestivalStyle2) {
            f4 -= f3;
        }
        return new Rect((int) f2, i2, (int) f4, i3);
    }

    private Shader getPaintShader(float f, SpringFestivalBgColor springFestivalBgColor) {
        int[] iArr;
        if (springFestivalBgColor == SpringFestivalBgColor.GOLD) {
            iArr = this.blackColors;
        } else {
            iArr = this.goldColors;
        }
        return new LinearGradient(0.0f, 0.0f, f, 0.0f, iArr, (float[]) null, Shader.TileMode.MIRROR);
    }

    private void initDeviceNamePaint(float f) {
        this.deviceNamePaint.reset();
        this.deviceNamePaint.setFlags(1);
        this.deviceNamePaint.setLetterSpacing(0.05f);
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_text_size) * f;
        this.deviceNameSize = f2;
        this.deviceNamePaint.setTextSize(f2);
        this.deviceNamePaint.setTypeface(k2n.c(this.context, "'wght' 1000"));
    }

    private void initSpringFestivalWordsPaint(float f, Typeface typeface) {
        this.springFestivalWordsPaint.reset();
        this.springFestivalWordsPaint.setFlags(1);
        this.springFestivalWordsPaint.setLetterSpacing(0.05f);
        float f2 = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_text_size) * f;
        this.blessWordSize = f2;
        this.springFestivalWordsPaint.setTextSize(f2);
        this.springFestivalWordsPaint.setTypeface(typeface);
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkEngine
    @NonNull
    public WatermarkEditResult addWatermarkBackground(@NonNull Context context, @NonNull Bitmap bitmap, int i, @Nullable SpringFestivalStyle springFestivalStyle) {
        WatermarkEditResult watermarkEditResult = new WatermarkEditResult(false, WatermarkCode.DRAW_BACKGROUND, null, null, bitmap, null);
        if (bitmap.isRecycled()) {
            cj0.f(TAG, "[addWatermarkBackground] srcBitmap is recycled.", null);
            watermarkEditResult.setErrorMsg("[spring_festival] srcBitmap is recycled");
            return watermarkEditResult;
        }
        this.context = context;
        this.goldColors = new int[]{context.getColor(R.color.graphiceditorability_spring_festival_words_progress_gold_color_1), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_gold_color_2), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_gold_color_3), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_gold_color_4), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_gold_color_5)};
        this.blackColors = new int[]{this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_black_color_1), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_black_color_2), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_black_color_3), this.context.getColor(R.color.graphiceditorability_spring_festival_words_progress_black_color_4)};
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        float watermarkRealScale = getWatermarkRealScale(f, f2);
        float watermarkHeight = getWatermarkHeight(context, watermarkRealScale);
        this.watermarkHeight = watermarkHeight;
        int ceil = (int) Math.ceil((double) (watermarkHeight + f2));
        String str = TAG;
        StringBuilder a2 = bl2.a("[addWatermarkBackground] width: ", width, ", height: ", height, " realScale: ");
        a2.append(watermarkRealScale);
        a2.append(", watermarkHeight:");
        a2.append(this.watermarkHeight);
        a2.append(", watermarkBgBmpHeight:");
        a2.append(ceil);
        cj0.c(str, a2.toString());
        Bitmap d = BitmapUtil.d(width, ceil, bitmap.getConfig());
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null) {
            BitmapUtil.h(d, colorSpace, "create new bitmap");
        }
        Canvas canvas = new Canvas(d);
        canvas.save();
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, f, f2), (Paint) null);
        drawBackground(springFestivalStyle, i, new Rect(0, height, width, ceil), canvas);
        drawDragonBitmap(getDragonDstRect(width, height, springFestivalStyle, watermarkRealScale, ceil), i, canvas, springFestivalStyle);
        if (springFestivalStyle != SpringFestivalStyle.LOTS) {
            drawFortuneBitmap(width, height, watermarkRealScale, canvas);
        }
        canvas.restore();
        cj0.c(str, "[addWatermarkBackground], onPreCreate, newBmp width: " + d.getWidth() + ", newBmp height: " + d.getHeight());
        watermarkEditResult.setSuccess(true);
        watermarkEditResult.setBitmap(d);
        return watermarkEditResult;
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkDrawEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.hassel.FrameWatermarkEngineImpl, com.oplus.tbluniformeditor.plugins.watermark.engine.IWatermarkDraw
    public void addWatermarkImpl(@NonNull WatermarkInfo watermarkInfo, float f, @NonNull Canvas canvas, int i, int i2, boolean z) {
        this.watermarkHeight = getWatermarkHeight(this.context, f);
        this.minDeviceNameSize = this.context.getResources().getFloat(R.dimen.graphiceditorability_spring_festival_text_size_min) * f;
        initDeviceNamePaint(f);
        initSpringFestivalWordsPaint(f, watermarkInfo.getWatermarkTextTypeface());
        addWatermarkText(watermarkInfo, f, canvas, i, i2);
    }
}
