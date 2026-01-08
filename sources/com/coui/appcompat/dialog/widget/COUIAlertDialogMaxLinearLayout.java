package com.coui.appcompat.dialog.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.df1;
import com.oplus.graphics.OplusOutline;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.dialog.R$drawable;
import com.support.dialog.R$id;
import com.support.dialog.R$styleable;

/* loaded from: classes5.dex */
public class COUIAlertDialogMaxLinearLayout extends LinearLayout {
    private static final int NO_ID = -1;
    private static final float TWO_FLOAT = 2.0f;
    private static final int TWO_INT = 2;
    private static final int UNDEFINED_ATTR = -1;
    private final String TAG;
    private boolean mAndroid12;
    private boolean mAndroid9;
    private View.OnApplyWindowInsetsListener mApplyWindowInsetsListener;
    private boolean mBlurBackgroundWindow;
    private COUIButtonBarLayout mButtonPanel;
    private View mContentPanelLayout;
    private int mCouiBottomAlertDialogButtonbarMargintop;
    private int mCustomDialogPaddingBottom;
    private int mCustomMarginExtra;
    private FrameLayout mCustomPanelLayout;
    private FrameLayout mCustomView;
    private int mDialogContentPanelLayoutMinHeight;
    private int mDialogCustomViewMinHeight;
    private int mDialogLayoutMarginBottom;
    private int mDialogLayoutMarginHorizontal;
    private int mDialogLayoutMarginVerticalTotal;
    private COUIAlertDialogMessageView mDialogMessage;
    private COUIDialogTitle mDialogTitle;
    private boolean mHasLoading;
    private boolean mHasMessageMerge;
    private boolean mIsSupportSmoothRoundCorner;
    private boolean mIsTiny;
    private int mLandscapeMaxHeight;
    private LinearLayout mLinearLayoutTitle;
    private int mMaxHeight;
    private int mMaxWidth;
    private int mMessagePaddingBottomWhenDialogTallDialog;
    private int mMessagePaddingEnd;
    private int mMessagePaddingStart;
    private int mMessagePaddingTopWhenDialogIsTallDialog;
    private int mNeedMinHeight;
    private int mNeedReMeasureLayoutId;
    private boolean mNeedResetButtomBarTopMargin;
    private boolean mNeedSetMarginTop;
    private int mNeedSetPaddingLayoutId;
    private int mRadius;
    private COUIMaxHeightNestedScrollView mScrollViewMessage;
    private COUIMaxHeightScrollView mScrollViewTitle;
    private View mSpacingViewForCustomView;
    private View mSpacingViewForMessage;
    private boolean mSupportDynamicMarginTop;
    private final Rect mTempRect;
    private View mTopPanelLayout;

    /* loaded from: classes5.dex */
    public interface OnSizeChangeListener {
        void onSizeChange(int i, int i2, int i3, int i4);
    }

