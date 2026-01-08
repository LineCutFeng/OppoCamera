package com.coui.appcompat.bottomfloatingtoolbar;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbar;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.l73;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$drawable;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class COUIBottomFloatingToolbarMenuView extends ViewGroup implements IBottomFloatingToolbarMenuViewAnimator, IBottomFloatingToolbarItemViewAnimator {
    private static final int MAX_ITEM = 7;
    private static final String TAG = "COUIBottomFloatingToolbarMenuView";
    private final RectF mBackgroundBounds;
    private final Path mBackgroundPath;
    private final Rect mBackgroundRect;
    private final COUIBottomFloatingToolbar.SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    final ArrayList<View> mChildList;
    private COUIBottomFloatingToolbar.ItemClickCallback mClickCallBack;
    private final View.OnClickListener mClickListener;
    private List<COUIBottomFloatingToolbarItem> mContentReplaceItemsList;
    private Context mContext;
    boolean mDoAnimation;
    boolean mDoItemAnimation;
    protected int mGroupId;
    private final ArrayList<View> mIncomingItemList;
    private Map<COUIBottomFloatingToolbarItem, Integer> mInsertItemsMap;
    private List<COUIBottomFloatingToolbarItem> mItemBeanList;
    private List<BottomFloatingToolbarItemInfo> mItemInfoList;
    private final ArrayList<View> mItemRemoving;
    protected ItemViewAnimatorImpl mItemViewAnimatorImpl;
    private ArrayList<View> mItemViewList;
    int mItemViewSpace;
    final ArrayList<View> mLastChild;
    boolean mLayoutAnim;
    final ArrayList<View> mMeasuredChild;
    protected MenuViewAnimatorImpl mMenuViewAnimatorImpl;
    private String mMoreOptionsDescription;
    private int mOldWidth;
    COUIBottomFloatingToolbarItemView mOverflowItem;
    boolean mPendingRollback;
    private float mRadius;
    private List<COUIBottomFloatingToolbarItem> mRemoveItemsList;
    private boolean mScreenSwitch;
    private ArrayList<View> mTransitioningViews;

    public COUIBottomFloatingToolbarMenuView(Context context) {
        this(context, null);
    }

    private void changeBackground() {
        setBackgroundColor(COUIContextUtil.getAttrColor(this.mContext, R$attr.couiColorBar));
    }

    private boolean checkItemExist(int i) {
        for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : this.mItemBeanList) {
            if (cOUIBottomFloatingToolbarItem.getId() == i) {
                return true;
            }
        }
        return false;
    }

    private BottomFloatingToolbarItemInfo createItemInfo(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem) {
        BottomFloatingToolbarItemInfo bottomFloatingToolbarItemInfo = new BottomFloatingToolbarItemInfo();
        bottomFloatingToolbarItemInfo.setGroupId(cOUIBottomFloatingToolbarItem.getGroupId());
        bottomFloatingToolbarItemInfo.setItemId(cOUIBottomFloatingToolbarItem.getId());
        bottomFloatingToolbarItemInfo.setTitle(cOUIBottomFloatingToolbarItem.getTitle());
        bottomFloatingToolbarItemInfo.setRedDot(cOUIBottomFloatingToolbarItem.isShowRedDot());
        return bottomFloatingToolbarItemInfo;
    }

    private View createItemView(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem) {
        if (cOUIBottomFloatingToolbarItem.getView() != null) {
            return cOUIBottomFloatingToolbarItem.getView();
        }
        COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView = new COUIBottomFloatingToolbarItemView(this.mContext);
        cOUIBottomFloatingToolbarItemView.setOnClickListener(this.mClickListener);
        cOUIBottomFloatingToolbarItemView.apply(cOUIBottomFloatingToolbarItem);
        return cOUIBottomFloatingToolbarItemView;
    }

    private void createOverflowItem() {
        this.mOverflowItem = new COUIBottomFloatingToolbarItemView(this.mContext);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_item_height);
        this.mOverflowItem.setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        this.mOverflowItem.setId(R$id.floating_toolbar_group_more);
        this.mOverflowItem.setIcon(AppCompatResources.getDrawable(this.mContext, R$drawable.coui_floating_toolbar_more));
        this.mOverflowItem.setTitle(this.mMoreOptionsDescription);
        this.mOverflowItem.setOnClickListener(this.mClickListener);
    }

    private void ensureMenuViewAnimatorImpl() {
        if (this.mMenuViewAnimatorImpl == null) {
            this.mMenuViewAnimatorImpl = new MenuViewAnimatorImpl(this);
        }
    }

    private boolean isIdle() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl == null || itemViewAnimatorImpl.getCurState() == 0) {
            return true;
        }
        return false;
    }

    private boolean isPending() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl == null || itemViewAnimatorImpl.getCurState() != 1) {
            return false;
        }
        return true;
    }

    private boolean isPendingOrRunningWithHorizontal() {
        if (!this.mMenuViewAnimatorImpl.getNotHorizontalAnim() || (!isPending() && !isRunning())) {
            return false;
        }
        return true;
    }

    private boolean isPendingWithHorizontal() {
        if (this.mMenuViewAnimatorImpl.getNotHorizontalAnim() || !isPending()) {
            return false;
        }
        return true;
    }

    private boolean isRunning() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl == null || itemViewAnimatorImpl.getCurState() != 2) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        COUIBottomFloatingToolbar.ItemClickCallback itemClickCallback;
        if ((view instanceof COUIBottomFloatingToolbarItemView) && (itemClickCallback = this.mClickCallBack) != null) {
            itemClickCallback.onItemViewClick((COUIBottomFloatingToolbarItemView) view);
        }
    }

    private int layoutChildHorizontally(View view, int i, int i2, float f) {
        int max = Math.max(getPaddingTop(), ((i2 - view.getMeasuredHeight()) / 2) + getPaddingTop());
        view.layout(i, max, view.getMeasuredWidth() + i, view.getMeasuredHeight() + max);
        return (int) (((float) (view.getMeasuredWidth() + i)) + f);
    }

    private void onLayoutMenuItems(int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int i6 = 1;
        if (isRtl()) {
            i5 = this.mMeasuredChild.size() - 1;
        } else {
            i5 = 0;
        }
        if (isRtl()) {
            i6 = -1;
        }
        float f = (float) this.mItemViewSpace;
        while (i5 >= 0 && i5 < this.mMeasuredChild.size()) {
            paddingLeft = layoutChildHorizontally(this.mMeasuredChild.get(i5), paddingLeft, ((i4 - i2) - getPaddingTop()) - getPaddingBottom(), f);
            i5 += i6;
        }
    }

    private void startMenuItemViewTransition(View view) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        if (!this.mTransitioningViews.contains(view)) {
            this.mTransitioningViews.add(view);
            startViewTransition(view);
        }
    }

    private void updateAndDrawBackgroundRect() {
        View view;
        View view2;
        Object obj;
        this.mBackgroundBounds.setEmpty();
        List<View> animatingViews = getAnimatingViews();
        int i = 0;
        if (isRtl()) {
            view = getChildAt(getChildCount() - 1);
        } else {
            view = getChildAt(0);
        }
        if (isRtl()) {
            view2 = getChildAt(0);
        } else {
            view2 = getChildAt(getChildCount() - 1);
        }
        if (!animatingViews.isEmpty()) {
            if (isRtl()) {
                obj = l73.a(animatingViews, -1);
            } else {
                obj = animatingViews.get(0);
            }
            view = (View) obj;
            if (!isRtl()) {
                i = animatingViews.size() - 1;
            }
            view2 = animatingViews.get(i);
        }
        if (view != null) {
            this.mBackgroundBounds.top = (float) getPaddingTop();
            this.mBackgroundBounds.bottom = (float) (getHeight() - getPaddingBottom());
            this.mBackgroundBounds.left = view.getX() + ((Math.max(0.0f, 1.0f - view.getScaleX()) * ((float) view.getMeasuredWidth())) / 2.0f);
            float scaleX = ((1.0f - view2.getScaleX()) * ((float) view2.getMeasuredWidth())) / 2.0f;
            if (view2.getScaleX() <= 0.0f) {
                this.mBackgroundBounds.right = view2.getX() + scaleX;
            } else {
                this.mBackgroundBounds.right = (view2.getX() + ((float) view2.getMeasuredWidth())) - scaleX;
            }
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup instanceof COUIBottomFloatingToolbar) {
                if ((isPendingOrRunningWithHorizontal() || isPendingWithHorizontal()) && ((COUIBottomFloatingToolbar) viewGroup).shouldMenuViewAlignRight(this)) {
                    this.mMenuViewAnimatorImpl.getDrawingBounds().right = (float) (viewGroup.getWidth() - viewGroup.getPaddingRight());
                    this.mMenuViewAnimatorImpl.getDrawingBounds().left = this.mMenuViewAnimatorImpl.getDrawingBounds().right - this.mBackgroundBounds.right;
                    setX(this.mMenuViewAnimatorImpl.getDrawingBounds().left);
                }
                if ((isPendingOrRunningWithHorizontal() || isPendingWithHorizontal()) && ((COUIBottomFloatingToolbar) viewGroup).shouldMenuViewAlignCenter(this)) {
                    this.mMenuViewAnimatorImpl.getDrawingBounds().left = ((((float) viewGroup.getWidth()) / 2.0f) - (this.mBackgroundBounds.width() / 2.0f)) - this.mBackgroundBounds.left;
                    this.mMenuViewAnimatorImpl.getDrawingBounds().right = this.mMenuViewAnimatorImpl.getRealBounds().width() + this.mMenuViewAnimatorImpl.getDrawingBounds().left;
                    setX(this.mMenuViewAnimatorImpl.getDrawingBounds().left);
                }
                if ((isPendingOrRunningWithHorizontal() || isPendingWithHorizontal()) && ((COUIBottomFloatingToolbar) viewGroup).shouldMenuViewAlignLeft(this)) {
                    this.mMenuViewAnimatorImpl.getDrawingBounds().left = ((float) viewGroup.getPaddingLeft()) - this.mBackgroundBounds.left;
                    this.mMenuViewAnimatorImpl.getDrawingBounds().right = this.mBackgroundBounds.width() + this.mMenuViewAnimatorImpl.getDrawingBounds().left;
                    setX(this.mMenuViewAnimatorImpl.getDrawingBounds().left);
                }
            }
        }
    }

    private void updateSmoothRoundPath() {
        this.mRadius = ((float) getHeight()) / 2.0f;
        this.mBackgroundPath.reset();
        if (this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1) {
            OplusPathAdapter pathAdapter = this.mBackgroundSmoothRoundCornerHelper.getPathAdapter();
            RectF rectF = this.mBackgroundBounds;
            float f = this.mRadius;
            pathAdapter.addSmoothRoundRect(rectF, f, f, Path.Direction.CCW);
        } else {
            Path path = this.mBackgroundPath;
            RectF rectF2 = this.mBackgroundBounds;
            float f2 = this.mRadius;
            path.addRoundRect(rectF2, f2, f2, Path.Direction.CCW);
        }
        invalidateOutline();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void animationRollBack() {
        ensureItemViewAnimatorImpl();
        this.mItemViewAnimatorImpl.animationRollBack();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void bindController() {
        ensureMenuViewAnimatorImpl();
    }

    public boolean checkContentReplaceItemsData(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem) {
        if (!checkItemExist(cOUIBottomFloatingToolbarItem.getId())) {
            return false;
        }
        this.mContentReplaceItemsList.add(cOUIBottomFloatingToolbarItem);
        return true;
    }

    public boolean checkInsertItemsData(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem, int i) {
        if (cOUIBottomFloatingToolbarItem.getGroupId() != this.mGroupId || checkItemExist(cOUIBottomFloatingToolbarItem.getId()) || i < 0) {
            return false;
        }
        this.mInsertItemsMap.put(cOUIBottomFloatingToolbarItem, Integer.valueOf(i));
        return true;
    }

    public boolean checkRemoveItemsData(COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem) {
        if (this.mItemBeanList.size() <= 1 || !checkItemExist(cOUIBottomFloatingToolbarItem.getId())) {
            return false;
        }
        this.mRemoveItemsList.add(cOUIBottomFloatingToolbarItem);
        return true;
    }

    public void clearContentReplaceItemsData() {
        this.mContentReplaceItemsList.clear();
    }

    public void clearInsertItemsData() {
        this.mInsertItemsMap.clear();
    }

    public void clearRemoveItemsData() {
        this.mRemoveItemsList.clear();
    }

    public void endMenuItemViewTransition(View view) {
        if (this.mTransitioningViews == null) {
            this.mTransitioningViews = new ArrayList<>();
        }
        this.mTransitioningViews.remove(view);
        endViewTransition(view);
    }

    public void ensureItemViewAnimatorImpl() {
        if (this.mItemViewAnimatorImpl == null) {
            this.mItemViewAnimatorImpl = new ItemViewAnimatorImpl(this);
        }
    }

    public int findIndexById(int i) {
        for (int i2 = 0; i2 < this.mItemBeanList.size(); i2++) {
            if (this.mItemBeanList.get(i2).getId() == i) {
                return i2;
            }
        }
        return 0;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public List<View> getAnimatingViews() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl == null) {
            return this.mChildList;
        }
        List<View> animatingViews = itemViewAnimatorImpl.getAnimatingViews();
        if (animatingViews.isEmpty()) {
            return this.mChildList;
        }
        return animatingViews;
    }

    public RectF getBounds() {
        return this.mBackgroundBounds;
    }

    public List<COUIBottomFloatingToolbarItem> getItemBenList() {
        return this.mItemBeanList;
    }

    public List<View> getItemViewList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mMeasuredChild);
        arrayList.addAll(this.mItemRemoving);
        return arrayList;
    }

    public int getVisibleViewsSize() {
        if (this.mChildList.contains(this.mOverflowItem)) {
            return this.mChildList.size() - 1;
        }
        return this.mChildList.size();
    }

    public void handleAnimation(boolean z) {
        this.mDoAnimation = z;
    }

    public void handleContentReplaceAction() {
        if (!this.mContentReplaceItemsList.isEmpty()) {
            for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : this.mContentReplaceItemsList) {
                int id = cOUIBottomFloatingToolbarItem.getId();
                for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem2 : this.mItemBeanList) {
                    if (id == cOUIBottomFloatingToolbarItem2.getId()) {
                        cOUIBottomFloatingToolbarItem2.setIcon(cOUIBottomFloatingToolbarItem.getIcon());
                        cOUIBottomFloatingToolbarItem2.setTitle(cOUIBottomFloatingToolbarItem.getTitle());
                    }
                }
                for (BottomFloatingToolbarItemInfo bottomFloatingToolbarItemInfo : this.mItemInfoList) {
                    if (id == bottomFloatingToolbarItemInfo.getItemId()) {
                        bottomFloatingToolbarItemInfo.setTitle(cOUIBottomFloatingToolbarItem.getTitle());
                    }
                }
                Iterator<View> it = this.mItemViewList.iterator();
                while (it.hasNext()) {
                    View next = it.next();
                    if (id == next.getId() && (next instanceof COUIBottomFloatingToolbarItemView)) {
                        COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView = (COUIBottomFloatingToolbarItemView) next;
                        cOUIBottomFloatingToolbarItemView.setIcon(cOUIBottomFloatingToolbarItem.getIcon());
                        cOUIBottomFloatingToolbarItemView.setTitle(cOUIBottomFloatingToolbarItem.getTitle());
                    }
                }
            }
        }
    }

    public void handleInsertItemsAction() {
        View view;
        ArrayList<View> arrayList;
        if (!this.mInsertItemsMap.isEmpty()) {
            for (Map.Entry<COUIBottomFloatingToolbarItem, Integer> entry : this.mInsertItemsMap.entrySet()) {
                COUIBottomFloatingToolbarItem key = entry.getKey();
                int intValue = entry.getValue().intValue();
                if (intValue >= this.mItemBeanList.size()) {
                    intValue = this.mItemBeanList.size();
                }
                this.mItemBeanList.add(intValue, key);
                this.mItemInfoList.add(intValue, createItemInfo(key));
                if (this.mDoAnimation && (arrayList = this.mTransitioningViews) != null) {
                    Iterator<View> it = arrayList.iterator();
                    while (it.hasNext()) {
                        view = it.next();
                        if (key.getId() == view.getId()) {
                            break;
                        }
                    }
                }
                view = null;
                if (view != null) {
                    ArrayList<View> arrayList2 = this.mTransitioningViews;
                    if (arrayList2 != null && arrayList2.contains(view)) {
                        endMenuItemViewTransition(view);
                        this.mItemViewList.add(intValue, view);
                    }
                } else {
                    this.mItemViewList.add(intValue, createItemView(key));
                }
            }
            setItemList(this.mItemViewList);
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void handleOverflowItem(COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView, boolean z) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.handleOverflowItem(cOUIBottomFloatingToolbarItemView, z);
        }
    }

    public void handleRemoveItemsAction() {
        if (!this.mRemoveItemsList.isEmpty()) {
            for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : this.mRemoveItemsList) {
                int id = cOUIBottomFloatingToolbarItem.getId();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= this.mItemBeanList.size()) {
                        break;
                    } else if (id == this.mItemBeanList.get(i2).getId()) {
                        this.mItemBeanList.remove(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= this.mItemInfoList.size()) {
                        break;
                    } else if (id == this.mItemInfoList.get(i3).getItemId()) {
                        this.mItemInfoList.remove(i3);
                        break;
                    } else {
                        i3++;
                    }
                }
                while (true) {
                    if (i >= this.mItemViewList.size()) {
                        break;
                    } else if (id == this.mItemViewList.get(i).getId()) {
                        this.mItemViewList.remove(i);
                        break;
                    } else {
                        i++;
                    }
                }
            }
            setItemList(this.mItemViewList);
        }
    }

    public boolean isRtl() {
        if (ViewCompat.getLayoutDirection(this) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public boolean isRunningAnimation() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            return itemViewAnimatorImpl.isRunningAnimation();
        }
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.cancelItemAnim();
        }
        MenuViewAnimatorImpl menuViewAnimatorImpl = this.mMenuViewAnimatorImpl;
        if (menuViewAnimatorImpl != null) {
            menuViewAnimatorImpl.cancelMenuAnim();
        }
        this.mLayoutAnim = false;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        updateAllAnimatingViews();
        updateAndDrawBackgroundRect();
        updateSmoothRoundPath();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if (r5.mChildList.isEmpty() == false) goto L_0x0037;
     */
    @Override // android.view.ViewGroup, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        /*
        // Method dump skipped, instructions count: 446
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbarMenuView.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view;
        int i3;
        for (int size = this.mTransitioningViews.size() - 1; size >= 0; size--) {
            endMenuItemViewTransition(this.mTransitioningViews.get(size));
        }
        int size2 = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        this.mMeasuredChild.clear();
        this.mItemRemoving.clear();
        measureChild(this.mOverflowItem, i, i2);
        int measuredWidth = this.mOverflowItem.getMeasuredWidth();
        int size3 = this.mIncomingItemList.size() - 1;
        while (true) {
            if (size3 < 0) {
                view = null;
                break;
            }
            view = this.mIncomingItemList.get(size3);
            if (view.getVisibility() != 8) {
                break;
            }
            size3--;
        }
        boolean z = false;
        int i4 = 0;
        for (int i5 = 0; i5 < this.mIncomingItemList.size(); i5++) {
            View view2 = this.mIncomingItemList.get(i5);
            if (this.mMeasuredChild.isEmpty()) {
                i3 = 0;
            } else {
                i3 = this.mItemViewSpace;
            }
            if (view2.getVisibility() != 8) {
                boolean z2 = view2 instanceof COUIBottomFloatingToolbarItemView;
                if (!z2) {
                    this.mMeasuredChild.clear();
                    this.mItemRemoving.clear();
                }
                if (!z) {
                    if (view2.getLayoutParams() == null) {
                        view2.setLayoutParams(generateDefaultLayoutParams());
                    }
                    measureChild(view2, i, i2);
                    i4 = Math.max(i4, view2.getMeasuredHeight());
                    if (view2 != view && view2.getMeasuredWidth() + this.mItemViewSpace + i3 + measuredWidth <= size2 && this.mMeasuredChild.size() < 6) {
                        size2 -= view2.getMeasuredWidth() + i3;
                        this.mMeasuredChild.add(view2);
                        endMenuItemViewTransition(view2);
                    } else if (view2 != view || view2.getMeasuredWidth() + i3 > size2) {
                        measureChild(this.mOverflowItem, i, i2);
                        size2 -= this.mOverflowItem.getMeasuredWidth() + i3;
                        this.mMeasuredChild.add(this.mOverflowItem);
                        this.mItemRemoving.add(view2);
                        z = true;
                    } else {
                        size2 -= view2.getMeasuredWidth() + i3;
                        this.mMeasuredChild.add(view2);
                        endMenuItemViewTransition(view2);
                    }
                    if (!z2) {
                        break;
                    }
                } else {
                    this.mItemRemoving.add(view2);
                }
            }
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i) - size2, i4);
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void onMenuViewWidthChanged(int i, int i2) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.onMenuViewWidthChanged(i, i2);
        }
    }

    public void registerItemClick(COUIBottomFloatingToolbar.ItemClickCallback itemClickCallback) {
        this.mClickCallBack = itemClickCallback;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setAttachAnimation(Runnable runnable) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.setAttachAnimation(runnable);
        } else {
            runnable.run();
        }
    }

    public void setItemList(List<COUIBottomFloatingToolbarItem> list) {
        Objects.requireNonNull(list);
        for (COUIBottomFloatingToolbarItem cOUIBottomFloatingToolbarItem : list) {
            View createItemView = createItemView(cOUIBottomFloatingToolbarItem);
            if (createItemView != null) {
                this.mItemBeanList.add(cOUIBottomFloatingToolbarItem);
                this.mItemViewList.add(createItemView);
                this.mItemInfoList.add(createItemInfo(cOUIBottomFloatingToolbarItem));
                this.mGroupId = cOUIBottomFloatingToolbarItem.getGroupId();
            } else {
                return;
            }
        }
        setItemList(this.mItemViewList);
        COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView = this.mOverflowItem;
        if (cOUIBottomFloatingToolbarItemView != null) {
            cOUIBottomFloatingToolbarItemView.setGroupId(this.mGroupId);
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setLayoutAnimation(Runnable runnable) {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.setLayoutAnimation(runnable);
        } else {
            runnable.run();
        }
    }

    public void setScreenSwitch(boolean z) {
        this.mScreenSwitch = z;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void skipAnimation() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.skipAnimation();
        }
    }

    public void unRegisterItemClick() {
        this.mClickCallBack = null;
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void unbindController() {
        ensureMenuViewAnimatorImpl();
        this.mMenuViewAnimatorImpl.unbindController();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void updateAllAnimatingViews() {
        ItemViewAnimatorImpl itemViewAnimatorImpl = this.mItemViewAnimatorImpl;
        if (itemViewAnimatorImpl != null) {
            itemViewAnimatorImpl.updateAllAnimatingViews();
        }
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void updateAttachState(boolean z, boolean z2) {
        ensureMenuViewAnimatorImpl();
        this.mMenuViewAnimatorImpl.updateAttachState(z, z2);
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarMenuViewAnimator
    public void updateRealBounds(int i, int i2, int i3, int i4, boolean z) {
        ensureMenuViewAnimatorImpl();
        this.mMenuViewAnimatorImpl.updateRealBounds(i, i2, i3, i4, z);
    }

    public COUIBottomFloatingToolbarMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIBottomFloatingToolbarMenuView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public COUIBottomFloatingToolbarMenuView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mLastChild = new ArrayList<>();
        this.mMeasuredChild = new ArrayList<>();
        this.mChildList = new ArrayList<>();
        Path path = new Path();
        this.mBackgroundPath = path;
        this.mItemRemoving = new ArrayList<>();
        this.mIncomingItemList = new ArrayList<>();
        this.mBackgroundBounds = new RectF();
        this.mBackgroundRect = new Rect();
        this.mClickListener = new View.OnClickListener() { // from class: com.coui.appcompat.bottomfloatingtoolbar.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                COUIBottomFloatingToolbarMenuView.this.lambda$new$0(view);
            }
        };
        this.mMenuViewAnimatorImpl = null;
        this.mItemViewAnimatorImpl = null;
        this.mGroupId = -1;
        this.mLayoutAnim = true;
        this.mItemBeanList = new ArrayList();
        this.mItemInfoList = new ArrayList();
        this.mItemViewList = new ArrayList<>();
        this.mMoreOptionsDescription = getResources().getString(R$string.floating_toolbar_item_more);
        this.mInsertItemsMap = new LinkedHashMap();
        this.mRemoveItemsList = new ArrayList();
        this.mContentReplaceItemsList = new ArrayList();
        this.mOldWidth = 0;
        this.mTransitioningViews = new ArrayList<>();
        this.mContext = context;
        this.mItemViewSpace = getResources().getDimensionPixelSize(R$dimen.coui_floating_toolbar_item_view_space);
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.bottomfloatingtoolbar.COUIBottomFloatingToolbarMenuView.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setPath(COUIBottomFloatingToolbarMenuView.this.mBackgroundPath);
            }
        });
        setClipToOutline(true);
        this.mBackgroundSmoothRoundCornerHelper = new COUIBottomFloatingToolbar.SmoothRoundCornerHelper(path);
        changeBackground();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        createOverflowItem();
    }

    @Override // com.coui.appcompat.bottomfloatingtoolbar.IBottomFloatingToolbarItemViewAnimator
    public void setItemList(ArrayList<View> arrayList) {
        this.mIncomingItemList.clear();
        this.mIncomingItemList.addAll(arrayList);
        requestLayout();
    }
}
