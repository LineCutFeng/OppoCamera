package com.coui.appcompat.progressbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.oplus.anim.EffectiveAnimationView;
import com.support.appcompat.R$attr;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;

/* loaded from: classes5.dex */
public class COUICompProgressIndicator extends LinearLayout {
    public static final int LARGE_ANIMATION = 0;
    public static final int LARGE_ANIMATION_WITH_TEXT_VERTICAL = 3;
    public static final int SMALL_ANIMATION = 1;
    public static final int SMALL_ANIMATION_WITH_TEXT_HORIZONTAL = 2;
    public static final int SMALL_ANIMATION_WITH_TEXT_VERTICAL = 4;
    private static final String TAG = "COUICompProgressIndicator";
    private static final int TEXTSIZE_DP_VALUE = 12;
    private AttributeSet mAttrs;
    private boolean mAutoPlay;
    private Context mContext;
    private int mCouiLargeLoadingTextviewTopMargin;
    private int mCouiLoadingTextviewBottomMargin;
    private int mCouiLoadingTextviewLeftMargin;
    private int mCouiLoadingType;
    private String mCouiLottieLoadingJsonName;
    private int mCouiLottieLoadingRawRes;
    private int mCouiLottieLoadingViewHeight;
    private int mCouiLottieLoadingViewHeightMax;
    private int mCouiLottieLoadingViewWidth;
    private int mCouiLottieLoadingViewWidthMax;
    private int mCouiSmallLoadingTextviewTopMargin;
    private int mCouiSmallLottieLoadingViewHeight;
    private int mCouiSmallLottieLoadingViewWidth;
    private int mDefStyle;
    private int mDefaultType;
    private EffectiveAnimationView mEffectViewAnimationView;
    private String mLoadingTips;
    private boolean mNeedRePlay;
    private int mRepeatCount;
    private boolean mTextFix;
    private TextView mTipsTextView;

    public COUICompProgressIndicator(Context context) {
        this(context, null);
    }

