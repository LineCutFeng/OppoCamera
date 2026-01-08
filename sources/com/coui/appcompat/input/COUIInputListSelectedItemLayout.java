package com.coui.appcompat.input;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.list.ConfigurationChangedListener;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.support.appcompat.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$styleable;

/* loaded from: classes5.dex */
public class COUIInputListSelectedItemLayout extends ListSelectedItemLayout {
    public static final int FULL = 4;
    public static final int HEAD = 1;
    public static final int MIDDLE = 2;
    public static final int NONE = 0;
    public static final int T = 32;
    private static final String TAG = "COUICardListSelectedItemLayout";
    public static final int TAIL = 3;
    private final int HEAD_OR_TAIL_PADDING;
    private boolean mApplyOutline;
    private boolean mBottomRounded;
    private int mCardBackgroundColor;
    private final Drawable mCardBackgroundDrawable;
    private final RectF mCardRect;
    private ConfigurationChangedListener mConfigurationChangeListener;
    private int mHorizontalMargin;
    private int mInitPaddingBottom;
    private int mInitPaddingTop;
    private boolean mIsDrawPathType;
    private boolean mIsSelected;
    private int mMinimumHeight;
    private final ViewOutlineProvider mOutLineProvider;
    private final Paint mPaint;
    private Path mPath;
    private float mRadius;
    @Deprecated
    protected ValueAnimator mRestoreBackgroundAppearAnimator;
    @Deprecated
    protected ValueAnimator mRestoreBackgroundDisappearAnimator;
    private boolean mTopRounded;

    @Deprecated
    /* loaded from: classes5.dex */
    public static class AnimatorHelper {
        int animatorValue;
        int type;

        public AnimatorHelper(int i, int i2) {
            this.animatorValue = i;
            this.type = i2;
        }
    }