    public COUIAlertDialogMaxLinearLayout(Context context) {
        super(context);
        this.TAG = "DialogMaxLinearLayout";
        this.mTempRect = new Rect();
        this.mNeedReMeasureLayoutId = -1;
        this.mNeedSetPaddingLayoutId = -1;
        this.mCustomMarginExtra = 5;
        this.mBlurBackgroundWindow = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mHasLoading = false;
        this.mIsTiny = false;
        this.mSupportDynamicMarginTop = false;
        this.mAndroid9 = false;
        this.mAndroid12 = false;
        this.mApplyWindowInsetsListener = new View.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                COUIAlertDialogMaxLinearLayout.this.setMarginTop();
                return windowInsets;
            }
        };
    }

    /* access modifiers changed from: private */
    public void performFirstLayoutAdjust() {
        int i;
        getWindowVisibleDisplayFrame(this.mTempRect);
        int height = this.mTempRect.height() - this.mDialogLayoutMarginVerticalTotal;
        int measuredHeight = getMeasuredHeight() - this.mDialogLayoutMarginVerticalTotal;
        if (this.mTopPanelLayout.getMeasuredHeight() > 0 && (i = this.mNeedMinHeight) > 0 && measuredHeight < i && height >= i) {
            int max = Math.max(0, Math.round(((float) (i - measuredHeight)) / 2.0f));
            COUIDialogTitle cOUIDialogTitle = this.mDialogTitle;
            if (cOUIDialogTitle != null) {
                int paddingStart = cOUIDialogTitle.getPaddingStart();
                int paddingEnd = this.mDialogTitle.getPaddingEnd();
                COUIDialogTitle cOUIDialogTitle2 = this.mDialogTitle;
                cOUIDialogTitle2.setPaddingRelative(paddingStart, cOUIDialogTitle2.getPaddingTop() + max, paddingEnd, this.mDialogTitle.getPaddingBottom() + max);
            }
            int i2 = this.mNeedMinHeight;
            int i3 = this.mDialogLayoutMarginVerticalTotal;
            int i4 = i2 + i3;
            int i5 = height + i3;
            int i6 = this.mMaxHeight;
            if (i6 > 0) {
                i5 = Math.min(i5, i6);
            }
            if (getChildAt(0) != null) {
                getChildAt(0).setMinimumHeight(this.mNeedMinHeight);
            }
            setMinimumHeight(Math.min(i4, i5));
            this.mTopPanelLayout.setMinimumHeight(this.mNeedMinHeight - ((View) this.mButtonPanel.getParent()).getMeasuredHeight());
            requestLayout();
        }
    }

    private void setMarginBottom() {
        if (this.mCustomDialogPaddingBottom > 0) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            insetDrawable.getPadding(this.mTempRect);
            Rect rect = this.mTempRect;
            int i = this.mCustomDialogPaddingBottom;
            rect.bottom = i;
            this.mMaxHeight = (i - this.mDialogLayoutMarginBottom) + this.mMaxHeight;
            COUILog.d("DialogMaxLinearLayout", "refresh paddingBottom:" + this.mTempRect.top);
            Drawable drawable = insetDrawable.getDrawable();
            Rect rect2 = this.mTempRect;
            setBackground(new InsetDrawable(drawable, rect2.left, rect2.top, rect2.right, rect2.bottom));
            Rect rect3 = this.mTempRect;
            this.mDialogLayoutMarginVerticalTotal = rect3.top + rect3.bottom;
        }
    }

    /* access modifiers changed from: private */
    public void setMarginTop() {
        boolean z;
        boolean z2;
        boolean z3;
        Insets insets;
        Activity contextToActivity = UIUtil.contextToActivity(getContext());
        boolean z4 = true;
        if (contextToActivity != null) {
            if (contextToActivity.getWindow().getDecorView().getRootWindowInsets() == null || (insets = contextToActivity.getWindow().getDecorView().getRootWindowInsets().getInsets(WindowInsetsCompat.Type.statusBars())) == null || insets.top != 0) {
                z = false;
            } else {
                z = true;
            }
            if ((contextToActivity.getWindow().getAttributes().flags & 1024) == 1024) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((contextToActivity.getWindow().getDecorView().getSystemUiVisibility() & 4) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z2 && !z3) {
                z4 = z;
            }
        } else {
            z4 = getRootView().getRootWindowInsets() != null ? true ^ getRootView().getRootWindowInsets().isVisible(WindowInsetsCompat.Type.statusBars()) : false;
        }
        if (this.mNeedSetMarginTop != z4 && (getBackground() instanceof InsetDrawable)) {
            InsetDrawable insetDrawable = (InsetDrawable) getBackground();
            insetDrawable.getPadding(this.mTempRect);
            if (z4) {
                Rect rect = this.mTempRect;
                int i = rect.bottom;
                rect.top = i;
                this.mMaxHeight += i;
            } else {
                Rect rect2 = this.mTempRect;
                rect2.top = 0;
                this.mMaxHeight -= rect2.bottom;
            }
            COUILog.d("DialogMaxLinearLayout", "refresh paddingTop:" + this.mTempRect.top);
            Drawable drawable = insetDrawable.getDrawable();
            Rect rect3 = this.mTempRect;
            setBackground(new InsetDrawable(drawable, rect3.left, rect3.top, rect3.right, rect3.bottom));
            Rect rect4 = this.mTempRect;
            this.mDialogLayoutMarginVerticalTotal = rect4.top + rect4.bottom;
        }
        this.mNeedSetMarginTop = z4;
    }

    private void setOutLineProvider() {
        int i;
        if (this.mRadius == -1) {
            if (this.mHasLoading) {
                if (!this.mIsSupportSmoothRoundCorner) {
                    i = R$attr.couiRoundCornerM;
                } else if (useOs15RoundCorner()) {
                    i = R$attr.couiRoundCornerMRadius;
                } else {
                    if (RoundCornerUtil.getSmoothStyleType() == 1) {
                        i = R$attr.couiRoundCornerM;
                    }
                    i = 0;
                }
                this.mRadius = COUIContextUtil.getAttrDimens(getContext(), i);
            } else {
                if (!this.mIsSupportSmoothRoundCorner) {
                    i = R$attr.couiRoundCornerXXL;
                } else if (useOs15RoundCorner()) {
                    i = R$attr.couiRoundCornerXXLRadius;
                } else {
                    if (RoundCornerUtil.getSmoothStyleType() == 1) {
                        i = R$attr.couiRoundCornerXXL;
                    }
                    i = 0;
                }
                this.mRadius = COUIContextUtil.getAttrDimens(getContext(), i);
            }
        }
        if (this.mRadius > 0) {
            setClipToOutline(true);
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.3
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    COUIAlertDialogMaxLinearLayout.this.setOutLineProviderInternal(outline);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void setOutLineProviderInternal(Outline outline) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        if (this.mHasLoading || this.mIsTiny) {
            i4 = getMeasuredWidth();
            i3 = getMeasuredHeight();
            if (this.mIsTiny) {
                i3 += this.mRadius;
            }
            i2 = 0;
            i = 0;
        } else {
            int i6 = this.mDialogLayoutMarginHorizontal;
            int i7 = this.mCustomDialogPaddingBottom;
            if (i7 > 0) {
                i5 = this.mDialogLayoutMarginVerticalTotal - i7;
            } else {
                i5 = this.mDialogLayoutMarginVerticalTotal - this.mDialogLayoutMarginBottom;
            }
            i4 = getMeasuredWidth() - (this.mDialogLayoutMarginHorizontal * 2);
            i3 = getMeasuredHeight() - this.mDialogLayoutMarginVerticalTotal;
            i2 = i6;
            i = i5;
        }
        if (!RoundCornerUtil.supportSRCCompatibleBlur(this.mBlurBackgroundWindow)) {
            outline.setRoundRect(i2, i, i2 + i4, i + i3, (float) this.mRadius);
        } else if (useOs15RoundCorner()) {
            OplusOutline oplusOutline = new OplusOutline(outline);
            if (this.mHasLoading) {
                f = COUIContextUtil.getFloat(getContext(), R$dimen.coui_round_corner_m_weight);
            } else {
                f = COUIContextUtil.getFloat(getContext(), R$dimen.coui_round_corner_xxl_weight);
            }
            oplusOutline.setSmoothRoundRect(i2, i, i2 + i4, i + i3, (float) this.mRadius, f);
        } else if (RoundCornerUtil.getSmoothStyleType() == 1) {
            new OplusOutlineAdapter(outline, RoundCornerUtil.getSmoothStyleType()).setSmoothRoundRect(i2, i, i2 + i4, i + i3, (float) this.mRadius);
        }
        COUILog.i("DialogMaxLinearLayout", "getOutline: mBlurBackgroundWindow = " + this.mBlurBackgroundWindow + " isSupportRoundCornerWhenBlur=" + RoundCornerUtil.isSupportRoundCornerWhenBlur() + " mIsSupportSmoothRoundCorner=" + this.mIsSupportSmoothRoundCorner + " mRadius=" + this.mRadius);
    }

    private boolean useOs15RoundCorner() {
        if (RoundCornerUtil.getSmoothStyleType() == 0 || this.mBlurBackgroundWindow) {
            return true;
        }
        return false;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        if (this.mSupportDynamicMarginTop) {
            getRootView().setOnApplyWindowInsetsListener(this.mApplyWindowInsetsListener);
        } else {
            setMarginTop();
        }
        Drawable drawable = getContext().getDrawable(R$drawable.coui_alert_dialog_background);
        if (((drawable instanceof NinePatchDrawable) || (drawable instanceof BitmapDrawable)) && !this.mIsTiny) {
            COUILog.v("DialogMaxLinearLayout", "Use theme background,no need to clipCorner!");
        } else {
            setOutLineProvider();
        }
        setMarginBottom();
        if (this.mAndroid9 || this.mAndroid12) {
            getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.2
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    COUIAlertDialogMaxLinearLayout.this.getViewTreeObserver().removeOnPreDrawListener(this);
                    COUIAlertDialogMaxLinearLayout.this.performFirstLayoutAdjust();
                    return true;
                }
            });
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        getRootView().setOnApplyWindowInsetsListener(null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    @SuppressLint({"LongLogTag"})
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        COUIAlertDialogMessageView cOUIAlertDialogMessageView;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        FrameLayout frameLayout;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        View findViewById;
        int i5;
        COUIMaxHeightScrollView cOUIMaxHeightScrollView;
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i6 = this.mMaxWidth;
        if (i6 != 0 && measuredWidth > i6) {
            i = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
            super.onMeasure(i, i2);
            measuredHeight = getMeasuredHeight();
        }
        int i7 = this.mMaxHeight;
        if (measuredHeight > i7 && i7 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            super.onMeasure(i, i2);
            measuredHeight = getMeasuredHeight();
        }
        if (this.mScrollViewTitle == null) {
            try {
                this.mTopPanelLayout = findViewById(R$id.topPanel);
                this.mCustomPanelLayout = (FrameLayout) findViewById(R$id.customPanel);
                this.mCustomView = (FrameLayout) findViewById(R$id.custom);
                this.mContentPanelLayout = findViewById(R$id.contentPanel);
                this.mDialogTitle = (COUIDialogTitle) findViewById(R$id.alertTitle);
                this.mDialogMessage = (COUIAlertDialogMessageView) findViewById(16908299);
                this.mScrollViewMessage = (COUIMaxHeightNestedScrollView) findViewById(R$id.scrollView);
                this.mScrollViewTitle = (COUIMaxHeightScrollView) findViewById(R$id.alert_title_scroll_view);
                this.mButtonPanel = (COUIButtonBarLayout) findViewById(R$id.buttonPanel);
            } catch (Exception e) {
                df1.a(e, new StringBuilder("Failed to get type conversion. message e:"), "DialogMaxLinearLayout");
                this.mHasMessageMerge = false;
                return;
            }
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView2 = this.mDialogMessage;
        if (cOUIAlertDialogMessageView2 instanceof TextView) {
            i4 = cOUIAlertDialogMessageView2.getLineCount();
            i3 = this.mDialogTitle.getLineCount();
        } else {
            i4 = 0;
            i3 = 0;
        }
        getWindowVisibleDisplayFrame(this.mTempRect);
        int height = this.mTempRect.height();
        int i8 = this.mDialogLayoutMarginVerticalTotal;
        int i9 = height - i8;
        int i10 = measuredHeight - i8;
        if (measuredHeight > 0 && i10 < (i5 = this.mNeedMinHeight) && i9 >= i5) {
            int i11 = this.mNeedReMeasureLayoutId;
            if (i11 != -1 && (cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) findViewById(i11)) != null && !this.mAndroid9 && !this.mAndroid12) {
                int round = Math.round(((float) (this.mNeedMinHeight - i10)) / 2.0f);
                cOUIMaxHeightScrollView.setPaddingRelative(getPaddingStart(), round, getPaddingEnd(), round);
                super.onMeasure(i, i2);
            }
        } else if (this.mNeedSetPaddingLayoutId != -1) {
            if (i3 > 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i4 > 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (this.mButtonPanel.getButtonCount() <= 1 || this.mButtonPanel.getOrientation() != 1) {
                z5 = false;
            } else {
                z5 = true;
            }
            FrameLayout frameLayout2 = this.mCustomView;
            if (frameLayout2 == null || frameLayout2.getMeasuredHeight() <= this.mDialogCustomViewMinHeight) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!((!z3 && !z4 && !z5 && !z6) || (findViewById = findViewById(this.mNeedSetPaddingLayoutId)) == null || findViewById.getPaddingTop() == this.mMessagePaddingTopWhenDialogIsTallDialog)) {
                findViewById.setPadding(findViewById.getPaddingStart(), this.mMessagePaddingTopWhenDialogIsTallDialog, findViewById.getPaddingEnd(), this.mMessagePaddingBottomWhenDialogTallDialog);
                super.onMeasure(i, i2);
            }
        }
        COUIAlertDialogMessageView cOUIAlertDialogMessageView3 = this.mDialogMessage;
        if (cOUIAlertDialogMessageView3 == null || TextUtils.isEmpty(cOUIAlertDialogMessageView3.getText())) {
            z = false;
        } else {
            z = true;
        }
        FrameLayout frameLayout3 = this.mCustomView;
        if (frameLayout3 == null || frameLayout3.getChildCount() <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        COUIDialogTitle cOUIDialogTitle = this.mDialogTitle;
        if (cOUIDialogTitle != null && !TextUtils.isEmpty(cOUIDialogTitle.getText())) {
            if ((z || z2) && this.mHasMessageMerge) {
                if (this.mLinearLayoutTitle != null && (((cOUIAlertDialogMessageView = this.mDialogMessage) != null && cOUIAlertDialogMessageView.getParent() == this.mLinearLayoutTitle) || ((frameLayout = this.mCustomView) != null && frameLayout.getParent() == this.mLinearLayoutTitle))) {
                    COUIAlertDialogMessageView cOUIAlertDialogMessageView4 = this.mDialogMessage;
                    if (cOUIAlertDialogMessageView4 != null && cOUIAlertDialogMessageView4.getParent() == (linearLayout2 = this.mLinearLayoutTitle)) {
                        linearLayout2.removeView(this.mDialogMessage);
                        View view = this.mSpacingViewForMessage;
                        if (view != null) {
                            this.mLinearLayoutTitle.removeView(view);
                        }
                        View view2 = this.mSpacingViewForCustomView;
                        if (view2 != null) {
                            this.mLinearLayoutTitle.removeView(view2);
                        }
                        COUIAlertDialogMessageView cOUIAlertDialogMessageView5 = this.mDialogMessage;
                        cOUIAlertDialogMessageView5.setPaddingRelative(this.mMessagePaddingStart, cOUIAlertDialogMessageView5.getPaddingTop(), this.mMessagePaddingEnd, this.mDialogMessage.getPaddingBottom());
                        this.mScrollViewMessage.addView(this.mDialogMessage);
                    }
                    FrameLayout frameLayout4 = this.mCustomView;
                    if (frameLayout4 != null && frameLayout4.getParent() == (linearLayout = this.mLinearLayoutTitle)) {
                        linearLayout.removeView(this.mCustomView);
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mCustomView.getLayoutParams();
                        marginLayoutParams.setMarginStart((this.mMessagePaddingStart - this.mCustomMarginExtra) + marginLayoutParams.getMarginStart());
                        this.mCustomPanelLayout.addView(this.mCustomView);
                    }
                    if (this.mNeedResetButtomBarTopMargin) {
                        COUIButtonBarLayout cOUIButtonBarLayout = this.mButtonPanel;
                        if ((cOUIButtonBarLayout instanceof COUIButtonBarLayout) && (cOUIButtonBarLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                            this.mButtonPanel.setTopMarginFlag(true);
                        }
                    }
                    super.onMeasure(i, i2);
                }
                if (COUIResponsiveUtils.isSmallScreenDp(UIUtil.px2dip(getContext(), UIUtil.getScreenHeightMetrics(getContext()))) && ((z && this.mContentPanelLayout.getMeasuredHeight() < this.mDialogContentPanelLayoutMinHeight) || (z2 && this.mCustomView.getMeasuredHeight() < this.mDialogCustomViewMinHeight))) {
                    if (this.mLinearLayoutTitle == null) {
                        this.mLinearLayoutTitle = new LinearLayout(getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 48;
                        this.mLinearLayoutTitle.setLayoutParams(layoutParams);
                        this.mLinearLayoutTitle.setOrientation(1);
                        this.mScrollViewTitle.removeAllViews();
                        this.mScrollViewTitle.addView(this.mLinearLayoutTitle);
                        this.mLinearLayoutTitle.addView(this.mDialogTitle);
                        if (z) {
                            this.mSpacingViewForMessage = new View(getContext());
                            this.mSpacingViewForMessage.setLayoutParams(new LinearLayout.LayoutParams(-1, this.mMessagePaddingTopWhenDialogIsTallDialog));
                        }
                        if (z2) {
                            this.mSpacingViewForCustomView = new View(getContext());
                            this.mSpacingViewForCustomView.setLayoutParams(new LinearLayout.LayoutParams(-1, this.mMessagePaddingTopWhenDialogIsTallDialog));
                        }
                    }
                    if (z && this.mDialogMessage.getParent() != this.mLinearLayoutTitle) {
                        COUIAlertDialogMessageView cOUIAlertDialogMessageView6 = this.mDialogMessage;
                        cOUIAlertDialogMessageView6.setPaddingRelative(0, cOUIAlertDialogMessageView6.getPaddingTop(), 0, this.mDialogMessage.getPaddingBottom());
                        this.mScrollViewMessage.removeView(this.mDialogMessage);
                        this.mLinearLayoutTitle.addView(this.mSpacingViewForMessage);
                        this.mLinearLayoutTitle.addView(this.mDialogMessage);
                    }
                    if (z2 && this.mCustomView.getParent() != this.mLinearLayoutTitle) {
                        this.mCustomPanelLayout.removeView(this.mCustomView);
                        LinearLayoutCompat.LayoutParams layoutParams2 = new LinearLayoutCompat.LayoutParams(-2, -2);
                        layoutParams2.setMarginStart(layoutParams2.getMarginStart() - (this.mMessagePaddingStart - this.mCustomMarginExtra));
                        this.mLinearLayoutTitle.addView(this.mSpacingViewForCustomView);
                        this.mLinearLayoutTitle.addView(this.mCustomView, layoutParams2);
                    }
                    COUIButtonBarLayout cOUIButtonBarLayout2 = this.mButtonPanel;
                    if ((cOUIButtonBarLayout2 instanceof COUIButtonBarLayout) && (cOUIButtonBarLayout2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mButtonPanel.getLayoutParams();
                        if (marginLayoutParams2.topMargin == this.mCouiBottomAlertDialogButtonbarMargintop) {
                            marginLayoutParams2.topMargin = 0;
                            this.mButtonPanel.setLayoutParams(marginLayoutParams2);
                            this.mNeedResetButtomBarTopMargin = true;
                            this.mButtonPanel.setTopMarginFlag(false);
                        }
                    }
                    super.onMeasure(i, i2);
                }
                COUIButtonBarLayout cOUIButtonBarLayout3 = this.mButtonPanel;
                if (cOUIButtonBarLayout3 instanceof COUIButtonBarLayout) {
                    COUIMaxHeightNestedScrollView cOUIMaxHeightNestedScrollView = (COUIMaxHeightNestedScrollView) cOUIButtonBarLayout3.getParent();
                    cOUIMaxHeightNestedScrollView.setMaxHeight(-1);
                    super.onMeasure(i, i2);
                    int measuredHeight2 = cOUIMaxHeightNestedScrollView.getMeasuredHeight() + this.mCustomPanelLayout.getMeasuredHeight() + this.mContentPanelLayout.getMeasuredHeight() + this.mTopPanelLayout.getMeasuredHeight() + this.mDialogLayoutMarginVerticalTotal;
                    if (measuredHeight2 > getMeasuredHeight()) {
                        cOUIMaxHeightNestedScrollView.setMaxHeight(getMeasuredHeight() - (measuredHeight2 - cOUIMaxHeightNestedScrollView.getMeasuredHeight()));
                        super.onMeasure(i, i2);
                    }
                }
            }
        }
    }

    public void setBlurBackgroundWindow(boolean z) {
        this.mBlurBackgroundWindow = z;
    }

    public void setCustomDialogPaddingBottom(int i) {
        if (i >= this.mDialogLayoutMarginBottom) {
            this.mCustomDialogPaddingBottom = i;
        } else {
            COUILog.e("DialogMaxLinearLayout", "setCustomDialogPaddingBottom can't be less than 24dp");
        }
    }

    public void setHasLoading(boolean z) {
        this.mHasLoading = z;
    }

    public void setHasMessageMerge(boolean z) {
        this.mHasMessageMerge = z;
    }

    public void setIsTiny(boolean z) {
        this.mIsTiny = z;
    }

    public void setMaxHeight(int i) {
        this.mMaxHeight = i;
    }

    public void setMaxWidth(int i) {
        this.mMaxWidth = i;
    }

    public void setNeedMinHeight(int i) {
        this.mNeedMinHeight = i;
    }

    public void setNeedReMeasureLayoutId(int i) {
        this.mNeedReMeasureLayoutId = i;
    }

    public void setNeedSetPaddingLayoutId(int i) {
        this.mNeedSetPaddingLayoutId = i;
    }

    public void setSupportDynamicMarginTop(boolean z) {
        this.mSupportDynamicMarginTop = z;
    }

    public COUIAlertDialogMaxLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "DialogMaxLinearLayout";
        this.mTempRect = new Rect();
        this.mNeedReMeasureLayoutId = -1;
        this.mNeedSetPaddingLayoutId = -1;
        this.mCustomMarginExtra = 5;
        this.mBlurBackgroundWindow = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mHasLoading = false;
        this.mIsTiny = false;
        this.mSupportDynamicMarginTop = false;
        this.mAndroid9 = false;
        this.mAndroid12 = false;
        this.mApplyWindowInsetsListener = new View.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout.1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                COUIAlertDialogMaxLinearLayout.this.setMarginTop();
                return windowInsets;
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIAlertDialogMaxLinearLayout);
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxWidth, 0);
        this.mMaxHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_maxHeight, 0);
        this.mMessagePaddingTopWhenDialogIsTallDialog = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_top_message);
        this.mMessagePaddingBottomWhenDialogTallDialog = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_alert_dialog_scroll_padding_bottom_message);
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_vertical);
        this.mDialogLayoutMarginBottom = dimensionPixelSize;
        this.mDialogLayoutMarginVerticalTotal = dimensionPixelSize;
        this.mDialogLayoutMarginHorizontal = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_margin_horizontal);
        this.mDialogContentPanelLayoutMinHeight = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_content_panel_layout_min_height);
        this.mDialogCustomViewMinHeight = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_dialog_layout_customview_min_height);
        Resources resources = getResources();
        int i = com.support.dialog.R$dimen.coui_alert_dialog_message_padding_left;
        this.mMessagePaddingStart = resources.getDimensionPixelSize(i);
        this.mMessagePaddingEnd = getResources().getDimensionPixelSize(i);
        this.mCouiBottomAlertDialogButtonbarMargintop = getResources().getDimensionPixelSize(com.support.dialog.R$dimen.coui_bottom_alert_dialog_buttonbar_margintop);
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
        this.mRadius = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIAlertDialogMaxLinearLayout_clip_radius_root, -1);
        obtainStyledAttributes.recycle();
    }

    @Deprecated
    public void setIsSupportRoundCornerWhenBlur(boolean z) {
    }
}
