package com.coui.appcompat.sidenavigation;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.ql2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.sidenavigationbar.R$dimen;
import com.support.sidenavigationbar.R$styleable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class COUISideNavigationBar extends DrawerLayout {
    private static final int CONTENT_STRUCTURE_WEIGHT_NORMAL = 1;
    private static final int CONTENT_STRUCTURE_WEIGHT_PARENT_CHILD = 2;
    private static final ArgbEvaluator DEFAULT_COLOR_EVALUATOR = new ArgbEvaluator();
    private static final int DEFAULT_DRAWER_DIVIDER_TRANSLATION_Z = 1;
    private static final int DRAWER_EXPLICIT_DRAWER_STATE_CLOSING = 0;
    private static final int DRAWER_EXPLICIT_DRAWER_STATE_OPENING = 1;
    private static final int DRAWER_EXPLICIT_DRAWER_STATE_UNSPECIFIED = -1;
    private static final int DRAWER_IMPLICIT_DRAWER_STATE_CLOSED = 0;
    private static final int DRAWER_IMPLICIT_DRAWER_STATE_OPENED = 1;
    private static final int DRAWER_IMPLICIT_DRAWER_STATE_UNSPECIFIED = -1;
    public static final int DRAWER_MODE_FIXED = 1;
    public static final int DRAWER_MODE_TEMPORARY = 0;
    public static final int DRAWER_MODE_UNSPECIFIED = -1;
    private static final float DRAWER_WIDTH_PROPORTION = 0.382f;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int NATIVE_DEFAULT_SCRIM_COLOR = -1728053248;
    private static final String TAG = "COUISideNavigationBar";
    private static final int WINDOW_CONTENT_WEIGHT_COMPAT = 1;
    private static final int WINDOW_CONTENT_WEIGHT_EXPANDED = 3;
    private static final int WINDOW_CONTENT_WEIGHT_MEDIUM = 2;
    private int mContentStructureWeight;
    private View mContentView;
    private View mDividerView;
    private int mDrawerDividerColor;
    private int mDrawerDividerWidth;
    private final DrawerLayout.DrawerListener mDrawerListener;
    private int mDrawerMode;
    private View mDrawerView;
    private int mDrawerViewWidth;
    private int mDrawerWidthInTemporaryMode;
    private int mExplicitDrawerState;
    private boolean mFirstLayout;
    private boolean mHandlerEditModeMask;
    private int mImplicitDrawerState;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private boolean mIsEditState;
    private boolean mIsParentChildHierarchy;
    private List<COUISideNavigationBarListener> mListeners;
    private float mMaskAnimatorPercent;
    private int mMaskColor;
    private int mMaxDrawerWidth;
    private int mMinDrawerMargin;
    private ResponsiveUIModel mModel;
    private int mPendingDrawerMode;
    private int mScrimColor;
    private float mTouchSlop;
    private int mWindowContentWeight;
    private WindowSizeClass mWindowSizeClass;
    private ValueAnimator maskAnimator;

    /* loaded from: classes5.dex */
    public interface COUISideNavigationBarListener {
        void onDrawerClosed(View view);

        void onDrawerModeChanged(int i);

        void onDrawerOpened(View view);

        void onDrawerSlide(View view, float f, int i, int i2);

        void onDrawerStateChanged(int i);

        void onDrawerWidthChanged(int i, int i2, int i3);
    }

    /* loaded from: classes5.dex */
    public static class COUISideNavigationBarSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISideNavigationBarSavedState> CREATOR = new Parcelable.Creator<COUISideNavigationBarSavedState>() { // from class: com.coui.appcompat.sidenavigation.COUISideNavigationBar.COUISideNavigationBarSavedState.1
            @Override // android.os.Parcelable.Creator
            public COUISideNavigationBarSavedState createFromParcel(Parcel parcel) {
                return new COUISideNavigationBarSavedState(parcel, COUISideNavigationBarSavedState.class.getClassLoader());
            }

            @Override // android.os.Parcelable.Creator
            public COUISideNavigationBarSavedState[] newArray(int i) {
                return new COUISideNavigationBarSavedState[i];
            }
        };
        public int mExplicitDrawerState;
        public int mImplicitDrawerState;
        public boolean mIsEditState;

        public COUISideNavigationBarSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("COUISideNavigationBarSavedState { ");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" IsEditStat=");
            sb.append(this.mIsEditState);
            sb.append(" ImplicitDrawerState=");
            sb.append(this.mImplicitDrawerState);
            sb.append(" ExplicitDrawerState=");
            return cic.a(sb, this.mExplicitDrawerState, " }");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mIsEditState ? 1 : 0);
            parcel.writeInt(this.mImplicitDrawerState);
            parcel.writeInt(this.mExplicitDrawerState);
        }

        public COUISideNavigationBarSavedState(Parcel parcel) {
            super(parcel);
            this.mIsEditState = parcel.readInt() != 0;
            this.mImplicitDrawerState = parcel.readInt();
            this.mExplicitDrawerState = parcel.readInt();
        }

        @RequiresApi(api = 24)
        public COUISideNavigationBarSavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mIsEditState = parcel.readInt() != 0;
            this.mImplicitDrawerState = parcel.readInt();
            this.mExplicitDrawerState = parcel.readInt();
        }
    }

    public COUISideNavigationBar(@NonNull Context context) {
        this(context, null);
    }

    private void findView() {
        if (this.mDrawerView == null || this.mContentView == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (this.mDrawerView == null && isDrawerViewForParent(childAt)) {
                    this.mDrawerView = childAt;
                }
                if (this.mContentView == null && isContentViewForParent(childAt)) {
                    this.mContentView = childAt;
                }
            }
        }
    }

    private boolean isRTL() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$startMaskFadeAnimation$0(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.mMaskAnimatorPercent = animatedFraction;
        setScrimColor(((Integer) DEFAULT_COLOR_EVALUATOR.evaluate(animatedFraction, 0, Integer.valueOf(this.mMaskColor))).intValue());
    }

    private boolean pointerInsideDrawerView(float f, float f2) {
        View drawerView = getDrawerView();
        if (drawerView != null && f >= drawerView.getX() && f < drawerView.getX() + ((float) drawerView.getWidth()) && f2 >= drawerView.getY() && f2 < drawerView.getY() + ((float) drawerView.getHeight())) {
            return true;
        }
        return false;
    }

    private void setDrawerMode(int i, int i2) {
        COUILog.d(TAG, "setDrawerMode drawer mode = " + this.mDrawerMode + " new mode = " + i);
        if (this.mDrawerMode != i) {
            this.mDrawerMode = i;
            if (i == 1 && !this.mIsEditState) {
                int i3 = 0;
                setScrimColor(0);
                if (this.mImplicitDrawerState == -1) {
                    if (i2 == 1) {
                        i3 = 1;
                    }
                    this.mImplicitDrawerState = i3;
                }
            } else if (i == 0) {
                setScrimColor(this.mMaskColor);
            }
            List<COUISideNavigationBarListener> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerModeChanged(this.mDrawerMode);
                }
            }
            updateChildImportanceForAccessibility();
        }
    }

    private void setReflectField(Class cls, Object obj, String str, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (Exception e) {
            df1.a(e, new StringBuilder("setReflectField error: "), TAG);
        }
    }

    private boolean shouldIgnoreAccessibilityInContent() {
        if (this.mIsEditState || (this.mDrawerMode == 0 && isDrawerOpening())) {
            return true;
        }
        return false;
    }

    private void startMaskFadeAnimation(boolean z) {
        if (this.maskAnimator == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.maskAnimator = ofFloat;
            ofFloat.addUpdateListener(new ql2(this, 0));
        }
        if (this.maskAnimator.isRunning()) {
            this.maskAnimator.cancel();
        }
        this.maskAnimator.setCurrentFraction(this.mMaskAnimatorPercent);
        if (z) {
            this.maskAnimator.start();
        } else {
            this.maskAnimator.reverse();
        }
    }

    private void updateChildImportanceForAccessibility() {
        if (!shouldIgnoreAccessibilityInContent()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewCompat.setImportantForAccessibility(getChildAt(i), 1);
            }
            ViewCompat.removeAccessibilityAction(this, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS.getId());
        }
    }

    private void updateDrawerState() {
        String str;
        ResponsiveUIModel responsiveUIModel = this.mModel;
        if (responsiveUIModel == null) {
            this.mModel = new ResponsiveUIModel(getContext(), getMeasuredWidth(), getMeasuredHeight());
        } else {
            responsiveUIModel.rebuild(getMeasuredWidth(), getMeasuredHeight());
        }
        String str2 = TAG;
        StringBuilder sb = new StringBuilder("old window size = ");
        WindowSizeClass windowSizeClass = this.mWindowSizeClass;
        if (windowSizeClass == null) {
            str = "null";
        } else {
            str = windowSizeClass.toString();
        }
        sb.append(str);
        sb.append(" current window size = ");
        sb.append(this.mModel.windowSizeClass());
        COUILog.d(str2, sb.toString());
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            this.mWindowContentWeight = 1;
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), getMeasuredHeight())) {
            this.mWindowContentWeight = 2;
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), getMeasuredHeight())) {
            this.mWindowContentWeight = 3;
        }
        if (!this.mModel.windowSizeClass().equals(this.mWindowSizeClass)) {
            this.mWindowSizeClass = this.mModel.windowSizeClass();
            View drawerView = getDrawerView();
            if (drawerView == null) {
                COUILog.e(str2, "drawerView is Empty!");
                return;
            }
            int i = this.mWindowContentWeight - this.mContentStructureWeight;
            COUILog.d(str2, "window weight = " + this.mWindowContentWeight + " content weight = " + this.mContentStructureWeight + " edit = " + this.mIsEditState + " implicit state = " + this.mImplicitDrawerState + " isDrawerOpening = " + isDrawerOpening());
            if (i > 0) {
                if (!this.mFirstLayout) {
                    if (this.mIsEditState) {
                        this.mImplicitDrawerState = isDrawerOpening() ? 1 : 0;
                    } else if (this.mImplicitDrawerState == 0 && isDrawerOpening()) {
                        super.closeDrawer(drawerView, false);
                        this.mExplicitDrawerState = 0;
                    } else if (this.mImplicitDrawerState == 1) {
                        super.openDrawer(drawerView, false);
                        this.mExplicitDrawerState = 1;
                    }
                }
                this.mPendingDrawerMode = 1;
                return;
            }
            if (!this.mFirstLayout && !this.mIsEditState && this.mImplicitDrawerState != 1 && isDrawerOpening()) {
                super.closeDrawer(drawerView, false);
                this.mExplicitDrawerState = 0;
            }
            this.mPendingDrawerMode = 0;
        }
    }

    public void addSideNavigationBarListener(COUISideNavigationBarListener cOUISideNavigationBarListener) {
        if (cOUISideNavigationBarListener != null) {
            if (this.mListeners == null) {
                this.mListeners = new ArrayList();
                addDrawerListener(this.mDrawerListener);
            }
            this.mListeners.add(cOUISideNavigationBarListener);
        }
    }

    @Deprecated
    public int calculateDrawerWidth(int i) {
        return calculateDrawerWidth(i, getMeasuredHeight());
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void closeDrawer(@NonNull View view, boolean z) {
        super.closeDrawer(view, z);
        int i = this.mWindowContentWeight - this.mContentStructureWeight;
        int i2 = this.mExplicitDrawerState;
        this.mExplicitDrawerState = 0;
        if (i > 0) {
            setDrawerMode(1, i2);
        } else {
            setDrawerMode(0, i2);
        }
        String str = TAG;
        COUILog.d(str, "close drawer window weight = " + this.mWindowContentWeight + " content weight = " + this.mContentStructureWeight + " drawerMode = " + this.mDrawerMode);
        if (this.mDrawerMode == 1) {
            this.mImplicitDrawerState = 0;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScrimColor == 0 && !shouldIgnoreAccessibilityInContent()) {
            setReflectField(DrawerLayout.class, this, "mScrimOpacity", 0);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) != 0) {
            int action = motionEvent.getAction();
            if ((action == 9 || action == 7) && !shouldIgnoreAccessibilityInContent() && dispatchHoverEvent(motionEvent)) {
                return true;
            }
            if (action == 10 && dispatchHoverEvent(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.mDividerView) {
            return super.drawChild(canvas, view, j);
        }
        if (isRTL()) {
            this.mDividerView.setTranslationX((float) (this.mDrawerView.getLeft() + this.mDrawerDividerWidth));
        } else {
            this.mDividerView.setTranslationX((float) this.mDrawerView.getRight());
        }
        setReflectField(DrawerLayout.class, this, "mScrimColor", 0);
        boolean drawChild = super.drawChild(canvas, view, j);
        setReflectField(DrawerLayout.class, this, "mScrimColor", Integer.valueOf(this.mScrimColor));
        return drawChild;
    }

    public View getContentView() {
        if (this.mContentView == null) {
            findView();
        }
        return this.mContentView;
    }

    public int getDrawerMode() {
        return this.mDrawerMode;
    }

    public View getDrawerView() {
        if (this.mDrawerView == null) {
            findView();
        }
        return this.mDrawerView;
    }

    public int getDrawerViewWidth() {
        return this.mDrawerViewWidth;
    }

    public boolean getHandlerEditModeMask() {
        return this.mHandlerEditModeMask;
    }

    public boolean getIsInEditState() {
        return this.mIsEditState;
    }

    public boolean isContentViewForParent(View view) {
        if (((DrawerLayout.LayoutParams) view.getLayoutParams()).gravity == 0) {
            return true;
        }
        return false;
    }

    public boolean isDrawerOpening() {
        if (this.mExplicitDrawerState == 1) {
            return true;
        }
        return false;
    }

    public boolean isDrawerViewForParent(View view) {
        int absoluteGravity = GravityCompat.getAbsoluteGravity(((DrawerLayout.LayoutParams) view.getLayoutParams()).gravity, ViewCompat.getLayoutDirection(view));
        if ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) {
            return false;
        }
        return true;
    }

    public boolean isParentChildHierarchy() {
        return this.mIsParentChildHierarchy;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        findView();
        this.mFirstLayout = true;
        if (this.mDividerView.getParent() == null) {
            addView(this.mDividerView, new DrawerLayout.LayoutParams(this.mDrawerDividerWidth, -1));
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mTouchSlop = (float) ViewConfiguration.get(getContext()).getScaledTouchSlop();
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mDrawerView = null;
        this.mContentView = null;
        this.mFirstLayout = true;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (this.mDrawerMode == 1 && !pointerInsideDrawerView(motionEvent.getX(), motionEvent.getY())) {
            return this.mIsEditState;
        }
        if (motionEvent.getActionMasked() != 0 || !onInterceptTouchEvent) {
            return onInterceptTouchEvent;
        }
        if (this.mDrawerMode == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mFirstLayout = false;
        this.mDividerView.layout(-this.mDrawerDividerWidth, getTop(), 0, getBottom());
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        updateDrawerState();
        calculateDrawerWidth(getDrawerView(), i, i2);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        COUISideNavigationBarSavedState cOUISideNavigationBarSavedState = (COUISideNavigationBarSavedState) parcelable;
        super.onRestoreInstanceState(cOUISideNavigationBarSavedState.getSuperState());
        this.mIsEditState = cOUISideNavigationBarSavedState.mIsEditState;
        this.mImplicitDrawerState = cOUISideNavigationBarSavedState.mImplicitDrawerState;
        this.mExplicitDrawerState = cOUISideNavigationBarSavedState.mExplicitDrawerState;
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public Parcelable onSaveInstanceState() {
        COUISideNavigationBarSavedState cOUISideNavigationBarSavedState = new COUISideNavigationBarSavedState(super.onSaveInstanceState());
        cOUISideNavigationBarSavedState.mIsEditState = this.mIsEditState;
        cOUISideNavigationBarSavedState.mImplicitDrawerState = this.mImplicitDrawerState;
        cOUISideNavigationBarSavedState.mExplicitDrawerState = this.mExplicitDrawerState;
        return cOUISideNavigationBarSavedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = this.mPendingDrawerMode;
        if (i5 != -1) {
            setDrawerMode(i5, this.mExplicitDrawerState);
            this.mPendingDrawerMode = -1;
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.mInitialMotionX = x;
            this.mInitialMotionY = y;
        } else if (actionMasked == 1 && this.mDrawerMode == 0 && !this.mIsEditState) {
            float x2 = motionEvent.getX() - this.mInitialMotionX;
            float y2 = motionEvent.getY() - this.mInitialMotionY;
            View drawerView = getDrawerView();
            float f = (y2 * y2) + (x2 * x2);
            float f2 = this.mTouchSlop;
            if (f < f2 * f2 && drawerView != null) {
                super.closeDrawer(drawerView, true);
                this.mExplicitDrawerState = 0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void openDrawer(@NonNull View view, boolean z) {
        super.openDrawer(view, z);
        int i = this.mWindowContentWeight - this.mContentStructureWeight;
        int i2 = this.mExplicitDrawerState;
        this.mExplicitDrawerState = 1;
        if (i > 0) {
            setDrawerMode(1, i2);
        } else {
            setDrawerMode(0, i2);
        }
        String str = TAG;
        COUILog.d(str, "open drawer window weight = " + this.mWindowContentWeight + " content weight = " + this.mContentStructureWeight + " drawerMode = " + this.mDrawerMode);
        if (this.mDrawerMode == 1) {
            this.mImplicitDrawerState = 1;
        }
    }

    public void removeSideNavigationBarListener(COUISideNavigationBarListener cOUISideNavigationBarListener) {
        List<COUISideNavigationBarListener> list;
        if (cOUISideNavigationBarListener != null && (list = this.mListeners) != null) {
            list.remove(cOUISideNavigationBarListener);
            if (this.mListeners.isEmpty()) {
                removeDrawerListener(this.mDrawerListener);
            }
        }
    }

    public void setHandlerEditModeMask(boolean z) {
        this.mHandlerEditModeMask = z;
    }

    public void setIsInEditState(boolean z) {
        if (this.mIsEditState != z) {
            if (this.mHandlerEditModeMask && this.mDrawerMode == 1) {
                startMaskFadeAnimation(z);
            }
            this.mIsEditState = z;
        }
    }

    public void setParentChildHierarchy(boolean z) {
        int i;
        String str = TAG;
        COUILog.d(str, "setParentChildHierarchy = " + z);
        this.mIsParentChildHierarchy = z;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        this.mContentStructureWeight = i;
        requestLayout();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void setScrimColor(int i) {
        this.mScrimColor = i;
        super.setScrimColor(i);
    }

    public COUISideNavigationBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int calculateDrawerWidth(int i, int i2) {
        int i3 = this.mPendingDrawerMode;
        if (i3 == -1) {
            i3 = this.mDrawerMode;
        }
        boolean z = i3 == 0;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), i) || z) {
            return this.mDrawerWidthInTemporaryMode;
        }
        if (!COUIResponsiveUtils.isMediumScreen(getContext(), i, i2) && !COUIResponsiveUtils.isLargeScreen(getContext(), i, i2)) {
            return 0;
        }
        return Math.min(this.mMaxDrawerWidth, (int) (((float) i) * DRAWER_WIDTH_PROPORTION));
    }

    @SuppressLint({"RestrictedApi"})
    public COUISideNavigationBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDrawerListener = new DrawerLayout.DrawerListener() { // from class: com.coui.appcompat.sidenavigation.COUISideNavigationBar.1
            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(@NonNull View view) {
                if (COUISideNavigationBar.this.mListeners != null) {
                    for (int size = COUISideNavigationBar.this.mListeners.size() - 1; size >= 0; size--) {
                        ((COUISideNavigationBarListener) COUISideNavigationBar.this.mListeners.get(size)).onDrawerClosed(view);
                    }
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerOpened(@NonNull View view) {
                if (COUISideNavigationBar.this.mListeners != null) {
                    for (int size = COUISideNavigationBar.this.mListeners.size() - 1; size >= 0; size--) {
                        ((COUISideNavigationBarListener) COUISideNavigationBar.this.mListeners.get(size)).onDrawerOpened(view);
                    }
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerSlide(@NonNull View view, float f) {
                if (COUISideNavigationBar.this.mListeners != null) {
                    for (int size = COUISideNavigationBar.this.mListeners.size() - 1; size >= 0; size--) {
                        ((COUISideNavigationBarListener) COUISideNavigationBar.this.mListeners.get(size)).onDrawerSlide(view, f, (int) (((float) COUISideNavigationBar.this.getDrawerViewWidth()) * f), COUISideNavigationBar.this.mDrawerMode);
                    }
                }
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerStateChanged(int i2) {
                if (COUISideNavigationBar.this.mListeners != null) {
                    for (int size = COUISideNavigationBar.this.mListeners.size() - 1; size >= 0; size--) {
                        ((COUISideNavigationBarListener) COUISideNavigationBar.this.mListeners.get(size)).onDrawerStateChanged(i2);
                    }
                }
            }
        };
        this.mDrawerMode = -1;
        this.mPendingDrawerMode = -1;
        this.mImplicitDrawerState = -1;
        this.mExplicitDrawerState = -1;
        this.mWindowContentWeight = 0;
        this.mContentStructureWeight = 0;
        this.mMaskColor = 0;
        this.mScrimColor = NATIVE_DEFAULT_SCRIM_COLOR;
        this.mIsEditState = false;
        this.mHandlerEditModeMask = true;
        this.mFirstLayout = true;
        this.mMaskAnimatorPercent = 0.0f;
        this.maskAnimator = null;
        this.mMinDrawerMargin = (int) ((getResources().getDisplayMetrics().density * 64.0f) + 0.5f);
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, R$styleable.COUISideNavigationBar, i, 0);
        this.mIsParentChildHierarchy = obtainStyledAttributes.getBoolean(R$styleable.COUISideNavigationBar_isParentChildHierarchy, false);
        this.mDrawerWidthInTemporaryMode = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_bar_min_width);
        this.mMaxDrawerWidth = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_bar_max_width);
        this.mDrawerDividerWidth = getResources().getDimensionPixelSize(R$dimen.coui_side_navigation_drawer_divider_width);
        this.mDrawerDividerColor = COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDivider, R$color.coui_color_divider);
        obtainStyledAttributes.recycle();
        this.mTouchSlop = (float) ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.mMaskColor = ResourcesCompat.getColor(getResources(), R$color.coui_color_mask, getContext().getTheme());
        setDrawerMode(0, this.mExplicitDrawerState);
        super.setDrawerLockMode(2, 3);
        super.setDrawerLockMode(2, 5);
        View view = new View(context);
        this.mDividerView = view;
        view.setTranslationZ(1.0f);
        this.mDividerView.setBackgroundColor(this.mDrawerDividerColor);
        COUIDarkModeUtil.setForceDarkAllow(this.mDividerView, false);
    }

    private void calculateDrawerWidth(View view, int i, int i2) {
        if (view != null) {
            this.mDrawerViewWidth = calculateDrawerWidth(getMeasuredWidth(), getMeasuredHeight());
            DrawerLayout.LayoutParams layoutParams = (DrawerLayout.LayoutParams) view.getLayoutParams();
            COUILog.d(TAG, "calculateDrawerWidth: params.width = " + ((ViewGroup.MarginLayoutParams) layoutParams).width + " mDrawerViewWidth = " + this.mDrawerViewWidth);
            int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
            int i4 = this.mDrawerViewWidth;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) layoutParams).width = i4;
                view.setLayoutParams(layoutParams);
                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width);
                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                int width = view.getWidth();
                view.measure(childMeasureSpec, childMeasureSpec2);
                List<COUISideNavigationBarListener> list = this.mListeners;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        this.mListeners.get(size).onDrawerWidthChanged(width, this.mDrawerViewWidth, this.mDrawerMode);
                    }
                }
            }
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout
    public void setDrawerLockMode(int i, int i2) {
    }
}