    public COUIInputListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void init(Context context, boolean z) {
        if (!z) {
            this.mHorizontalMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal);
        } else {
            this.mHorizontalMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_input_margin_horizontal_tiny);
        }
        this.mCardBackgroundColor = COUIContextUtil.getAttrColor(context, R$attr.couiColorCardBackground);
        this.mMinimumHeight = getMinimumHeight();
        this.mInitPaddingTop = getPaddingTop();
        this.mInitPaddingBottom = getPaddingBottom();
        setBackground(this.mCardBackgroundDrawable);
    }

    private void setCardRadiusStyle(int i) {
        if (i == 4) {
            this.mTopRounded = true;
            this.mBottomRounded = true;
        } else if (i == 1) {
            this.mTopRounded = true;
            this.mBottomRounded = false;
        } else if (i == 3) {
            this.mTopRounded = false;
            this.mBottomRounded = true;
        } else {
            this.mTopRounded = false;
            this.mBottomRounded = false;
        }
    }

    private void setPadding(int i) {
        int i2;
        int i3 = 0;
        if (i == 1) {
            i3 = this.HEAD_OR_TAIL_PADDING;
            i2 = 0;
        } else if (i == 3) {
            i2 = this.HEAD_OR_TAIL_PADDING;
        } else {
            if (i == 4) {
                i3 = this.HEAD_OR_TAIL_PADDING;
            }
            i2 = i3;
        }
        setMinimumHeight(this.mMinimumHeight + i3 + i2);
        setPaddingRelative(getPaddingStart(), this.mInitPaddingTop + i3, getPaddingEnd(), this.mInitPaddingBottom + i2);
    }

    private void updatePath() {
        this.mPath.reset();
        this.mCardRect.set((float) this.mHorizontalMargin, 0.0f, (float) (getWidth() - this.mHorizontalMargin), (float) getHeight());
        Path path = this.mPath;
        RectF rectF = this.mCardRect;
        float f = this.mRadius;
        boolean z = this.mTopRounded;
        boolean z2 = this.mBottomRounded;
        COUIShapePath.getRoundRectPath(path, rectF, f, z, z, z2, z2);
    }

    public void changeDrawCanvasType(boolean z) {
        if (this.mIsDrawPathType != z) {
            this.mIsDrawPathType = z;
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mIsDrawPathType || this.mApplyOutline) {
            updatePath();
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.mPath);
        super.draw(canvas);
        canvas.restore();
    }

    public boolean getIsSelected() {
        return this.mIsSelected;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout
    public Path getLayoutPath() {
        if (this.mPath == null) {
            this.mPath = new Path();
        }
        return this.mPath;
    }

    public int getMarginHorizontal() {
        return this.mHorizontalMargin;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public boolean isCardType() {
        return false;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ConfigurationChangedListener configurationChangedListener = this.mConfigurationChangeListener;
        if (configurationChangedListener != null) {
            configurationChangedListener.configurationChanged(configuration);
        }
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updatePath();
        if (!this.mIsDrawPathType) {
            setOutlineProvider(this.mOutLineProvider);
            setClipToOutline(true);
            return;
        }
        this.mApplyOutline = false;
        setClipToOutline(false);
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public void refreshCardBg(int i) {
        this.mCardBackgroundColor = i;
        invalidate();
    }

    @Deprecated
    public synchronized void restoreAnimator(AnimatorHelper animatorHelper) {
    }

    @Deprecated
    public AnimatorHelper saveAndEndAnimator() {
        return null;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public void setConfigurationChangeListener(ConfigurationChangedListener configurationChangedListener) {
        this.mConfigurationChangeListener = configurationChangedListener;
    }

    public void setIsSelected(boolean z) {
        setIsSelected(z, false);
    }

    public void setMarginHorizontal(int i) {
        this.mHorizontalMargin = i;
        requestLayout();
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public void setPositionInGroup(int i) {
        if (i > 0) {
            setPadding(i);
            setCardRadiusStyle(i);
            updatePath();
        }
    }

    public void setRadius(float f) {
        this.mRadius = f;
        updatePath();
        invalidate();
    }

    public COUIInputListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setIsSelected(boolean z, boolean z2) {
        if (this.mIsSelected != z) {
            this.mIsSelected = z;
            Drawable background = getBackground();
            if (background instanceof COUIStateEffectDrawable) {
                ((COUIStateEffectDrawable) background).setStateLocked(1, z, z, z2);
            }
        }
    }

    public COUIInputListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIInputListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.HEAD_OR_TAIL_PADDING = getResources().getDimensionPixelOffset(R$dimen.coui_list_input_head_or_tail_padding);
        this.mCardRect = new RectF();
        this.mPaint = new Paint();
        this.mCardBackgroundDrawable = new Drawable() { // from class: com.coui.appcompat.input.COUIInputListSelectedItemLayout.1
            @Override // android.graphics.drawable.Drawable
            public void draw(@NonNull Canvas canvas) {
                if (COUIInputListSelectedItemLayout.this.mIsDrawPathType) {
                    COUIInputListSelectedItemLayout.this.mPaint.setColor(COUIInputListSelectedItemLayout.this.mCardBackgroundColor);
                    canvas.drawPath(COUIInputListSelectedItemLayout.this.mPath, COUIInputListSelectedItemLayout.this.mPaint);
                    return;
                }
                canvas.drawColor(COUIInputListSelectedItemLayout.this.mCardBackgroundColor);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i3) {
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(@Nullable ColorFilter colorFilter) {
            }
        };
        this.mOutLineProvider = new ViewOutlineProvider() { // from class: com.coui.appcompat.input.COUIInputListSelectedItemLayout.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setPath(COUIInputListSelectedItemLayout.this.mPath);
                COUIInputListSelectedItemLayout.this.mApplyOutline = true;
            }
        };
        this.mTopRounded = true;
        this.mBottomRounded = true;
        this.mApplyOutline = false;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputListSelectedItemLayout, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUIInputListSelectedItemLayout_listIsTiny, false);
        this.mRadius = (float) obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputRadius, COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerM));
        init(getContext(), z);
        this.mHorizontalMargin = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIInputListSelectedItemLayout_couiInputListHorizontalMargin, this.mHorizontalMargin);
        obtainStyledAttributes.recycle();
        if (getId() != -1) {
            try {
                if ("single_card".equals(getContext().getResources().getResourceEntryName(getId()))) {
                    consumeDispatchingEventForState(true);
                }
            } catch (Resources.NotFoundException e) {
                COUILog.e(TAG, e.getMessage());
            }
        }
    }
}
