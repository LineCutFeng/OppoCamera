package com.coui.appcompat.poplist;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.graphics.OplusPath;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.poplist.R$color;
import com.support.poplist.R$styleable;

/* loaded from: classes5.dex */
public class RoundFrameLayout extends FrameLayout {
    public static final int CANVAS_CLIP = 0;
    private static final int MAX_COLOR = 255;
    public static final int OUTLINE_CLIP = 1;
    private static final String TAG = "RoundFrameLayout";
    private boolean mAllowDispatchEvent;
    private COUIBackgroundBlurBuilder mBackgroundBlurBuilder;
    private int mClipMode;
    private OplusPathAdapter mOplusPathAdapter;
    private float mOutlineAlpha;
    private final Rect mOutlineRect;
    private final Rect mOverrideRect;
    private Paint mPaint;
    private Path mPath;
    private float mRadius;
    private RectF mRectF;
    private float mRoundCornerRadius;
    private float mRoundCornerWeight;

    public RoundFrameLayout(Context context) {
        this(context, null);
    }

    private void dispatchDraw27(Canvas canvas) {
        canvas.saveLayer(this.mRectF, null, 31);
        super.dispatchDraw(canvas);
        canvas.drawPath(genPath(), this.mPaint);
        canvas.restore();
    }

    private void dispatchDraw28(Canvas canvas) {
        canvas.save();
        canvas.clipPath(genPath());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* access modifiers changed from: private */
    public boolean execute15SRC() {
        if ((RoundCornerUtil.getSmoothStyleType() != 0 || this.mRoundCornerWeight <= 0.0f) && !this.mBackgroundBlurBuilder.useBackgroundBlur()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean execute16SRC() {
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            return true;
        }
        return false;
    }

    private Path genPath() {
        this.mPath.reset();
        float f = this.mRoundCornerRadius;
        if (f == 0.0f) {
            f = this.mRadius;
        }
        if (!RoundCornerUtil.supportSRCCompatibleBlur(this.mBackgroundBlurBuilder.useBackgroundBlur())) {
            this.mPath.addRoundRect(this.mRectF, f, f, Path.Direction.CW);
        } else if (execute15SRC()) {
            new OplusPath(this.mPath).addSmoothRoundRect(this.mRectF, f, this.mRoundCornerWeight, Path.Direction.CW);
        } else if (execute16SRC()) {
            if (this.mOplusPathAdapter == null) {
                this.mOplusPathAdapter = new OplusPathAdapter(this.mPath, 1);
            }
            this.mOplusPathAdapter.addSmoothRoundRect(this.mRectF, f, f, Path.Direction.CCW);
        } else {
            this.mPath.addRoundRect(this.mRectF, f, f, Path.Direction.CW);
        }
        return this.mPath;
    }

    public void clearOverrideOutline() {
        this.mOverrideRect.setEmpty();
        this.mOutlineAlpha = 1.0f;
        invalidateOutline();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchDraw(Canvas canvas) {
        if (!this.mOverrideRect.isEmpty()) {
            getBackground().setBounds(this.mOverrideRect);
        }
        dispatchDraw28(canvas);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.mAllowDispatchEvent) {
            return false;
        }
        if (this.mOverrideRect.isEmpty() || this.mOverrideRect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.mOverrideRect.isEmpty()) {
            getBackground().setBounds(this.mOverrideRect);
        }
        super.draw(canvas);
    }

    public boolean getUseBackgroundBlur() {
        return this.mBackgroundBlurBuilder.useBackgroundBlur();
    }

    public void initUseBackgroundBlur(boolean z) {
        initUseBackgroundBlur(z, UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN);
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isHardwareAccelerated()) {
            COUILog.e(TAG, "Hardware accelerate is disabled! Set background blur failed.");
        } else if (this.mBackgroundBlurBuilder.useBackgroundBlur()) {
            this.mBackgroundBlurBuilder.setTargetView(this);
            if (RoundCornerUtil.isSupportRoundCornerWhenBlur()) {
                COUILog.i(TAG, "current version support roundCorner when use blur");
                this.mBackgroundBlurBuilder.setSmoothWeight(COUIContextUtil.getAttrFloat(getContext(), R$attr.couiRoundCornerMWeight));
            }
            this.mBackgroundBlurBuilder.setCornerRadius((float) getContext().getResources().getDimensionPixelOffset(R$dimen.coui_round_corner_m_radius));
            this.mBackgroundBlurBuilder.applyBlurBackground();
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mBackgroundBlurBuilder.release();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mRectF.set((float) getPaddingLeft(), (float) getPaddingTop(), (float) (i - getPaddingRight()), (float) (i2 - getPaddingBottom()));
    }

    public void setAllowDispatchEvent(boolean z) {
        this.mAllowDispatchEvent = z;
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (this.mBackgroundBlurBuilder.useBackgroundBlur() && getBackground() != null) {
            getBackground().setAlpha((int) (f * 255.0f));
        }
    }

    public void setClipMode(int i) {
        this.mClipMode = i;
        if (i == 0) {
            setClipToOutline(false);
            setElevation(0.0f);
            setBackgroundColor(0);
        } else if (i == 1) {
            setClipToOutline(true);
            if (ShadowUtils.checkOPlusViewElevationSDK()) {
                ShadowUtils.setElevationToView(this, 3);
            } else {
                setElevation((float) getContext().getResources().getDimensionPixelSize(R$dimen.support_shadow_size_level_five));
                setOutlineSpotShadowColor(ContextCompat.getColor(getContext(), R$color.coui_popup_outline_spot_shadow_color));
            }
            setBackgroundColor(-1);
        }
    }

    public void setOverrideOutline(int i, int i2, int i3, int i4, float f) {
        this.mOutlineAlpha = f;
        this.mOverrideRect.set(i, i2, i3, i4);
        if (getBackground() != null) {
            getBackground().setBounds(this.mOverrideRect);
        }
        invalidateOutline();
    }

    public void setRadius(float f) {
        this.mRadius = f;
        postInvalidate();
    }

    public void setRoundCornerRadius(float f) {
        this.mRoundCornerRadius = f;
        postInvalidate();
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void initUseBackgroundBlur(boolean z, AnimLevel animLevel) {
        this.mBackgroundBlurBuilder.setUseBackgroundBlur(z, animLevel);
    }

    public RoundFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOutlineRect = new Rect();
        this.mOverrideRect = new Rect();
        this.mOutlineAlpha = 1.0f;
        this.mAllowDispatchEvent = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundFrameLayout);
        this.mRoundCornerRadius = obtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_couiRoundCornerRadius, 0.0f);
        this.mRadius = obtainStyledAttributes.getDimension(R$styleable.RoundFrameLayout_rfRadius, 0.0f);
        this.mClipMode = obtainStyledAttributes.getInt(R$styleable.RoundFrameLayout_couiClipType, 0);
        this.mRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.RoundFrameLayout_couirfRoundCornerWeight, 0.0f);
        obtainStyledAttributes.recycle();
        this.mPath = new Path();
        this.mPaint = new Paint(1);
        this.mRectF = new RectF();
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.poplist.RoundFrameLayout.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (!RoundFrameLayout.this.mOverrideRect.isEmpty()) {
                    outline.setAlpha(RoundFrameLayout.this.mOutlineAlpha);
                    RoundFrameLayout.this.mOutlineRect.set(RoundFrameLayout.this.mOverrideRect);
                } else {
                    RoundFrameLayout.this.mOutlineRect.set((int) RoundFrameLayout.this.mRectF.left, (int) RoundFrameLayout.this.mRectF.top, (int) RoundFrameLayout.this.mRectF.right, (int) RoundFrameLayout.this.mRectF.bottom);
                }
                float f = RoundFrameLayout.this.mRoundCornerRadius != 0.0f ? RoundFrameLayout.this.mRoundCornerRadius : RoundFrameLayout.this.mRadius;
                if (!RoundCornerUtil.supportSRCCompatibleBlur(RoundFrameLayout.this.mBackgroundBlurBuilder.useBackgroundBlur())) {
                    outline.setRoundRect(RoundFrameLayout.this.mOutlineRect, f);
                } else if (RoundFrameLayout.this.execute15SRC()) {
                    new OplusOutline(outline).setSmoothRoundRect(RoundFrameLayout.this.mOutlineRect, f, RoundFrameLayout.this.mRoundCornerWeight);
                } else if (RoundFrameLayout.this.execute16SRC()) {
                    new OplusOutlineAdapter(outline, 1).setSmoothRoundRect(RoundFrameLayout.this.mOutlineRect, f);
                } else {
                    outline.setRoundRect(RoundFrameLayout.this.mOutlineRect, f);
                }
            }
        });
        setClipMode(this.mClipMode);
        setDefaultFocusHighlightEnabled(false);
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = new COUIBackgroundBlurBuilder(getContext());
        this.mBackgroundBlurBuilder = cOUIBackgroundBlurBuilder;
        cOUIBackgroundBlurBuilder.setMixColorLight(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), com.support.appcompat.R$color.coui_popup_list_mix_blur_light)));
        this.mBackgroundBlurBuilder.setMixColorDark(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), com.support.appcompat.R$color.coui_popup_list_mix_blur_dark)));
        this.mBackgroundBlurBuilder.setBlendColorLight(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), com.support.appcompat.R$color.coui_popup_list_blend_blur_light)));
        this.mBackgroundBlurBuilder.setBlendColorDark(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), com.support.appcompat.R$color.coui_popup_list_blend_blur_dark)));
    }
}
