package com.coui.appcompat.dialog;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.buttonBar.COUIButtonBarLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.dialog.adapter.COUIListDialogAdapter;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.coui.appcompat.dialog.adapter.SummaryAdapter;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxLinearLayout;
import com.coui.appcompat.dialog.widget.COUIAlertDialogMaxScrollView;
import com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.statement.COUIMaxHeightScrollView;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.COUIBackgroundBlurBuilder;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.zr2;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.dialog.R$dimen;
import com.support.dialog.R$id;
import com.support.dialog.R$style;
import com.support.dialog.R$styleable;

/* loaded from: classes5.dex */
public class COUIAlertDialogBuilder extends AlertDialog.Builder {
    private static final int DEF_STYLE_ATTR = R.attr.alertDialogStyle;
    private static final int DEF_STYLE_RES = R$style.AlertDialogBuildStyle;
    private static final int DEF_WINDOW_ANIM = R$style.Animation_COUI_Dialog_Alpha;
    private static final int DEF_WINDOW_GRAVITY = 17;
    private static final String TAG = "COUIAlertDialogBuilder";
    private static final int UNSET_WIDTH = -1;
    private boolean hasAdapter;
    private boolean hasMessage;
    private boolean hasSetButton;
    private boolean hasSetView;
    private boolean hasTitle;
    private boolean isAssignMentLayout;
    private boolean mAlwaysFollowHand;
    private View mAnchorView;
    private Point mAnchorViewTouchPoint;
    private COUIBackgroundBlurBuilder mBackgroundBlurBuilder;
    private boolean mButtonLayoutDynamicLayout;
    private COUIListDialogAdapter mCOUIListDialogAdapter;
    private ChoiceListAdapter mChoiceListAdapter;
    private ComponentCallbacks mComponentCallbacks;
    private Configuration mConfiguration;
    private int mContentMaxHeight;
    private int mContentMaxWidth;
    private View mContentView;
    private int mCustomContentLayoutRes;
    private int mCustomDialogPaddingBottom;
    private Drawable mCustomDrawable;
    private CharSequence mCustomMessage;
    private String mCustomTitle;
    private AlertDialog mDialog;
    private int mDialogStyle;
    private int mDialogWindowType;
    private Point mExtraOffsetPoint;
    private boolean mForcePhysicalDimensions;
    private int mGravity;
    private boolean mHasLoading;
    private boolean mHasMessageMerge;
    private boolean mIsCustomStyle;
    private boolean mIsForceCenterInLargeScreen;
    private boolean mIsForceCenterStyleStatus;
    private boolean mIsNeedToAdaptMessageAndList;
    private boolean mIsTinyStyle;
    private DialogInterface.OnClickListener mItemClickListener;
    private CharSequence[] mItems;
    private int mOldConfigurationHeightDP;
    private int mOldConfigurationWidthDP;
    private int mOriginWidth;
    private int mRecommendButtonId;
    private boolean mRegisterConfigurationChangeCallBack;
    private CharSequence[] mSummaryItems;
    private boolean mSupportDynamicMarginTop;
    public int[] mTextColor;
    private int mWindowAnimStyleRes;
    private int parentPanelMinHeight;

    /* loaded from: classes5.dex */
    public static class OutsideTouchListener implements View.OnTouchListener {
        private final Dialog dialog;
        private final int prePieSlop;

        public OutsideTouchListener(Dialog dialog) {
            this.dialog = dialog;
            this.prePieSlop = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            View findViewById = view.findViewById(R$id.parentPanel);
            if (findViewById == null) {
                COUILog.e(COUIAlertDialogBuilder.TAG, "parentPanel is null; Need to check whether the application has a layout that covers the coui's");
                return this.dialog.onTouchEvent(motionEvent);
            }
            if (new RectF((float) (findViewById.getPaddingLeft() + findViewById.getLeft()), (float) (findViewById.getPaddingTop() + findViewById.getTop()), (float) (findViewById.getRight() - findViewById.getPaddingRight()), (float) (findViewById.getBottom() - findViewById.getPaddingBottom())).contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (motionEvent.getAction() == 1) {
                obtain.setAction(4);
            }
            view.performClick();
            boolean onTouchEvent = this.dialog.onTouchEvent(obtain);
            obtain.recycle();
            return onTouchEvent;
        }
    }

    public COUIAlertDialogBuilder(@NonNull Context context) {
        this(context, R$style.COUIAlertDialog_BottomWarning);
    }

