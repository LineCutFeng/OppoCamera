package com.coui.appcompat.poplist;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.list.IListSelectedItem;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.poplist.COUIPopupMenuRootView;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.DrawableStateProxy;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.unit.Dp;
import com.coui.component.responsiveui.window.WindowHeightSizeClass;
import com.coui.component.responsiveui.window.WindowSizeClass;
import com.coui.component.responsiveui.window.WindowWidthSizeClass;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.vk2;
import com.oplus.aiunit.vision.wk2;
import com.support.poplist.R$attr;
import com.support.poplist.R$dimen;
import com.support.poplist.R$drawable;
import com.support.poplist.R$id;
import com.support.poplist.R$layout;
import com.support.poplist.R$style;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class COUIPopupListWindow extends COUIPopupWindow {
    private static final boolean COUI_DEBUG;
    public static final int GROUP_MIN_ITEMS = 3;
    private static final String TAG = "COUIPopupListWindow";
    private View mAnchorView;
    private COUIPopupMenuRootView mContentView;
    private Context mContext;
    private ListView mListViewUsedToMeasure;
    private PopupMenuLocateHelper mLocateHelper;
    private ListView mMainListView;
    private DefaultAdapter mMainMenuAdapter;
    private int mMainMenuHeight;
    private int mMainMenuWidth;
    private RoundFrameLayout mMainMenuWrapper;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private AdapterView.OnItemClickListener mOnMainMenuItemClickListener;
    private AdapterView.OnItemClickListener mOnSubMenuItemClickListener;
    private ListView mSubListView;
    private DefaultAdapter mSubMenuAdapter;
    private int mSubMenuHeight;
    private int mSubMenuWidth;
    private RoundFrameLayout mSubMenuWrapper;
    private final View.OnLayoutChangeListener mMenuDismissWhenRootChange = new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.1
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            boolean z;
            if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
                z = false;
            } else {
                z = true;
            }
            StringBuilder a2 = bl2.a("PopupWindow anchor layout changed! left:", i, ",top:", i2, ",right:");
            u61.b(a2, i3, ",bottom:", i4, ",oldLeft:");
            u61.b(a2, i5, ",oldTop:", i6, ",oldRight:");
            u61.b(a2, i7, ",oldBottom:", i8, ",layoutChange:");
            a2.append(z);
            COUILog.d(COUIPopupListWindow.TAG, a2.toString());
            if (!z) {
                return;
            }
            if (COUIPopupListWindow.this.mDismissWhenLayoutChange || (COUIPopupListWindow.this.mDismissWhenWindowSizeChange && COUIPopupListWindow.this.mLocateHelper.checkIfLimitedWindowOrAnchorResized(COUIPopupListWindow.this.mAnchorView, COUIPopupListWindow.this.mShowOffsetX, COUIPopupListWindow.this.mShowOffsetY, COUIPopupListWindow.this.mRootView))) {
                COUIPopupListWindow.this.dismiss();
            }
        }
    };
    private final AdapterView.OnItemClickListener mMainMenuItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.2
        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onItemClick$0(View view, int i) {
            COUIPopupListWindow.this.triggerShowSubMenu(view, i);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (DefaultAdapter.isDataIndex(i)) {
                int realPositionToDataIndex = DefaultAdapter.realPositionToDataIndex(i);
                if (COUIPopupListWindow.this.mOnMainMenuItemClickListener != null) {
                    COUIPopupListWindow.this.mOnMainMenuItemClickListener.onItemClick(adapterView, view, realPositionToDataIndex, j);
                }
                if (COUIPopupListWindow.this.mSubMenuWrapper.getParent() == null || COUIPopupListWindow.this.mLastClickedMainMenuItemPosition == realPositionToDataIndex) {
                    COUIPopupListWindow.this.triggerShowSubMenu(view, realPositionToDataIndex);
                    return;
                }
                COUIPopupListWindow.this.mContentView.hideSubMenu(false);
                COUIPopupListWindow.this.mContentView.postSkipExitAnimationAndShowSubMenu(new b(this, view, realPositionToDataIndex));
            }
        }
    };
    private final AdapterView.OnItemClickListener mSubMenuItemClickListener = new AdapterView.OnItemClickListener() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.3
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int realPositionToDataIndex = DefaultAdapter.realPositionToDataIndex(i);
            if (COUIPopupListWindow.this.mLocateHelper.isCurrentContainerSmallScreen()) {
                realPositionToDataIndex--;
            }
            if (realPositionToDataIndex < 0) {
                COUIPopupListWindow.this.mContentView.performSubMenuHeader(view);
            } else if (COUIPopupListWindow.this.mOnSubMenuItemClickListener != null) {
                COUIPopupListWindow.this.mOnSubMenuItemClickListener.onItemClick(adapterView, view, realPositionToDataIndex, j);
            }
        }
    };
    private View mRootView = null;
    private View mSubMenuAnchorView = null;
    private int mGlobalOffsetX = 0;
    private int mGlobalOffsetY = 0;
    private int mCustomMenuWidth = -1;
    private int mCustomMenuMaxWidth = -1;
    private int mShowOffsetX = Integer.MIN_VALUE;
    private int mShowOffsetY = Integer.MIN_VALUE;
    private int mLastClickedMainMenuItemPosition = -1;
    private boolean mDismissWhenLayoutChange = false;
    private boolean mDismissWhenWindowSizeChange = true;
    private boolean mIsAdaptiveFontSize = false;
    private boolean mIsFixedFontSize = false;
    private boolean mNeedOffsetWhenSetWindowType = false;
    private boolean mIsDismissing = false;
    private boolean mReuseMenuWhenOffsetChanged = true;
    private boolean mIfNeedResetTouchableToTrue = false;
    private List<PopupListItem> mMainMenuItemList = new ArrayList();

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
    }

    public COUIPopupListWindow(Context context) {
        super(context);
        this.mContext = context;
        setClippingEnabled(false);
        setTouchModal(false);
        setFocusable(true);
        setOutsideTouchable(true);
        setElevationInPopupwindow(true);
        setExitTransition(null);
        setEnterTransition(null);
        setAnimationStyle(R$style.Animation_COUI_PopupListWindow);
        ListView listView = new ListView(context);
        this.mListViewUsedToMeasure = listView;
        listView.setDivider(null);
        this.mListViewUsedToMeasure.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        COUIPopupMenuRootView createContentView = createContentView();
        this.mContentView = createContentView;
        setContentView(createContentView);
        this.mLocateHelper = new PopupMenuLocateHelper(this.mContext);
    }

    private boolean checkListElementsNotNull(List<?> list) {
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    private boolean checkListNotNull(List<?> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        return true;
    }

    private void configMainListView() {
        this.mLastClickedMainMenuItemPosition = -1;
        this.mMainListView.setAdapter((ListAdapter) this.mMainMenuAdapter);
        if (this.mOnMainMenuItemClickListener != null) {
            this.mMainListView.setOnItemClickListener(this.mMainMenuItemClickListener);
        }
    }

    private void configSubListView() {
        this.mSubListView.setAdapter((ListAdapter) this.mSubMenuAdapter);
        this.mSubListView.setOnItemClickListener(this.mSubMenuItemClickListener);
    }

    private COUIPopupMenuRootView createContentView() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = new COUIPopupMenuRootView(this.mContext);
        cOUIPopupMenuRootView.setOnClickListener(new vk2(this, 0));
        LayoutInflater from = LayoutInflater.from(this.mContext);
        int i = R$layout.coui_popup_list_window_layout;
        this.mMainMenuWrapper = (RoundFrameLayout) from.inflate(i, (ViewGroup) cOUIPopupMenuRootView, false);
        this.mSubMenuWrapper = (RoundFrameLayout) LayoutInflater.from(this.mContext).inflate(i, (ViewGroup) cOUIPopupMenuRootView, false);
        RoundFrameLayout roundFrameLayout = this.mMainMenuWrapper;
        int i2 = R$id.coui_popup_list_view;
        this.mMainListView = (ListView) roundFrameLayout.findViewById(i2);
        this.mSubListView = (ListView) this.mSubMenuWrapper.findViewById(i2);
        TypedArray obtainStyledAttributes = this.mContext.getTheme().obtainStyledAttributes(new int[]{R$attr.couiPopupWindowBackground});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        if (drawable == null) {
            drawable = ResourcesCompat.getDrawable(this.mContext.getResources(), R$drawable.coui_popup_window_background, this.mContext.getTheme());
        }
        if (drawable != null) {
            this.mMainMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
            this.mSubMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
        }
        obtainStyledAttributes.recycle();
        cOUIPopupMenuRootView.setOnSubMenuStateChangedListener(new COUIPopupMenuRootView.OnMenuStateChangedListener() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.4
            private void requestAccessibilityFocusForListHeader(ViewGroup viewGroup) {
                View childAt = viewGroup.getChildAt(0);
                if (childAt != null) {
                    childAt.performAccessibilityAction(64, null);
                }
            }

            private void setListViewFocusable(ListView listView, boolean z) {
                if (listView != null) {
                    listView.setFocusable(false);
                    for (int i3 = 0; i3 < listView.getChildCount(); i3++) {
                        listView.getChildAt(i3).setFocusable(z);
                    }
                }
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onMainMenuAnimationCanceled() {
                COUIPopupListWindow.this.mIsDismissing = false;
                COUIPopupListWindow.this.mSubMenuAnchorView = null;
                COUIPopupListWindow.super.dismiss();
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onMainMenuEntered() {
                requestAccessibilityFocusForListHeader(COUIPopupListWindow.this.mMainListView);
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onMainMenuExited() {
                COUIPopupListWindow.this.mIsDismissing = false;
                COUIPopupListWindow.this.mSubMenuAnchorView = null;
                COUIPopupListWindow cOUIPopupListWindow = COUIPopupListWindow.this;
                cOUIPopupListWindow.setAnchorHoveredState(false, cOUIPopupListWindow.mAnchorView);
                COUIPopupListWindow.this.mMainMenuWidth = 0;
                COUIPopupListWindow.this.mMainMenuHeight = 0;
                COUIPopupListWindow.super.dismiss();
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onMainMenuStartToEnter() {
                COUIPopupListWindow.this.mIsDismissing = false;
                if (COUIPopupListWindow.this.mIfNeedResetTouchableToTrue) {
                    COUIPopupListWindow.this.setTouchable(true);
                    COUIPopupListWindow.this.update();
                    COUIPopupListWindow.this.mIfNeedResetTouchableToTrue = false;
                }
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onMainMenuStartToExit() {
                COUIPopupListWindow.this.mIsDismissing = true;
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onSubMenuAnimationCanceled() {
                COUIPopupListWindow.this.setSubMenuGroupItemActivation(false);
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onSubMenuEntered() {
                requestAccessibilityFocusForListHeader(COUIPopupListWindow.this.mSubListView);
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onSubMenuExited() {
                if (COUIPopupListWindow.this.mSubMenuAnchorView != null) {
                    if (!(COUIPopupListWindow.this.mSubListView == null || COUIPopupListWindow.this.mSubListView.getChildAt(0) == null)) {
                        COUIPopupListWindow.this.mSubListView.getChildAt(0).setBackground(null);
                    }
                    COUIPopupListWindow.this.mSubMenuAnchorView = null;
                }
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onSubMenuStartToEnter() {
                COUIPopupListWindow.this.setSubMenuGroupItemActivation(true);
                setListViewFocusable(COUIPopupListWindow.this.mMainListView, false);
            }

            @Override // com.coui.appcompat.poplist.COUIPopupMenuRootView.OnMenuStateChangedListener
            public void onSubMenuStartToExit() {
                COUIPopupListWindow.this.setSubMenuGroupItemActivation(false);
                setListViewFocusable(COUIPopupListWindow.this.mMainListView, true);
            }
        });
        return cOUIPopupMenuRootView;
    }

    private int getMainMenuMaxWidth() {
        if (this.mCustomMenuWidth >= 0) {
            if (COUI_DEBUG) {
                Log.i(TAG, "Use custom menu width = " + this.mCustomMenuWidth);
            }
            return this.mCustomMenuWidth;
        } else if (this.mCustomMenuMaxWidth >= getMainMenuMinWidth()) {
            return this.mCustomMenuMaxWidth;
        } else {
            Log.w(TAG, "Illegal max width! Custom menu max width smaller than min width!");
            DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
            if (defaultAdapter == null) {
                Log.w(TAG, "Get main menu max width fail! Adapter is NULL!");
                return 0;
            } else if (!defaultAdapter.hasSubMenu()) {
                return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width);
            } else {
                if (this.mMainMenuAdapter.hasIcon()) {
                    return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width);
                }
                return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_width_with_icon);
            }
        }
    }

    private int getMainMenuMinWidth() {
        int i = this.mCustomMenuWidth;
        if (i >= 0) {
            return i;
        }
        DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
        if (defaultAdapter == null) {
            Log.w(TAG, "Get main menu min width fail! Adapter is NULL!");
            return 0;
        } else if (!defaultAdapter.hasSubMenu()) {
            return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_min_width);
        } else {
            if (this.mMainMenuAdapter.hasIcon()) {
                return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_max_width);
            }
            return this.mContext.getResources().getDimensionPixelOffset(R$dimen.coui_popup_list_window_width_with_icon);
        }
    }

    private boolean isRtl(View view) {
        if (ViewCompat.getLayoutDirection(view) == 1) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static boolean isSmallScreen(Context context, int i, int i2) {
        WindowSizeClass.Companion companion = WindowSizeClass.Companion;
        Dp.Companion companion2 = Dp.Companion;
        WindowSizeClass calculateFromSize = companion.calculateFromSize(companion2.pixel2Dp(context, Math.abs(i)), companion2.pixel2Dp(context, Math.abs(i2)));
        if (calculateFromSize.getWindowWidthSizeClass() == WindowWidthSizeClass.Compact || calculateFromSize.getWindowHeightSizeClass() == WindowHeightSizeClass.Compact) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createContentView$0(View view) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$setItemListInternal$1(PopupListItem popupListItem, PopupListItem popupListItem2) {
        return popupListItem.getGroupId() - popupListItem2.getGroupId();
    }

    private void refreshAdapter(List<PopupListItem> list, DefaultAdapter defaultAdapter) {
        defaultAdapter.setAdapterFontSize(this.mIsAdaptiveFontSize);
        defaultAdapter.setIsFixedFontSize(this.mIsFixedFontSize);
        defaultAdapter.setItemList(list);
    }

    private void reuseMainMenu(boolean z) {
        this.mContentView.setMainMenuSize(this.mMainMenuWidth, this.mMainMenuHeight);
        this.mLocateHelper.prepareShowMainMenu(this.mMainMenuWidth, this.mMainMenuHeight, z, this.mGlobalOffsetX, this.mGlobalOffsetY);
    }

    /* access modifiers changed from: private */
    public void setAnchorHoveredState(boolean z, View view) {
        if (view != null && (view instanceof IListSelectedItem)) {
            if (view.getBackground() instanceof DrawableStateProxy) {
                ((DrawableStateProxy) view.getBackground()).setStateLocked(DrawableStateProxy.STATE_HOVERED, z, z, true);
            }
            if (view.getBackground() instanceof COUIStateEffectDrawable) {
                ((COUIStateEffectDrawable) view.getBackground()).setStateLocked(DrawableStateProxy.STATE_HOVERED, z, z, true);
            }
        }
    }

    private void setItemListInternal(List<PopupListItem> list, DefaultAdapter defaultAdapter, boolean z) {
        boolean z2;
        HashSet hashSet;
        if (list.size() >= 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                Collections.sort(list, new wk2());
            }
            hashSet = new HashSet();
            int groupId = list.get(0).getGroupId();
            for (int i = 1; i < list.size(); i++) {
                int groupId2 = list.get(i).getGroupId();
                if (groupId2 != groupId) {
                    hashSet.add(Integer.valueOf(i));
                    groupId = groupId2;
                }
            }
        } else {
            hashSet = null;
        }
        if (hashSet != null) {
            defaultAdapter.setGroupSets(hashSet);
        }
        refreshAdapter(list, defaultAdapter);
    }

    /* access modifiers changed from: private */
    public void setSubMenuGroupItemActivation(boolean z) {
        int i;
        if (this.mSubMenuAdapter != null) {
            if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
                if (z) {
                    i = 2;
                } else {
                    i = 0;
                }
                Object item = this.mSubMenuAdapter.getItem(0);
                if (item instanceof PopupListItem) {
                    ((PopupListItem) item).setGroupState(i);
                    this.mSubMenuAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
            int i2 = this.mLastClickedMainMenuItemPosition;
            if (i2 != -1) {
                Object item2 = this.mMainMenuAdapter.getItem(DefaultAdapter.dataIndexToRealPosition(i2));
                if (item2 instanceof PopupListItem) {
                    ((PopupListItem) item2).setGroupState(z ? 1 : 0);
                    this.mMainMenuAdapter.notifyDataSetChanged();
                }
            }
            View view = this.mSubMenuAnchorView;
            if (view != null && (view.getBackground() instanceof ListItemMaskEffectDrawable)) {
                ((ListItemMaskEffectDrawable) this.mSubMenuAnchorView.getBackground()).setHoverStateLocked(z, z, true);
            }
        }
    }

    private void showSub(View view, int i) {
        if (this.mSubMenuWrapper.getParent() == null || i != this.mLastClickedMainMenuItemPosition) {
            configSubListView();
            measurePopupWindow(this.mSubMenuAdapter);
            this.mContentView.setSubMenuSize(this.mSubMenuWidth, this.mSubMenuHeight);
            this.mLocateHelper.prepareShowSubMenu(view, this.mSubMenuWidth, this.mSubMenuHeight, isRtl(view));
            this.mContentView.addSubMenuView(this.mSubMenuWrapper);
            return;
        }
        this.mContentView.showSubMenu();
    }

    /* access modifiers changed from: private */
    public void triggerShowSubMenu(View view, int i) {
        PopupListItem popupListItem;
        boolean z;
        this.mLastClickedMainMenuItemPosition = i;
        if (!this.mMainMenuItemList.isEmpty() && this.mMainMenuItemList.size() > i && (popupListItem = this.mMainMenuItemList.get(i)) != null && popupListItem.isEnable() && checkListNotNull(popupListItem.getSubMenuItemList()) && checkListElementsNotNull(popupListItem.getSubMenuItemList())) {
            ArrayList arrayList = new ArrayList();
            if (this.mLocateHelper.isCurrentContainerSmallScreen()) {
                arrayList.add(popupListItem);
            }
            PopupMenuLocateHelper popupMenuLocateHelper = this.mLocateHelper;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            popupMenuLocateHelper.setSubMenuAnchorIsFirstItem(z);
            arrayList.addAll(popupListItem.getSubMenuItemList());
            if (this.mSubMenuAdapter == null) {
                this.mSubMenuAdapter = new DefaultAdapter(this.mContext, null);
            }
            setItemListInternal(arrayList, this.mSubMenuAdapter, false);
            if (view.getBackground() instanceof ListItemMaskEffectDrawable) {
                this.mSubMenuAdapter.setSharedBackground((ListItemMaskEffectDrawable) view.getBackground());
            }
            this.mSubMenuAnchorView = view;
            showSub(view, i);
        }
    }

    @Deprecated
    public boolean configPopupValue(View view, boolean z) {
        return false;
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (isTouchable()) {
            setTouchable(false);
            update();
            this.mIfNeedResetTouchableToTrue = true;
        }
        if (isShowing() && !this.mIsDismissing) {
            View view = this.mAnchorView;
            if (!(view == null || view.getRootView() == null)) {
                this.mAnchorView.getRootView().removeOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
            }
            if (!(this.mLastClickedMainMenuItemPosition == -1 || this.mMainMenuAdapter == null)) {
                COUILog.d(TAG, "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
                Object item = this.mMainMenuAdapter.getItem(DefaultAdapter.dataIndexToRealPosition(this.mLastClickedMainMenuItemPosition));
                if (item instanceof PopupListItem) {
                    ((PopupListItem) item).setGroupState(0);
                }
            }
            this.mContentView.hideMainMenu(true);
            setAnchorHoveredState(false, this.mAnchorView);
            PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }
    }

    public void dismissSubMenu() {
        COUIPopupMenuRootView cOUIPopupMenuRootView = this.mContentView;
        if (cOUIPopupMenuRootView != null) {
            cOUIPopupMenuRootView.hideSubMenu(true);
        }
    }

    public void forceDismiss() {
        View view = this.mAnchorView;
        if (!(view == null || view.getRootView() == null)) {
            this.mAnchorView.getRootView().removeOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
        }
        if (!(this.mLastClickedMainMenuItemPosition == -1 || this.mMainMenuAdapter == null)) {
            COUILog.d(TAG, "LastClickedMainMenuItemPosition = " + this.mLastClickedMainMenuItemPosition);
            Object item = this.mMainMenuAdapter.getItem(DefaultAdapter.dataIndexToRealPosition(this.mLastClickedMainMenuItemPosition));
            if (item instanceof PopupListItem) {
                ((PopupListItem) item).setGroupState(0);
            }
        }
        this.mSubMenuAnchorView = null;
        setAnchorHoveredState(false, this.mAnchorView);
        this.mIsDismissing = false;
        this.mMainMenuWidth = 0;
        this.mMainMenuHeight = 0;
        super.dismiss();
    }

    public ListAdapter getAdapter() {
        ListView listView = this.mMainListView;
        if (listView != null) {
            return listView.getAdapter();
        }
        return null;
    }

    public View getAnchorView() {
        return this.mAnchorView;
    }

    public List<PopupListItem> getItemList() {
        return this.mMainMenuItemList;
    }

    @Deprecated
    public ListView getListView() {
        return this.mMainListView;
    }

    public PopupMenuLocateHelper getLocateHelper() {
        return this.mLocateHelper;
    }

    public ListView getMainMenuListView() {
        return this.mMainListView;
    }

    public ListView getSubMenuListView() {
        return this.mSubListView;
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public void initElevationInPopupwindow() {
        setBackgroundDrawable(null);
    }

    @Override // android.widget.PopupWindow
    public boolean isShowing() {
        if (!super.isShowing() || this.mIsDismissing) {
            return false;
        }
        return true;
    }

    public void measurePopupWindow() {
        measurePopupWindow(this.mMainMenuAdapter);
    }

    public void prepareShowMainMenu(View view, int i, int i2, boolean z) {
        configMainListView();
        this.mLocateHelper.prepareWindowAndAnchor(view, i, i2, this.mRootView);
        this.mContentView.setDomain(this.mLocateHelper.getDomain());
        this.mContentView.addMainMenuView(this.mMainMenuWrapper);
        if (this.mMainMenuWidth == 0 || this.mMainMenuHeight == 0) {
            measurePopupWindow();
        }
        this.mContentView.setMainMenuSize(this.mMainMenuWidth, this.mMainMenuHeight);
        this.mLocateHelper.prepareShowMainMenu(this.mMainMenuWidth, this.mMainMenuHeight, z, this.mGlobalOffsetX, this.mGlobalOffsetY);
    }

    public void refresh() {
        TypedArray obtainStyledAttributes = this.mContext.getTheme().obtainStyledAttributes(new int[]{R$attr.couiPopupWindowBackground});
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        if (drawable == null) {
            drawable = ResourcesCompat.getDrawable(this.mContext.getResources(), R$drawable.coui_popup_window_background, this.mContext.getTheme());
        }
        if (drawable != null) {
            this.mMainMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
            this.mSubMenuWrapper.setBackground(drawable.getConstantState().newDrawable());
        }
    }

    public void resetOffset() {
        setGlobalOffset(0, 0);
    }

    public void reuseMenuWhenOffsetChanged(boolean z) {
        this.mReuseMenuWhenOffsetChanged = z;
    }

    @Deprecated
    public void setAdapter(BaseAdapter baseAdapter, boolean z) {
    }

    @Deprecated
    public void setAdapterFontSize(boolean z) {
        setIsAdaptiveFontSize(z);
    }

    public void setAnchorView(View view) {
        this.mAnchorView = view;
    }

    public void setDismissWhenLayoutChange(boolean z) {
        this.mDismissWhenLayoutChange = z;
    }

    public void setDismissWhenWindowSizeChange(boolean z) {
        this.mDismissWhenWindowSizeChange = z;
    }

    public void setGlobalOffset(int i, int i2) {
        this.mGlobalOffsetX = i;
        this.mGlobalOffsetY = i2;
    }

    public void setIsAdaptiveFontSize(boolean z) {
        this.mIsAdaptiveFontSize = z;
        DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
        if (defaultAdapter != null) {
            defaultAdapter.setAdapterFontSize(z);
        }
        DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
        if (defaultAdapter2 != null) {
            defaultAdapter2.setAdapterFontSize(this.mIsAdaptiveFontSize);
        }
    }

    public void setIsFixedFontSize(boolean z) {
        this.mIsFixedFontSize = z;
        DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
        if (defaultAdapter != null) {
            defaultAdapter.setIsFixedFontSize(z);
        }
        DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
        if (defaultAdapter2 != null) {
            defaultAdapter2.setIsFixedFontSize(this.mIsFixedFontSize);
        }
    }

    public void setItemList(List<PopupListItem> list) {
        setItemList(list, false);
    }

    public void setMenuMaxWidth(int i) {
        this.mCustomMenuMaxWidth = i;
    }

    public void setMenuWidth(int i) {
        this.mCustomMenuWidth = i;
    }

    public void setNeedOffsetWhenSetWindowType(boolean z) {
        this.mNeedOffsetWhenSetWindowType = z;
    }

    public void setNonApplicationType(boolean z, boolean z2) {
        this.mLocateHelper.useWindowBarrier(z);
        this.mLocateHelper.setCenterAlign(z2);
    }

    @Deprecated
    public void setOffset(int i, int i2, int i3, int i4) {
        setGlobalOffset(-i, -i2);
    }

    @Override // android.widget.PopupWindow
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
        super.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.coui.appcompat.poplist.COUIPopupListWindow.5
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (COUIPopupListWindow.this.mOnDismissListener != null && COUIPopupListWindow.this.mIsDismissing) {
                    COUIPopupListWindow.this.mOnDismissListener.onDismiss();
                }
            }
        });
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            COUILog.w(TAG, "set main menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnMainMenuItemClickListener = onItemClickListener;
    }

    public void setPopupWindowLimitedRootView(View view) {
        this.mRootView = view;
    }

    public void setSubMenuClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        if (onItemClickListener == null) {
            COUILog.w(TAG, "set sub menu item click listener = null. caller = " + Log.getStackTraceString(new Throwable()));
        }
        this.mOnSubMenuItemClickListener = onItemClickListener;
    }

    public void setUseBackgroundBlur(boolean z) {
        setUseBackgroundBlur(z, UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN);
        if (!z) {
            refresh();
        }
    }

    public void show() {
        View view = this.mAnchorView;
        if (view != null) {
            show(view);
        }
    }

    @Deprecated
    public void showAtAbove(View view) {
        show(view, true);
    }

    @Deprecated
    public void showAtAboveOrBelow(View view) {
        show(view, true);
    }

    @Deprecated
    public void superDismiss() {
        super.dismiss();
    }

    public void measurePopupWindow(DefaultAdapter defaultAdapter) {
        View view;
        int i;
        boolean z = defaultAdapter == this.mMainMenuAdapter;
        PopupMenuLocateHelper popupMenuLocateHelper = this.mLocateHelper;
        int maxMainMenuHeight = z ? popupMenuLocateHelper.getMaxMainMenuHeight() : popupMenuLocateHelper.getMaxSubMenuHeight();
        ArrayList arrayList = new ArrayList();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMainMenuMaxWidth(), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = defaultAdapter.getCount();
        View view2 = null;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        View view3 = null;
        boolean z2 = true;
        while (i2 < count) {
            if (DefaultAdapter.isDataIndex(i2)) {
                if (defaultAdapter.getItemViewType(i2) == 3) {
                    view = defaultAdapter.getView(i2, view2, this.mListViewUsedToMeasure);
                } else {
                    view3 = defaultAdapter.getView(i2, view3, this.mListViewUsedToMeasure);
                    view = view3;
                }
                if (view != null) {
                    if ((view.getLayoutParams() instanceof AbsListView.LayoutParams) && (i = ((AbsListView.LayoutParams) view.getLayoutParams()).height) != -2) {
                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > i4) {
                        i4 = measuredWidth;
                    }
                    if (z2 && i3 + measuredHeight > maxMainMenuHeight) {
                        i3 -= i6;
                        z2 = false;
                    }
                    if (z2) {
                        i3 += measuredHeight;
                    }
                    i5 += measuredHeight;
                    if (i2 == 0 || arrayList.isEmpty()) {
                        arrayList.add(Integer.valueOf(measuredHeight));
                    } else {
                        arrayList.add(Integer.valueOf(((Integer) arrayList.get(i2 - 1)).intValue() + measuredHeight));
                    }
                }
            } else {
                if (defaultAdapter.isGroupIndex(i2)) {
                    i6 = defaultAdapter.getDividerHeight(2);
                } else {
                    i6 = defaultAdapter.getDividerHeight(1);
                }
                if (z2) {
                    i3 += i6;
                }
                i5 += i6;
                if (i2 == 0 || arrayList.isEmpty()) {
                    arrayList.add(Integer.valueOf(i6));
                } else {
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i2 - 1)).intValue() + i6));
                }
            }
            i2++;
            view2 = null;
        }
        if (i3 != 0) {
            maxMainMenuHeight = i3;
        }
        if (z) {
            this.mMainMenuWidth = Math.max(i4, getMainMenuMinWidth());
            this.mMainMenuHeight = maxMainMenuHeight;
            ListView listView = this.mMainListView;
            if (listView instanceof COUITouchListView) {
                ((COUITouchListView) listView).setItemHeightMap(arrayList, i5);
                return;
            }
            return;
        }
        this.mSubMenuWidth = this.mMainMenuWidth;
        this.mSubMenuHeight = maxMainMenuHeight;
        ListView listView2 = this.mSubListView;
        if (listView2 instanceof COUITouchListView) {
            ((COUITouchListView) listView2).setItemHeightMap(arrayList, i5);
        }
    }

    @Deprecated
    public void setAdapter(BaseAdapter baseAdapter) {
        setAdapter(baseAdapter, true);
    }

    public void setItemList(List<PopupListItem> list, boolean z) {
        if (!checkListNotNull(list) || !checkListElementsNotNull(list)) {
            Log.e(TAG, "Error! Item list must not be empty or null!");
            return;
        }
        this.mMainMenuItemList = list;
        if (this.mMainMenuAdapter == null) {
            this.mMainMenuAdapter = new DefaultAdapter(this.mContext, null);
        }
        setItemListInternal(this.mMainMenuItemList, this.mMainMenuAdapter, z);
    }

    @Deprecated
    public void setSubMenuClickListener(COUISubMenuClickListener cOUISubMenuClickListener) {
        this.mOnSubMenuItemClickListener = cOUISubMenuClickListener;
    }

    public void setUseBackgroundBlur(boolean z, AnimLevel animLevel) {
        this.mSubMenuWrapper.initUseBackgroundBlur(z, animLevel);
        this.mMainMenuWrapper.initUseBackgroundBlur(z, animLevel);
    }

    public void show(View view) {
        show(view, false);
    }

    public void show(View view, boolean z) {
        show(view, z, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public void show(View view, int i, int i2) {
        show(view, false, i, i2);
    }

    public void show(View view, boolean z, int i, int i2) {
        int i3;
        WindowInsets rootWindowInsets;
        Context context = this.mContext;
        if (context == null) {
            Log.e(TAG, " The context of COUIPopupListWindow is null ");
        } else if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            Log.e(TAG, " The context of COUIPopupListWindow is Finish ");
        } else if (view == null || view.getContext() == null || view.getWindowToken() == null) {
            Log.e(TAG, " COUIPopupListWindow's anchor state is wrong ");
        } else if (this.mMainMenuAdapter == null) {
            Log.e(TAG, "The MainMenuAdapter is null");
        } else {
            boolean z2 = this.mIsDismissing && this.mAnchorView == view;
            this.mAnchorView = view;
            if (this.mNeedOffsetWhenSetWindowType && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                getContentView().setTranslationX((float) (-rootWindowInsets.getSystemWindowInsetLeft()));
                COUILog.w(TAG, "mNeedOffsetWhenSetWindowType is true , offset the root view.");
            }
            int i4 = this.mMainMenuWidth;
            if (!(i4 == 0 || (i3 = this.mMainMenuHeight) == 0)) {
                measurePopupWindow();
                z2 &= i4 == this.mMainMenuWidth && i3 == this.mMainMenuHeight;
            }
            if (z2 && (this.mReuseMenuWhenOffsetChanged || (this.mShowOffsetX == i && this.mShowOffsetY == i2))) {
                DefaultAdapter defaultAdapter = this.mMainMenuAdapter;
                if (defaultAdapter != null) {
                    defaultAdapter.notifyDataSetChanged();
                }
                DefaultAdapter defaultAdapter2 = this.mSubMenuAdapter;
                if (defaultAdapter2 != null) {
                    defaultAdapter2.notifyDataSetChanged();
                }
                reuseMainMenu(z);
                setWidth(this.mLocateHelper.mApplicationWindow.width());
                setHeight(this.mLocateHelper.mApplicationWindow.height());
                this.mContentView.showMainMenu();
            } else {
                if (super.isShowing()) {
                    forceDismiss();
                }
                this.mShowOffsetX = i;
                this.mShowOffsetY = i2;
                prepareShowMainMenu(view, i, i2, z);
                setWidth(this.mLocateHelper.mApplicationWindow.width());
                setHeight(this.mLocateHelper.mApplicationWindow.height());
                super.showAtLocation(view.getRootView(), 0, 0, 0);
            }
            view.getRootView().addOnLayoutChangeListener(this.mMenuDismissWhenRootChange);
            setAnchorHoveredState(true, view);
        }
    }

    @Override // com.coui.appcompat.poplist.COUIPopupWindow
    public void initOutlineRoundRectBackground() {
    }

    @Deprecated
    public void setAlwaysBelowAnchor(boolean z) {
    }

    @Deprecated
    public void setContentHeight(int i) {
    }

    @Deprecated
    public void setContentWidth(int i) {
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
    }

    @Deprecated
    public void setItemTextColor(ColorStateList colorStateList) {
    }

    @Deprecated
    public void setMaxShowItemCount(int i) {
    }

    @Deprecated
    public void setMaxShowItemCountSubWindow(int i) {
    }

    @Deprecated
    public void setSelectItemColor(int i) {
    }

    @Deprecated
    public void setShowInBottomSheetDialog(boolean z) {
    }

    @Deprecated
    public void showEndOfAnchorViewStart(View view) {
    }

    @Deprecated
    public void measurePopupWindow(boolean z) {
        measurePopupWindow();
    }

    @Deprecated
    public void setSubMenuOffset(int i, int i2) {
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
    }
}
