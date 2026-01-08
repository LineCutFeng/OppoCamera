package com.coui.appcompat.poplist;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.coui.appcompat.log.COUILog;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.coui.component.responsiveui.window.WindowTotalSizeClass;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.u61;
import com.support.poplist.R$dimen;
import java.util.Arrays;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class PopupMenuLocateHelper {
    private static final boolean COUI_DEBUG;
    private static final Rect DEFAULT_ANCHOR_OUTSETS;
    private static final Rect EMPTY_OUTSETS;
    private static final String TAG = "PopupMenuLocateHelper";
    private PopupMenuConfigRule mContextAnchorConfigRule;
    private PopupMenuConfigRule mDefaultAnchorConfigRule;
    private DisplayCutout mDisplayCutout;
    private int mHorizontalOverlapBetweenMainAndSubMenu;
    private boolean mIgnoreBarrier;
    private PopupMenuControlRule mMainMenuCenterLocateXRule;
    private PopupMenuControlRule mMainMenuCenterLocateYRule;
    private PopupMenuControlRule mMainMenuGlobalOffsetRule;
    private int mMainMenuHeight;
    private PopupMenuControlRule mMainMenuLocateXRule;
    private PopupMenuControlRule mMainMenuLocateYRule;
    private PopupMenuControlRule mMainMenuRelocateRule;
    private int mMainMenuShrinkWidth;
    private int mMainMenuWidth;
    private int mMinGapBetweenMainAndSubMenu;
    private int mNavigationBarMargin;
    private ResponsiveUIModel mResponsiveUIModel;
    private int mStatusBarMargin;
    private int mSubMenuHeight;
    private PopupMenuControlRule mSubMenuLocateRule;
    private int mSubMenuWidth;
    private PopupMenuConfigRule mSubmenuAnchorConfigRule;
    private int mVerticalOverlapBetweenMainAndSubMenu;
    private PopupMenuConfigRule mWindowBottomBarrierRule;
    private PopupMenuConfigRule mWindowConfigRule;
    private PopupMenuConfigRule mWindowCutoutBarrierRule;
    private PopupMenuConfigRule mWindowLeftBarrierRule;
    private PopupMenuConfigRule mWindowRightBarrierRule;
    private PopupMenuConfigRule mWindowTopBarrierRule;
    final Rect mApplicationWindow = new Rect();
    private final Rect mContentVisibleBounds = new Rect();
    private final Rect mAnchorBounds = new Rect();
    private final Rect mAvailableBounds = new Rect();
    private final Rect mSubmenuAnchorBounds = new Rect();
    private final Rect mTempContentVisibleBounds = new Rect();
    private final int[] mOffset = new int[2];
    private final int[] mAnchorOffset = new int[2];
    private final int[] mAnchorLocationInWindow = new int[2];
    private int mGlobalOffsetX = 0;
    private int mGlobalOffsetY = 0;
    private boolean mLocateFromAboveAnchorToBelow = false;
    private boolean mIsRtl = false;
    private boolean mUseWindowBarrier = true;
    private boolean mCenterAlign = false;
    private final PopupMenuDomain mDomain = new PopupMenuDomain();
    private final PopupMenuRuleExecutor mExecutor = new PopupMenuRuleExecutor();

    /* loaded from: classes5.dex */
    public static class DefaultPopupMenuConfigRule implements PopupMenuConfigRule {
        private boolean mEnabled;

        private DefaultPopupMenuConfigRule() {
            this.mEnabled = true;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getBarrierDirection() {
            return -1;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        @NonNull
        public Rect getDisplayFrame() {
            return PopupMenuLocateHelper.EMPTY_OUTSETS;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        @NonNull
        public Rect getOutsets() {
            return PopupMenuLocateHelper.EMPTY_OUTSETS;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public boolean getPopupMenuRuleEnabled() {
            return this.mEnabled;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public int getType() {
            return 2;
        }

        @Override // com.coui.appcompat.poplist.PopupMenuConfigRule
        public void setPopupMenuRuleEnabled(boolean z) {
            this.mEnabled = z;
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
        EMPTY_OUTSETS = new Rect();
        DEFAULT_ANCHOR_OUTSETS = new Rect();
    }

    public PopupMenuLocateHelper(Context context) {
        this.mStatusBarMargin = 0;
        this.mNavigationBarMargin = 0;
        this.mMinGapBetweenMainAndSubMenu = 0;
        this.mHorizontalOverlapBetweenMainAndSubMenu = 0;
        this.mVerticalOverlapBetweenMainAndSubMenu = 0;
        this.mMainMenuShrinkWidth = 0;
        this.mStatusBarMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_top_status_bar_margin);
        this.mNavigationBarMargin = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_bottom_navigation_bar_margin);
        this.mMinGapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_gap_to_top);
        this.mMainMenuShrinkWidth = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_main_menu_shrink_width);
        this.mHorizontalOverlapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_horizontal_overlap_between_main_and_sub_menu);
        this.mVerticalOverlapBetweenMainAndSubMenu = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_vertical_overlap_between_main_and_sub_menu);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_default_vertical_gap_to_anchor);
        DEFAULT_ANCHOR_OUTSETS.set(0, dimensionPixelOffset, 0, dimensionPixelOffset);
        setupRules();
    }

    private void executeConfigRules(View view, int i, int i2) {
        this.mDomain.reset();
        this.mExecutor.execute((PopupMenuRule) this.mWindowConfigRule, this.mDomain);
        if (!this.mIgnoreBarrier && this.mUseWindowBarrier) {
            this.mExecutor.execute((PopupMenuRule) this.mWindowLeftBarrierRule, this.mDomain).execute(this.mWindowTopBarrierRule, this.mDomain).execute(this.mWindowRightBarrierRule, this.mDomain).execute(this.mWindowBottomBarrierRule, this.mDomain).execute(this.mWindowCutoutBarrierRule, this.mDomain);
        }
        if (view instanceof PopupMenuConfigRule) {
            PopupMenuConfigRule popupMenuConfigRule = (PopupMenuConfigRule) view;
            if (popupMenuConfigRule.getType() == 1) {
                this.mExecutor.execute((PopupMenuRule) popupMenuConfigRule, this.mDomain);
                return;
            }
        }
        if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE) {
            this.mExecutor.execute((PopupMenuRule) this.mDefaultAnchorConfigRule, this.mDomain);
        } else {
            this.mExecutor.execute((PopupMenuRule) this.mContextAnchorConfigRule, this.mDomain);
        }
    }

    private void executeShowMainMenu() {
        if (this.mCenterAlign) {
            this.mExecutor.execute((PopupMenuRule) this.mMainMenuCenterLocateXRule, this.mDomain).execute(this.mMainMenuCenterLocateYRule, this.mDomain);
        } else {
            this.mExecutor.execute((PopupMenuRule) this.mMainMenuLocateXRule, this.mDomain).execute(this.mMainMenuLocateYRule, this.mDomain);
        }
        this.mExecutor.execute((PopupMenuRule) this.mMainMenuGlobalOffsetRule, this.mDomain);
    }

    private void executeShowSubMenu() {
        this.mExecutor.execute((PopupMenuRule) this.mSubmenuAnchorConfigRule, this.mDomain).execute(this.mMainMenuRelocateRule, this.mDomain).execute(this.mSubMenuLocateRule, this.mDomain);
    }

    private void findAllBarrierRulesAndExecute(View view) {
        if (view.getVisibility() == 0) {
            if (view instanceof PopupMenuConfigRule) {
                PopupMenuConfigRule popupMenuConfigRule = (PopupMenuConfigRule) view;
                if (popupMenuConfigRule.getType() == 2) {
                    this.mExecutor.execute((PopupMenuRule) popupMenuConfigRule, this.mDomain);
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    findAllBarrierRulesAndExecute(viewGroup.getChildAt(i));
                }
            }
        }
    }

    private void getGlobalVisibleRectWithoutTransformation(View view, Rect rect) {
        view.getGlobalVisibleRect(rect);
        view.getLocationInWindow(this.mAnchorLocationInWindow);
        int[] iArr = this.mAnchorLocationInWindow;
        rect.offset(iArr[0] - rect.left, iArr[1] - rect.top);
        int i = rect.left;
        int i2 = rect.top;
        if (!(view.getWidth() == 0 || view.getScaleX() == 0.0f)) {
            float pivotX = view.getPivotX() / ((float) view.getWidth());
            i = (int) (((((float) rect.width()) * pivotX) + ((float) rect.left)) - ((((float) rect.width()) * pivotX) / view.getScaleX()));
        }
        if (!(view.getHeight() == 0 || view.getScaleY() == 0.0f)) {
            float pivotY = view.getPivotY() / ((float) view.getHeight());
            i2 = (int) (((((float) rect.height()) * pivotY) + ((float) rect.top)) - ((((float) rect.height()) * pivotY) / view.getScaleY()));
        }
        rect.set(i, i2, view.getWidth() + i, view.getHeight() + i2);
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("bounds with scale transform = ");
            sb.append(rect);
            sb.append(",mAnchorLocationInWindow:");
            sb.append(Arrays.toString(this.mAnchorLocationInWindow));
            sb.append(" origin width = ");
            sb.append(view.getWidth());
            sb.append(" origin height = ");
            sb.append(view.getHeight());
            sb.append(" offset x = ");
            u61.b(sb, i, " offset y = ", i2, " bounds = ");
            sb.append(rect);
            Log.d(TAG, sb.toString());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMainMenuGlobalOffsetRule$0(PopupMenuDomain popupMenuDomain) {
        int i = this.mGlobalOffsetX;
        popupMenuDomain.mGlobalOffsetX = i;
        popupMenuDomain.mGlobalOffsetY = this.mGlobalOffsetY;
        int min = Math.min(Math.max(this.mAvailableBounds.left, popupMenuDomain.mMainMenu.left + i), this.mAvailableBounds.right - popupMenuDomain.mMainMenu.width());
        int min2 = Math.min(Math.max(this.mAvailableBounds.top, popupMenuDomain.mMainMenu.top + this.mGlobalOffsetY), this.mAvailableBounds.bottom - popupMenuDomain.mMainMenu.height());
        Rect rect = popupMenuDomain.mMainMenu;
        rect.set(min, min2, rect.width() + min, popupMenuDomain.mMainMenu.height() + min2);
    }

    private void setAnchor(View view, int i, int i2, View view2) {
        getGlobalVisibleRectWithoutTransformation(view, this.mAnchorBounds);
        if (!(i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE)) {
            Rect rect = this.mAnchorBounds;
            int i3 = rect.left;
            int i4 = rect.top;
            rect.set(i3 + i, i4 + i2, i3 + i, i4 + i2);
        }
        Rect rect2 = this.mContentVisibleBounds;
        int[] iArr = this.mOffset;
        rect2.offset(-iArr[0], -iArr[1]);
        Rect rect3 = this.mContentVisibleBounds;
        rect3.bottom = Math.min(rect3.bottom, this.mApplicationWindow.bottom);
        ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
        if (responsiveUIModel == null) {
            ResponsiveUIModel responsiveUIModel2 = new ResponsiveUIModel(view.getContext(), Math.abs(this.mApplicationWindow.width()), Math.abs(this.mApplicationWindow.height()));
            this.mResponsiveUIModel = responsiveUIModel2;
            responsiveUIModel2.chooseMargin(MarginType.MARGIN_SMALL);
        } else {
            responsiveUIModel.rebuild(Math.abs(this.mApplicationWindow.width()), Math.abs(this.mApplicationWindow.height()));
        }
        if (!view.getRootView().isAttachedToWindow()) {
            Log.d(TAG, "Detected an unattached anchor, could be a dummy anchor");
            this.mIgnoreBarrier = true;
        }
    }

    private void setSubmenuAnchor(View view) {
        view.getGlobalVisibleRect(this.mSubmenuAnchorBounds);
    }

    private void setupContextAnchorConfigRule() {
        this.mContextAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.7
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 1;
            }
        };
    }

    private void setupDefaultAnchorConfigRule() {
        this.mDefaultAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.8
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.DEFAULT_ANCHOR_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 1;
            }
        };
    }

    private void setupMainMenuCenterLocateXRule() {
        this.mMainMenuCenterLocateXRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.10
            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                int centerX = popupMenuDomain.mAnchor.centerX() - (PopupMenuLocateHelper.this.mMainMenuWidth / 2);
                if (PopupMenuLocateHelper.this.mAvailableBounds.right - PopupMenuLocateHelper.this.mAvailableBounds.left >= PopupMenuLocateHelper.this.mMainMenuWidth) {
                    centerX = Math.min(Math.max(centerX, PopupMenuLocateHelper.this.mAvailableBounds.left), PopupMenuLocateHelper.this.mAvailableBounds.right - PopupMenuLocateHelper.this.mMainMenuWidth);
                }
                Rect rect = popupMenuDomain.mMainMenu;
                rect.set(centerX, rect.top, PopupMenuLocateHelper.this.mMainMenuWidth + centerX, popupMenuDomain.mMainMenu.bottom);
            }
        };
    }

    private void setupMainMenuCenterLocateYRule() {
        this.mMainMenuCenterLocateYRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.11
            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                int centerY = popupMenuDomain.mAnchor.centerY() - (PopupMenuLocateHelper.this.mMainMenuHeight / 2);
                if (PopupMenuLocateHelper.this.mAvailableBounds.bottom - PopupMenuLocateHelper.this.mAvailableBounds.top >= PopupMenuLocateHelper.this.mMainMenuHeight) {
                    centerY = Math.min(Math.max(centerY, PopupMenuLocateHelper.this.mAvailableBounds.top), PopupMenuLocateHelper.this.mAvailableBounds.bottom - PopupMenuLocateHelper.this.mMainMenuHeight);
                }
                Rect rect = popupMenuDomain.mMainMenu;
                rect.set(rect.left, centerY, rect.right, PopupMenuLocateHelper.this.mMainMenuHeight + centerY);
            }
        };
    }

    private void setupMainMenuGlobalOffsetRule() {
        this.mMainMenuGlobalOffsetRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.g
            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public final void operation(PopupMenuDomain popupMenuDomain) {
                PopupMenuLocateHelper.this.lambda$setupMainMenuGlobalOffsetRule$0(popupMenuDomain);
            }
        };
    }

    private void setupMainMenuLocateXRule() {
        this.mMainMenuLocateXRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.12
            private int locateX() {
                int centerX = PopupMenuLocateHelper.this.mDomain.mAnchor.centerX() - (PopupMenuLocateHelper.this.mMainMenuWidth / 2);
                if (centerX < PopupMenuLocateHelper.this.mAvailableBounds.left) {
                    centerX = PopupMenuLocateHelper.this.mAvailableBounds.left;
                }
                if (PopupMenuLocateHelper.this.mMainMenuWidth + centerX > PopupMenuLocateHelper.this.mAvailableBounds.right) {
                    centerX = PopupMenuLocateHelper.this.mAvailableBounds.right - PopupMenuLocateHelper.this.mMainMenuWidth;
                }
                if (centerX < PopupMenuLocateHelper.this.mAvailableBounds.left) {
                    centerX = PopupMenuLocateHelper.this.mAvailableBounds.centerX() - (PopupMenuLocateHelper.this.mMainMenuWidth / 2);
                }
                if (PopupMenuLocateHelper.COUI_DEBUG) {
                    Log.d(PopupMenuLocateHelper.TAG, "mMainMenuLocateXRule mAnchor [left " + PopupMenuLocateHelper.this.mDomain.mAnchor.left + " top " + PopupMenuLocateHelper.this.mDomain.mAnchor.top + " right " + PopupMenuLocateHelper.this.mDomain.mAnchor.right + " bottom " + PopupMenuLocateHelper.this.mDomain.mAnchor.bottom + "] mMainMenuWidth " + PopupMenuLocateHelper.this.mMainMenuWidth + " mAvailableBounds [left " + PopupMenuLocateHelper.this.mAvailableBounds.left + " top " + PopupMenuLocateHelper.this.mAvailableBounds.top + " right " + PopupMenuLocateHelper.this.mAvailableBounds.right + " bottom " + PopupMenuLocateHelper.this.mAvailableBounds.bottom + "] result x = " + centerX);
                }
                return centerX;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                int locateX = locateX();
                Rect rect = popupMenuDomain.mMainMenu;
                rect.set(locateX, rect.top, PopupMenuLocateHelper.this.mMainMenuWidth + locateX, popupMenuDomain.mMainMenu.bottom);
            }
        };
    }

    private void setupMainMenuLocateYRule() {
        this.mMainMenuLocateYRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.13
            int y = 0;

            private void locateY(Rect rect) {
                int max = Math.max(rect.bottom, PopupMenuLocateHelper.this.mAvailableBounds.top);
                int min = Math.min(rect.top, PopupMenuLocateHelper.this.mAvailableBounds.bottom);
                if (PopupMenuLocateHelper.this.mLocateFromAboveAnchorToBelow) {
                    if (!tryLocateAboveAnchor(min)) {
                        tryLocateBelowAnchor(max);
                    }
                } else if (!tryLocateBelowAnchor(max)) {
                    tryLocateAboveAnchor(min);
                }
                if (PopupMenuLocateHelper.COUI_DEBUG) {
                    StringBuilder sb = new StringBuilder("mMainMenuLocateYRule anchorBounds [left ");
                    sb.append(rect.left);
                    sb.append(" top ");
                    sb.append(rect.top);
                    sb.append(" right ");
                    sb.append(rect.right);
                    sb.append(" bottom ");
                    sb.append(rect.bottom);
                    sb.append("] mMainMenuHeight ");
                    sb.append(PopupMenuLocateHelper.this.mMainMenuHeight);
                    sb.append(" mAvailableBounds [left ");
                    sb.append(PopupMenuLocateHelper.this.mAvailableBounds.left);
                    sb.append(" top ");
                    sb.append(PopupMenuLocateHelper.this.mAvailableBounds.top);
                    sb.append(" right ");
                    sb.append(PopupMenuLocateHelper.this.mAvailableBounds.right);
                    sb.append(" bottom ");
                    sb.append(PopupMenuLocateHelper.this.mAvailableBounds.bottom);
                    sb.append("] result y = ");
                    ci5.a(sb, this.y, PopupMenuLocateHelper.TAG);
                }
            }

            private boolean tryLocateAboveAnchor(int i) {
                if (i - PopupMenuLocateHelper.this.mAvailableBounds.top < PopupMenuLocateHelper.this.mMainMenuHeight) {
                    return false;
                }
                this.y = i - PopupMenuLocateHelper.this.mMainMenuHeight;
                return true;
            }

            private boolean tryLocateBelowAnchor(int i) {
                if (PopupMenuLocateHelper.this.mAvailableBounds.bottom - i < PopupMenuLocateHelper.this.mMainMenuHeight) {
                    return false;
                }
                this.y = i;
                return true;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                Rect rect = new Rect();
                popupMenuDomain.getAnchorRealRect(rect);
                this.y = PopupMenuLocateHelper.this.mAvailableBounds.top;
                locateY(rect);
                Rect rect2 = popupMenuDomain.mMainMenu;
                int i = rect2.left;
                int i2 = this.y;
                rect2.set(i, i2, rect2.right, PopupMenuLocateHelper.this.mMainMenuHeight + i2);
            }
        };
    }

    private void setupMainMenuRelocateRule() {
        this.mMainMenuRelocateRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.14
            private int getOffsetX(PopupMenuDomain popupMenuDomain) {
                int centerX = popupMenuDomain.mAnchor.centerX();
                int centerX2 = popupMenuDomain.mMainMenu.centerX();
                if (centerX < centerX2 - 1) {
                    return 0;
                }
                if (centerX > centerX2 + 1) {
                    return PopupMenuLocateHelper.this.mMainMenuShrinkWidth;
                }
                return PopupMenuLocateHelper.this.mMainMenuShrinkWidth / 2;
            }

            private int getOffsetY(PopupMenuDomain popupMenuDomain) {
                if (popupMenuDomain.mMainMenu.top + PopupMenuLocateHelper.this.mMinGapBetweenMainAndSubMenu + PopupMenuLocateHelper.this.mSubMenuHeight < PopupMenuLocateHelper.this.mAvailableBounds.bottom) {
                    return 0;
                }
                return ((PopupMenuLocateHelper.this.mAvailableBounds.bottom - PopupMenuLocateHelper.this.mSubMenuHeight) - PopupMenuLocateHelper.this.mMinGapBetweenMainAndSubMenu) - popupMenuDomain.mMainMenu.top;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                if (PopupMenuLocateHelper.this.isCurrentContainerSmallScreen()) {
                    Rect rect = popupMenuDomain.mMainMenuRelocated;
                    Rect rect2 = popupMenuDomain.mMainMenu;
                    rect.set(rect2.left, rect2.top, rect2.right - PopupMenuLocateHelper.this.mMainMenuShrinkWidth, popupMenuDomain.mMainMenu.bottom - ((int) ((((float) PopupMenuLocateHelper.this.mMainMenuShrinkWidth) / ((float) popupMenuDomain.mMainMenu.width())) * ((float) popupMenuDomain.mMainMenu.height()))));
                    popupMenuDomain.mMainMenuRelocated.offset(getOffsetX(popupMenuDomain), getOffsetY(popupMenuDomain));
                    return;
                }
                popupMenuDomain.mMainMenuRelocated.set(popupMenuDomain.mMainMenu);
            }
        };
    }

    private void setupRules() {
        setupWindowConfigRule();
        setupWindowLeftBarrierRule();
        setupWindowRightBarrierRule();
        setupWindowTopBarrierRule();
        setupWindowBottomBarrierRule();
        setupWindowCutoutBarrierRule();
        setupContextAnchorConfigRule();
        setupDefaultAnchorConfigRule();
        setupSubmenuAnchorConfigRule();
        setupMainMenuLocateXRule();
        setupMainMenuLocateYRule();
        setupMainMenuGlobalOffsetRule();
        setupMainMenuRelocateRule();
        setupSubMenuLocateRule();
        setupMainMenuCenterLocateXRule();
        setupMainMenuCenterLocateYRule();
    }

    private void setupSubMenuLocateRule() {
        this.mSubMenuLocateRule = new PopupMenuControlRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.15
            private int getOffsetX(PopupMenuDomain popupMenuDomain) {
                int i;
                int i2;
                if (PopupMenuLocateHelper.this.isCurrentContainerSmallScreen()) {
                    return popupMenuDomain.mMainMenu.left;
                }
                if (PopupMenuLocateHelper.this.mIsRtl) {
                    if ((popupMenuDomain.mMainMenuRelocated.right - PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu) + PopupMenuLocateHelper.this.mSubMenuWidth < PopupMenuLocateHelper.this.mAvailableBounds.right) {
                        i = popupMenuDomain.mMainMenuRelocated.right;
                        i2 = PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu;
                    } else {
                        i = popupMenuDomain.mMainMenuRelocated.left + PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu;
                        i2 = PopupMenuLocateHelper.this.mSubMenuWidth;
                    }
                } else if ((popupMenuDomain.mMainMenuRelocated.left + PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu) - PopupMenuLocateHelper.this.mSubMenuWidth > PopupMenuLocateHelper.this.mAvailableBounds.left) {
                    i = popupMenuDomain.mMainMenuRelocated.left + PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu;
                    i2 = PopupMenuLocateHelper.this.mSubMenuWidth;
                } else {
                    i = popupMenuDomain.mMainMenuRelocated.right;
                    i2 = PopupMenuLocateHelper.this.mHorizontalOverlapBetweenMainAndSubMenu;
                }
                return i - i2;
            }

            private int getOffsetY(PopupMenuDomain popupMenuDomain) {
                int i;
                int i2;
                if (PopupMenuLocateHelper.this.isCurrentContainerSmallScreen()) {
                    i = getSubMenuAnchorTopAfterMainMenuRelocated(popupMenuDomain);
                    if ((i - PopupMenuLocateHelper.this.mVerticalOverlapBetweenMainAndSubMenu) + PopupMenuLocateHelper.this.mSubMenuHeight < PopupMenuLocateHelper.this.mAvailableBounds.bottom) {
                        i2 = PopupMenuLocateHelper.this.mVerticalOverlapBetweenMainAndSubMenu;
                    } else {
                        i = PopupMenuLocateHelper.this.mAvailableBounds.bottom;
                        i2 = PopupMenuLocateHelper.this.mSubMenuHeight;
                    }
                } else if (PopupMenuLocateHelper.this.mSubmenuAnchorBounds.top + PopupMenuLocateHelper.this.mSubMenuHeight < PopupMenuLocateHelper.this.mAvailableBounds.bottom) {
                    return PopupMenuLocateHelper.this.mSubmenuAnchorBounds.top;
                } else {
                    i = PopupMenuLocateHelper.this.mAvailableBounds.bottom;
                    i2 = PopupMenuLocateHelper.this.mSubMenuHeight;
                }
                return i - i2;
            }

            private int getSubMenuAnchorTopAfterMainMenuRelocated(PopupMenuDomain popupMenuDomain) {
                float f;
                int i = PopupMenuLocateHelper.this.mSubmenuAnchorBounds.top;
                Rect rect = popupMenuDomain.mMainMenu;
                int i2 = i - rect.top;
                if (rect.height() > 0) {
                    f = ((float) popupMenuDomain.mMainMenuRelocated.height()) / ((float) popupMenuDomain.mMainMenu.height());
                } else {
                    f = 1.0f;
                }
                return (int) ((f * ((float) i2)) + ((float) popupMenuDomain.mMainMenuRelocated.top));
            }

            @Override // com.coui.appcompat.poplist.PopupMenuControlRule
            public void operation(@NonNull PopupMenuDomain popupMenuDomain) {
                popupMenuDomain.mSubMenu.set(0, 0, PopupMenuLocateHelper.this.mSubMenuWidth, PopupMenuLocateHelper.this.mSubMenuHeight);
                popupMenuDomain.mSubMenu.offset(getOffsetX(popupMenuDomain), getOffsetY(popupMenuDomain));
            }
        };
    }

    private void setupSubmenuAnchorConfigRule() {
        this.mSubmenuAnchorConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.9
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mSubmenuAnchorBounds;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 3;
            }
        };
    }

    private void setupWindowBottomBarrierRule() {
        this.mWindowBottomBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.6
            private final Rect mDisplayFrame = new Rect();
            private final Rect mDisplayFrameOutsets;

            {
                this.mDisplayFrameOutsets = new Rect(0, PopupMenuLocateHelper.this.mNavigationBarMargin, 0, 0);
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 3;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                int i = popupMenuLocateHelper.mApplicationWindow.bottom - popupMenuLocateHelper.mContentVisibleBounds.bottom;
                Rect rect = this.mDisplayFrame;
                Rect rect2 = PopupMenuLocateHelper.this.mApplicationWindow;
                rect.set(0, rect2.bottom - i, Math.abs(rect2.width()), PopupMenuLocateHelper.this.mApplicationWindow.bottom);
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return this.mDisplayFrameOutsets;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }
        };
    }

    private void setupWindowConfigRule() {
        this.mWindowConfigRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.1
            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                return PopupMenuLocateHelper.this.mApplicationWindow;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 0;
            }
        };
    }

    private void setupWindowCutoutBarrierRule() {
        this.mWindowCutoutBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.5
            private final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                if (PopupMenuLocateHelper.this.mDisplayCutout == null) {
                    return -1;
                }
                if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectTop().isEmpty()) {
                    return 1;
                }
                if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectBottom().isEmpty()) {
                    return 3;
                }
                if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectLeft().isEmpty()) {
                    return 0;
                }
                if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectRight().isEmpty()) {
                    return 2;
                }
                return -1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                if (PopupMenuLocateHelper.this.mDisplayCutout == null) {
                    return this.mDisplayFrame;
                }
                if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectTop().isEmpty()) {
                    this.mDisplayFrame.set(0, 0, PopupMenuLocateHelper.this.mApplicationWindow.width(), Math.max(PopupMenuLocateHelper.this.mContentVisibleBounds.top, PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectTop().bottom));
                } else if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectBottom().isEmpty()) {
                    this.mDisplayFrame.set(0, PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectBottom().top, Math.abs(PopupMenuLocateHelper.this.mApplicationWindow.width()), PopupMenuLocateHelper.this.mApplicationWindow.bottom);
                } else if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectLeft().isEmpty()) {
                    this.mDisplayFrame.set(0, 0, PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectLeft().right, Math.abs(PopupMenuLocateHelper.this.mApplicationWindow.height()));
                } else if (!PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectRight().isEmpty()) {
                    Rect rect = this.mDisplayFrame;
                    int i = PopupMenuLocateHelper.this.mDisplayCutout.getBoundingRectRight().left;
                    Rect rect2 = PopupMenuLocateHelper.this.mApplicationWindow;
                    rect.set(i, 0, rect2.right, Math.abs(rect2.height()));
                }
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }
        };
    }

    private void setupWindowLeftBarrierRule() {
        this.mWindowLeftBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.2
            private final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 0;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                this.mDisplayFrame.set(0, 0, Math.max(PopupMenuLocateHelper.this.mResponsiveUIModel.margin(), PopupMenuLocateHelper.this.mContentVisibleBounds.left), Math.abs(PopupMenuLocateHelper.this.mApplicationWindow.height()));
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }
        };
    }

    private void setupWindowRightBarrierRule() {
        this.mWindowRightBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.3
            private final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 2;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                int margin = PopupMenuLocateHelper.this.mResponsiveUIModel.margin();
                PopupMenuLocateHelper popupMenuLocateHelper = PopupMenuLocateHelper.this;
                int max = Math.max(margin, popupMenuLocateHelper.mApplicationWindow.right - popupMenuLocateHelper.mContentVisibleBounds.right);
                Rect rect = this.mDisplayFrame;
                Rect rect2 = PopupMenuLocateHelper.this.mApplicationWindow;
                int i = rect2.right;
                rect.set(i - max, 0, i, Math.abs(rect2.height()));
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }
        };
    }

    private void setupWindowTopBarrierRule() {
        this.mWindowTopBarrierRule = new DefaultPopupMenuConfigRule() { // from class: com.coui.appcompat.poplist.PopupMenuLocateHelper.4
            private final Rect mDisplayFrame = new Rect();

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getBarrierDirection() {
                return 1;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getDisplayFrame() {
                this.mDisplayFrame.set(0, 0, Math.abs(PopupMenuLocateHelper.this.mApplicationWindow.width()), PopupMenuLocateHelper.this.mContentVisibleBounds.top + PopupMenuLocateHelper.this.mStatusBarMargin);
                return this.mDisplayFrame;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            @NonNull
            public Rect getOutsets() {
                return PopupMenuLocateHelper.EMPTY_OUTSETS;
            }

            @Override // com.coui.appcompat.poplist.PopupMenuLocateHelper.DefaultPopupMenuConfigRule, com.coui.appcompat.poplist.PopupMenuConfigRule
            public int getType() {
                return 2;
            }
        };
    }

    public boolean checkIfLimitedWindowOrAnchorResized(View view, int i, int i2, View view2) {
        boolean z = true;
        if (view == null) {
            COUILog.e(TAG, "Anchor is null!");
            return true;
        }
        if (view2 == null) {
            view2 = view.getRootView();
        }
        view2.getWindowVisibleDisplayFrame(this.mTempContentVisibleBounds);
        if (this.mTempContentVisibleBounds.width() == this.mContentVisibleBounds.width() && this.mTempContentVisibleBounds.height() == this.mContentVisibleBounds.height()) {
            z = false;
        } else {
            COUILog.w(TAG, "Visible bounds changed!");
        }
        COUILog.d(TAG, " old content visible bounds = " + this.mContentVisibleBounds + " new content visible bounds = " + this.mTempContentVisibleBounds);
        this.mContentVisibleBounds.set(this.mTempContentVisibleBounds);
        return z;
    }

    public PopupMenuDomain getDomain() {
        return this.mDomain;
    }

    public int getMaxMainMenuHeight() {
        return this.mDomain.getAvailableRectHeight();
    }

    public int getMaxSubMenuHeight() {
        if (isCurrentContainerSmallScreen()) {
            return this.mDomain.getAvailableRectHeight();
        }
        return this.mDomain.getAvailableRectHeight() - this.mMinGapBetweenMainAndSubMenu;
    }

    public boolean isCurrentContainerSmallScreen() {
        ResponsiveUIModel responsiveUIModel = this.mResponsiveUIModel;
        if (responsiveUIModel == null || responsiveUIModel.windowSizeClass().getWindowTotalSizeClass() != WindowTotalSizeClass.Compact) {
            return false;
        }
        return true;
    }

    public void prepareShowMainMenu(int i, int i2, boolean z, int i3, int i4) {
        this.mLocateFromAboveAnchorToBelow = z;
        this.mGlobalOffsetX = i3;
        this.mGlobalOffsetY = i4;
        this.mDomain.getAvailableRect(this.mAvailableBounds);
        this.mMainMenuWidth = Math.min(i, Math.abs(this.mAvailableBounds.width()));
        this.mMainMenuHeight = Math.min(i2, Math.abs(this.mAvailableBounds.height()));
        executeShowMainMenu();
        this.mDomain.dump();
        this.mExecutor.endConfigRulesRecord();
    }

    public void prepareShowSubMenu(View view, int i, int i2, boolean z) {
        int i3;
        this.mIsRtl = z;
        boolean isCurrentContainerSmallScreen = isCurrentContainerSmallScreen();
        setSubmenuAnchor(view);
        this.mSubMenuWidth = Math.min(i, Math.abs(this.mAvailableBounds.width()));
        int abs = Math.abs(this.mAvailableBounds.height());
        if (isCurrentContainerSmallScreen) {
            i3 = this.mMinGapBetweenMainAndSubMenu;
        } else {
            i3 = 0;
        }
        this.mSubMenuHeight = Math.min(i2, abs - i3);
        executeShowSubMenu();
        this.mDomain.dump();
    }

    public void prepareWindowAndAnchor(View view, int i, int i2, View view2) {
        View view3;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view.getRootView();
        }
        view3.getLocationOnScreen(this.mOffset);
        view3.getGlobalVisibleRect(this.mApplicationWindow);
        view3.getWindowVisibleDisplayFrame(this.mContentVisibleBounds);
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("limited window = ");
            sb.append(view3);
            sb.append(" anchor = ");
            sb.append(view);
            sb.append(" window location = (");
            sb.append(this.mOffset[0]);
            sb.append(", ");
            sb.append(this.mOffset[1]);
            sb.append(") anchor location = (");
            sb.append(this.mAnchorOffset[0]);
            sb.append(", ");
            u61.b(sb, this.mAnchorOffset[1], ") final offset = (", i, ", ");
            sb.append(i2);
            sb.append(") use window barrier = ");
            sb.append(this.mUseWindowBarrier);
            sb.append(" center align = ");
            sb.append(this.mCenterAlign);
            sb.append(" mApplicationWindow [left ");
            sb.append(this.mApplicationWindow.left);
            sb.append(" top ");
            sb.append(this.mApplicationWindow.top);
            sb.append(" right ");
            sb.append(this.mApplicationWindow.right);
            sb.append(" bottom ");
            sb.append(this.mApplicationWindow.bottom);
            sb.append("]");
            Log.d(TAG, sb.toString());
        }
        setAnchor(view, i, i2, view2);
        if (view.getRootWindowInsets() != null) {
            this.mDisplayCutout = view.getRootWindowInsets().getDisplayCutout();
        }
        this.mExecutor.beginConfigRulesRecord();
        executeConfigRules(view, i, i2);
        findAllBarrierRulesAndExecute(view.getRootView());
    }

    public void setCenterAlign(boolean z) {
        this.mCenterAlign = z;
        this.mDomain.mMainMenuCenterAlign = z;
    }

    public void setSubMenuAnchorIsFirstItem(boolean z) {
        this.mDomain.mSubMenuAnchorIsFirstItem = z;
    }

    public void useWindowBarrier(boolean z) {
        this.mUseWindowBarrier = z;
    }
}