    private void disabledTitleScroll(AlertDialog alertDialog) {
        View findViewById = alertDialog.findViewById(R$id.alert_title_scroll_view);
        if (findViewById instanceof COUIMaxHeightScrollView) {
            final COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) findViewById;
            cOUIMaxHeightScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.dialog.COUIAlertDialogBuilder.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (cOUIMaxHeightScrollView.getHeight() < cOUIMaxHeightScrollView.getMaxHeight()) {
                        return true;
                    }
                    return false;
                }
            });
            return;
        }
        COUILog.e(TAG, "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
    }

    private void initAttrs() {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIAlertDialogBuilder, DEF_STYLE_ATTR, DEF_STYLE_RES);
        this.mGravity = obtainStyledAttributes.getInt(R$styleable.COUIAlertDialogBuilder_android_gravity, 17);
        this.mWindowAnimStyleRes = obtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_windowAnimStyle, DEF_WINDOW_ANIM);
        this.mContentMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxWidth, 0);
        this.mContentMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIAlertDialogBuilder_contentMaxHeight, 0);
        this.mCustomContentLayoutRes = obtainStyledAttributes.getResourceId(R$styleable.COUIAlertDialogBuilder_customContentLayout, 0);
        this.mIsNeedToAdaptMessageAndList = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isNeedToAdaptMessageAndList, false);
        this.mIsTinyStyle = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isTinyDialog, false);
        this.mHasLoading = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_hasLoading, false);
        this.isAssignMentLayout = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isAssignMentLayout, false);
        this.mIsForceCenterInLargeScreen = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isForceCenterStyleInLargeScreen, false);
        this.mIsCustomStyle = obtainStyledAttributes.getBoolean(R$styleable.COUIAlertDialogBuilder_isCustomStyle, false);
        obtainStyledAttributes.recycle();
    }

    private void initBlurBuilder(@NonNull Context context) {
        COUIBackgroundBlurBuilder cOUIBackgroundBlurBuilder = new COUIBackgroundBlurBuilder(context);
        this.mBackgroundBlurBuilder = cOUIBackgroundBlurBuilder;
        cOUIBackgroundBlurBuilder.setMixColorLight(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), R$color.coui_dialog_list_mix_blur_light)));
        this.mBackgroundBlurBuilder.setMixColorDark(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), R$color.coui_dialog_list_mix_blur_dark)));
        this.mBackgroundBlurBuilder.setBlendColorLight(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), R$color.coui_dialog_list_blend_blur_light)));
        this.mBackgroundBlurBuilder.setBlendColorDark(UIUtil.colorToFloats(COUIContextUtil.getColor(getContext(), R$color.coui_dialog_list_blend_blur_dark)));
    }

    private void initBlurListener() {
        this.mDialog.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.dialog.COUIAlertDialogBuilder.1
            @Override // android.view.View.OnAttachStateChangeListener
            @RequiresApi(api = 29)
            public void onViewAttachedToWindow(View view) {
                COUIAlertDialogBuilder.this.registerApplicationConfigChangeListener();
                try {
                    COUIAlertDialogBuilder.this.operateBlur(view);
                } catch (Exception e) {
                    df1.a(e, new StringBuilder("operateBlur error message:"), COUIAlertDialogBuilder.TAG);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                COUIAlertDialogBuilder.this.releaseApplicationConfigChangeListener();
                COUIAlertDialogBuilder.this.mBackgroundBlurBuilder.release();
                view.removeOnAttachStateChangeListener(this);
            }
        });
    }

    private void initCOUIDialogTitle(View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    private void initContentMaxHeight(@NonNull Window window) {
        if (this.mContentMaxHeight > 0) {
            View findViewById = window.findViewById(R$id.parentPanel);
            if (findViewById instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) findViewById).setMaxHeight(this.mContentMaxHeight);
            } else if (findViewById instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) findViewById).setMaxHeight(this.mContentMaxHeight);
            } else {
                COUILog.e(TAG, "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
    }

    private void initContentMaxWidth(@NonNull Window window) {
        if (this.mContentMaxWidth > 0) {
            View findViewById = window.findViewById(R$id.parentPanel);
            if (findViewById instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) findViewById).setMaxWidth(this.mContentMaxWidth);
            } else if (findViewById instanceof COUIAlertDialogMaxScrollView) {
                ((COUIAlertDialogMaxScrollView) findViewById).setMaxWidth(this.mContentMaxWidth);
            } else {
                COUILog.e(TAG, "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
    }

    private void initCustomPanel() {
        int i;
        if (!this.hasSetView && (i = this.mCustomContentLayoutRes) != 0) {
            setView(i);
        }
    }

    private void initCustomPanelVisibility(@NonNull Window window) {
        int i;
        if (this.hasSetView) {
            View findViewById = window.findViewById(R$id.customPanel);
            int i2 = 0;
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            View findViewById2 = window.findViewById(R$id.custom);
            if (findViewById2 != null) {
                findViewById2.setVisibility(0);
            }
            if (!this.mHasLoading && !this.hasMessage) {
                if (!this.hasTitle) {
                    i = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_customstyle_padding_top_withouttitle);
                } else if (!this.isAssignMentLayout) {
                    i = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_customer_layout_imageview_margin_top);
                } else {
                    i = 0;
                }
                if (this.isAssignMentLayout) {
                    i2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_customer_layout_imageview_margin_bottom);
                }
                findViewById2.setPaddingRelative(findViewById2.getPaddingStart(), i, findViewById2.getPaddingEnd(), i2);
            }
        }
    }

    private void initListPanel(@NonNull Window window) {
        ListView listView;
        boolean z;
        View findViewById = window.findViewById(R$id.listPanel);
        if (findViewById instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) findViewById;
            AlertDialog alertDialog = this.mDialog;
            if (alertDialog != null) {
                listView = alertDialog.getListView();
            } else {
                listView = null;
            }
            if (listView != null) {
                listView.setScrollIndicators(0);
            }
            if (viewGroup == null || listView == null) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (listView.getParent() != null && (listView.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) listView.getParent()).removeView(listView);
                }
                viewGroup.addView(listView, new ViewGroup.LayoutParams(-1, -1));
            }
            final ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R$id.scrollView);
            if (viewGroup2 != null) {
                viewGroup2.setScrollIndicators(0);
                if (this.mIsNeedToAdaptMessageAndList && z) {
                    setViewHorizontalWeight(viewGroup2, 1);
                    setViewHorizontalWeight(viewGroup, 1);
                }
                if (viewGroup2 instanceof COUIMaxHeightNestedScrollView) {
                    boolean isSecondaryScreen = AppFeatureUtil.isSecondaryScreen(getContext());
                    if (this.hasAdapter && !isSecondaryScreen) {
                        ((COUIMaxHeightNestedScrollView) viewGroup2).setMaxHeight(getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_content_max_height_with_adapter));
                    }
                    if (window.getAttributes().gravity == 80 && this.hasMessage) {
                        if (this.mHasLoading || this.mIsTinyStyle) {
                            ((COUIMaxHeightNestedScrollView) viewGroup2).setConfigChangeListener(new COUIMaxHeightNestedScrollView.ConfigChangeListener() { // from class: com.coui.appcompat.dialog.COUIAlertDialogBuilder.2
                                @Override // com.coui.appcompat.dialog.widget.COUIMaxHeightNestedScrollView.ConfigChangeListener
                                public void onChange() {
                                    viewGroup2.setPadding(0, COUIAlertDialogBuilder.this.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_top), 0, COUIAlertDialogBuilder.this.getContext().getResources().getDimensionPixelOffset(R$dimen.bottom_dialog_scroll_padding_bottom));
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                COUILog.e(TAG, "scrollView isn't instanceof COUIMaxHeightNestedScrollView; Need to check whether the application has a layout that covers the coui's");
                return;
            }
            return;
        }
        COUILog.e(TAG, "listPanel is error; Need to check whether the application has a layout that covers the coui's");
    }

    private void initMessagePadding() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            int i = R$id.scrollView;
            View findViewById = alertDialog.findViewById(i);
            View findViewById2 = this.mDialog.getWindow().findViewById(R$id.parentPanel);
            if (!(findViewById2 instanceof COUIAlertDialogMaxLinearLayout)) {
                COUILog.e(TAG, "parentPanel is error; Need to check whether the application has a layout that covers the coui's");
                return;
            }
            COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) findViewById2;
            cOUIAlertDialogMaxLinearLayout.setHasLoading(this.mHasLoading);
            cOUIAlertDialogMaxLinearLayout.setIsTiny(this.mIsTinyStyle);
            cOUIAlertDialogMaxLinearLayout.setSupportDynamicMarginTop(this.mSupportDynamicMarginTop);
            if (this.mAnchorView != null) {
                this.mCustomDialogPaddingBottom = 0;
            }
            cOUIAlertDialogMaxLinearLayout.setCustomDialogPaddingBottom(this.mCustomDialogPaddingBottom);
            if (!this.mIsTinyStyle && !this.mHasLoading && this.hasMessage && findViewById != null) {
                if (this.hasTitle && this.isAssignMentLayout) {
                    findViewById.setPadding(findViewById.getPaddingLeft(), 0, findViewById.getPaddingRight(), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_scroll_padding_bottom_message_has_title_in_assignment));
                }
                cOUIAlertDialogMaxLinearLayout.setHasMessageMerge(this.mHasMessageMerge);
                if (!this.mIsTinyStyle && !this.isAssignMentLayout) {
                    cOUIAlertDialogMaxLinearLayout.setNeedSetPaddingLayoutId(i);
                }
            }
        }
    }

    private void initSingleContentPadding(@NonNull Window window) {
        boolean z;
        boolean z2;
        View findViewById = window.findViewById(R$id.buttonPanel);
        CharSequence[] charSequenceArr = this.mItems;
        boolean z3 = true;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            z = false;
        } else {
            z = true;
        }
        if (this.hasTitle || this.hasMessage || this.hasSetView || this.hasAdapter || z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.mIsTinyStyle) {
            if (findViewById != null && !z2) {
                findViewById.setPadding(findViewById.getPaddingLeft(), getContext().getResources().getDimensionPixelOffset(R$dimen.coui_tiny_dialog_btn_bar_padding_vertical), findViewById.getPaddingRight(), findViewById.getPaddingBottom());
            }
        } else if (findViewById instanceof COUIButtonBarLayout) {
            COUIButtonBarLayout cOUIButtonBarLayout = (COUIButtonBarLayout) findViewById;
            cOUIButtonBarLayout.setRecommendButtonId(this.mRecommendButtonId);
            cOUIButtonBarLayout.setDynamicLayout(this.mButtonLayoutDynamicLayout);
            if (this.mItems == null) {
                z3 = false;
            }
            cOUIButtonBarLayout.setShowDividerWhenHasItems(z3);
        } else {
            COUILog.e(TAG, "buttonPanel is error; Need to check whether the application has a layout that covers the coui's");
        }
    }

    private void initTitle(@NonNull Window window) {
        if (!this.mIsTinyStyle && !this.mHasLoading) {
            View findViewById = window.findViewById(R$id.title_template);
            if (findViewById == null || !(findViewById instanceof LinearLayout)) {
                COUILog.e(TAG, "title_template is error; Need to check whether the application has a layout that covers the coui's");
                return;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
            layoutParams.topMargin = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_top);
            layoutParams.bottomMargin = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_bottom);
            findViewById.setLayoutParams(layoutParams);
            initTitleScrollView(window, window.findViewById(R$id.alert_title_scroll_view));
            initCOUIDialogTitle(window.findViewById(R$id.alertTitle));
        }
    }

    private void initTitleScrollView(@NonNull Window window, View view) {
        if (view == null || !(view instanceof COUIMaxHeightScrollView)) {
            COUILog.e(TAG, "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIMaxHeightScrollView cOUIMaxHeightScrollView = (COUIMaxHeightScrollView) view;
        cOUIMaxHeightScrollView.setMinHeight((window.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_title_scroll_min_height) - getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_top)) - getContext().getResources().getDimensionPixelOffset(R$dimen.coui_no_message_alert_dialog_title_margin_bottom));
        cOUIMaxHeightScrollView.setFillViewport(true);
        View findViewById = window.findViewById(R$id.parentPanel);
        if (!(findViewById instanceof COUIAlertDialogMaxLinearLayout)) {
            COUILog.e(TAG, "parentPanelView is error; Need to check whether the application has a layout that covers the coui's");
            return;
        }
        COUIAlertDialogMaxLinearLayout cOUIAlertDialogMaxLinearLayout = (COUIAlertDialogMaxLinearLayout) findViewById;
        if (!this.hasMessage) {
            cOUIAlertDialogMaxLinearLayout.setNeedMinHeight(window.getContext().getResources().getDimensionPixelOffset(R$dimen.coui_alert_dialog_builder_parent_panel_min_height_normal));
        }
        cOUIAlertDialogMaxLinearLayout.setNeedReMeasureLayoutId(cOUIMaxHeightScrollView.getId());
    }

    private void initWindow(@NonNull Window window) {
        int i;
        if (isFollowHandMode()) {
            COUIBottomAlertDialogAdjustUtil.adjustToFree(window, this.mAnchorView, this.mAnchorViewTouchPoint, this.mExtraOffsetPoint);
            window.getDecorView().setVisibility(4);
        } else {
            Configuration configuration = this.mConfiguration;
            if (configuration == null) {
                configuration = window.getContext().getResources().getConfiguration();
            }
            updateGravityAndAnimation(configuration);
        }
        window.getDecorView().setOnTouchListener(new OutsideTouchListener(this.mDialog));
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i2 = this.mDialogWindowType;
        if (i2 > 0) {
            attributes.type = i2;
        }
        if (isFollowHandMode()) {
            i = -2;
        } else {
            i = -1;
        }
        attributes.width = i;
        window.setAttributes(attributes);
    }

    private boolean isFollowHandMode() {
        if (this.mAnchorView == null && this.mAnchorViewTouchPoint == null) {
            return false;
        }
        return true;
    }

    private boolean isForceCenterStyleInLargeScreen(Configuration configuration) {
        if (!isLargeScreen(configuration) || !this.mIsForceCenterInLargeScreen) {
            return false;
        }
        return true;
    }

    private boolean isLargeScreen(Configuration configuration) {
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (this.mForcePhysicalDimensions) {
            i = UIUtil.px2dip(getContext(), UIUtil.getScreenWidthRealSize(getContext()));
            i2 = UIUtil.px2dip(getContext(), UIUtil.getScreenHeightRealSize(getContext()));
        }
        return COUIResponsiveUtils.isLargePadWindow(getContext(), i, i2);
    }

    private boolean isMiddleAndLargeScreen(Configuration configuration) {
        if (this.mAlwaysFollowHand) {
            return true;
        }
        return !COUIResponsiveUtils.isSmallScreenDp(configuration.screenWidthDp);
    }

    /* access modifiers changed from: private */
    public void operateBlur(View view) {
        if (!view.isHardwareAccelerated()) {
            COUILog.e(TAG, "Hardware accelerate is disabled! Set background blur failed.");
        } else if (this.mBackgroundBlurBuilder.useBackgroundBlur()) {
            View findViewById = this.mDialog.getWindow().findViewById(R$id.rootView);
            View findViewById2 = this.mDialog.getWindow().findViewById(R$id.parentPanel);
            this.mBackgroundBlurBuilder.setTargetView(findViewById);
            this.mBackgroundBlurBuilder.setRootView(view);
            if (findViewById2 instanceof COUIAlertDialogMaxLinearLayout) {
                ((COUIAlertDialogMaxLinearLayout) findViewById2).setBlurBackgroundWindow(this.mBackgroundBlurBuilder.useBackgroundBlur());
            } else {
                COUILog.e(TAG, "operateBlur: parentPanel is not COUIAlertDialogMaxLinearLayout");
            }
            int i = R$attr.couiRoundCornerXXLWeight;
            if (this.mHasLoading) {
                i = R$attr.couiRoundCornerMWeight;
            }
            if (RoundCornerUtil.isSupportRoundCornerWhenBlur()) {
                this.mBackgroundBlurBuilder.setSmoothWeight(COUIContextUtil.getAttrFloat(getContext(), i));
            }
            int i2 = R$attr.couiRoundCornerXXLRadius;
            if (this.mHasLoading) {
                i2 = R$attr.couiRoundCornerMRadius;
            }
            float attrDimens = (float) COUIContextUtil.getAttrDimens(getContext(), i2);
            if (this.mIsTinyStyle) {
                this.mBackgroundBlurBuilder.setCornerRadius(attrDimens, attrDimens, 0.0f, 0.0f);
            } else {
                this.mBackgroundBlurBuilder.setCornerRadius(attrDimens);
            }
            this.mBackgroundBlurBuilder.applyBlurBackground();
        }
    }

    /* access modifiers changed from: private */
    public void registerApplicationConfigChangeListener() {
        getContext().registerComponentCallbacks(this.mComponentCallbacks);
    }

    /* access modifiers changed from: private */
    public void releaseApplicationConfigChangeListener() {
        if (this.mComponentCallbacks != null) {
            getContext().unregisterComponentCallbacks(this.mComponentCallbacks);
        }
    }

    private void setCustomLayout() {
        if (this.mIsCustomStyle) {
            if (this.mCustomDrawable != null) {
                View findViewById = this.mDialog.findViewById(R$id.customImageview);
                if (findViewById instanceof COUIRoundImageView) {
                    COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) findViewById;
                    if (cOUIRoundImageView != null) {
                        cOUIRoundImageView.setImageDrawable(this.mCustomDrawable);
                        cOUIRoundImageView.setVisibility(0);
                    }
                } else {
                    COUILog.e(TAG, "customImageview is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.mCustomTitle != null) {
                View findViewById2 = this.mDialog.findViewById(R$id.customTitle);
                if (findViewById2 instanceof TextView) {
                    TextView textView = (TextView) findViewById2;
                    if (textView != null) {
                        textView.setText(this.mCustomTitle);
                        textView.setVisibility(0);
                    }
                } else {
                    COUILog.e(TAG, "customTitle is error; Need to check whether the application has a layout that covers the coui's");
                }
            }
            if (this.mCustomMessage != null) {
                View findViewById3 = this.mDialog.findViewById(R$id.customMessage);
                if (findViewById3 instanceof TextView) {
                    TextView textView2 = (TextView) findViewById3;
                    if (textView2 != null) {
                        textView2.setText(this.mCustomMessage);
                        textView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                COUILog.e(TAG, "customMessage is error; Need to check whether the application has a layout that covers the coui's");
            }
        }
    }

    private void setViewHorizontalWeight(View view, int i) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams.height = 0;
                ((LinearLayout.LayoutParams) layoutParams).weight = (float) i;
                view.setLayoutParams(layoutParams);
            }
        }
    }

    private void updateGravityAndAnimation(Configuration configuration) {
        if (isForceCenterStyleInLargeScreen(configuration)) {
            this.mIsForceCenterStyleStatus = true;
            this.mDialog.getWindow().setGravity(17);
            this.mDialog.getWindow().setWindowAnimations(DEF_WINDOW_ANIM);
            return;
        }
        this.mIsForceCenterStyleStatus = false;
        this.mDialog.getWindow().setGravity(this.mGravity);
        this.mDialog.getWindow().setWindowAnimations(this.mWindowAnimStyleRes);
    }

    public static Context wrapColorContext(@NonNull Context context, int i, int i2) {
        return new ContextThemeWrapper(new ContextThemeWrapper(context, i), i2);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    @NonNull
    public AlertDialog create() {
        initCustomPanel();
        initAdapter();
        AlertDialog create = super.create();
        this.mDialog = create;
        initWindow(create.getWindow());
        return this.mDialog;
    }

    @NonNull
    public AlertDialog createWithExtraOffset(View view, int i, int i2) {
        return createWithExtraOffset(view, 0, 0, i, i2);
    }

    public void enforceChangeScreenWidth(int i) {
        if (i < 0) {
            zr2.c("enforceChangeScreenWidth : given value not satisfy : preferWidth =", i, TAG);
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            this.mOriginWidth = configuration.screenWidthDp;
            configuration.screenWidthDp = i;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + i);
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    public View getAnchorView() {
        return this.mAnchorView;
    }

    public int getBottomAlertDialogWindowAnimStyle(Context context) {
        if (!isMiddleAndLargeScreen(context.getResources().getConfiguration()) || !isFollowHandMode()) {
            return this.mWindowAnimStyleRes;
        }
        return R$style.Animation_COUI_DialogListWindow;
    }

    public int getBottomAlertDialogWindowGravity(Context context) {
        if (!isMiddleAndLargeScreen(context.getResources().getConfiguration()) || !isFollowHandMode()) {
            return this.mGravity;
        }
        return 51;
    }

    public void initAdapter() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        COUIListDialogAdapter cOUIListDialogAdapter = this.mCOUIListDialogAdapter;
        if (cOUIListDialogAdapter != null) {
            if (this.hasTitle || this.hasMessage) {
                z6 = false;
            } else {
                z6 = true;
            }
            cOUIListDialogAdapter.setIsTop(z6);
            COUIListDialogAdapter cOUIListDialogAdapter2 = this.mCOUIListDialogAdapter;
            if (this.hasSetView || this.hasSetButton) {
                z7 = false;
            } else {
                z7 = true;
            }
            cOUIListDialogAdapter2.setIsBottom(z7);
        }
        ChoiceListAdapter choiceListAdapter = this.mChoiceListAdapter;
        if (choiceListAdapter != null) {
            if (this.hasTitle || this.hasMessage) {
                z4 = false;
            } else {
                z4 = true;
            }
            choiceListAdapter.setIsTop(z4);
            ChoiceListAdapter choiceListAdapter2 = this.mChoiceListAdapter;
            if (this.hasSetView || this.hasSetButton) {
                z5 = false;
            } else {
                z5 = true;
            }
            choiceListAdapter2.setIsBottom(z5);
        }
        if (!this.hasAdapter) {
            CharSequence[] charSequenceArr = this.mItems;
            if (charSequenceArr == null || charSequenceArr.length <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Context context = getContext();
                if (this.hasTitle || this.hasMessage) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (this.hasSetView || this.hasSetButton) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                setAdapter((ListAdapter) new SummaryAdapter(context, z2, z3, this.mItems, this.mSummaryItems, this.mTextColor), this.mItemClickListener);
            }
        }
    }

    public void restoreScreenWidth() {
        if (this.mOriginWidth != -1) {
            try {
                Resources resources = getContext().getResources();
                Configuration configuration = resources.getConfiguration();
                configuration.screenWidthDp = this.mOriginWidth;
                resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                Log.d(TAG, "restoreScreenWidth : OriginWidth=" + this.mOriginWidth);
                this.mOriginWidth = -1;
            } catch (Exception unused) {
                Log.d(TAG, "restoreScreenWidth : failed to updateConfiguration");
            }
        }
    }

    public COUIAlertDialogBuilder setAlwaysFollowHand(boolean z) {
        this.mAlwaysFollowHand = z;
        return this;
    }

    public COUIAlertDialogBuilder setAnchorView(View view) {
        this.mAnchorView = view;
        return this;
    }

    public COUIAlertDialogBuilder setAnchorViewTouchPoint(Point point) {
        this.mAnchorViewTouchPoint = point;
        return this;
    }

    public COUIAlertDialogBuilder setBlurBackgroundDrawable(boolean z) {
        setBlurBackgroundDrawable(z, UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN);
        return this;
    }

    public COUIAlertDialogBuilder setButtonLayoutDynamicLayout(boolean z) {
        this.mButtonLayoutDynamicLayout = z;
        return this;
    }

    public COUIAlertDialogBuilder setCustomDialogPaddingBottom(int i) {
        this.mCustomDialogPaddingBottom = i;
        return this;
    }

    public COUIAlertDialogBuilder setCustomDrawable(Drawable drawable) {
        this.mCustomDrawable = drawable;
        return this;
    }

    public COUIAlertDialogBuilder setCustomMessage(CharSequence charSequence) {
        this.mCustomMessage = charSequence;
        return this;
    }

    public COUIAlertDialogBuilder setCustomTitle(String str) {
        this.mCustomTitle = str;
        return this;
    }

    public COUIAlertDialogBuilder setExtraOffsetPoint(Point point) {
        this.mExtraOffsetPoint = point;
        return this;
    }

    public COUIAlertDialogBuilder setForcePhysicalDimensions(boolean z) {
        this.mForcePhysicalDimensions = z;
        return this;
    }

    public COUIAlertDialogBuilder setHasMessageMerge(boolean z) {
        this.mHasMessageMerge = z;
        return this;
    }

    public void setHasSetButton(boolean z) {
        this.hasSetButton = z;
    }

    public COUIAlertDialogBuilder setIsForceCenterInLargeScreen(boolean z) {
        this.mIsForceCenterInLargeScreen = z;
        return this;
    }

    public COUIAlertDialogBuilder setNeedToAdaptMessageAndList(boolean z) {
        this.mIsNeedToAdaptMessageAndList = z;
        return this;
    }

    public COUIAlertDialogBuilder setRegisterConfigurationChangeCallBack(boolean z) {
        this.mRegisterConfigurationChangeCallBack = z;
        return this;
    }

    public COUIAlertDialogBuilder setSummaryItems(int i) {
        this.mSummaryItems = getContext().getResources().getTextArray(i);
        return this;
    }

    public void setSupportDynamicMarginTop(boolean z) {
        this.mSupportDynamicMarginTop = z;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(int i) {
        this.hasSetView = true;
        return super.setView(i);
    }

    public COUIAlertDialogBuilder setWindowAnimStyle(int i) {
        this.mWindowAnimStyleRes = i;
        return this;
    }

    public COUIAlertDialogBuilder setWindowGravity(int i) {
        this.mGravity = i;
        return this;
    }

    public COUIAlertDialogBuilder setWindowType(int i) {
        this.mDialogWindowType = i;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog show() {
        AlertDialog show = super.show();
        disabledTitleScroll(show);
        updateViewAfterShown();
        return show;
    }

    public void updateGravityWhileConfigChange(Configuration configuration) {
        int i;
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            int i2 = this.mOldConfigurationWidthDP;
            int i3 = configuration.screenWidthDp;
            if ((i2 != i3 && i3 == alertDialog.getContext().getResources().getConfiguration().screenWidthDp) || (this.mOldConfigurationHeightDP != (i = configuration.screenHeightDp) && i == this.mDialog.getContext().getResources().getConfiguration().screenHeightDp)) {
                if (this.hasTitle) {
                    View findViewById = this.mDialog.findViewById(R$id.alert_title_scroll_view);
                    if (findViewById instanceof COUIMaxHeightScrollView) {
                        ((COUIMaxHeightScrollView) findViewById).setMaxHeight(getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_title_scroll_max_height));
                    } else {
                        COUILog.e(TAG, "alert_title_scroll_view is error; Need to check whether the application has a layout that covers the coui's");
                    }
                }
                if (this.hasMessage) {
                    View findViewById2 = this.mDialog.findViewById(R$id.scrollView);
                    if (findViewById2 instanceof COUIMaxHeightNestedScrollView) {
                        ((COUIMaxHeightNestedScrollView) findViewById2).setMaxHeight(getContext().getResources().getDimensionPixelSize(R$dimen.coui_alert_dialog_builder_content_max_height));
                    } else {
                        COUILog.e(TAG, "scrollView is error; Need to check whether the application has a layout that covers the coui's");
                    }
                }
            }
            this.mOldConfigurationWidthDP = configuration.screenWidthDp;
            this.mOldConfigurationHeightDP = configuration.screenHeightDp;
            if (!isFollowHandMode() && this.mIsForceCenterStyleStatus != isForceCenterStyleInLargeScreen(configuration)) {
                updateGravityAndAnimation(configuration);
            } else if (isFollowHandMode()) {
                this.mAnchorViewTouchPoint = null;
                this.mAnchorView = null;
                if (this.mContentView != null) {
                    View findViewById3 = this.mDialog.getWindow().findViewById(R$id.custom);
                    if (findViewById3 instanceof FrameLayout) {
                        ((FrameLayout) findViewById3).removeView(this.mContentView);
                    } else {
                        COUILog.e(TAG, "custom is error; Need to check whether the application has a layout that covers the coui's");
                    }
                }
                this.mDialog.dismiss();
                show();
            }
        }
    }

    public void updateViewAfterShown() {
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            initTitle(alertDialog.getWindow());
            initMessagePadding();
            initCustomPanelVisibility(this.mDialog.getWindow());
            initListPanel(this.mDialog.getWindow());
            initContentMaxWidth(this.mDialog.getWindow());
            initContentMaxHeight(this.mDialog.getWindow());
            initSingleContentPadding(this.mDialog.getWindow());
            setCustomLayout();
            initBlurListener();
        }
    }

    public COUIAlertDialogBuilder(@NonNull Context context, int i) {
        super(new ContextThemeWrapper(context, i));
        this.hasTitle = false;
        this.hasMessage = false;
        this.hasAdapter = false;
        this.mHasLoading = false;
        this.isAssignMentLayout = false;
        this.mCOUIListDialogAdapter = null;
        this.hasSetView = false;
        this.mDialogWindowType = 0;
        this.mChoiceListAdapter = null;
        this.hasSetButton = false;
        this.mAnchorView = null;
        this.mAnchorViewTouchPoint = null;
        this.mExtraOffsetPoint = null;
        this.mOriginWidth = -1;
        this.mButtonLayoutDynamicLayout = true;
        this.mIsTinyStyle = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsForceCenterInLargeScreen = false;
        this.mForcePhysicalDimensions = false;
        this.mRecommendButtonId = -1;
        this.mIsCustomStyle = false;
        this.mHasMessageMerge = false;
        this.mSupportDynamicMarginTop = false;
        this.mComponentCallbacks = new ComponentCallbacks() { // from class: com.coui.appcompat.dialog.COUIAlertDialogBuilder.4
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(@NonNull Configuration configuration) {
                if (COUIAlertDialogBuilder.this.mRegisterConfigurationChangeCallBack) {
                    COUIAlertDialogBuilder.this.mConfiguration = configuration;
                    COUIAlertDialogBuilder.this.updateGravityWhileConfigChange(configuration);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        this.mDialogStyle = i;
        initAttrs();
        initBlurBuilder(context);
    }

    @NonNull
    public AlertDialog createWithExtraOffset(View view, int i, int i2, int i3, int i4) {
        if (isMiddleAndLargeScreen(getContext().getResources().getConfiguration())) {
            this.mAnchorView = view;
            if (!(i == 0 && i2 == 0)) {
                Point point = new Point();
                this.mAnchorViewTouchPoint = point;
                point.set(i, i2);
            }
            if (!(i3 == 0 && i4 == 0)) {
                Point point2 = new Point();
                this.mExtraOffsetPoint = point2;
                point2.set(i3, i4);
            }
        }
        return create();
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
        this.hasAdapter = listAdapter != null;
        if (listAdapter instanceof COUIListDialogAdapter) {
            this.mCOUIListDialogAdapter = (COUIListDialogAdapter) listAdapter;
        }
        super.setAdapter(listAdapter, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder setBlurBackgroundDrawable(boolean z, AnimLevel animLevel) {
        this.mBackgroundBlurBuilder.setUseBackgroundBlur(z, animLevel);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setSingleChoiceItems(ListAdapter listAdapter, int i, DialogInterface.OnClickListener onClickListener) {
        this.hasAdapter = listAdapter != null;
        super.setSingleChoiceItems(listAdapter, i, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder setSummaryItems(CharSequence[] charSequenceArr) {
        this.mSummaryItems = charSequenceArr;
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setItems(int i, DialogInterface.OnClickListener onClickListener) {
        this.mItems = getContext().getResources().getTextArray(i);
        this.mItemClickListener = onClickListener;
        super.setItems(i, onClickListener);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setMessage(CharSequence charSequence) {
        this.hasMessage = !TextUtils.isEmpty(charSequence);
        super.setMessage(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(i, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(i, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(i, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public COUIAlertDialogBuilder mo85setTitle(CharSequence charSequence) {
        this.hasTitle = !TextUtils.isEmpty(charSequence);
        super.mo85setTitle(charSequence);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public AlertDialog.Builder setView(View view) {
        this.hasSetView = true;
        this.mContentView = view;
        return super.setView(view);
    }

    public AlertDialog show(View view) {
        if (!isMiddleAndLargeScreen(getContext().getResources().getConfiguration())) {
            view = null;
        }
        this.mAnchorView = view;
        return show();
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setMessage(int i) {
        this.hasMessage = !TextUtils.isEmpty(getContext().getString(i));
        super.setMessage(i);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNegativeButton(charSequence, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setNeutralButton(charSequence, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.setPositiveButton(charSequence, onClickListener);
        setHasSetButton(true);
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    /* renamed from: setTitle */
    public COUIAlertDialogBuilder mo84setTitle(int i) {
        this.hasTitle = !TextUtils.isEmpty(getContext().getString(i));
        super.mo84setTitle(i);
        return this;
    }

    @NonNull
    public AlertDialog create(View view) {
        if (!isMiddleAndLargeScreen(getContext().getResources().getConfiguration())) {
            view = null;
        }
        this.mAnchorView = view;
        return create();
    }

    public COUIAlertDialogBuilder setItems(int i, DialogInterface.OnClickListener onClickListener, int[] iArr) {
        this.mItems = getContext().getResources().getTextArray(i);
        this.mItemClickListener = onClickListener;
        this.mTextColor = iArr;
        super.setItems(i, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setNegativeButton(i, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908314;
        }
        return this;
    }

    public COUIAlertDialogBuilder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setNeutralButton(i, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908315;
        }
        return this;
    }

    public COUIAlertDialogBuilder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setPositiveButton(i, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908313;
        }
        return this;
    }

    @NonNull
    public AlertDialog create(View view, Point point) {
        return create(view, point.x, point.y);
    }

    @NonNull
    public AlertDialog create(View view, int i, int i2) {
        return createWithExtraOffset(view, i, i2, 0, 0);
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUIAlertDialogBuilder setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
        this.mItems = charSequenceArr;
        this.mItemClickListener = onClickListener;
        super.setItems(charSequenceArr, onClickListener);
        return this;
    }

    public COUIAlertDialogBuilder setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setNegativeButton(charSequence, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908314;
        }
        return this;
    }

    public COUIAlertDialogBuilder setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setNeutralButton(charSequence, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908315;
        }
        return this;
    }

    public COUIAlertDialogBuilder setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener, boolean z) {
        super.setPositiveButton(charSequence, onClickListener);
        setHasSetButton(true);
        if (z) {
            this.mRecommendButtonId = 16908313;
        }
        return this;
    }

    public COUIAlertDialogBuilder(@NonNull Context context, int i, int i2) {
        super(wrapColorContext(context, i, i2));
        this.hasTitle = false;
        this.hasMessage = false;
        this.hasAdapter = false;
        this.mHasLoading = false;
        this.isAssignMentLayout = false;
        this.mCOUIListDialogAdapter = null;
        this.hasSetView = false;
        this.mDialogWindowType = 0;
        this.mChoiceListAdapter = null;
        this.hasSetButton = false;
        this.mAnchorView = null;
        this.mAnchorViewTouchPoint = null;
        this.mExtraOffsetPoint = null;
        this.mOriginWidth = -1;
        this.mButtonLayoutDynamicLayout = true;
        this.mIsTinyStyle = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsForceCenterInLargeScreen = false;
        this.mForcePhysicalDimensions = false;
        this.mRecommendButtonId = -1;
        this.mIsCustomStyle = false;
        this.mHasMessageMerge = false;
        this.mSupportDynamicMarginTop = false;
        this.mComponentCallbacks = new ComponentCallbacks() { // from class: com.coui.appcompat.dialog.COUIAlertDialogBuilder.4
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(@NonNull Configuration configuration) {
                if (COUIAlertDialogBuilder.this.mRegisterConfigurationChangeCallBack) {
                    COUIAlertDialogBuilder.this.mConfiguration = configuration;
                    COUIAlertDialogBuilder.this.updateGravityWhileConfigChange(configuration);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        initAttrs();
        initBlurBuilder(context);
    }
}
