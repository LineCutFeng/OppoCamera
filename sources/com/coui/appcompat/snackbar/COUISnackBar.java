package com.coui.appcompat.snackbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.AppFeatureUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.coui.appcompat.uiutil.ShadowUtils;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.kk;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.snackbar.R$color;
import com.support.snackbar.R$dimen;
import com.support.snackbar.R$id;
import com.support.snackbar.R$layout;
import com.support.snackbar.R$styleable;

/* loaded from: classes5.dex */
public class COUISnackBar extends RelativeLayout {
    private static final float DEFAULT_SNACKBAR_DISMISS_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_SNACKBAR_SHOW_SPRING_RESPONSE = 0.3f;
    private static final float DEFAULT_SNACKBAR_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_FACTOR = 10000.0f;
    private static final int DEFAULT_TRANSLATION_END = 0;
    private static final float ONE = 1.0f;
    private static final float POINT_EIGHT = 0.8f;
    private static final int SINGLE_LINE_NUMBER = 1;
    private static final String TAG = "COUISnackBar";
    private static final float ZERO = 0.0f;
    protected static int mCOUISnackBarBottomMargin;
    protected TextView mActionView;
    protected Runnable mAutoDismissRunnable;
    private ViewGroup mCOUISnackBarParent;
    private int mCardMarginEnd;
    private int mCardMarginStart;
    private String mContentText;
    private int mContentTextWidth;
    protected TextView mContentView;
    private int mDuration;
    protected ImageView mIconDrawableView;
    private boolean mIsEntering;
    private boolean mIsTiny;
    private OnStatusChangeListener mOnStatusChangeListener;
    protected View mRootView;
    protected ViewGroup mSnackBarLayout;
    private COUISpringAnimation mSpringAnimation;
    private final int DEFAULT_ACTION_TEXT_MAX_WIDTH = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_max_width);
    private final int DEFAULT_CONTENT_MARGIN_VERTICAL = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical);
    private final int DEFAULT_CONTENT_MARGIN_HORIZONTAL = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_start);
    private final int DEFAULT_ACTION_MARGIN_VERTICAL = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_vertical);
    private final int DEFAULT_CONTEXT_MARGIN_START_WITH_ICON = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_context_margin_start_with_icon);
    private final int DEFAULT_ICON_WIDTH = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_icon_width);
    private final int DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal);
    private final int DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_top_horizontal_tiny);
    private final int DEFAULT_ACTION_MARGIN_HORIZONTAL_START = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_start);
    private final int DEFAULT_ACTION_MARGIN_HORIZONTAL_END = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_margin_horizontal_end);
    private boolean mWithoutAnima = false;
    private Rect mRect = new Rect();
    private ResponsiveUIModel mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
    private boolean mIsDefaultRadius = true;
    protected boolean isAdjustLayout = true;
    private boolean mIsSupportSmoothRoundCorner = false;
    private float mSnackBarAnimationProgress = 0.0f;
    private int mLastLayoutType = -1;
    private final FloatPropertyCompat<Float> mSnackBarProperty = new FloatPropertyCompat<Float>("snackBarProperty") { // from class: com.coui.appcompat.snackbar.COUISnackBar.2
        public float getValue(Float f) {
            return COUISnackBar.this.mSnackBarAnimationProgress;
        }

        public void setValue(Float f, float f2) {
            COUISnackBar.this.setSnackBarProgress(f2);
        }
    };

    /* loaded from: classes5.dex */
    public class AutoDismissRunnable implements Runnable {
        public AutoDismissRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISnackBar.this.dismiss();
        }
    }

    /* loaded from: classes5.dex */
    public interface OnStatusChangeListener {
        void onDismissed(COUISnackBar cOUISnackBar);

        void onShown(COUISnackBar cOUISnackBar);
    }

    public COUISnackBar(Context context) {
        super(context);
        initCOUISnackBar(context, null);
    }

    private void alignCenter(View view, int i) {
        if (view != null && getViewTotalHeight(view) != i) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight = (i - view.getMeasuredHeight()) / 2;
            if (this.mLastLayoutType != 0) {
                view.offsetTopAndBottom(measuredHeight - layoutParams.topMargin);
            }
            layoutParams.topMargin = measuredHeight;
            layoutParams.bottomMargin = measuredHeight;
        }
    }

    private void animateSpring(final boolean z) {
        this.mIsEntering = z;
        this.mSpringAnimation = new COUISpringAnimation(Float.valueOf(this.mSnackBarAnimationProgress), this.mSnackBarProperty);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(0.0f);
        if (z) {
            cOUISpringForce.setResponse(0.3f);
        } else {
            cOUISpringForce.setResponse(0.25f);
        }
        this.mSpringAnimation.setSpring(cOUISpringForce);
        this.mSpringAnimation.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.snackbar.COUISnackBar.1
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                if (!z) {
                    COUISnackBar.this.dismissView();
                }
            }
        });
        this.mSpringAnimation.setStartValue(0.0f);
        this.mSpringAnimation.animateToFinalPosition(10000.0f);
    }

    private void animationIn() {
        setVisibility(0);
        setTranslationY(0.0f);
        animateSpring(true);
    }

    /* access modifiers changed from: private */
    public void dismissView() {
        ViewGroup viewGroup = this.mSnackBarLayout;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.mCOUISnackBarParent;
        if (viewGroup2 != null) {
            viewGroup2.removeView(this.mRootView);
        }
        OnStatusChangeListener onStatusChangeListener = this.mOnStatusChangeListener;
        if (onStatusChangeListener != null) {
            onStatusChangeListener.onDismissed(this);
        }
    }

    @Nullable
    public static ViewGroup findSuitableParent(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private int getContainerWidth() {
        int paddingRight = this.mSnackBarLayout.getPaddingRight() + this.mSnackBarLayout.getPaddingLeft() + this.mContentTextWidth;
        if (this.mActionView.getVisibility() == 0) {
            paddingRight += this.mActionView.getMeasuredWidth() + this.DEFAULT_ACTION_MARGIN_HORIZONTAL_END;
        }
        if (isCOUISnackBarHasIcon()) {
            return paddingRight + this.DEFAULT_ICON_WIDTH + this.DEFAULT_CONTEXT_MARGIN_START_WITH_ICON;
        }
        return paddingRight;
    }

    private int getMaxWidth() {
        getWindowVisibleDisplayFrame(this.mRect);
        this.mResponsiveUIModel.rebuild(Math.max(0, this.mRect.width()), Math.max(0, this.mRect.height())).chooseMargin(MarginType.MARGIN_SMALL);
        return this.mResponsiveUIModel.calculateGridWidth(6);
    }

    private int getViewTotalHeight(View view) {
        if (view == null) {
            return 0;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean isCOUISnackBarHasIcon() {
        if (this.mIconDrawableView.getDrawable() != null) {
            return true;
        }
        return false;
    }

    private boolean isInSecondaryDisplay(Context context) {
        try {
            if (context.getDisplay().getDisplayId() == 1) {
                return true;
            }
            return false;
        } catch (UnsupportedOperationException e) {
            Log.w(TAG, e.toString());
            return AppFeatureUtil.isSecondaryScreen(context);
        } catch (RuntimeException e2) {
            Log.w(TAG, e2.toString());
            return AppFeatureUtil.isSecondaryScreen(context);
        }
    }

    private boolean isVertical(int i) {
        boolean z;
        boolean z2;
        if (getContainerWidth() > i) {
            z = true;
        } else {
            z = false;
        }
        if (this.mContentView.getLineCount() > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || z) {
            return true;
        }
        return false;
    }

    private void layoutHorizontally() {
        int max = Math.max(getViewTotalHeight(this.mContentView), getViewTotalHeight(this.mActionView));
        if (this.mIsTiny) {
            setTinyParams(this.mContentView);
            setTinyParams(this.mActionView);
            return;
        }
        if (isCOUISnackBarHasIcon()) {
            max = Math.max(getViewTotalHeight(this.mIconDrawableView), max);
            alignCenter(this.mIconDrawableView, max);
        }
        alignCenter(this.mContentView, max);
        alignCenter(this.mActionView, max);
    }

    private void layoutVertically() {
        int i;
        int i2;
        Resources resources;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_vertical_multi_lines);
        if (isCOUISnackBarHasIcon()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mIconDrawableView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams();
            int measuredHeight = this.mContentView.getMeasuredHeight();
            int measuredHeight2 = this.mIconDrawableView.getMeasuredHeight();
            if (measuredHeight2 > measuredHeight) {
                layoutParams.topMargin = dimensionPixelSize;
                marginLayoutParams.topMargin = kk.b(measuredHeight2, measuredHeight, 2, dimensionPixelSize);
            } else {
                marginLayoutParams.topMargin = dimensionPixelSize;
                layoutParams.topMargin = kk.b(measuredHeight, measuredHeight2, 2, dimensionPixelSize);
            }
            this.mContentView.setLayoutParams(marginLayoutParams);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams();
            marginLayoutParams2.topMargin = dimensionPixelSize;
            this.mContentView.setLayoutParams(marginLayoutParams2);
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mActionView.getLayoutParams();
        if (this.mIsTiny) {
            i = this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL_TINY;
        } else {
            i = this.DEFAULT_ACTION_MARGIN_TOP_HORIZONTAL;
        }
        layoutParams2.topMargin = this.mContentView.getMeasuredHeight() + dimensionPixelSize + i;
        if (this.mIsTiny) {
            resources = getResources();
            i2 = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines_tiny;
        } else {
            resources = getResources();
            i2 = R$dimen.coui_snack_bar_action_margin_bottom_multi_lines;
        }
        layoutParams2.bottomMargin = resources.getDimensionPixelSize(i2);
        this.mActionView.setLayoutParams(layoutParams2);
        if (this.mIsTiny) {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_action_padding_tiny);
            TextView textView = this.mActionView;
            textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize2, this.mActionView.getPaddingRight(), dimensionPixelSize2);
        }
    }

    @NonNull
    public static COUISnackBar make(@NonNull View view, @NonNull String str, int i) {
        return make(view.getContext(), view, str, i);
    }

    private void resetMarginHorizontal() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mIconDrawableView.getLayoutParams();
        Resources resources = getResources();
        int i = R$dimen.coui_snack_bar_icon_margin_top_horizontal;
        layoutParams.topMargin = resources.getDimensionPixelSize(i);
        layoutParams.bottomMargin = getResources().getDimensionPixelSize(i);
        this.mIconDrawableView.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mContentView.getLayoutParams();
        Resources resources2 = getResources();
        int i2 = R$dimen.coui_snack_bar_child_margin_vertical;
        layoutParams2.topMargin = resources2.getDimensionPixelSize(i2);
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(i2);
        this.mContentView.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.mActionView.getLayoutParams();
        Resources resources3 = getResources();
        int i3 = R$dimen.coui_snack_bar_action_margin_vertical;
        layoutParams3.topMargin = resources3.getDimensionPixelSize(i3);
        layoutParams3.bottomMargin = getResources().getDimensionPixelSize(i3);
        this.mActionView.setLayoutParams(layoutParams3);
    }

    private void setActionText(String str) {
        this.mActionView.setText(str);
    }

    /* access modifiers changed from: private */
    public void setSnackBarProgress(float f) {
        float f2;
        this.mSnackBarAnimationProgress = f;
        float f3 = f / 10000.0f;
        float f4 = 0.8f;
        float f5 = 0.0f;
        float f6 = 1.0f;
        if (this.mIsEntering) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
            f5 = 1.0f;
            f6 = 0.8f;
            f4 = 1.0f;
        }
        this.mSnackBarLayout.setScaleX(UIUtil.getConvertedFraction(f4, f6, f3));
        this.mSnackBarLayout.setScaleY(UIUtil.getConvertedFraction(f4, f6, f3));
        this.mSnackBarLayout.setAlpha(UIUtil.getConvertedFraction(f5, f2, f3));
    }

    private void setTinyParams(TextView textView) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        Resources resources = getResources();
        int i = R$dimen.coui_snack_bar_action_margin_bottom_single_lines_tiny;
        marginLayoutParams.topMargin = resources.getDimensionPixelSize(i);
        marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(i);
        textView.setLayoutParams(marginLayoutParams);
        textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), 0);
    }

    public void adjustLayout() {
        if (isVertical(this.mSnackBarLayout.getMeasuredWidth())) {
            this.mIsDefaultRadius = false;
            layoutVertically();
            this.mLastLayoutType = 1;
            return;
        }
        this.mIsDefaultRadius = true;
        layoutHorizontally();
        this.mLastLayoutType = 0;
    }

    public void dismiss() {
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
        if (cOUISpringAnimation == null || !cOUISpringAnimation.isRunning() || this.mIsEntering) {
            Runnable runnable = this.mAutoDismissRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            animateSpring(false);
            return;
        }
        COUILog.d(TAG, "is in dismissing");
    }

    public String getActionText() {
        return String.valueOf(this.mActionView.getText());
    }

    public TextView getActionView() {
        return this.mActionView;
    }

    public String getContentText() {
        return String.valueOf(this.mContentView.getText());
    }

    public TextView getContentView() {
        return this.mContentView;
    }

    public int getDuration() {
        return this.mDuration;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0000 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: android.util.AttributeSet */
    /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: android.content.res.TypedArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.content.res.TypedArray] */
    public void initCOUISnackBar(Context context, AttributeSet attributeSet) {
        try {
            View inflate = View.inflate(context, R$layout.coui_snack_bar_item, this);
            this.mRootView = inflate;
            this.mSnackBarLayout = (ViewGroup) inflate.findViewById(R$id.snack_bar);
            this.mContentView = (TextView) this.mRootView.findViewById(R$id.tv_snack_bar_content);
            this.mActionView = (TextView) this.mRootView.findViewById(R$id.tv_snack_bar_action);
            this.mIconDrawableView = (ImageView) this.mRootView.findViewById(R$id.iv_snack_bar_icon);
            this.mIsTiny = isInSecondaryDisplay(getContext());
            mCOUISnackBarBottomMargin = new ViewGroup.MarginLayoutParams(context, attributeSet).bottomMargin;
            setVisibility(8);
            this.mAutoDismissRunnable = new AutoDismissRunnable();
            attributeSet = context.obtainStyledAttributes(attributeSet, R$styleable.COUISnackBar, 0, 0);
            try {
                int i = R$styleable.COUISnackBar_defaultSnackBarContentText;
                if (attributeSet.getString(i) != null) {
                    setContentText(attributeSet.getString(i));
                    setDuration(attributeSet.getInt(R$styleable.COUISnackBar_snackBarDisappearTime, 0));
                }
                setIconDrawable(attributeSet.getDrawable(R$styleable.COUISnackBar_couiSnackBarIcon));
            } catch (Exception e) {
                Log.e(TAG, "Failure setting COUISnackBar " + e.getMessage());
            }
            this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
            final int attrDimens = COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerXXL);
            final int attrDimens2 = COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerL);
            final int attrDimens3 = COUIContextUtil.getAttrDimens(context, R$attr.couiRoundCornerLRadius);
            final float attrFloat = COUIContextUtil.getAttrFloat(context, R$attr.couiRoundCornerLWeight);
            this.mSnackBarLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.snackbar.COUISnackBar.4
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    int i2;
                    float f;
                    if (RoundCornerUtil.getSmoothStyleType() == 1) {
                        OplusOutlineAdapter oplusOutlineAdapter = new OplusOutlineAdapter(outline, 1);
                        Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
                        if (COUISnackBar.this.mIsDefaultRadius) {
                            f = ((float) view.getHeight()) / 2.0f;
                        } else {
                            f = (float) attrDimens2;
                        }
                        oplusOutlineAdapter.setSmoothRoundRect(rect, f);
                    } else if (RoundCornerUtil.getSmoothStyleType() != 0) {
                        if (COUISnackBar.this.mIsDefaultRadius) {
                            i2 = attrDimens;
                        } else {
                            i2 = attrDimens2;
                        }
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) i2);
                    } else if (!COUISnackBar.this.mIsDefaultRadius) {
                        new OplusOutline(outline).setSmoothRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) attrDimens3, attrFloat);
                    } else {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) attrDimens);
                    }
                }
            });
            this.mSnackBarLayout.setClipToOutline(true);
            ShadowUtils.setElevationToView(this.mSnackBarLayout, 2, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_snack_bar_shadow_size), context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.support_shadow_size_level_one), getContext().getResources().getColor(R$color.coui_snack_bar_background_shadow_color));
            Resources resources = getResources();
            int i2 = com.support.grid.R$dimen.grid_guide_column_card_margin_start;
            this.mCardMarginStart = resources.getDimensionPixelOffset(i2) - this.mSnackBarLayout.getPaddingStart();
            this.mCardMarginEnd = getResources().getDimensionPixelOffset(i2) - this.mSnackBarLayout.getPaddingEnd();
        } finally {
            attributeSet.recycle();
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mAutoDismissRunnable);
        this.mCOUISnackBarParent = null;
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z && this.isAdjustLayout) {
            adjustLayout();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.mContentTextWidth = ((int) this.mContentView.getPaint().measureText(this.mContentText)) + (this.DEFAULT_CONTENT_MARGIN_HORIZONTAL << 1);
        int paddingRight = this.mSnackBarLayout.getPaddingRight() + this.mSnackBarLayout.getPaddingLeft() + getMaxWidth();
        if (paddingRight > size) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mSnackBarLayout.getLayoutParams();
            layoutParams.setMarginStart(this.mCardMarginStart);
            layoutParams.setMarginEnd(this.mCardMarginEnd);
            this.mSnackBarLayout.setLayoutParams(layoutParams);
            i3 = (size - this.mCardMarginStart) - this.mCardMarginEnd;
        } else if (paddingRight <= 0 || mode == 0) {
            i3 = size;
        } else {
            i3 = paddingRight;
        }
        if (!isVertical(i3) && this.mLastLayoutType == 1) {
            resetMarginHorizontal();
        }
        if (paddingRight > 0 && mode != 0) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(paddingRight, size), mode);
        }
        if (this.mIsTiny) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.mSnackBarLayout.getLayoutParams();
            Resources resources = getResources();
            int i4 = R$dimen.coui_snack_bar_layout_margin_tiny;
            layoutParams2.setMarginStart(resources.getDimensionPixelOffset(i4));
            layoutParams2.setMarginEnd(getResources().getDimensionPixelOffset(i4));
            this.mSnackBarLayout.setLayoutParams(layoutParams2);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000d, code lost:
        if (r4 != 3) goto L_0x0031;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            int r4 = r4.getAction()
            r0 = 1
            if (r4 == 0) goto L_0x002a
            if (r4 == r0) goto L_0x0010
            r1 = 2
            if (r4 == r1) goto L_0x002a
            r1 = 3
            if (r4 == r1) goto L_0x0010
            goto L_0x0031
        L_0x0010:
            java.lang.Runnable r4 = r3.mAutoDismissRunnable
            if (r4 == 0) goto L_0x0031
            int r4 = r3.getDuration()
            if (r4 == 0) goto L_0x0031
            java.lang.Runnable r4 = r3.mAutoDismissRunnable
            r3.removeCallbacks(r4)
            java.lang.Runnable r4 = r3.mAutoDismissRunnable
            int r1 = r3.getDuration()
            long r1 = (long) r1
            r3.postDelayed(r4, r1)
            goto L_0x0031
        L_0x002a:
            java.lang.Runnable r4 = r3.mAutoDismissRunnable
            if (r4 == 0) goto L_0x0031
            r3.removeCallbacks(r4)
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.snackbar.COUISnackBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setContentText(@StringRes int i) {
        setContentText(getResources().getString(i));
    }

    public void setDismissWithoutAnimate(boolean z) {
        this.mWithoutAnima = z;
    }

    public void setDuration(@Nullable int i) {
        this.mDuration = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        Runnable runnable;
        super.setEnabled(z);
        this.mActionView.setEnabled(z);
        this.mContentView.setEnabled(z);
        this.mIconDrawableView.setEnabled(z);
        if (getDuration() != 0 && (runnable = this.mAutoDismissRunnable) != null) {
            removeCallbacks(runnable);
            postDelayed(this.mAutoDismissRunnable, (long) getDuration());
        }
    }

    @Deprecated
    public void setIconDrawable(@DrawableRes int i) {
        setIconDrawable(getResources().getDrawable(i, getContext().getTheme()));
    }

    public void setOnAction(@StringRes int i, @Nullable View.OnClickListener onClickListener) {
        setOnAction(getResources().getString(i), onClickListener);
    }

    public void setOnStatusChangeListener(OnStatusChangeListener onStatusChangeListener) {
        this.mOnStatusChangeListener = onStatusChangeListener;
    }

    public void setParent(ViewGroup viewGroup) {
        this.mCOUISnackBarParent = viewGroup;
    }

    public void show() {
        Runnable runnable;
        if (!(getDuration() == 0 || (runnable = this.mAutoDismissRunnable) == null)) {
            removeCallbacks(runnable);
            postDelayed(this.mAutoDismissRunnable, (long) getDuration());
        }
        OnStatusChangeListener onStatusChangeListener = this.mOnStatusChangeListener;
        if (onStatusChangeListener != null) {
            onStatusChangeListener.onShown(this);
        }
        animationIn();
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @NonNull
    public static COUISnackBar make(Context context, @NonNull View view, @NonNull String str, int i) {
        return make(context, view, str, i, context.getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom));
    }

    public void setContentText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mContentView.setVisibility(8);
            Runnable runnable = this.mAutoDismissRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
                return;
            }
            return;
        }
        this.mContentView.setText(str);
        this.mContentText = str;
    }

    @Deprecated
    public void setIconDrawable(Drawable drawable) {
        if (drawable == null) {
            this.mIconDrawableView.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams()).setMarginStart(getContext().getResources().getDimensionPixelSize(R$dimen.coui_snack_bar_child_margin_horizontal_no_icon_start));
            return;
        }
        this.mIconDrawableView.setVisibility(0);
        this.mIconDrawableView.setImageDrawable(drawable);
        ((ViewGroup.MarginLayoutParams) this.mContentView.getLayoutParams()).setMarginStart(this.DEFAULT_CONTENT_MARGIN_HORIZONTAL);
    }

    public void setOnAction(String str, @Nullable final View.OnClickListener onClickListener) {
        if (TextUtils.isEmpty(str)) {
            this.mActionView.setVisibility(8);
            this.mActionView.setOnClickListener(null);
            Runnable runnable = this.mAutoDismissRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
                return;
            }
            return;
        }
        this.mActionView.setVisibility(0);
        setActionText(str);
        if (onClickListener != null) {
            COUITextViewCompatUtil.setPressRippleDrawable(this.mActionView);
            this.mActionView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.snackbar.COUISnackBar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    onClickListener.onClick(view);
                    COUISnackBar cOUISnackBar = COUISnackBar.this;
                    cOUISnackBar.dismiss(cOUISnackBar.mWithoutAnima);
                }
            });
        }
    }

    @NonNull
    public static COUISnackBar make(@NonNull View view, @NonNull String str, int i, int i2) {
        return make(view.getContext(), view, str, i, i2);
    }

    @NonNull
    public static COUISnackBar make(Context context, @NonNull View view, @NonNull String str, int i, int i2) {
        ViewGroup findSuitableParent = findSuitableParent(view);
        if (findSuitableParent != null) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R$attr.couiColorSurfaceTop, typedValue, true) || !context.getTheme().resolveAttribute(R$attr.couiColorPrimaryNeutral, typedValue, true)) {
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, R$style.Theme_COUI_Main);
                Log.e(TAG, "Expected theme to define couiColorSurfaceTop and couiColorPrimaryNeutral.");
                context = contextThemeWrapper;
            }
            COUISnackBar cOUISnackBar = (COUISnackBar) LayoutInflater.from(context).inflate(R$layout.coui_snack_bar_show_layout, findSuitableParent, false);
            cOUISnackBar.setContentText(str);
            cOUISnackBar.setDuration(i);
            cOUISnackBar.setParent(findSuitableParent);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cOUISnackBar.getLayoutParams();
            marginLayoutParams.bottomMargin = i2;
            mCOUISnackBarBottomMargin = i2;
            cOUISnackBar.setTranslationY((float) (cOUISnackBar.getHeight() + i2));
            boolean z = false;
            for (int i3 = 0; i3 < findSuitableParent.getChildCount(); i3++) {
                if (findSuitableParent.getChildAt(i3) instanceof COUISnackBar) {
                    z = findSuitableParent.getChildAt(i3).getVisibility() != 8;
                }
            }
            if (!z) {
                findSuitableParent.addView(cOUISnackBar, marginLayoutParams);
            }
            return cOUISnackBar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    public void dismiss(boolean z) {
        if (z) {
            COUISpringAnimation cOUISpringAnimation = this.mSpringAnimation;
            if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning() && !this.mIsEntering) {
                this.mSpringAnimation.cancel();
            }
            Runnable runnable = this.mAutoDismissRunnable;
            if (runnable != null) {
                removeCallbacks(runnable);
            }
            dismissView();
            return;
        }
        dismiss();
    }

    public COUISnackBar(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initCOUISnackBar(context, attributeSet);
    }
}
