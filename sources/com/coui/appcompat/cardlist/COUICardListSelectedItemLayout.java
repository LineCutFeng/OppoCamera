package com.coui.appcompat.cardlist;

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
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUICardListSelectedItemLayout extends ListSelectedItemLayout {
    public static final int T = 32;
    private static final String TAG = "COUICardListSelectedItemLayout";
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
    private View mMainLayoutToSetExtraPadding;
    private int mMinimumHeight;
    private OplusPathAdapter mOplusPathAdapter;
    private final ViewOutlineProvider mOutLineProvider;
    private final Paint mPaint;
    private Path mPath;
    private float[] mRadii;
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

    public COUICardListSelectedItemLayout(Context context) {
        this(context, null);
    }

    private void init(Context context, boolean z) {
        if (!z) {
            this.mHorizontalMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal);
        } else {
            this.mHorizontalMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_preference_card_margin_horizontal_tiny);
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
        View view = this.mMainLayoutToSetExtraPadding;
        if (view != null) {
            view.setPaddingRelative(view.getPaddingStart(), getPaddingTop() + i3, this.mMainLayoutToSetExtraPadding.getPaddingEnd(), getPaddingBottom() + i2);
        } else {
            setPaddingRelative(getPaddingStart(), this.mInitPaddingTop + i3, getPaddingEnd(), this.mInitPaddingBottom + i2);
        }
    }

    private void updatePath() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        this.mPath.reset();
        float f8 = 0.0f;
        this.mCardRect.set((float) this.mHorizontalMargin, 0.0f, (float) (getWidth() - this.mHorizontalMargin), (float) getHeight());
        if (RoundCornerUtil.getSmoothStyleType() == 1) {
            if (this.mOplusPathAdapter == null) {
                this.mOplusPathAdapter = new OplusPathAdapter(this.mPath, 1);
            }
            float[] fArr = this.mRadii;
            boolean z = this.mTopRounded;
            if (z) {
                f = this.mRadius;
            } else {
                f = 0.0f;
            }
            fArr[0] = f;
            if (z) {
                f2 = this.mRadius;
            } else {
                f2 = 0.0f;
            }
            fArr[1] = f2;
            if (z) {
                f3 = this.mRadius;
            } else {
                f3 = 0.0f;
            }
            fArr[2] = f3;
            if (z) {
                f4 = this.mRadius;
            } else {
                f4 = 0.0f;
            }
            fArr[3] = f4;
            boolean z2 = this.mBottomRounded;
            if (z2) {
                f5 = this.mRadius;
            } else {
                f5 = 0.0f;
            }
            fArr[4] = f5;
            if (z2) {
                f6 = this.mRadius;
            } else {
                f6 = 0.0f;
            }
            fArr[5] = f6;
            if (z2) {
                f7 = this.mRadius;
            } else {
                f7 = 0.0f;
            }
            fArr[6] = f7;
            if (z2) {
                f8 = this.mRadius;
            }
            fArr[7] = f8;
            this.mOplusPathAdapter.addSmoothRoundRect(this.mCardRect, fArr, Path.Direction.CCW);
            return;
        }
        Path path = this.mPath;
        RectF rectF = this.mCardRect;
        float f9 = this.mRadius;
        boolean z3 = this.mTopRounded;
        boolean z4 = this.mBottomRounded;
        COUIShapePath.getRoundRectPath(path, rectF, f9, z3, z3, z4, z4);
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

    public float getRadius() {
        return this.mRadius;
    }

    @Override // com.coui.appcompat.preference.ListSelectedItemLayout, com.coui.appcompat.list.ICardListSelectedItem
    public boolean isCardType() {
        return true;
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

    public void setMainLayoutToSetExtraPadding(View view) {
        this.mMainLayoutToSetExtraPadding = view;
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

    public COUICardListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet) {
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

    public COUICardListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICardListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.HEAD_OR_TAIL_PADDING = getResources().getDimensionPixelOffset(R$dimen.coui_list_card_head_or_tail_padding);
        this.mCardRect = new RectF();
        this.mPaint = new Paint();
        this.mCardBackgroundDrawable = new Drawable() { // from class: com.coui.appcompat.cardlist.COUICardListSelectedItemLayout.1
            @Override // android.graphics.drawable.Drawable
            public void draw(@NonNull Canvas canvas) {
                if (COUICardListSelectedItemLayout.this.mIsDrawPathType) {
                    COUICardListSelectedItemLayout.this.mPaint.setColor(COUICardListSelectedItemLayout.this.mCardBackgroundColor);
                    canvas.drawPath(COUICardListSelectedItemLayout.this.mPath, COUICardListSelectedItemLayout.this.mPaint);
                    return;
                }
                canvas.drawColor(COUICardListSelectedItemLayout.this.mCardBackgroundColor);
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
        this.mOutLineProvider = new ViewOutlineProvider() { // from class: com.coui.appcompat.cardlist.COUICardListSelectedItemLayout.2
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setPath(COUICardListSelectedItemLayout.this.mPath);
                COUICardListSelectedItemLayout.this.mApplyOutline = true;
            }
        };
        this.mTopRounded = true;
        this.mBottomRounded = true;
        this.mApplyOutline = false;
        this.mRadii = new float[8];
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardListSelectedItemLayout, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUICardListSelectedItemLayout_listIsTiny, false);
        this.mRadius = (float) obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardRadius, COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerM));
        init(getContext(), z);
        this.mHorizontalMargin = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUICardListSelectedItemLayout_couiCardListHorizontalMargin, this.mHorizontalMargin);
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