    private void addEffectiveView(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(this.mContext);
        this.mEffectViewAnimationView = effectiveAnimationView;
        effectiveAnimationView.setRepeatCount(this.mRepeatCount);
        if (z) {
            layoutParams = new LinearLayout.LayoutParams(this.mCouiLottieLoadingViewWidth, this.mCouiLottieLoadingViewHeight);
        } else {
            layoutParams = new LinearLayout.LayoutParams(this.mCouiSmallLottieLoadingViewWidth, this.mCouiSmallLottieLoadingViewHeight);
        }
        layoutParams.gravity = 17;
        this.mEffectViewAnimationView.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(this.mCouiLottieLoadingJsonName)) {
            this.mEffectViewAnimationView.setAnimation(this.mCouiLottieLoadingJsonName);
        }
        int i = this.mCouiLottieLoadingRawRes;
        if (i != -1) {
            this.mEffectViewAnimationView.setAnimation(i);
        }
        addView(this.mEffectViewAnimationView);
        if (this.mAutoPlay) {
            this.mEffectViewAnimationView.playAnimation();
        }
    }

    private void addSubView() {
        int i = this.mCouiLoadingType;
        if (i == 0) {
            addEffectiveView(true);
        } else if (i == 1) {
            addEffectiveView(false);
        } else if (i == 2) {
            setOrientation(0);
            addEffectiveView(false);
            addTipsTextView(false);
        } else if (i == 3) {
            addEffectiveView(true);
            addTipsTextView(true);
        } else if (i == 4) {
            addEffectiveView(false);
            addTipsTextView(true);
        }
    }

    private void addTipsTextView(boolean z) {
        int i;
        if (z) {
            i = R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView_Vertical;
        } else {
            i = R$style.Widget_COUI_COUICompProgressIndicator_TipsTextView;
        }
        TextView textView = new TextView(new ContextThemeWrapper(this.mContext, i));
        this.mTipsTextView = textView;
        textView.setText(this.mLoadingTips);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = this.mCouiLoadingType;
        if (i2 == 2) {
            layoutParams.setMarginStart(this.mCouiLoadingTextviewLeftMargin);
        } else if (i2 == 3) {
            layoutParams.setMargins(0, this.mCouiLargeLoadingTextviewTopMargin, 0, this.mCouiLoadingTextviewBottomMargin);
        } else if (i2 == 4) {
            layoutParams.setMargins(0, this.mCouiSmallLoadingTextviewTopMargin, 0, this.mCouiLoadingTextviewBottomMargin);
        }
        if (this.mTextFix) {
            this.mTipsTextView.setTextSize(1, 12.0f);
        }
        addView(this.mTipsTextView, layoutParams);
    }

    public EffectiveAnimationView getAnimationView() {
        return this.mEffectViewAnimationView;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mEffectViewAnimationView == null) {
            addSubView();
        }
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView != null && this.mNeedRePlay) {
            effectiveAnimationView.resumeAnimation();
            this.mNeedRePlay = false;
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView != null && effectiveAnimationView.isAnimating()) {
            this.mNeedRePlay = true;
            this.mEffectViewAnimationView.pauseAnimation();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        EffectiveAnimationView effectiveAnimationView = this.mEffectViewAnimationView;
        if (effectiveAnimationView == null) {
            return;
        }
        if (i != 0) {
            if (effectiveAnimationView.isAnimating()) {
                this.mNeedRePlay = true;
                this.mEffectViewAnimationView.pauseAnimation();
            }
        } else if (this.mNeedRePlay) {
            effectiveAnimationView.resumeAnimation();
            this.mNeedRePlay = false;
        }
    }

    public void refresh() {
        if (!(this.mAttrs == null && this.mDefStyle == 0)) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(this.mAttrs, R$styleable.COUICompProgressIndicator, this.mDefStyle, 0);
            this.mCouiLottieLoadingJsonName = obtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_couiLottieLoadingJsonName);
            this.mCouiLottieLoadingRawRes = obtainStyledAttributes.getResourceId(R$styleable.COUICompProgressIndicator_couiLottieLoadingRawRes, -1);
            obtainStyledAttributes.recycle();
        }
        if (TextUtils.isEmpty(this.mCouiLottieLoadingJsonName)) {
            this.mCouiLottieLoadingJsonName = COUIContextUtil.getAttrString(this.mContext, R$attr.couiRotatingSpinnerJsonName);
        }
        if (!TextUtils.isEmpty(this.mCouiLottieLoadingJsonName)) {
            this.mEffectViewAnimationView.setAnimation(this.mCouiLottieLoadingJsonName);
        }
        int i = this.mCouiLottieLoadingRawRes;
        if (i != -1) {
            this.mEffectViewAnimationView.setAnimation(i);
        }
        if (this.mAutoPlay) {
            this.mEffectViewAnimationView.playAnimation();
        }
        TextView textView = this.mTipsTextView;
        if (textView != null) {
            textView.setTextColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorLabelSecondary));
        }
    }

    public void setLoadingTips(String str) {
        this.mLoadingTips = str;
        TextView textView = this.mTipsTextView;
        if (textView != null) {
            textView.setText(str);
        } else {
            Log.e(TAG, "This method only takes effect when mCouiLoadingType is SMALL_ANIMATION_WITH_TEXT_HORIZONTAL 、LARGE_ANIMATION_WITH_TEXT_VERTICAL、SMALL_ANIMATION_WITH_TEXT_VERTICAL");
        }
    }

    public void setLoadingType(int i) {
        this.mCouiLoadingType = i;
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUICompProgressIndicator(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDefaultType = 0;
        this.mTextFix = false;
        this.mCouiLottieLoadingRawRes = -1;
        this.mRepeatCount = -1;
        this.mAutoPlay = true;
        this.mNeedRePlay = false;
        this.mAttrs = attributeSet;
        this.mDefStyle = i;
        this.mContext = context;
        this.mCouiLottieLoadingViewWidthMax = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_width);
        this.mCouiLottieLoadingViewHeightMax = getResources().getDimensionPixelSize(R$dimen.coui_loading_max_large_height);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompProgressIndicator, i, 0);
        this.mCouiLoadingType = obtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiLoadingType, this.mDefaultType);
        this.mLoadingTips = obtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_loadingTips);
        this.mCouiLottieLoadingJsonName = obtainStyledAttributes.getString(R$styleable.COUICompProgressIndicator_couiLottieLoadingJsonName);
        this.mCouiLottieLoadingRawRes = obtainStyledAttributes.getResourceId(R$styleable.COUICompProgressIndicator_couiLottieLoadingRawRes, -1);
        this.mRepeatCount = obtainStyledAttributes.getInt(R$styleable.COUICompProgressIndicator_couiRepeatCount, this.mRepeatCount);
        this.mAutoPlay = obtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiAutoPlay, this.mAutoPlay);
        this.mCouiLottieLoadingViewWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_width));
        this.mCouiLottieLoadingViewHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_large_height));
        this.mCouiSmallLottieLoadingViewWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewWidth, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_width));
        this.mCouiSmallLottieLoadingViewHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUICompProgressIndicator_couiSmallLottieLoadingViewHeight, getResources().getDimensionPixelOffset(R$dimen.coui_loading_small_height));
        int i3 = this.mCouiLottieLoadingViewWidth;
        int i4 = this.mCouiLottieLoadingViewWidthMax;
        if (i3 > i4) {
            this.mCouiLottieLoadingViewWidth = i4;
            COUILog.v(TAG, "couiLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        int i5 = this.mCouiLottieLoadingViewHeight;
        int i6 = this.mCouiLottieLoadingViewHeightMax;
        if (i5 > i6) {
            this.mCouiLottieLoadingViewHeight = i6;
            COUILog.v(TAG, "couiLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        int i7 = this.mCouiSmallLottieLoadingViewWidth;
        int i8 = this.mCouiLottieLoadingViewWidthMax;
        if (i7 > i8) {
            this.mCouiSmallLottieLoadingViewWidth = i8;
            COUILog.v(TAG, "couiSmallLottieLoadingViewWidth Cannot be larger than 40 dp");
        }
        int i9 = this.mCouiSmallLottieLoadingViewHeight;
        int i10 = this.mCouiLottieLoadingViewHeightMax;
        if (i9 > i10) {
            this.mCouiSmallLottieLoadingViewHeight = i10;
            COUILog.v(TAG, "couiSmallLottieLoadingViewHeight Cannot be larger than 40 dp");
        }
        if (TextUtils.isEmpty(this.mCouiLottieLoadingJsonName)) {
            this.mCouiLottieLoadingJsonName = COUIContextUtil.getAttrString(this.mContext, R$attr.couiRotatingSpinnerJsonName);
        }
        this.mTextFix = obtainStyledAttributes.getBoolean(R$styleable.COUICompProgressIndicator_couiTextFix, this.mTextFix);
        obtainStyledAttributes.recycle();
        this.mCouiLoadingTextviewLeftMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_left_margin);
        this.mCouiLargeLoadingTextviewTopMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin);
        this.mCouiSmallLoadingTextviewTopMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_top_margin_small);
        this.mCouiLoadingTextviewBottomMargin = context.getResources().getDimensionPixelSize(R$dimen.coui_loading_textview_bottom_margin);
        setGravity(17);
        setOrientation(1);
    }

    public void setLoadingTips(int i) {
        setLoadingTips(this.mContext.getString(i));
    }
}
