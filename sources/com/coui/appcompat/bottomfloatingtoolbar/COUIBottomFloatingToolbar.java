package com.coui.appcompat.bottomfloatingtoolbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbarAction;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbarItem;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.uiutil.AnimLevel;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.kj2;
import com.oplus.aiunit.vision.q93;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.OplusBuild;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.support.bottomnavigation.R$attr;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$styleable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public class COUIBottomFloatingToolbar extends ViewGroup {
    private static final int GROUP_COUNT_ONE = 1;
    private static final int GROUP_COUNT_THREE = 3;
    private static final int GROUP_COUNT_TWO = 2;
    private static final int MAX_GROUP = 3;
    public static final int PACKED = 1;
    public static final int SDK_SUB_VERSION = 34;
    public static final int SDK_VERSION = 33;
    public static final int SPREAD = 0;
    private static final String SYSTEM_MATERIAL_BLUR_ENABLE = "system_material_blur_enable";
    private static final String TAG = "COUIBottomFloatingToolbar";
    private int api;
    private final InternalActionAnimationCounter mAnimationCounter;
    private final Path mBackgroundPath;
    private SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    private RenderEffect mBlurEffect;
    private boolean mCenterDisplay;
    private ItemClickCallback mClickCallBack;
    private List<COUIBottomFloatingToolbarItem> mContentReplaceItemsList;
    private Context mContext;
    private COUIBottomFloatingToolbarAction mCurAnimAction;
    private boolean mDoAnimation;
    private final Paint mDropShadowPaint;
    private final float mDropShadowWidth;
    private int mGroupCount;
    private int[] mGroupIdOrderArray;
    private Map<Integer, BottomFloatingToolbarGroupInfo> mGroupInfoMap;
    private List<COUIBottomFloatingToolbarItem> mInsertGroupList;
    private Map<COUIBottomFloatingToolbarItem, Integer> mInsertItemsMap;
    private boolean mIsRollback;
    @SuppressLint({"RestrictedApi"})
    private final MenuBuilder mMenu;
    private Map<Integer, COUIBottomFloatingToolbarMenuView> mMenuGroupViewMap;
    private int mMenuViewPadding;
    private int mMinGroupSpace;
    private int mMinGroupWidth;
    private int mMinHeight;
    private int mOldWidth;
    private float mRadius;
    private final RectF mRect;
    private int mRemoveGroupId;
    private List<COUIBottomFloatingToolbarItem> mRemoveItemsList;
    private boolean mRequestUpdateVisibleList;
    private final boolean mSdkCheck;
    private final int mShadowColor;
    private final float mShadowDx;
    private final float mShadowDy;
    private final float mShadowRadius;
    private boolean mToolbarBackgroundBlur;
    private ArrayList<COUIBottomFloatingToolbarMenuView> mTransitioningViews;
    private final ArrayList<COUIBottomFloatingToolbarMenuView> mVisibleMenuList;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface FloatingToolbarAlignType {
    }

    /* loaded from: classes5.dex */
    public class InternalActionAnimationCounter {
        private boolean mPendingAnimationFinished;
        protected final AtomicInteger mPendingAnimationCounter = new AtomicInteger(0);
        private final AtomicInteger mAnimationCounter = new AtomicInteger(0);

        public InternalActionAnimationCounter() {
        }

        /* access modifiers changed from: private */
        public boolean isAnimationEnd() {
            if (this.mAnimationCounter.get() == 0) {
                return true;
            }
            return false;
        }

        /* access modifiers changed from: private */
        public boolean isPendingAnimEnd() {
            if (this.mPendingAnimationCounter.get() == 0) {
                return true;
            }
            return false;
        }

        private void onAllPendingAnimFinish() {
            COUIBottomFloatingToolbar.this.executeMenuAnim();
        }

        private void onPendingAnimationFinished() {
            COUIBottomFloatingToolbar.this.requestUpdateVisibleMenuList();
        }

        private void onRunningAnimationFinished() {
            COUIBottomFloatingToolbar.this.requestUpdateVisibleMenuList();
        }

        private void setAnimationEnd(boolean z) {
            COUIBottomFloatingToolbarAction.ActionAnimationListener animationListener;
            if (z) {
                onRunningAnimationFinished();
            }
            if (COUIBottomFloatingToolbar.this.mCurAnimAction != null && (animationListener = COUIBottomFloatingToolbar.this.mCurAnimAction.getAnimationListener()) != null) {
                animationListener.onActionAnimationEnd();
            }
        }

        private void setAnimationStart() {
            COUIBottomFloatingToolbarAction.ActionAnimationListener animationListener;
            if (COUIBottomFloatingToolbar.this.mCurAnimAction != null && (animationListener = COUIBottomFloatingToolbar.this.mCurAnimAction.getAnimationListener()) != null) {
                animationListener.onActionAnimationStart();
            }
        }

        public void setAnimDecrement(boolean z) {
            this.mAnimationCounter.decrementAndGet();
            if (isAnimationEnd()) {
                setAnimationEnd(z);
                COUIBottomFloatingToolbar.this.mIsRollback = false;
                this.mPendingAnimationFinished = false;
                Iterator it = COUIBottomFloatingToolbar.this.mTransitioningViews.iterator();
                while (it.hasNext()) {
                    COUIBottomFloatingToolbar.this.endMenuViewTransition((COUIBottomFloatingToolbarMenuView) it.next());
                }
            }
        }

        public void setAnimIncrement(boolean z) {
            if (isAnimationEnd()) {
                setAnimationStart();
            }
            if (z && !this.mPendingAnimationFinished) {
                this.mPendingAnimationFinished = true;
                onPendingAnimationFinished();
            }
            this.mAnimationCounter.incrementAndGet();
        }

        public void setPendingAnimDecrement() {
            this.mPendingAnimationCounter.decrementAndGet();
            if (isPendingAnimEnd()) {
                onAllPendingAnimFinish();
            }
        }

        public void setPendingAnimIncrement() {
            this.mPendingAnimationCounter.incrementAndGet();
        }
    }

    /* loaded from: classes5.dex */
    public interface ItemClickCallback {
        void onItemViewClick(COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView);
    }

    /* loaded from: classes5.dex */
    public static class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothStyleType;

        public SmoothRoundCornerHelper(Path path) {
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothStyleType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(path, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothStyleType() {
            return this.mSmoothStyleType;
        }
    }

    public COUIBottomFloatingToolbar(Context context) {
        this(context, null);
    }

    private void animNotify() {
        this.mAnimationCounter.setAnimIncrement(true);
        this.mAnimationCounter.setAnimDecrement(true);
    }

    private int calculateAnimationCount() {
        int i = !this.mContentReplaceItemsList.isEmpty() ? 1 : 0;
        if (!this.mInsertItemsMap.isEmpty()) {
            i++;
        }
        if (!this.mRemoveItemsList.isEmpty()) {
            i++;
        }
        if (this.mRemoveGroupId != -1) {
            i++;
        }
        if (!this.mInsertGroupList.isEmpty()) {
            return i + 1;
        }
        return i;
    }

    private void changePadding() {
        int i;
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            i = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_floating_toolbar_group_margin_small_screen);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            i = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_floating_toolbar_group_margin_medium_screen);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), UIUtil.getScreenHeightMetrics(getContext()))) {
            i = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_floating_toolbar_group_margin_large_screen);
        } else {
            i = 0;
        }
        if (i != getPaddingLeft() || i != getPaddingRight()) {
            setPadding(i, getPaddingTop(), i, getPaddingBottom());
        }
    }

    private boolean check(int i, int i2) {
        this.api = i;
        if (OplusBuild.VERSION.SDK_VERSION > 33) {
            return true;
        }
        if (OplusBuild.VERSION.SDK_VERSION < 30 || OplusBuild.VERSION.SDK_SUB_VERSION < i2) {
            return false;
        }
        return true;
    }

    private void checkActionData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        checkInsertGroupData(cOUIBottomFloatingToolbarAction);
        checkRemoveGroupData(cOUIBottomFloatingToolbarAction);
        checkRemoveItemsData(cOUIBottomFloatingToolbarAction);
        checkInsertItemsData(cOUIBottomFloatingToolbarAction);
        checkContentReplaceItemsData(cOUIBottomFloatingToolbarAction);
        checkDoAnimation(cOUIBottomFloatingToolbarAction);
    }

    private void checkContentReplaceItemsData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        this.mContentReplaceItemsList.clear();
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().clearContentReplaceItemsData();
        }
        ArrayList arrayList = new ArrayList();
        List<COUIBottomFloatingToolbarItem> contentReplaceItemsList = cOUIBottomFloatingToolbarAction.getActionData().getContentReplaceItemsList();
        if (contentReplaceItemsList != null) {
            for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : contentReplaceItemsList) {
                int groupId = cOUIBottomFloatingToolbarItem.getGroupId();
                if (this.mMenuGroupViewMap.containsKey(Integer.valueOf(groupId))) {
                    COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(groupId));
                    if (cOUIBottomFloatingToolbarMenuView.checkContentReplaceItemsData(cOUIBottomFloatingToolbarItem)) {
                        this.mContentReplaceItemsList.add(cOUIBottomFloatingToolbarItem);
                        arrayList.add(cOUIBottomFloatingToolbarMenuView.getItemBenList().get(cOUIBottomFloatingToolbarMenuView.findIndexById(cOUIBottomFloatingToolbarItem.getId())));
                    }
                }
            }
        }
        if (!(cOUIBottomFloatingToolbarAction.isSetRollbackData() || arrayList.isEmpty())) {
            cOUIBottomFloatingToolbarAction.getRollbackActionData().setContentReplaceItemsList(arrayList);
        }
    }

    private void checkDoAnimation(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        this.mDoAnimation = false;
        this.mCurAnimAction = null;
        cOUIBottomFloatingToolbarAction.setSetRollbackData(true);
        if (!cOUIBottomFloatingToolbarAction.isDoAnimation()) {
            return;
        }
        if (calculateAnimationCount() != 0) {
            this.mDoAnimation = true;
            this.mCurAnimAction = cOUIBottomFloatingToolbarAction;
            return;
        }
        animNotify();
    }

    private void checkInsertGroupData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        List<COUIBottomFloatingToolbarItem> insertGroupList;
        this.mInsertGroupList.clear();
        if (this.mGroupCount < 3 && (insertGroupList = cOUIBottomFloatingToolbarAction.getActionData().getInsertGroupList()) != null && !insertGroupList.isEmpty() && !this.mGroupInfoMap.containsKey(Integer.valueOf(insertGroupList.get(0).getGroupId()))) {
            this.mInsertGroupList.addAll(insertGroupList);
            if (!cOUIBottomFloatingToolbarAction.isSetRollbackData()) {
                cOUIBottomFloatingToolbarAction.getRollbackActionData().setRemoveGroupId(insertGroupList.get(0).getGroupId());
            }
        }
    }

    private void checkInsertItemsData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        this.mInsertItemsMap.clear();
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().clearInsertItemsData();
        }
        ArrayList arrayList = new ArrayList();
        Map<COUIBottomFloatingToolbarItem, Integer> insertItemsMap = cOUIBottomFloatingToolbarAction.getActionData().getInsertItemsMap();
        if (insertItemsMap != null) {
            for (Map.Entry<COUIBottomFloatingToolbarItem, Integer> entry2 : insertItemsMap.entrySet()) {
                int groupId = entry2.getKey().getGroupId();
                if (this.mMenuGroupViewMap.containsKey(Integer.valueOf(groupId)) && this.mMenuGroupViewMap.get(Integer.valueOf(groupId)).checkInsertItemsData(entry2.getKey(), entry2.getValue().intValue())) {
                    this.mInsertItemsMap.put(entry2.getKey(), entry2.getValue());
                    arrayList.add(entry2.getKey());
                }
            }
        }
        if (!(cOUIBottomFloatingToolbarAction.isSetRollbackData() || arrayList.isEmpty())) {
            cOUIBottomFloatingToolbarAction.getRollbackActionData().setRemoveItemsList(arrayList);
        }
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

    private void checkRemoveGroupData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        this.mRemoveGroupId = -1;
        if (this.mGroupCount > 1 && this.mGroupInfoMap.containsKey(Integer.valueOf(cOUIBottomFloatingToolbarAction.getActionData().getRemoveGroupId()))) {
            int removeGroupId = cOUIBottomFloatingToolbarAction.getActionData().getRemoveGroupId();
            this.mRemoveGroupId = removeGroupId;
            if (this.mMenuGroupViewMap.containsKey(Integer.valueOf(removeGroupId))) {
                List<COUIBottomFloatingToolbarItem> itemBenList = this.mMenuGroupViewMap.get(Integer.valueOf(this.mRemoveGroupId)).getItemBenList();
                if (!cOUIBottomFloatingToolbarAction.isSetRollbackData()) {
                    cOUIBottomFloatingToolbarAction.getRollbackActionData().setInsertGroupList(itemBenList);
                }
            }
        }
    }

    private void checkRemoveItemsData(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        this.mRemoveItemsList.clear();
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().clearRemoveItemsData();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<COUIBottomFloatingToolbarItem> removeItemsList = cOUIBottomFloatingToolbarAction.getActionData().getRemoveItemsList();
        if (removeItemsList != null) {
            for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : removeItemsList) {
                int groupId = cOUIBottomFloatingToolbarItem.getGroupId();
                if (this.mMenuGroupViewMap.containsKey(Integer.valueOf(groupId)) && this.mMenuGroupViewMap.get(Integer.valueOf(groupId)).checkRemoveItemsData(cOUIBottomFloatingToolbarItem)) {
                    this.mRemoveItemsList.add(cOUIBottomFloatingToolbarItem);
                    linkedHashMap.put(cOUIBottomFloatingToolbarItem, Integer.valueOf(this.mMenuGroupViewMap.get(Integer.valueOf(groupId)).findIndexById(cOUIBottomFloatingToolbarItem.getId())));
                }
            }
        }
        if (!(cOUIBottomFloatingToolbarAction.isSetRollbackData() || linkedHashMap.isEmpty())) {
            cOUIBottomFloatingToolbarAction.getRollbackActionData().setInsertItemsMap(linkedHashMap);
        }
    }

    private BottomFloatingToolbarGroupInfo createGroupInfo(int i) {
        BottomFloatingToolbarGroupInfo bottomFloatingToolbarGroupInfo = new BottomFloatingToolbarGroupInfo();
        bottomFloatingToolbarGroupInfo.setGroupId(i);
        return bottomFloatingToolbarGroupInfo;
    }

    private COUIBottomFloatingToolbarMenuView createMenuView(List<COUIBottomFloatingToolbarItem> list) {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = new COUIBottomFloatingToolbarMenuView(this.mContext);
        cOUIBottomFloatingToolbarMenuView.setPadding(this.mMenuViewPadding, cOUIBottomFloatingToolbarMenuView.getPaddingTop(), this.mMenuViewPadding, cOUIBottomFloatingToolbarMenuView.getPaddingBottom());
        cOUIBottomFloatingToolbarMenuView.registerItemClick(this.mClickCallBack);
        cOUIBottomFloatingToolbarMenuView.setItemList(list);
        cOUIBottomFloatingToolbarMenuView.setScaleX(0.0f);
        cOUIBottomFloatingToolbarMenuView.setScaleX(0.0f);
        return cOUIBottomFloatingToolbarMenuView;
    }

    private void drawDropShadow(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.mBackgroundPath, Region.Op.DIFFERENCE);
        canvas.drawPath(this.mBackgroundPath, this.mDropShadowPaint);
        canvas.restore();
    }

    /* access modifiers changed from: private */
    public void executeMenuAnim() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIBottomFloatingToolbarMenuView) {
                COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = (COUIBottomFloatingToolbarMenuView) childAt;
                runMenuHorizontalAnim(cOUIBottomFloatingToolbarMenuView);
                runMenuScaleAnim(cOUIBottomFloatingToolbarMenuView);
            }
        }
        for (int i2 = 0; i2 < this.mTransitioningViews.size(); i2++) {
            runMenuScaleAnim(this.mTransitioningViews.get(i2));
        }
    }

    private int[] getKeyArray(Map<Integer, BottomFloatingToolbarGroupInfo> map) {
        int[] iArr = new int[map.size()];
        int i = 0;
        for (Integer num : map.keySet()) {
            iArr[i] = num.intValue();
            i++;
        }
        return iArr;
    }

    private int getMeasuredWidthWithoutPadding(View view) {
        return (view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight();
    }

    private MenuInflater getMenuInflater() {
        return new MenuInflater(this.mContext);
    }

    private void handleAction() {
        handleAnimation();
        handleContentReplaceAction();
        handleInsertItemsAction();
        handleRemoveItemsAction();
        handleRemoveGroupAction();
        handleInsertGroupAction();
    }

    private void handleAnimation() {
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().handleAnimation(this.mDoAnimation);
        }
    }

    private void handleContentReplaceAction() {
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().handleContentReplaceAction();
        }
    }

    private Map<Integer, List<COUIBottomFloatingToolbarItem>> handleExtremeScene(List<COUIBottomFloatingToolbarItem> list) {
        Collections.sort(list, new kj2());
        TreeMap treeMap = new TreeMap();
        int i = 0;
        int groupId = list.get(0).getGroupId();
        ArrayList arrayList = new ArrayList();
        for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : list) {
            int groupId2 = cOUIBottomFloatingToolbarItem.getGroupId();
            if (groupId2 != groupId) {
                treeMap.put(Integer.valueOf(groupId), arrayList);
                i++;
                if (i >= 3) {
                    break;
                }
                arrayList = new ArrayList();
                groupId = groupId2;
            }
            arrayList.add(cOUIBottomFloatingToolbarItem);
        }
        if (i < 3 && !arrayList.isEmpty()) {
            treeMap.put(Integer.valueOf(groupId), arrayList);
        }
        return treeMap;
    }

    private void handleInsertGroupAction() {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView;
        if (!this.mInsertGroupList.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int groupId = this.mInsertGroupList.get(0).getGroupId();
            arrayList.addAll(this.mInsertGroupList);
            this.mGroupInfoMap.put(Integer.valueOf(groupId), createGroupInfo(groupId));
            this.mGroupIdOrderArray = getKeyArray(this.mGroupInfoMap);
            this.mGroupCount = this.mGroupInfoMap.size();
            ArrayList<COUIBottomFloatingToolbarMenuView> arrayList2 = this.mTransitioningViews;
            if (arrayList2 != null) {
                Iterator<COUIBottomFloatingToolbarMenuView> it = arrayList2.iterator();
                while (it.hasNext()) {
                    cOUIBottomFloatingToolbarMenuView = it.next();
                    if (groupId == cOUIBottomFloatingToolbarMenuView.mGroupId) {
                        break;
                    }
                }
            }
            cOUIBottomFloatingToolbarMenuView = null;
            if (cOUIBottomFloatingToolbarMenuView == null) {
                cOUIBottomFloatingToolbarMenuView = createMenuView(arrayList);
            }
            insertMenuGroup(cOUIBottomFloatingToolbarMenuView, this.mDoAnimation);
            addView(cOUIBottomFloatingToolbarMenuView);
            this.mMenuGroupViewMap.put(Integer.valueOf(groupId), cOUIBottomFloatingToolbarMenuView);
        }
    }

    private void handleInsertItemsAction() {
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().handleInsertItemsAction();
        }
    }

    private void handleRemoveGroupAction() {
        int i = this.mRemoveGroupId;
        if (i != -1) {
            this.mGroupInfoMap.remove(Integer.valueOf(i));
            this.mGroupIdOrderArray = getKeyArray(this.mGroupInfoMap);
            this.mGroupCount = this.mGroupInfoMap.size();
            COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mRemoveGroupId));
            removeMenuGroup(cOUIBottomFloatingToolbarMenuView, this.mDoAnimation);
            removeView(cOUIBottomFloatingToolbarMenuView);
            this.mMenuGroupViewMap.remove(Integer.valueOf(this.mRemoveGroupId));
        }
    }

    private void handleRemoveItemsAction() {
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().handleRemoveItemsAction();
        }
    }

    private void initShadowLayerPaint() {
        this.mDropShadowPaint.setColor(0);
        this.mDropShadowPaint.setStyle(Paint.Style.STROKE);
        this.mDropShadowPaint.setStrokeWidth(20.0f);
        this.mDropShadowPaint.setShadowLayer(26.0f, 0.0f, 9.0f, this.mShadowColor);
        this.mBackgroundSmoothRoundCornerHelper = new SmoothRoundCornerHelper(this.mBackgroundPath);
    }

    private void insertMenuGroup(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView, boolean z) {
        ArrayList<COUIBottomFloatingToolbarMenuView> arrayList;
        if (z && (arrayList = this.mTransitioningViews) != null && arrayList.contains(cOUIBottomFloatingToolbarMenuView)) {
            endMenuViewTransition(cOUIBottomFloatingToolbarMenuView);
        }
    }

    private boolean isMaterialBlurEnabled() {
        if (Settings.System.getInt(this.mContext.getContentResolver(), SYSTEM_MATERIAL_BLUR_ENABLE, 0) == 1) {
            return true;
        }
        return false;
    }

    private boolean isRtl() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int lambda$handleExtremeScene$0(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem, COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem2) {
        return cOUIBottomFloatingToolbarItem.getGroupId() - cOUIBottomFloatingToolbarItem2.getGroupId();
    }

    private void layoutMenuView(View view, int i, int i2) {
        int paddingLeft = i - view.getPaddingLeft();
        int max = Math.max(getPaddingTop(), (((i2 - getPaddingTop()) - getPaddingBottom()) - view.getMeasuredHeight()) / 2);
        view.layout(paddingLeft, max, Math.max(view.getMeasuredWidth(), view.getWidth()) + paddingLeft, view.getMeasuredHeight() + max);
        notifyChildLayoutChanged(view, paddingLeft, max, view.getMeasuredWidth() + paddingLeft, view.getMeasuredHeight() + max);
    }

    private void notifyChildLayoutChanged(View view, int i, int i2, int i3, int i4) {
        if (view instanceof IBottomFloatingToolbarMenuViewAnimator) {
            ((IBottomFloatingToolbarMenuViewAnimator) view).updateRealBounds(i, i2, i3, i4, this.mDoAnimation);
        }
    }

    private void onLayoutMenuViewOneMenu(int i, int i2, int i3, int i4) {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0]));
        layoutMenuView(cOUIBottomFloatingToolbarMenuView, Math.max(getPaddingLeft(), ((getMeasuredWidthWithoutPadding(this) - getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView)) / 2) + getPaddingLeft()), i4 - i2);
    }

    private void onLayoutMenuViewThreeMenu(int i, int i2, int i3, int i4) {
        int i5;
        Map<Integer, COUIBottomFloatingToolbarMenuView> map;
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView;
        if (isRtl()) {
            map = this.mMenuGroupViewMap;
            i5 = this.mGroupIdOrderArray[2];
        } else {
            map = this.mMenuGroupViewMap;
            i5 = this.mGroupIdOrderArray[0];
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = map.get(Integer.valueOf(i5));
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView3 = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[1]));
        if (isRtl()) {
            cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0]));
        } else {
            cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[2]));
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView4 = cOUIBottomFloatingToolbarMenuView;
        if (this.mCenterDisplay) {
            int measuredWidthWithoutPadding = (this.mMinGroupSpace * 2) + getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView2) + getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3) + getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView4);
            int paddingLeft = getPaddingLeft() + ((getMeasuredWidthWithoutPadding(this) - measuredWidthWithoutPadding) / 2);
            int i6 = i4 - i2;
            layoutMenuView(cOUIBottomFloatingToolbarMenuView2, paddingLeft, i6);
            int measuredWidth = ((cOUIBottomFloatingToolbarMenuView2.getMeasuredWidth() - cOUIBottomFloatingToolbarMenuView2.getPaddingRight()) - cOUIBottomFloatingToolbarMenuView3.getPaddingLeft()) + this.mMinGroupSpace + paddingLeft;
            layoutMenuView(cOUIBottomFloatingToolbarMenuView3, measuredWidth, i6);
            layoutMenuView(cOUIBottomFloatingToolbarMenuView4, ((cOUIBottomFloatingToolbarMenuView3.getMeasuredWidth() - cOUIBottomFloatingToolbarMenuView3.getPaddingRight()) - cOUIBottomFloatingToolbarMenuView4.getPaddingLeft()) + this.mMinGroupSpace + measuredWidth, i6);
            return;
        }
        int i7 = i4 - i2;
        layoutMenuView(cOUIBottomFloatingToolbarMenuView2, getPaddingLeft(), i7);
        layoutMenuView(cOUIBottomFloatingToolbarMenuView4, ((i3 - i) - getPaddingRight()) - getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView4), i7);
        int right = (cOUIBottomFloatingToolbarMenuView2.getRight() - cOUIBottomFloatingToolbarMenuView2.getPaddingRight()) + this.mMinGroupSpace;
        int paddingLeft2 = (cOUIBottomFloatingToolbarMenuView4.getPaddingLeft() + cOUIBottomFloatingToolbarMenuView4.getLeft()) - this.mMinGroupSpace;
        int measuredWidthWithoutPadding2 = getMeasuredWidthWithoutPadding(this);
        int paddingLeft3 = getPaddingLeft() + ((measuredWidthWithoutPadding2 - getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3)) / 2);
        int paddingLeft4 = getPaddingLeft() + ((measuredWidthWithoutPadding2 + getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3)) / 2);
        if (paddingLeft3 >= right && paddingLeft4 <= paddingLeft2) {
            right = paddingLeft3;
        } else if (paddingLeft3 >= right) {
            right = paddingLeft2 - getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3);
        }
        layoutMenuView(cOUIBottomFloatingToolbarMenuView3, right, i7);
    }

    private void onLayoutMenuViewTwoMenu(int i, int i2, int i3, int i4) {
        int i5;
        Map<Integer, COUIBottomFloatingToolbarMenuView> map;
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView;
        if (isRtl()) {
            map = this.mMenuGroupViewMap;
            i5 = this.mGroupIdOrderArray[1];
        } else {
            map = this.mMenuGroupViewMap;
            i5 = this.mGroupIdOrderArray[0];
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView2 = map.get(Integer.valueOf(i5));
        if (isRtl()) {
            cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0]));
        } else {
            cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[1]));
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView3 = cOUIBottomFloatingToolbarMenuView;
        if (this.mCenterDisplay) {
            int measuredWidthWithoutPadding = getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView2) + getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3) + this.mMinGroupSpace;
            int max = Math.max(getPaddingLeft(), ((getMeasuredWidthWithoutPadding(this) - measuredWidthWithoutPadding) / 2) + getPaddingLeft());
            int i6 = i4 - i2;
            layoutMenuView(cOUIBottomFloatingToolbarMenuView2, max, i6);
            layoutMenuView(cOUIBottomFloatingToolbarMenuView3, ((cOUIBottomFloatingToolbarMenuView2.getMeasuredWidth() - cOUIBottomFloatingToolbarMenuView2.getPaddingRight()) - cOUIBottomFloatingToolbarMenuView3.getPaddingLeft()) + this.mMinGroupSpace + max, i6);
            return;
        }
        int i7 = i4 - i2;
        layoutMenuView(cOUIBottomFloatingToolbarMenuView2, getPaddingLeft(), i7);
        layoutMenuView(cOUIBottomFloatingToolbarMenuView3, ((i3 - i) - getPaddingRight()) - getMeasuredWidthWithoutPadding(cOUIBottomFloatingToolbarMenuView3), i7);
    }

    private void onMeasureMenuViewOneMenu(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getPaddingRight() + view.getPaddingLeft() + i, Integer.MIN_VALUE), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), layoutParams.height));
    }

    private void onMeasureMenuViewThreeMenu(int i, int i2) {
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[1]));
        onMeasureMenuViewOneMenu(cOUIBottomFloatingToolbarMenuView, i - ((this.mMinGroupSpace + this.mMinGroupWidth) * 2), i2);
        onMeasureMenuViewTwoMenu(this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0])), this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[2])), (cOUIBottomFloatingToolbarMenuView.getPaddingRight() + (cOUIBottomFloatingToolbarMenuView.getPaddingLeft() + (i - cOUIBottomFloatingToolbarMenuView.getMeasuredWidth()))) - (this.mMinGroupSpace * 2), i2, false);
    }

    private void onMeasureMenuViewTwoMenu(View view, View view2, int i, int i2, boolean z) {
        View view3;
        onMeasureMenuViewOneMenu(view, i, i2);
        onMeasureMenuViewOneMenu(view2, i, i2);
        int i3 = i / 2;
        int min = Math.min((view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight(), (view2.getMeasuredWidth() - view2.getPaddingLeft()) - view2.getPaddingRight());
        if (min <= i3) {
            if (min == (view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight()) {
                view3 = view;
            } else {
                view3 = view2;
            }
            if (view3 == view) {
                view = view2;
            }
            if ((view.getMeasuredWidth() - view.getPaddingLeft()) - view.getPaddingRight() > i3) {
                if (z) {
                    i3 = i - min;
                }
                onMeasureMenuViewOneMenu(view, i3, i2);
                return;
            }
            return;
        }
        onMeasureMenuViewOneMenu(view, i3, i2);
        onMeasureMenuViewOneMenu(view2, i3, i2);
    }

    private void removeMenuGroup(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView, boolean z) {
        if (z) {
            startMenuViewTransition(cOUIBottomFloatingToolbarMenuView);
        }
    }

    /* access modifiers changed from: private */
    public void requestUpdateVisibleMenuList() {
        this.mVisibleMenuList.clear();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof COUIBottomFloatingToolbarMenuView) {
                this.mVisibleMenuList.add((COUIBottomFloatingToolbarMenuView) childAt);
            }
        }
    }

    private void requestUpdateVisibleMenuListInNextLayout() {
        this.mRequestUpdateVisibleList = true;
    }

    private void runMenuHorizontalAnim(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = cOUIBottomFloatingToolbarMenuView.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.executeLayoutAnimRunnable();
        }
    }

    private void runMenuScaleAnim(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = cOUIBottomFloatingToolbarMenuView.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.executeAttachAnimRunnable();
        }
    }

    private void setItemListInternal(List<COUIBottomFloatingToolbarItem> list) {
        Map<Integer, List<COUIBottomFloatingToolbarItem>> handleExtremeScene = handleExtremeScene(list);
        removeAllViews();
        this.mGroupInfoMap.clear();
        this.mMenuGroupViewMap.clear();
        this.mDoAnimation = false;
        for (Map.Entry<Integer, List<COUIBottomFloatingToolbarItem>> entry : handleExtremeScene.entrySet()) {
            COUIBottomFloatingToolbarMenuView createMenuView = createMenuView(entry.getValue());
            addView(createMenuView);
            this.mMenuGroupViewMap.put(entry.getKey(), createMenuView);
            this.mGroupInfoMap.put(entry.getKey(), createGroupInfo(entry.getKey().intValue()));
        }
        this.mGroupIdOrderArray = getKeyArray(this.mGroupInfoMap);
        this.mGroupCount = this.mGroupInfoMap.size();
    }

    private void startMenuViewTransition(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        if (!this.mTransitioningViews.contains(cOUIBottomFloatingToolbarMenuView)) {
            this.mTransitioningViews.add(cOUIBottomFloatingToolbarMenuView);
            startViewTransition(cOUIBottomFloatingToolbarMenuView);
        }
    }

    private void updatePath() {
        this.mBackgroundPath.reset();
        if (this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1) {
            OplusPathAdapter pathAdapter = this.mBackgroundSmoothRoundCornerHelper.getPathAdapter();
            RectF rectF = this.mRect;
            float f = this.mRadius;
            pathAdapter.addSmoothRoundRect(rectF, f, f, Path.Direction.CCW);
            return;
        }
        Path path = this.mBackgroundPath;
        RectF rectF2 = this.mRect;
        float f2 = this.mRadius;
        path.addRoundRect(rectF2, f2, f2, Path.Direction.CCW);
    }

    private void updatePathAndDrawDropShadow(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView, Canvas canvas) {
        float x = cOUIBottomFloatingToolbarMenuView.getX();
        float y = cOUIBottomFloatingToolbarMenuView.getY();
        float f = cOUIBottomFloatingToolbarMenuView.getBounds().right - cOUIBottomFloatingToolbarMenuView.getBounds().left;
        float f2 = cOUIBottomFloatingToolbarMenuView.getBounds().bottom - cOUIBottomFloatingToolbarMenuView.getBounds().top;
        this.mRect.left = (((1.0f - cOUIBottomFloatingToolbarMenuView.getScaleX()) * f) / 2.0f) + cOUIBottomFloatingToolbarMenuView.getBounds().left + x;
        this.mRect.right = (cOUIBottomFloatingToolbarMenuView.getBounds().right - (((1.0f - cOUIBottomFloatingToolbarMenuView.getScaleX()) * f) / 2.0f)) + x;
        this.mRect.top = (((1.0f - cOUIBottomFloatingToolbarMenuView.getScaleY()) * f2) / 2.0f) + cOUIBottomFloatingToolbarMenuView.getBounds().top + y;
        this.mRect.bottom = (cOUIBottomFloatingToolbarMenuView.getBounds().bottom - (((1.0f - cOUIBottomFloatingToolbarMenuView.getScaleY()) * f2) / 2.0f)) + y;
        RectF rectF = this.mRect;
        this.mRadius = (rectF.bottom - rectF.top) / 2.0f;
        this.mDropShadowPaint.setStrokeWidth(cOUIBottomFloatingToolbarMenuView.getScaleX() * 20.0f);
        updatePath();
        drawDropShadow(canvas);
    }

    public void animationRollback() {
        COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction = this.mCurAnimAction;
        if (cOUIBottomFloatingToolbarAction != null) {
            this.mIsRollback = !this.mIsRollback;
            cOUIBottomFloatingToolbarAction.changeActionDataStatus();
            executeAction(this.mCurAnimAction);
            requestUpdateVisibleMenuListInNextLayout();
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            updatePathAndDrawDropShadow(entry.getValue(), canvas);
        }
        Iterator<COUIBottomFloatingToolbarMenuView> it = this.mTransitioningViews.iterator();
        while (it.hasNext()) {
            updatePathAndDrawDropShadow(it.next(), canvas);
        }
    }

    public void endMenuViewTransition(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        this.mTransitioningViews.remove(cOUIBottomFloatingToolbarMenuView);
        endViewTransition(cOUIBottomFloatingToolbarMenuView);
    }

    public void executeAction(COUIBottomFloatingToolbarAction cOUIBottomFloatingToolbarAction) {
        if (this.mAnimationCounter.isAnimationEnd() || this.mCurAnimAction == cOUIBottomFloatingToolbarAction) {
            if (this.mCurAnimAction != cOUIBottomFloatingToolbarAction) {
                this.mIsRollback = false;
            }
            checkActionData(cOUIBottomFloatingToolbarAction);
            handleAction();
        }
    }

    public ArrayList<View> getAllItemViews() {
        ArrayList<View> arrayList = new ArrayList<>();
        for (int i : this.mGroupIdOrderArray) {
            arrayList.addAll(this.mMenuGroupViewMap.get(Integer.valueOf(i)).getItemViewList());
        }
        return arrayList;
    }

    @NonNull
    public final InternalActionAnimationCounter getAnimationCounter() {
        return this.mAnimationCounter;
    }

    public int getGroupAlignStyle() {
        return this.mCenterDisplay ? 1 : 0;
    }

    public List<COUIBottomFloatingToolbarItem> getInVisibleItemsByGroupId(int i) {
        int[] iArr = this.mGroupIdOrderArray;
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (iArr[i2] == i) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            return new ArrayList();
        }
        COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView = this.mMenuGroupViewMap.get(Integer.valueOf(i));
        List<COUIBottomFloatingToolbarItem> itemBenList = cOUIBottomFloatingToolbarMenuView.getItemBenList();
        return itemBenList.subList(cOUIBottomFloatingToolbarMenuView.getVisibleViewsSize(), itemBenList.size());
    }

    public COUIBottomFloatingToolbarItemView getItemMoreView(int i) {
        int[] iArr = this.mGroupIdOrderArray;
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (iArr[i2] == i) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (z) {
            return (COUIBottomFloatingToolbarItemView) this.mMenuGroupViewMap.get(Integer.valueOf(i)).findViewById(R$id.floating_toolbar_group_more);
        }
        return null;
    }

    public List<COUIBottomFloatingToolbarItem> getItemsByGroupId(int i) {
        int[] iArr = this.mGroupIdOrderArray;
        int length = iArr.length;
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            } else if (iArr[i2] == i) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (z) {
            return this.mMenuGroupViewMap.get(Integer.valueOf(i)).getItemBenList();
        }
        return new ArrayList();
    }

    @SuppressLint({"RestrictedApi"})
    public final void inflateMenu(int i) {
        String str;
        this.mMenu.clear();
        getMenuInflater().inflate(i, this.mMenu);
        if (!this.mMenu.getNonActionItems().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            COUIBottomFloatingToolbarItem.Builder builder = new COUIBottomFloatingToolbarItem.Builder();
            Iterator<MenuItemImpl> it = this.mMenu.getNonActionItems().iterator();
            while (it.hasNext()) {
                MenuItemImpl next = it.next();
                COUIBottomFloatingToolbarItem.Builder groupId = builder.reset().setId(next.getItemId()).setDescription(next.getContentDescription()).setGroupId(next.getGroupId());
                if (next.getTitle() == null) {
                    str = "";
                } else {
                    str = next.getTitle().toString();
                }
                groupId.setTitle(str).setIcon(next.getIcon()).setEnabled(next.isEnabled());
                arrayList.add(builder.build());
            }
            setItemList(arrayList);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            COUIBottomFloatingToolbarMenuView value = entry.getValue();
            MenuViewAnimatorImpl menuViewAnimatorImpl = value.mMenuViewAnimatorImpl;
            if (menuViewAnimatorImpl != null) {
                menuViewAnimatorImpl.cancelHorizontalAnim();
                value.mMenuViewAnimatorImpl.cancelScaleAnim();
            }
            ItemViewAnimatorImpl itemViewAnimatorImpl = value.mItemViewAnimatorImpl;
            if (itemViewAnimatorImpl != null) {
                itemViewAnimatorImpl.cancelTransitionAnim();
                value.mItemViewAnimatorImpl.cancelGapScaleAnim();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Iterator<Map.Entry<Integer, COUIBottomFloatingToolbarMenuView>> it = this.mMenuGroupViewMap.entrySet().iterator();
        while (true) {
            boolean z2 = false;
            if (!it.hasNext()) {
                break;
            }
            COUIBottomFloatingToolbarMenuView value = it.next().getValue();
            if (this.mOldWidth == getMeasuredWidth()) {
                z2 = true;
            }
            value.setScreenSwitch(z2);
        }
        this.mOldWidth = getMeasuredWidth();
        int i5 = this.mGroupCount;
        if (i5 != 0) {
            if (i5 == 1) {
                onLayoutMenuViewOneMenu(i, i2, i3, i4);
            } else if (i5 == 2) {
                onLayoutMenuViewTwoMenu(i, i2, i3, i4);
            } else if (i5 == 3) {
                onLayoutMenuViewThreeMenu(i, i2, i3, i4);
            } else {
                throw new RuntimeException();
            }
        }
        if (!this.mDoAnimation || this.mRequestUpdateVisibleList) {
            this.mRequestUpdateVisibleList = false;
            requestUpdateVisibleMenuList();
        }
        if (this.mAnimationCounter.isPendingAnimEnd()) {
            executeMenuAnim();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (1073741824 != View.MeasureSpec.getMode(i2)) {
            size2 = getPaddingBottom() + getPaddingTop() + this.mMinHeight;
        } else {
            int i3 = this.mMinHeight;
            if (size2 < i3) {
                size2 = i3;
            }
        }
        setMeasuredDimension(size, size2);
        changePadding();
        int max = Math.max(0, (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        int i4 = this.mGroupCount;
        if (i4 == 0) {
            return;
        }
        if (i4 == 1) {
            onMeasureMenuViewOneMenu(this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0])), max, i2);
        } else if (i4 == 2) {
            onMeasureMenuViewTwoMenu(this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[0])), this.mMenuGroupViewMap.get(Integer.valueOf(this.mGroupIdOrderArray[1])), max - this.mMinGroupSpace, i2, true);
        } else if (i4 == 3) {
            onMeasureMenuViewThreeMenu(max, i2);
        } else {
            throw new RuntimeException();
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof IBottomFloatingToolbarMenuViewAnimator) {
            ((IBottomFloatingToolbarMenuViewAnimator) view).updateAttachState(true, this.mDoAnimation);
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof IBottomFloatingToolbarMenuViewAnimator) {
            IBottomFloatingToolbarMenuViewAnimator iBottomFloatingToolbarMenuViewAnimator = (IBottomFloatingToolbarMenuViewAnimator) view;
            iBottomFloatingToolbarMenuViewAnimator.unbindController();
            iBottomFloatingToolbarMenuViewAnimator.updateAttachState(false, this.mDoAnimation);
        }
    }

    public void registerItemClick(ItemClickCallback itemClickCallback) {
        this.mClickCallBack = itemClickCallback;
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().registerItemClick(itemClickCallback);
        }
    }

    public void setBackgroundBlurEffect(RenderEffect renderEffect) {
        this.mBlurEffect = renderEffect;
        if (this.mSdkCheck) {
            if (!this.mToolbarBackgroundBlur) {
                renderEffect = null;
            }
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffect, this);
        }
    }

    public void setGroupAlignStyle(int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.mCenterDisplay = z;
    }

    public void setItemList(List<COUIBottomFloatingToolbarItem> list) {
        if (!checkListNotNull(list) || !checkListElementsNotNull(list)) {
            COUILog.e(TAG, "Error! Item list must not be empty or null!");
        } else {
            setItemListInternal(new ArrayList(list));
        }
    }

    public final void setToolbarBackgroundBlur(boolean z) {
        setToolbarBackgroundBlur(z, UIUtil.ANIM_LEVEL_SUPPORT_BLUR_MIN);
    }

    public boolean shouldMenuViewAlignCenter(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        if (this.mCenterDisplay) {
            return false;
        }
        if ((this.mVisibleMenuList.size() == 1 && this.mVisibleMenuList.get(0) == cOUIBottomFloatingToolbarMenuView) || (this.mVisibleMenuList.size() == 3 && this.mVisibleMenuList.get(1) == cOUIBottomFloatingToolbarMenuView)) {
            return true;
        }
        return false;
    }

    public boolean shouldMenuViewAlignLeft(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        boolean z;
        boolean z2 = false;
        if (this.mCenterDisplay) {
            return false;
        }
        if (this.mVisibleMenuList.size() <= 1 || this.mVisibleMenuList.get(0) != cOUIBottomFloatingToolbarMenuView) {
            z = false;
        } else {
            z = true;
        }
        if (!isRtl()) {
            return z;
        }
        if (this.mVisibleMenuList.size() > 1 && q93.a(this.mVisibleMenuList, 1) == cOUIBottomFloatingToolbarMenuView) {
            z2 = true;
        }
        return z2;
    }

    public boolean shouldMenuViewAlignRight(COUIBottomFloatingToolbarMenuView cOUIBottomFloatingToolbarMenuView) {
        boolean z;
        boolean z2 = false;
        if (this.mCenterDisplay) {
            return false;
        }
        if (this.mVisibleMenuList.size() <= 1 || q93.a(this.mVisibleMenuList, 1) != cOUIBottomFloatingToolbarMenuView) {
            z = false;
        } else {
            z = true;
        }
        if (!isRtl()) {
            return z;
        }
        if (this.mVisibleMenuList.size() > 1 && this.mVisibleMenuList.get(0) == cOUIBottomFloatingToolbarMenuView) {
            z2 = true;
        }
        return z2;
    }

    public void unRegisterItemClick() {
        this.mClickCallBack = null;
        for (Map.Entry<Integer, COUIBottomFloatingToolbarMenuView> entry : this.mMenuGroupViewMap.entrySet()) {
            entry.getValue().unRegisterItemClick();
        }
    }

    public COUIBottomFloatingToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiFloatingToolbarStyle);
    }

    private void setToolbarBackgroundBlur(boolean z, AnimLevel animLevel) {
        if (!UIUtil.confirmLevelAnim(animLevel) || !isMaterialBlurEnabled()) {
            COUILog.e(TAG, "do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
            this.mToolbarBackgroundBlur = false;
        } else {
            this.mToolbarBackgroundBlur = z;
        }
        if (this.mSdkCheck) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(this.mToolbarBackgroundBlur ? this.mBlurEffect : null, this);
            requestLayout();
        }
    }

    public COUIBottomFloatingToolbar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    @SuppressLint({"RestrictedApi"})
    public COUIBottomFloatingToolbar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mVisibleMenuList = new ArrayList<>();
        this.mAnimationCounter = new InternalActionAnimationCounter();
        this.mShadowRadius = 26.0f;
        this.mShadowDx = 0.0f;
        this.mShadowDy = 9.0f;
        this.mShadowColor = Color.argb(27, 0, 0, 0);
        this.mDropShadowPaint = new Paint();
        this.mDropShadowWidth = 20.0f;
        this.mBackgroundPath = new Path();
        this.mRect = new RectF();
        this.mGroupInfoMap = new TreeMap();
        this.mMenuGroupViewMap = new TreeMap();
        this.mInsertGroupList = new ArrayList();
        this.mRemoveGroupId = -1;
        this.mInsertItemsMap = new LinkedHashMap();
        this.mRemoveItemsList = new ArrayList();
        this.mContentReplaceItemsList = new ArrayList();
        this.mTransitioningViews = new ArrayList<>();
        this.mOldWidth = 0;
        this.mRadius = 0.0f;
        this.mMenuViewPadding = 0;
        this.mRequestUpdateVisibleList = false;
        this.mSdkCheck = check(33, 34);
        this.mContext = context;
        this.mMenu = new MenuBuilder(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIFloatingToolbar, i, i2);
        this.mToolbarBackgroundBlur = false;
        this.mMinGroupSpace = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_min_group_space);
        this.mMinHeight = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_min_height);
        this.mMinGroupWidth = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_item_min_width);
        this.mMenuViewPadding = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_menu_view_padding);
        int i3 = R$styleable.COUIFloatingToolbar_couiFloatingToolbarMenu;
        if (obtainStyledAttributes.hasValue(i3)) {
            inflateMenu(obtainStyledAttributes.getResourceId(i3, 0));
        }
        obtainStyledAttributes.recycle();
        setToolbarBackgroundBlur(this.mToolbarBackgroundBlur);
        initShadowLayerPaint();
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
        setClipToOutline(false);
    }

    @Override // android.view.ViewGroup
    public void measureChildren(int i, int i2) {
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i, int i2) {
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
    }
}
