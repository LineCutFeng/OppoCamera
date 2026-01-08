package com.coui.appcompat.edittext;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.EditText;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.aiunit.vision.kw5;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUICutoutDrawable extends GradientDrawable {
    private int mSavedLayer;
    private final Paint mCutoutPaint = new Paint(1);
    private final RectF mCutoutBounds = new RectF();

    /* loaded from: classes5.dex */
    public static final class COUICollapseTextHelper {
        private static final boolean DEBUG_DRAW = false;
        public static final int DEFAULT_HINT_LINES = 1;
        public static final int MAX_HINT_LINES = 3;
        private static final float POINT_001 = 0.001f;
        private static final float SCALE_MY = 1.3f;
        private static final String TAG = "COUICollapseTextHelper";
        private boolean mBoundsChanged;
        private float mCollapsedDrawX;
        private float mCollapsedDrawY;
        private ColorStateList mCollapsedTextColor;
        private float mCurrentDrawX;
        private float mCurrentDrawY;
        private float mCurrentTextSize;
        private boolean mDrawTitle;
        private float mExpandedDrawX;
        private float mExpandedDrawY;
        private float mExpandedFraction;
        private ColorStateList mExpandedTextColor;
        private Bitmap mExpandedTitleTexture;
        private float mHintPaddingStart;
        private boolean mIsRtl;
        private Interpolator mPositionInterpolator;
        private float mScale;
        private int[] mState;
        private CharSequence mText;
        private final TextPaint mTextPaint;
        private Interpolator mTextSizeInterpolator;
        private CharSequence mTextToDraw;
        private float mTextureAscent;
        private float mTextureDescent;
        private Paint mTexturePaint;
        private final TextPaint mTmpPaint;
        private boolean mUseTexture;
        private final View mView;
        private static final boolean USE_SCALING_TEXTURE = false;
        private static final Paint DEBUG_DRAW_PAINT = null;
        private int mExpandedTextGravity = 16;
        private int mCollapsedTextGravity = 16;
        private float mExpandedTextSize = 30.0f;
        private float mCollapsedTextSize = 30.0f;
        private ArrayList<CharSequence> mTextToDrawList = new ArrayList<>();
        private int mHintLines = 1;
        private final Rect mCollapsedBounds = new Rect();
        private final Rect mExpandedBounds = new Rect();
        private final RectF mCurrentBounds = new RectF();

        public COUICollapseTextHelper(View view) {
            this.mView = view;
            TextPaint textPaint = new TextPaint((int) TsExtractor.TS_STREAM_TYPE_AC3);
            this.mTextPaint = textPaint;
            this.mTmpPaint = new TextPaint(textPaint);
        }

        private static int blendColors(int i, int i2, float f) {
            float f2 = 1.0f - f;
            return Color.argb((int) ((((float) Color.alpha(i2)) * f) + (((float) Color.alpha(i)) * f2)), (int) ((((float) Color.red(i2)) * f) + (((float) Color.red(i)) * f2)), (int) ((((float) Color.green(i2)) * f) + (((float) Color.green(i)) * f2)), (int) ((((float) Color.blue(i2)) * f) + (((float) Color.blue(i)) * f2)));
        }

        private void calculateBaseOffsets() {
            float f = this.mCurrentTextSize;
            calculateUsingTextSize(this.mCollapsedTextSize);
            float calculateTextWidth = calculateTextWidth();
            int absoluteGravity = GravityCompat.getAbsoluteGravity(this.mCollapsedTextGravity, this.mIsRtl ? 1 : 0);
            if (this.mHintLines <= 1) {
                int i = absoluteGravity & 112;
                if (i != 48) {
                    if (i != 80) {
                        this.mCollapsedDrawY = ((float) this.mCollapsedBounds.centerY()) + (((this.mTextPaint.descent() - this.mTextPaint.ascent()) / 2.0f) - this.mTextPaint.descent());
                    } else {
                        this.mCollapsedDrawY = (float) this.mCollapsedBounds.bottom;
                    }
                } else if (Locale.getDefault().getLanguage().equals("my")) {
                    this.mCollapsedDrawY = ((float) this.mCollapsedBounds.top) - (this.mTextPaint.ascent() * SCALE_MY);
                } else {
                    this.mCollapsedDrawY = ((float) this.mCollapsedBounds.top) - this.mTextPaint.ascent();
                }
            } else if (Locale.getDefault().getLanguage().equals("my")) {
                this.mCollapsedDrawY = ((float) this.mCollapsedBounds.top) - (this.mTextPaint.ascent() * SCALE_MY);
            } else {
                this.mCollapsedDrawY = ((float) this.mCollapsedBounds.top) - this.mTextPaint.ascent();
            }
            int i2 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
            if (i2 == 1) {
                this.mCollapsedDrawX = ((float) this.mCollapsedBounds.centerX()) - (calculateTextWidth / 2.0f);
            } else if (i2 != 5) {
                this.mCollapsedDrawX = (float) this.mCollapsedBounds.left;
            } else {
                this.mCollapsedDrawX = ((float) this.mCollapsedBounds.right) - calculateTextWidth;
            }
            calculateUsingTextSize(this.mExpandedTextSize);
            float calculateTextWidth2 = calculateTextWidth();
            int absoluteGravity2 = GravityCompat.getAbsoluteGravity(this.mExpandedTextGravity, this.mIsRtl ? 1 : 0);
            if (this.mHintLines > 1) {
                this.mExpandedDrawY = ((float) this.mExpandedBounds.top) - this.mTextPaint.ascent();
            } else {
                int i3 = absoluteGravity2 & 112;
                if (i3 == 48) {
                    this.mExpandedDrawY = ((float) this.mExpandedBounds.top) - this.mTextPaint.ascent();
                } else if (i3 != 80) {
                    this.mExpandedDrawY = ((float) this.mExpandedBounds.centerY()) + (((this.mTextPaint.getFontMetrics().bottom - this.mTextPaint.getFontMetrics().top) / 2.0f) - this.mTextPaint.getFontMetrics().bottom);
                } else {
                    this.mExpandedDrawY = (float) this.mExpandedBounds.bottom;
                }
            }
            int i4 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
            if (i4 == 1) {
                this.mExpandedDrawX = ((float) this.mExpandedBounds.centerX()) - (calculateTextWidth2 / 2.0f);
            } else if (i4 != 5) {
                this.mExpandedDrawX = (float) this.mExpandedBounds.left;
            } else {
                this.mExpandedDrawX = ((float) this.mExpandedBounds.right) - calculateTextWidth2;
            }
            clearTexture();
            setInterpolatedTextSize(f);
        }

        private void calculateCurrentOffsets() {
            calculateOffsets(this.mExpandedFraction);
        }

        private boolean calculateIsRtl(CharSequence charSequence) {
            return isRtlMode();
        }

        private void calculateOffsets(float f) {
            interpolateBounds(f);
            this.mCurrentDrawX = lerp(this.mExpandedDrawX, this.mCollapsedDrawX, f, this.mPositionInterpolator);
            this.mCurrentDrawY = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f, this.mPositionInterpolator);
            setInterpolatedTextSize(lerp(this.mExpandedTextSize, this.mCollapsedTextSize, f, this.mTextSizeInterpolator));
            if (this.mCollapsedTextColor != this.mExpandedTextColor) {
                this.mTextPaint.setColor(blendColors(getCurrentExpandedTextColor(), getCurrentCollapsedTextColor(), f));
            } else {
                this.mTextPaint.setColor(getCurrentCollapsedTextColor());
            }
            this.mView.postInvalidate();
        }

        private float calculateTextWidth() {
            float f;
            CharSequence charSequence = this.mTextToDraw;
            if (charSequence != null) {
                f = this.mTextPaint.measureText(charSequence, 0, charSequence.length());
            } else {
                f = 0.0f;
            }
            if (this.mHintLines <= 1 || this.mTextToDraw == null || this.mTextToDrawList.isEmpty()) {
                return f;
            }
            return Math.max(this.mTextPaint.measureText(this.mTextToDrawList.get(0).toString()), f);
        }

        private void calculateUsingTextSize(float f) {
            float f2;
            boolean z;
            boolean z2;
            if (this.mText != null) {
                float width = (float) this.mCollapsedBounds.width();
                float width2 = (float) this.mExpandedBounds.width();
                if (isClose(f, this.mCollapsedTextSize)) {
                    f2 = this.mCollapsedTextSize;
                    this.mScale = 1.0f;
                } else {
                    float f3 = this.mExpandedTextSize;
                    if (isClose(f, f3)) {
                        this.mScale = 1.0f;
                    } else {
                        this.mScale = f / this.mExpandedTextSize;
                    }
                    float f4 = this.mCollapsedTextSize / this.mExpandedTextSize;
                    if (width2 * f4 > width) {
                        width = Math.min(width / f4, width2);
                    } else {
                        width = width2;
                    }
                    f2 = f3;
                }
                if (width > 0.0f) {
                    if (this.mCurrentTextSize != f2 || this.mBoundsChanged) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.mCurrentTextSize = f2;
                    this.mBoundsChanged = false;
                } else {
                    z = false;
                }
                if (this.mTextToDraw == null || z) {
                    this.mTextPaint.setTextSize(this.mCurrentTextSize);
                    TextPaint textPaint = this.mTextPaint;
                    if (this.mScale != 1.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    textPaint.setLinearText(z2);
                    CharSequence ellipsize = TextUtils.ellipsize(this.mText, this.mTextPaint, width - this.mHintPaddingStart, TextUtils.TruncateAt.END);
                    if (!TextUtils.equals(ellipsize, this.mTextToDraw)) {
                        this.mTextToDraw = ellipsize;
                    }
                    if (this.mHintLines > 1 && !TextUtils.equals(ellipsize, this.mText) && this.mText.length() > ellipsize.length()) {
                        this.mTextToDrawList.clear();
                        int length = ellipsize.length();
                        if (TextUtils.equals(ellipsize, TextUtils.ellipsize(this.mText.subSequence(0, length), this.mTextPaint, width - this.mHintPaddingStart, TextUtils.TruncateAt.END))) {
                            length--;
                        }
                        this.mTextToDrawList.add(this.mText.subSequence(0, length));
                        CharSequence charSequence = this.mText;
                        setTextToDrawList(charSequence.subSequence(length, charSequence.length()), width - this.mHintPaddingStart);
                    }
                }
                this.mIsRtl = isRtlMode();
            }
        }

        private void clearTexture() {
            Bitmap bitmap = this.mExpandedTitleTexture;
            if (bitmap != null) {
                bitmap.recycle();
                this.mExpandedTitleTexture = null;
            }
        }

        private float constrain(float f, float f2, float f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }

        private void ensureExpandedTexture() {
            if (this.mExpandedTitleTexture == null && !this.mExpandedBounds.isEmpty() && !TextUtils.isEmpty(this.mTextToDraw)) {
                calculateOffsets(0.0f);
                this.mTextureAscent = this.mTextPaint.ascent();
                this.mTextureDescent = this.mTextPaint.descent();
                TextPaint textPaint = this.mTextPaint;
                CharSequence charSequence = this.mTextToDraw;
                int round = Math.round(textPaint.measureText(charSequence, 0, charSequence.length()));
                int round2 = Math.round(this.mTextureDescent - this.mTextureAscent);
                if (round > 0 && round2 > 0) {
                    this.mExpandedTitleTexture = Bitmap.createBitmap(round, round2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(this.mExpandedTitleTexture);
                    CharSequence charSequence2 = this.mTextToDraw;
                    canvas.drawText(charSequence2, 0, charSequence2.length(), 0.0f, ((float) round2) - this.mTextPaint.descent(), this.mTextPaint);
                    if (this.mTexturePaint == null) {
                        this.mTexturePaint = new Paint(3);
                    }
                }
            }
        }

        private int getCurrentExpandedTextColor() {
            int[] iArr = this.mState;
            if (iArr != null) {
                return this.mExpandedTextColor.getColorForState(iArr, 0);
            }
            return this.mExpandedTextColor.getDefaultColor();
        }

        private void getTextPaintCollapsed(TextPaint textPaint) {
            textPaint.setTextSize(this.mCollapsedTextSize);
        }

        private void interpolateBounds(float f) {
            this.mCurrentBounds.left = lerp((float) this.mExpandedBounds.left, (float) this.mCollapsedBounds.left, f, this.mPositionInterpolator);
            this.mCurrentBounds.top = lerp(this.mExpandedDrawY, this.mCollapsedDrawY, f, this.mPositionInterpolator);
            this.mCurrentBounds.right = lerp((float) this.mExpandedBounds.right, (float) this.mCollapsedBounds.right, f, this.mPositionInterpolator);
            this.mCurrentBounds.bottom = lerp((float) this.mExpandedBounds.bottom, (float) this.mCollapsedBounds.bottom, f, this.mPositionInterpolator);
        }

        private static boolean isClose(float f, float f2) {
            if (Math.abs(f - f2) < 0.001f) {
                return true;
            }
            return false;
        }

        private boolean isRtlMode() {
            if (this.mView.getLayoutDirection() == 1) {
                return true;
            }
            return false;
        }

        private static float lerp(float f, float f2, float f3) {
            return kw5.a(f2, f, f3, f);
        }

        private void onBoundsChanged() {
            boolean z;
            if (this.mCollapsedBounds.width() <= 0 || this.mCollapsedBounds.height() <= 0 || this.mExpandedBounds.width() <= 0 || this.mExpandedBounds.height() <= 0) {
                z = false;
            } else {
                z = true;
            }
            this.mDrawTitle = z;
        }

        private static boolean rectEquals(Rect rect, int i, int i2, int i3, int i4) {
            if (rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4) {
                return true;
            }
            return false;
        }

        private void setInterpolatedTextSize(float f) {
            boolean z;
            calculateUsingTextSize(f);
            if (!USE_SCALING_TEXTURE || this.mScale == 1.0f) {
                z = false;
            } else {
                z = true;
            }
            this.mUseTexture = z;
            if (z) {
                ensureExpandedTexture();
            }
            this.mView.postInvalidate();
        }

        private void setTextToDrawList(CharSequence charSequence, float f) {
            for (int i = 1; i < this.mHintLines; i++) {
                CharSequence ellipsize = TextUtils.ellipsize(charSequence, this.mTextPaint, f, TextUtils.TruncateAt.END);
                if (i == this.mHintLines - 1 || TextUtils.equals(ellipsize, charSequence)) {
                    this.mTextToDrawList.add(ellipsize);
                    return;
                }
                int length = ellipsize.length();
                if (TextUtils.equals(ellipsize, TextUtils.ellipsize(charSequence.subSequence(0, length), this.mTextPaint, f, TextUtils.TruncateAt.END))) {
                    length--;
                }
                this.mTextToDrawList.add(charSequence.subSequence(0, length));
                charSequence = charSequence.subSequence(length, charSequence.length());
            }
        }

        public float calculateCollapsedTextWidth() {
            if (this.mText == null) {
                return 0.0f;
            }
            getTextPaintCollapsed(this.mTmpPaint);
            TextPaint textPaint = this.mTmpPaint;
            CharSequence charSequence = this.mText;
            return textPaint.measureText(charSequence, 0, charSequence.length());
        }

        public void draw(Canvas canvas) {
            boolean z;
            float f;
            int i;
            int save = canvas.save();
            if (this.mTextToDraw == null || !this.mDrawTitle) {
                canvas.drawText(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, 0.0f, 0.0f, this.mTextPaint);
            } else {
                float f2 = this.mCurrentDrawX;
                float f3 = this.mCurrentDrawY;
                if (!this.mUseTexture || this.mExpandedTitleTexture == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    f = this.mTextureAscent * this.mScale;
                } else {
                    f = this.mTextPaint.ascent() * this.mScale;
                    this.mTextPaint.descent();
                }
                if (z) {
                    f3 += f;
                }
                float f4 = this.mScale;
                if (f4 != 1.0f) {
                    canvas.scale(f4, f4, f2, f3);
                }
                if (z) {
                    canvas.drawBitmap(this.mExpandedTitleTexture, f2, f3, this.mTexturePaint);
                } else if (this.mHintLines != 1 && this.mTextToDrawList.size() > 1) {
                    View view = this.mView;
                    if (view instanceof EditText) {
                        i = ((EditText) view).getLineHeight();
                    } else {
                        i = 0;
                    }
                    for (int i2 = 0; i2 < this.mTextToDrawList.size(); i2++) {
                        int i3 = i * i2;
                        CharSequence charSequence = this.mTextToDrawList.get(i2);
                        if (isRtlMode()) {
                            canvas.drawText(charSequence, 0, charSequence.length(), Math.max(0.0f, f2 - this.mHintPaddingStart), f3 + ((float) i3), this.mTextPaint);
                        } else {
                            canvas.drawText(charSequence, 0, charSequence.length(), this.mHintPaddingStart + f2, f3 + ((float) i3), this.mTextPaint);
                        }
                    }
                } else if (isRtlMode()) {
                    CharSequence charSequence2 = this.mTextToDraw;
                    canvas.drawText(charSequence2, 0, charSequence2.length(), Math.max(0.0f, f2 - this.mHintPaddingStart), f3, this.mTextPaint);
                } else {
                    CharSequence charSequence3 = this.mTextToDraw;
                    canvas.drawText(charSequence3, 0, charSequence3.length(), this.mHintPaddingStart + f2, f3, this.mTextPaint);
                }
            }
            canvas.restoreToCount(save);
        }

        public Rect getCollapsedBounds() {
            return this.mCollapsedBounds;
        }

        public void getCollapsedTextActualBounds(RectF rectF) {
            float f;
            float f2;
            boolean calculateIsRtl = calculateIsRtl(this.mText);
            if (!calculateIsRtl) {
                f = (float) this.mCollapsedBounds.left;
            } else {
                f = ((float) this.mCollapsedBounds.right) - calculateCollapsedTextWidth();
            }
            rectF.left = f;
            Rect rect = this.mCollapsedBounds;
            rectF.top = (float) rect.top;
            if (!calculateIsRtl) {
                f2 = calculateCollapsedTextWidth() + f;
            } else {
                f2 = (float) rect.right;
            }
            rectF.right = f2;
            rectF.bottom = getCollapsedTextHeight() + ((float) this.mCollapsedBounds.top);
        }

        public ColorStateList getCollapsedTextColor() {
            return this.mCollapsedTextColor;
        }

        public int getCollapsedTextGravity() {
            return this.mCollapsedTextGravity;
        }

        public float getCollapsedTextHeight() {
            getTextPaintCollapsed(this.mTmpPaint);
            if (Locale.getDefault().getLanguage().equals("my")) {
                return (-this.mTmpPaint.ascent()) * SCALE_MY;
            }
            return -this.mTmpPaint.ascent();
        }

        public float getCollapsedTextSize() {
            return this.mCollapsedTextSize;
        }

        public int getCurrentCollapsedTextColor() {
            ColorStateList colorStateList = this.mCollapsedTextColor;
            if (colorStateList == null) {
                return 0;
            }
            int[] iArr = this.mState;
            if (iArr != null) {
                return colorStateList.getColorForState(iArr, 0);
            }
            return colorStateList.getDefaultColor();
        }

        public Rect getExpandedBounds() {
            return this.mExpandedBounds;
        }

        public float getExpandedFraction() {
            return this.mExpandedFraction;
        }

        public ColorStateList getExpandedTextColor() {
            return this.mExpandedTextColor;
        }

        public int getExpandedTextGravity() {
            return this.mExpandedTextGravity;
        }

        public float getExpandedTextSize() {
            return this.mExpandedTextSize;
        }

        public float getExpansionFraction() {
            return this.mExpandedFraction;
        }

        public float getHintHeight() {
            getTextPaintCollapsed(this.mTmpPaint);
            float descent = this.mTmpPaint.descent() - this.mTmpPaint.ascent();
            if (Locale.getDefault().getLanguage().equals("my")) {
                return descent * SCALE_MY;
            }
            return descent;
        }

        public CharSequence getText() {
            return this.mText;
        }

        public final boolean isStateful() {
            ColorStateList colorStateList;
            ColorStateList colorStateList2 = this.mCollapsedTextColor;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = this.mExpandedTextColor) == null || !colorStateList.isStateful())) {
                return false;
            }
            return true;
        }

        public void recalculate() {
            if (this.mView.getHeight() > 0 && this.mView.getWidth() > 0) {
                calculateBaseOffsets();
                calculateCurrentOffsets();
            }
        }

        public void setCollapsedBounds(int i, int i2, int i3, int i4) {
            if (!rectEquals(this.mCollapsedBounds, i, i2, i3, i4)) {
                this.mCollapsedBounds.set(i, i2, i3, i4);
                this.mBoundsChanged = true;
                onBoundsChanged();
                Log.d(TAG, "setCollapsedBounds: " + this.mCollapsedBounds);
            }
        }

        public void setCollapsedTextAppearance(int i, ColorStateList colorStateList) {
            this.mCollapsedTextColor = colorStateList;
            this.mCollapsedTextSize = (float) i;
            recalculate();
        }

        public void setCollapsedTextColor(ColorStateList colorStateList) {
            if (this.mCollapsedTextColor != colorStateList) {
                this.mCollapsedTextColor = colorStateList;
                recalculate();
            }
        }

        public void setCollapsedTextGravity(int i) {
            if (this.mCollapsedTextGravity != i) {
                this.mCollapsedTextGravity = i;
                recalculate();
            }
        }

        public void setCollapsedTextSize(float f) {
            if (this.mCollapsedTextSize != f) {
                this.mCollapsedTextSize = f;
                recalculate();
            }
        }

        public void setExpandedBounds(int i, int i2, int i3, int i4) {
            if (!rectEquals(this.mExpandedBounds, i, i2, i3, i4)) {
                this.mExpandedBounds.set(i, i2, i3, i4);
                this.mBoundsChanged = true;
                onBoundsChanged();
                Log.d(TAG, "setExpandedBounds: " + this.mExpandedBounds);
            }
        }

        public void setExpandedTextColor(ColorStateList colorStateList) {
            if (this.mExpandedTextColor != colorStateList) {
                this.mExpandedTextColor = colorStateList;
                recalculate();
            }
        }

        public void setExpandedTextGravity(int i) {
            if (this.mExpandedTextGravity != i) {
                this.mExpandedTextGravity = i;
                recalculate();
            }
        }

        public void setExpandedTextSize(float f) {
            if (this.mExpandedTextSize != f) {
                this.mExpandedTextSize = f;
                recalculate();
            }
        }

        public void setExpansionFraction(float f) {
            float constrain = constrain(f, 0.0f, 1.0f);
            if (constrain != this.mExpandedFraction) {
                this.mExpandedFraction = constrain;
                calculateCurrentOffsets();
            }
        }

        public void setHintLines(int i) {
            this.mHintLines = Math.min(3, Math.max(1, i));
        }

        public void setHintPaddingStart(float f) {
            if (f > 0.0f) {
                this.mHintPaddingStart = f;
            }
        }

        public void setPositionInterpolator(Interpolator interpolator) {
            this.mPositionInterpolator = interpolator;
            recalculate();
        }

        public final boolean setState(int[] iArr) {
            this.mState = iArr;
            if (!isStateful()) {
                return false;
            }
            recalculate();
            return true;
        }

        public void setText(CharSequence charSequence) {
            if (charSequence == null || !charSequence.equals(this.mText)) {
                this.mText = charSequence;
                this.mTextToDraw = null;
                this.mTextToDrawList.clear();
                clearTexture();
                recalculate();
            }
        }

        public void setTextSizeInterpolator(Interpolator interpolator) {
            this.mTextSizeInterpolator = interpolator;
            recalculate();
        }

        public void setTypefaces(Typeface typeface) {
            COUIChangeTextUtil.adaptBoldAndMediumFont((Paint) this.mTextPaint, true);
            COUIChangeTextUtil.adaptBoldAndMediumFont((Paint) this.mTmpPaint, true);
            recalculate();
        }

        private int constrain(int i, int i2, int i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }

        private static float lerp(float f, float f2, float f3, Interpolator interpolator) {
            if (interpolator != null) {
                f3 = interpolator.getInterpolation(f3);
            }
            return lerp(f, f2, f3);
        }
    }

    public COUICutoutDrawable() {
        setPaintStyles();
    }

    private void postDraw(Canvas canvas) {
        if (!useHardwareLayer(getCallback())) {
            canvas.restoreToCount(this.mSavedLayer);
        }
    }

    private void preDraw(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (useHardwareLayer(callback)) {
            ((View) callback).setLayerType(2, null);
        } else {
            saveCanvasLayer(canvas);
        }
    }

    private void saveCanvasLayer(Canvas canvas) {
        this.mSavedLayer = canvas.saveLayer(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), null);
    }

    private void setPaintStyles() {
        this.mCutoutPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mCutoutPaint.setColor(-1);
        this.mCutoutPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    private boolean useHardwareLayer(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        preDraw(canvas);
        super.draw(canvas);
        canvas.drawRect(this.mCutoutBounds, this.mCutoutPaint);
        postDraw(canvas);
    }

    public RectF getCutout() {
        return this.mCutoutBounds;
    }

    public boolean hasCutout() {
        return !this.mCutoutBounds.isEmpty();
    }

    public void removeCutout() {
        setCutout(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public void setCutout(float f, float f2, float f3, float f4) {
        RectF rectF = this.mCutoutBounds;
        if (f != rectF.left || f2 != rectF.top || f3 != rectF.right || f4 != rectF.bottom) {
            rectF.set(f, f2, f3, f4);
            invalidateSelf();
        }
    }

    public void setCutout(RectF rectF) {
        setCutout(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
