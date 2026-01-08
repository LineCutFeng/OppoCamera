package com.oplus.tbluniformeditor.plugins.watermark.engine.normal.privacywatermark;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.watermark.R;
import com.oplus.tbluniformeditor.plugins.watermark.engine.BaseDrawConfig;
import com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark;

/* loaded from: classes4.dex */
public class PrivacyWatermarkDrawImpl implements IDrawNormalWatermark {
    private static final float PRIVACY_CONTENT_ROTATE_DEGREE = 315.0f;
    private static final String TAG = e93.d("PrivacyWatermarkDrawImpl");
    private PrivacyWatermarkDrawConfig privacyWatermarkDrawConfig;

    public PrivacyWatermarkDrawImpl(@NonNull BaseDrawConfig baseDrawConfig) {
        this.privacyWatermarkDrawConfig = (PrivacyWatermarkDrawConfig) baseDrawConfig;
    }

    private void drawPrivacyContent(Canvas canvas, String str) {
        String str2;
        if (str != null) {
            if (str.length() > 0) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                cj0.c(TAG, "drawPrivacyContent(): max line:" + this.privacyWatermarkDrawConfig.getMaxNumOfLine(str) + "; max row:" + this.privacyWatermarkDrawConfig.getMaxNumOfRow());
                canvas.translate(this.privacyWatermarkDrawConfig.getCaptureRect().left - ((this.privacyWatermarkDrawConfig.getDiagonalLength() - this.privacyWatermarkDrawConfig.getCaptureRect().width()) / 2.0f), this.privacyWatermarkDrawConfig.getCaptureRect().top - ((this.privacyWatermarkDrawConfig.getDiagonalLength() - this.privacyWatermarkDrawConfig.getCaptureRect().height()) / 2.0f));
                canvas.rotate(PRIVACY_CONTENT_ROTATE_DEGREE, this.privacyWatermarkDrawConfig.getDiagonalLength() / 2.0f, this.privacyWatermarkDrawConfig.getDiagonalLength() / 2.0f);
                int maxNumOfLine = this.privacyWatermarkDrawConfig.getMaxNumOfLine(str);
                for (int i = 0; i < maxNumOfLine; i++) {
                    int maxNumOfRow = this.privacyWatermarkDrawConfig.getMaxNumOfRow();
                    for (int i2 = 0; i2 < maxNumOfRow; i2++) {
                        float f = (this.privacyWatermarkDrawConfig.getFloat(R.dimen.graphiceditorability_privacy_watermark_text_margin_start) * ((float) (i2 % 2))) + (this.privacyWatermarkDrawConfig.getContentWidthWithMargin(str) * ((float) i));
                        float contentHeightWithMargin = this.privacyWatermarkDrawConfig.getContentHeightWithMargin() * ((float) i2);
                        canvas.drawText(str, f, contentHeightWithMargin, this.privacyWatermarkDrawConfig.getPrivacyWatermarkTextStrokePaint());
                        canvas.drawText(str, f, contentHeightWithMargin, this.privacyWatermarkDrawConfig.getPrivacyWatermarkPaint());
                    }
                }
            }
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    public void drawContent(@NonNull Canvas canvas) {
        drawPrivacyContent(canvas, this.privacyWatermarkDrawConfig.getPrivacyContent());
    }

    @Override // com.oplus.tbluniformeditor.plugins.watermark.engine.IDrawNormalWatermark
    @NonNull
    public RectF getDisplayRectF() {
        return this.privacyWatermarkDrawConfig.getCaptureRect();
    }
}
