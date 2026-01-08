package com.coui.appcompat.bottomnavigation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.material.navigation.NavigationBarMenuView;
import com.coui.appcompat.material.navigation.NavigationBarView;
import com.coui.appcompat.poplist.PopupMenuConfigRule;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.google.android.material.internal.ViewUtils;
import com.support.appcompat.R$attr;
import com.support.bottomnavigation.R$color;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$style;
import com.support.bottomnavigation.R$styleable;

/* loaded from: classes5.dex */
public class COUINavigationView extends BottomNavigationView implements PopupMenuConfigRule {
    private static final long DEFAULT_ENTER_TRANSLATE_ANIMATION_DURATION = 350;
    private static final long DEFAULT_HIDE_TRANSLATE_ANIMATION_DURATION = 200;
    public static final int DEFAULT_ITEM_LAYOUT_TYPE = 0;
    private static final long DEFAULT_SHOW_TRANSLATE_ANIMATION_DURATION = 250;
    private static final float END_ALPHA = 1.0f;
    public static final int ENTER_ANIMATION_TYPE = 1;
    public static final int EXIT_ANIMATION_TYPE = 2;
    public static final int NAVIGATION_TYPE_ENLARGE = 2;
    public static final int NAVIGATION_TYPE_TAB = 1;
    public static final int NAVIGATION_TYPE_TOOL = 0;
    private static final float START_ALPHA = 0.0f;
    public static final int VERTICAL_ITEM_LAYOUT_TYPE = 1;
    private COUINavigationMenuView mCOUINavigationMenuView;
    private OnConfigChangedListener mConfigChangedListener;
    private Rect mDisplayFrame;
    private Rect mDisplayFrameOutsets;
    private View mDividerView;
    private OnNavigationEnterExitListener mEndListener;
    private FrameLayout mEnlargeBgView;
    private int mEnlargeNavigationViewBgId;
    private OnEnlargeSelectListener mEnlargeSelectListener;
    private Animator mEnterAnimation;
    private ValueAnimator mEnterTranslateAnimation;
    private Animator mExitAnimation;
    private ValueAnimator mHideTranslateAnimation;
    private boolean mIsCheckEnlarge;
    private boolean mIsEnlarge;
    private int mLayoutType;
    private int mNavigationType;
    private int mNextMenuResId;
    private boolean mPopupRuleEnable;
    private OnNavigationShowHideListener mShowHideListener;
    private ValueAnimator mShowTranslateAnimation;
    private int mTextSizeResId;
    private Rect mWindowFrame;

    /* loaded from: classes5.dex */
    public interface OnConfigChangedListener {
        void onConfigChanged(Configuration configuration);
    }

    /* loaded from: classes5.dex */
    public interface OnEnlargeSelectListener {
        void onEnlargeSelect(boolean z, MenuItem menuItem);
    }

    /* loaded from: classes5.dex */
    public interface OnNavigationEnterExitListener {
        void onAnimationEnterEnd();

        void onAnimationExitEnd();
    }

    /* loaded from: classes5.dex */
    public interface OnNavigationShowHideListener {
        void onAnimationHideEnd();

        void onAnimationHideStart();

        void onAnimationHideUpdate(int i);

        void onAnimationShowEnd();

        void onAnimationShowStart();

        void onAnimationShowUpdate(int i);
    }

    public COUINavigationView(Context context) {
        this(context, null);
    }

