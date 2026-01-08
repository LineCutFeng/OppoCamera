package com.coui.appcompat.textutil;

import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;

/* loaded from: classes5.dex */
public class COUIChangeTextUtil {
    private static final int DRAGONFLY_TINY_SCREEN_DENSITY = 296;
    private static final int FLAMINGO_TINY_SCREEN_DENSITY = 300;
    public static final int G1 = 1;
    public static final int G2 = 2;
    public static final int G3 = 3;
    public static final int G4 = 4;
    public static final int G5 = 5;
    public static final float H1 = 0.9f;
    public static final float H2 = 1.0f;
    public static final float H3 = 1.15f;
    public static final float H4 = 1.35f;
    public static final float H5 = 1.6f;
    public static final String MEDIUM_FONT = "sans-serif-medium";
    public static final float[] SCALE_LEVEL = {0.9f, 1.0f, 1.15f, 1.35f, 1.6f};
    private static final String TAG = "COUIChangeTextUtil";
    private static final float TINY_SCREEN_FONT_SCALE = 1.0f;
    private static final int TINY_SCREEN_SMALLEST_SCREEN_WIDTH_DP = 210;

    public static void adaptBoldAndMediumFont(TextView textView, boolean z) {
        if (textView == null) {
            return;
        }
        if (COUIVersionUtil.getOSVersionCode() < 12) {
            textView.getPaint().setFakeBoldText(z);
        } else {
            textView.setTypeface(z ? Typeface.create(MEDIUM_FONT, 0) : Typeface.DEFAULT);
        }
    }

    public static void adaptFontSize(@NonNull TextView textView, int i) {
        float textSize = textView.getTextSize();
        Configuration configuration = textView.getResources().getConfiguration();
        textView.getResources().getDisplayMetrics();
        float f = configuration.fontScale;
        int i2 = configuration.densityDpi;
        if (i2 == 300 || i2 == 296 || configuration.smallestScreenWidthDp <= 210) {
            f = 1.0f;
        }
        textView.setTextSize(0, getSuitableFontSize(textSize, f, i));
    }

    public static int binarySearchForOptimalTextViewWidth(TextView textView, int i, int i2, int i3, int i4) {
        if (i <= 0) {
            COUILog.e(TAG, "Line count should be greater than 0!");
            return 0;
        } else if (i2 < 0 || i3 < 0) {
            COUILog.e(TAG, "Width should be greater than 0!");
            return 0;
        } else if (i2 > i3) {
            COUILog.e(TAG, "Max width should be greater than min width!");
            return 0;
        } else if (i4 < 0) {
            COUILog.e(TAG, "Padding should be greater than 0!");
            return 0;
        } else {
            int i5 = i2 - i4;
            int i6 = i3 - i4;
            if (i5 < 0) {
                COUILog.e(TAG, "Min width should be greater than horizontal padding!");
                return 0;
            }
            int i7 = (i5 + i6) / 2;
            while (i5 <= i6) {
                i7 = (i5 + i6) / 2;
                int measureTextLineCount = measureTextLineCount(textView, i7, 0);
                int i8 = i7 - 1;
                int measureTextLineCount2 = measureTextLineCount(textView, i8, 0);
                if (measureTextLineCount <= i && measureTextLineCount2 > i) {
                    break;
                } else if (measureTextLineCount2 <= i) {
                    i6 = i8;
                } else {
                    i5 = i7 + 1;
                }
            }
            return i7 + i4;
        }
    }

    public static float getDpG2Size(float f, float f2) {
        if (f2 < 1.15f) {
            return f * 1.0f;
        }
        return f * 1.15f;
    }

    public static float getG3FontSize(float f, float f2) {
        float round = (float) Math.round(f / f2);
        if (f2 <= 1.0f) {
            return f;
        }
        if (f2 < 1.6f) {
            return round * 1.15f;
        }
        return round * 1.15f;
    }

    private static float getSuitableFontScale(float f, int i) {
        if (i < 2) {
            return f;
        }
        float[] fArr = SCALE_LEVEL;
        if (i > fArr.length) {
            i = fArr.length;
        }
        if (i != 2) {
            if (i != 3) {
                float f2 = fArr[i - 1];
                if (f > f2) {
                    return f2;
                }
                return f;
            } else if (f < 1.15f) {
                return 1.0f;
            } else {
                if (f < 1.6f) {
                    return 1.15f;
                }
                return 1.35f;
            }
        } else if (f < 1.15f) {
            return 1.0f;
        } else {
            return 1.15f;
        }
    }

    public static float getSuitableFontSize(float f, float f2, int i) {
        if (i < 2) {
            return f;
        }
        float[] fArr = SCALE_LEVEL;
        if (i > fArr.length) {
            i = fArr.length;
        }
        float round = (float) Math.round(f / f2);
        if (i != 2) {
            if (i != 3) {
                float f3 = fArr[i - 1];
                if (f2 > f3) {
                    return round * f3;
                }
                return round * f2;
            } else if (f2 < 1.15f) {
                return round * 1.0f;
            } else {
                if (f2 < 1.6f) {
                    return round * 1.15f;
                }
                return round * 1.35f;
            }
        } else if (f2 < 1.15f) {
            return round * 1.0f;
        } else {
            return round * 1.15f;
        }
    }

    public static int measureTextLineCount(TextView textView, int i, int i2) {
        if (i2 < 0 || i <= i2) {
            COUILog.e(TAG, "Illegal width or padding!");
            return 0;
        } else if (textView == null) {
            return 0;
        } else {
            return StaticLayout.Builder.obtain(textView.getText(), 0, textView.getText().length(), textView.getPaint(), i - i2).setAlignment(Layout.Alignment.ALIGN_CENTER).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).build().getLineCount();
        }
    }

    public static void adaptBoldAndMediumFont(Paint paint, boolean z) {
        if (paint == null) {
            return;
        }
        if (COUIVersionUtil.getOSVersionCode() < 12) {
            paint.setFakeBoldText(z);
        } else {
            paint.setTypeface(z ? Typeface.create(MEDIUM_FONT, 0) : Typeface.DEFAULT);
        }
    }
}
