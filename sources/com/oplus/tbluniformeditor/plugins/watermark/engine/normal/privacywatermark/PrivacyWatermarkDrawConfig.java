package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.k2n;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.data.WatermarkInfo;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;

/* loaded from: classes4.dex */
public class PrivacyWatermarkDrawConfig extends BaseDrawConfig {
    private static final int ADDITIONAL_LINE = 1;
    private static final float SHADOW_LAYER_ALPHA = 0.4f;
    private static final float SHADOW_LAYER_BLUE = 255.0f;
    private static final float SHADOW_LAYER_GREEN = 255.0f;
    private static final float SHADOW_LAYER_RED = 255.0f;
    private static final String TAG = e93.d("PrivacyWatermarkDrawConfig");
    @Nullable
    private String privacyContent;
    @NonNull
    private TextPaint privacyWatermarkPaint;
    @NonNull
    private TextPaint privacyWatermarkTextStrokePaint;
    private float textSize = getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_text_size);
    private float textMargin = getFloat(R.dimen.graphiceditorability_privacy_watermark_text_margin);
    private float textMarginTop = getFloat(R.dimen.graphiceditorability_privacy_watermark_text_margin_top);

    public PrivacyWatermarkDrawConfig(@NonNull Context context, @NonNull WatermarkInfo watermarkInfo, float f, float f2, float f3) {
        super(context, watermarkInfo, f, f2, f3);
        String str;
        if (watermarkInfo.getPrivacyWatermarkParams() != null) {
            str = watermarkInfo.getPrivacyWatermarkParams().getContent();
        } else {
            str = null;
        }
        this.privacyContent = str;
        this.privacyWatermarkPaint = obtainPrivacyWatermarkPaint();
        this.privacyWatermarkTextStrokePaint = obtainPrivacyWatermarkTextStrokePaint();
        setCaptureRect(new RectF(0.0f, getFloat(R.dimen.graphiceditorability_logo_left_top_margin_top), f2, f3));
    }

    private float getTextWidth(String str) {
        return (float) Math.ceil((double) Layout.getDesiredWidth(str, this.privacyWatermarkPaint));
    }

    private TextPaint obtainPrivacyWatermarkPaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_text_size));
        textPaint.setColor(getContext().getResources().getColor(R.color.graphiceditorability_privacy_watermark_text_paint_color, null));
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setFlags(1);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 700"));
        textPaint.setShadowLayer(0.0f, 0.0f, getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_shadow_y), Color.argb((float) SHADOW_LAYER_ALPHA, 255.0f, 255.0f, 255.0f));
        return textPaint;
    }

    private TextPaint obtainPrivacyWatermarkTextStrokePaint() {
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_text_size));
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        textPaint.setColor(getContext().getResources().getColor(R.color.graphiceditorability_privacy_watermark_text_paint_stroke_color, null));
        textPaint.setStrokeWidth(getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_stroke_width));
        textPaint.setFlags(1);
        textPaint.setTypeface(k2n.c(getContext(), "'wght' 700"));
        textPaint.setShadowLayer(0.0f, 0.0f, getFloat(R.dimen.graphiceditorability_privacy_watermark_paint_shadow_y), Color.argb((float) SHADOW_LAYER_ALPHA, 255.0f, 255.0f, 255.0f));
        return textPaint;
    }

    public float getContentHeightWithMargin() {
        return this.textSize + this.textMarginTop;
    }

    public float getContentWidthWithMargin(@NonNull String str) {
        return getTextWidth(str) + this.textMargin;
    }

    public float getDiagonalLength() {
        return (float) Math.hypot((double) getCaptureRect().width(), (double) getCaptureRect().height());
    }

    public int getMaxNumOfLine(@NonNull String str) {
        return (int) ((float) Math.ceil((double) (getDiagonalLength() / getContentWidthWithMargin(str))));
    }

    public int getMaxNumOfRow() {
        return (int) ((float) Math.ceil((double) (getDiagonalLength() / (this.textSize + this.textMarginTop))));
    }

    @Nullable
    public String getPrivacyContent() {
        return this.privacyContent;
    }

    @NonNull
    public TextPaint getPrivacyWatermarkPaint() {
        return this.privacyWatermarkPaint;
    }

    @NonNull
    public TextPaint getPrivacyWatermarkTextStrokePaint() {
        return this.privacyWatermarkTextStrokePaint;
    }

    public float getTextSize() {
        return this.textSize;
    }

    public void setPrivacyContent(@Nullable String str) {
        this.privacyContent = str;
    }

    public void setPrivacyWatermarkPaint(@NonNull TextPaint textPaint) {
        this.privacyWatermarkPaint = textPaint;
    }

    public void setPrivacyWatermarkTextStrokePaint(@NonNull TextPaint textPaint) {
        this.privacyWatermarkTextStrokePaint = textPaint;
    }
}