    private void addCompatibilityTopDivider(Context context) {
        View view = new View(context);
        this.mDividerView = view;
        COUIDarkModeUtil.setForceDarkAllow(view, false);
        this.mDividerView.setBackgroundColor(COUIContextUtil.getAttrColor(context, R$attr.couiColorDivider));
        this.mDividerView.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R$dimen.coui_navigation_shadow_height)));
        if (this.mIsEnlarge) {
            addView(this.mDividerView, 0);
            return;
        }
        addView(this.mDividerView);
        this.mCOUINavigationMenuView.setTop(0);
    }

    private void addEnlargeBackgroundView() {
        this.mEnlargeBgView = new FrameLayout(getContext());
        this.mEnlargeBgView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.mEnlargeBgView, 0);
        ViewCompat.setBackground(this.mEnlargeBgView, new ColorDrawable(ContextCompat.getColor(getContext(), R$color.coui_navigation_enlarge_default_bg)));
    }

    private void adjustMenuItemTextSize(Context context) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_navigation_item_text_size);
        if (this.mTextSizeResId != 0) {
            dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(this.mTextSizeResId);
        } else if (this.mLayoutType == 1) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_navigation_item_small_text_size);
        }
        this.mCOUINavigationMenuView.setTextSize(dimensionPixelOffset);
    }

    @SuppressLint({"RestrictedApi"})
    private void applyWindowInsets() {
        ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NonNull
            public WindowInsetsCompat onApplyWindowInsets(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull ViewUtils.RelativePadding relativePadding) {
                int i;
                boolean z = true;
                if (ViewCompat.getLayoutDirection(view) != 1) {
                    z = false;
                }
                int i2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).left;
                int i3 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars()).right;
                int i4 = relativePadding.start;
                if (z) {
                    i = i3;
                } else {
                    i = i2;
                }
                relativePadding.start = i4 + i;
                int i5 = relativePadding.end;
                if (!z) {
                    i2 = i3;
                }
                relativePadding.end = i5 + i2;
                relativePadding.applyToView(view);
                return windowInsetsCompat;
            }
        });
    }

    /* access modifiers changed from: private */
    @SuppressLint({"RestrictedApi"})
    public void checkEnlargeState() {
        if (this.mEnlargeNavigationViewBgId != 0) {
            if (this.mIsCheckEnlarge) {
                setItemForEnlargeColor();
                this.mEnlargeBgView.setBackgroundResource(this.mEnlargeNavigationViewBgId);
                return;
            }
            this.mCOUINavigationMenuView.clearColorFilter();
            this.mCOUINavigationMenuView.setItemTextColor(getItemTextColor());
            this.mEnlargeBgView.setBackgroundColor(getResources().getColor(R$color.coui_navigation_enlarge_default_bg));
        }
    }

    private void initAnimation() {
        final AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.mCOUINavigationMenuView, View.ALPHA, 0.0f, 1.0f);
        this.mEnterAnimation = ofFloat;
        ofFloat.setInterpolator(new COUIInEaseInterpolator());
        this.mEnterAnimation.setDuration(100);
        this.mEnterAnimation.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUINavigationView.this.mEndListener != null) {
                    COUINavigationView.this.mEndListener.onAnimationEnterEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUINavigationView.this.mNextMenuResId != 0) {
                    COUINavigationView cOUINavigationView = COUINavigationView.this;
                    cOUINavigationView.inflateMenu(cOUINavigationView.mNextMenuResId);
                    COUINavigationView.this.mNextMenuResId = 0;
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.mCOUINavigationMenuView, View.ALPHA, 1.0f, 0.0f);
        this.mExitAnimation = ofFloat2;
        ofFloat2.setInterpolator(new COUILinearInterpolator());
        this.mExitAnimation.setDuration(100);
        this.mExitAnimation.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUINavigationView.this.mNextMenuResId != 0) {
                    COUINavigationView.this.mCOUINavigationMenuView.setTranslationY((float) (-COUINavigationView.this.getHeight()));
                    animatorSet.start();
                }
                if (COUINavigationView.this.mEndListener != null) {
                    COUINavigationView.this.mEndListener.onAnimationExitEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mEnterTranslateAnimation = ofFloat3;
        ofFloat3.setInterpolator(new COUIInEaseInterpolator());
        this.mEnterTranslateAnimation.setDuration(DEFAULT_ENTER_TRANSLATE_ANIMATION_DURATION);
        this.mEnterTranslateAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUINavigationView.this.mCOUINavigationMenuView.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue() * ((float) COUINavigationView.this.getMeasuredHeight()));
            }
        });
        animatorSet.playTogether(this.mEnterAnimation, this.mEnterTranslateAnimation);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mHideTranslateAnimation = ofFloat4;
        ofFloat4.setInterpolator(new COUIOutEaseInterpolator());
        this.mHideTranslateAnimation.setDuration(DEFAULT_HIDE_TRANSLATE_ANIMATION_DURATION);
        this.mHideTranslateAnimation.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.6
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationHideEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationHideStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.mHideTranslateAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUINavigationView.this.getLayoutParams();
                marginLayoutParams.bottomMargin = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * ((float) COUINavigationView.this.getMeasuredHeight()) * -1.0f);
                COUINavigationView.this.setLayoutParams(marginLayoutParams);
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationHideUpdate(marginLayoutParams.bottomMargin);
                }
            }
        });
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.mShowTranslateAnimation = ofFloat5;
        ofFloat5.setInterpolator(new COUIInEaseInterpolator());
        this.mShowTranslateAnimation.setDuration(DEFAULT_SHOW_TRANSLATE_ANIMATION_DURATION);
        this.mShowTranslateAnimation.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.8
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationShowEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationShowStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.mShowTranslateAnimation.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) COUINavigationView.this.getLayoutParams();
                marginLayoutParams.bottomMargin = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * ((float) COUINavigationView.this.getMeasuredHeight()) * -1.0f);
                COUINavigationView.this.setLayoutParams(marginLayoutParams);
                if (COUINavigationView.this.mShowHideListener != null) {
                    COUINavigationView.this.mShowHideListener.onAnimationShowUpdate(marginLayoutParams.bottomMargin);
                }
            }
        });
    }

    private static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private void setItemForEnlargeColor() {
        this.mCOUINavigationMenuView.setItemForEnlargeColor();
    }

    public void adjustNavigationItem() {
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            setItemLayoutType(1);
            this.mCOUINavigationMenuView.setTextSize(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_navigation_item_text_size));
            return;
        }
        setItemLayoutType(0);
        this.mCOUINavigationMenuView.setTextSize(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_navigation_item_large_text_size));
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationView, com.coui.appcompat.material.navigation.NavigationBarView
    @NonNull
    public NavigationBarMenuView createNavigationBarMenuView(@NonNull Context context) {
        return new COUINavigationMenuView(new ContextThemeWrapper(context, COUIContextUtil.getAttrId(context, com.support.bottomnavigation.R$attr.COUINavigationViewItemStyle, R$style.COUINavigationView_NoAnimation)));
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getBarrierDirection() {
        if (this.mWindowFrame == null) {
            this.mWindowFrame = new Rect();
        }
        getRootView().getGlobalVisibleRect(this.mWindowFrame);
        if (this.mWindowFrame.height() <= getContext().getResources().getDimensionPixelSize(com.support.poplist.R$dimen.coui_popup_list_window_min_window_height_to_apply_vertical_barrier)) {
            return -1;
        }
        return 3;
    }

    public COUINavigationMenuView getCOUINavigationMenuView() {
        return this.mCOUINavigationMenuView;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    @NonNull
    public Rect getDisplayFrame() {
        if (this.mDisplayFrame == null) {
            this.mDisplayFrame = new Rect();
        }
        getGlobalVisibleRect(this.mDisplayFrame);
        return this.mDisplayFrame;
    }

    public View getDividerView() {
        return this.mDividerView;
    }

    public FrameLayout getEnlargeBgView() {
        return this.mEnlargeBgView;
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationView, com.coui.appcompat.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 10;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    @NonNull
    public Rect getOutsets() {
        if (this.mDisplayFrameOutsets == null) {
            this.mDisplayFrameOutsets = new Rect(0, getContext().getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_gap_to_navigation_view), 0, 0);
        }
        return this.mDisplayFrameOutsets;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public boolean getPopupMenuRuleEnabled() {
        return this.mPopupRuleEnable;
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public int getType() {
        return 2;
    }

    public void hide() {
        hide(true);
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView
    public void inflateMenu(int i) {
        if (getMenu().size() > 0) {
            getMenu().clear();
        }
        super.inflateMenu(i);
        if (this.mNavigationType == 0) {
            this.mCOUINavigationMenuView.setShowPressShadow(true);
        }
    }

    @Override // com.coui.appcompat.material.navigation.NavigationBarView, android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mIsEnlarge) {
            addEnlargeBackgroundView();
        }
        adjustMenuItemTextSize(getContext());
        this.mCOUINavigationMenuView.setItemLayoutType(this.mLayoutType);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        OnConfigChangedListener onConfigChangedListener = this.mConfigChangedListener;
        if (onConfigChangedListener != null) {
            onConfigChangedListener.onConfigChanged(configuration);
        }
        adjustMenuItemTextSize(getContext().createConfigurationContext(configuration));
    }

    @Override // com.coui.appcompat.material.bottomnavigation.BottomNavigationView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_tool_navigation_item_height);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824);
        } else if (mode == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @SuppressLint({"RestrictedApi"})
    public void refresh() {
        int i;
        Context context = getContext();
        int[] iArr = R$styleable.COUINavigationMenuView;
        int i2 = com.support.bottomnavigation.R$attr.couiNavigationViewStyle;
        if (COUIContextUtil.isCOUIDarkTheme(getContext())) {
            i = R$style.Widget_COUI_COUINavigationView_Dark;
        } else {
            i = R$style.Widget_COUI_COUINavigationView;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, iArr, i2, i);
        this.mCOUINavigationMenuView.setIconTintList(obtainStyledAttributes.getColorStateList(R$styleable.COUINavigationMenuView_couiNaviIconTint));
        this.mCOUINavigationMenuView.setItemTextColor(obtainStyledAttributes.getColorStateList(R$styleable.COUINavigationMenuView_couiNaviTextColor));
        this.mDividerView.setBackgroundColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDivider));
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUINavigationMenuView_couiToolNavigationViewBg, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.COUINavigationMenuView_couiTabNavigationViewBg, 0);
        int i3 = this.mNavigationType;
        if (i3 == 2) {
            setBackgroundColor(0);
        } else if (i3 == 0) {
            setBackground(ContextCompat.getDrawable(getContext(), resourceId));
        } else {
            setBackground(ContextCompat.getDrawable(getContext(), resourceId2));
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if (childAt instanceof COUINavigationItemView) {
                ((COUINavigationItemView) childAt).refresh();
            }
        }
        obtainStyledAttributes.recycle();
    }

    public void setAnimationType(int i) {
        if (i == 1) {
            this.mEnterAnimation.start();
        } else if (i == 2) {
            this.mExitAnimation.start();
        }
    }

    public void setEnlargeIndex(int i) {
        this.mCOUINavigationMenuView.setEnlarge(this.mIsEnlarge, i);
    }

    public void setItemLayoutType(int i) {
        this.mLayoutType = i;
        adjustMenuItemTextSize(getContext());
        this.mCOUINavigationMenuView.setItemLayoutType(this.mLayoutType);
    }

    public void setOnAnimatorListener(OnNavigationEnterExitListener onNavigationEnterExitListener) {
        this.mEndListener = onNavigationEnterExitListener;
    }

    public void setOnAnimatorShowHideListener(OnNavigationShowHideListener onNavigationShowHideListener) {
        this.mShowHideListener = onNavigationShowHideListener;
    }

    public void setOnConfigChangedListener(OnConfigChangedListener onConfigChangedListener) {
        this.mConfigChangedListener = onConfigChangedListener;
    }

    public void setOnEnlargeSelectListener(OnEnlargeSelectListener onEnlargeSelectListener) {
        this.mEnlargeSelectListener = onEnlargeSelectListener;
        setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.coui.appcompat.bottomnavigation.COUINavigationView.2
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.OnItemSelectedListener
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                boolean z;
                COUINavigationView cOUINavigationView = COUINavigationView.this;
                if (cOUINavigationView.mCOUINavigationMenuView.getEnlargeId() == menuItem.getItemId()) {
                    z = true;
                } else {
                    z = false;
                }
                cOUINavigationView.mIsCheckEnlarge = z;
                COUINavigationView.this.mEnlargeSelectListener.onEnlargeSelect(COUINavigationView.this.mIsCheckEnlarge, menuItem);
                COUINavigationView.this.checkEnlargeState();
                return true;
            }
        });
    }

    @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
    public void setPopupMenuRuleEnabled(boolean z) {
        this.mPopupRuleEnable = z;
    }

    @SuppressLint({"RestrictedApi"})
    public void setTipsView(int i, int i2, int i3) {
        if (i < this.mCOUINavigationMenuView.getVisibleItems().size()) {
            setTipsView(i, String.valueOf(i2), i3);
        }
    }

    public void setTipsViewByItemId(int i, int i2, int i3) {
        setTipsView((COUINavigationItemView) this.mCOUINavigationMenuView.findItemView(i), String.valueOf(i2), i3);
    }

    public void show() {
        show(true);
    }

    public void switchToMenu(int i) {
        switchToMenu(i, true);
    }

    public COUINavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.bottomnavigation.R$attr.couiNavigationViewStyle);
    }

    @Deprecated
    public int getMaxItemCount(int i) {
        if (COUIResponsiveUtils.isLargeScreen(getContext(), i)) {
            return 7;
        }
        return COUIResponsiveUtils.isMediumScreen(getContext(), i) ? 6 : 5;
    }

    public void hide(boolean z) {
        if (z) {
            this.mHideTranslateAnimation.start();
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.bottomMargin = getMeasuredHeight() * -1;
        setLayoutParams(marginLayoutParams);
    }

    public void show(boolean z) {
        if (z) {
            this.mShowTranslateAnimation.start();
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.bottomMargin = 0;
        setLayoutParams(marginLayoutParams);
    }

    public void switchToMenu(int i, boolean z) {
        if (z) {
            this.mNextMenuResId = i;
            this.mExitAnimation.start();
            return;
        }
        inflateMenu(i);
    }

    public COUINavigationView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUINavigationView);
    }

    public void setTipsView(int i, String str, int i2) {
        if (i < this.mCOUINavigationMenuView.getVisibleItems().size()) {
            setTipsView((COUINavigationItemView) this.mCOUINavigationMenuView.findItemView(getCOUINavigationMenuView().getVisibleItem(i).getItemId()), str, i2);
        }
    }

    public void setTipsViewByItemId(int i, String str, int i2) {
        setTipsView((COUINavigationItemView) this.mCOUINavigationMenuView.findItemView(i), str, i2);
    }

    @SuppressLint({"RestrictedApi"})
    public COUINavigationView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mNextMenuResId = 0;
        this.mTextSizeResId = 0;
        this.mIsEnlarge = false;
        this.mIsCheckEnlarge = false;
        this.mPopupRuleEnable = true;
        this.mDisplayFrame = null;
        this.mWindowFrame = null;
        this.mDisplayFrameOutsets = null;
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUINavigationMenuView, i, i2);
        this.mCOUINavigationMenuView = (COUINavigationMenuView) getMenuView();
        int i3 = R$styleable.COUINavigationMenuView_couiNaviTextColor;
        if (obtainStyledAttributes.hasValue(i3)) {
            setItemTextColor(obtainStyledAttributes.getColorStateList(i3));
        } else {
            setItemTextColor(getResources().getColorStateList(R$color.coui_bottom_tool_navigation_item_selector));
        }
        this.mCOUINavigationMenuView.setIconTintList(obtainStyledAttributes.getColorStateList(R$styleable.COUINavigationMenuView_couiNaviIconTint));
        this.mNavigationType = obtainStyledAttributes.getInt(R$styleable.COUINavigationMenuView_navigationType, 0);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_navigation_item_text_size);
        int i4 = R$styleable.COUINavigationMenuView_couiNaviTextSize;
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(i4, dimensionPixelSize);
        this.mTextSizeResId = obtainStyledAttributes.getResourceId(i4, 0);
        COUINavigationMenuView cOUINavigationMenuView = this.mCOUINavigationMenuView;
        cOUINavigationMenuView.setTextSize((int) COUIChangeTextUtil.getSuitableFontSize((float) dimensionPixelSize2, getResources().getConfiguration().fontScale, 2));
        int integer = obtainStyledAttributes.getInteger(R$styleable.COUINavigationMenuView_couiNaviTipsType, -1);
        int integer2 = obtainStyledAttributes.getInteger(R$styleable.COUINavigationMenuView_couiNaviTipsNumber, 0);
        int i5 = R$styleable.COUINavigationMenuView_couiNaviMenu;
        if (obtainStyledAttributes.hasValue(i5)) {
            inflateMenu(obtainStyledAttributes.getResourceId(i5, 0));
            setTipsView(0, integer2, integer);
        }
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.COUINavigationMenuView_couiToolNavigationViewBg, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.COUINavigationMenuView_couiTabNavigationViewBg, 0);
        this.mEnlargeNavigationViewBgId = obtainStyledAttributes.getResourceId(R$styleable.COUINavigationMenuView_couiEnlargeNavigationViewBg, 0);
        int i6 = this.mNavigationType;
        if (i6 == 2) {
            this.mIsEnlarge = true;
            setBackgroundColor(0);
            this.mCOUINavigationMenuView.initEnlargeParams();
        } else if (i6 == 0) {
            setBackgroundResource(resourceId);
        } else {
            setBackgroundResource(resourceId2);
        }
        this.mCOUINavigationMenuView.setItemNavigationType(this.mNavigationType);
        int i7 = R$styleable.COUINavigationMenuView_couiItemLayoutType;
        if (obtainStyledAttributes.hasValue(i7)) {
            setItemLayoutType(obtainStyledAttributes.getInteger(i7, 0));
        }
        setLabelVisibilityMode(1);
        setClipChildren(false);
        setClipToPadding(false);
        addCompatibilityTopDivider(context);
        setElevation(0.0f);
        obtainStyledAttributes.recycle();
        initAnimation();
        applyWindowInsets();
        COUIDarkModeUtil.setForceDarkAllow(this, false);
    }

    public int getMaxItemCount(int i, int i2) {
        if (COUIResponsiveUtils.isLargeScreen(getContext(), i, i2)) {
            return 7;
        }
        return COUIResponsiveUtils.isMediumScreen(getContext(), i, i2) ? 6 : 5;
    }

    private void setTipsView(COUINavigationItemView cOUINavigationItemView, String str, int i) {
        if (cOUINavigationItemView == null) {
            return;
        }
        if (i == 1) {
            cOUINavigationItemView.getCOUIHintRedDot().setVisibility(0);
            cOUINavigationItemView.getCOUIHintRedDot().setPointMode(1);
        } else if (i != 2) {
            cOUINavigationItemView.getCOUIHintRedDot().setVisibility(4);
        } else {
            cOUINavigationItemView.getCOUIHintRedDot().setVisibility(0);
            if (isNumeric(str)) {
                cOUINavigationItemView.getCOUIHintRedDot().setPointMode(2);
                cOUINavigationItemView.getCOUIHintRedDot().setPointNumber(Integer.parseInt(str));
                return;
            }
            cOUINavigationItemView.getCOUIHintRedDot().setPointMode(3);
            cOUINavigationItemView.getCOUIHintRedDot().setPointText(str);
        }
    }

    @Deprecated
    public void setNeedTextAnim(boolean z) {
    }
}
