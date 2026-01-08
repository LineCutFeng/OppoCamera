package com.coui.appcompat.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.support.bottomnavigation.R$dimen;
import com.support.bottomnavigation.R$drawable;
import com.support.bottomnavigation.R$id;
import com.support.bottomnavigation.R$layout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class COUINavigationPopupMenu implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener, ViewTreeObserver.OnGlobalLayoutListener, View.OnLayoutChangeListener {
    private static final int DROP_DOWN_GRAVITY = 8388693;
    private static final int DROP_DOWN_GRAVITY_RTL = 8388693;
    private static final float POINT_FIVE = 0.5f;
    private COUINavigationMenuView mAnchor;
    private final Context mContext;
    private int mDropDownGravity;
    private final LayoutInflater mInflater;
    private ListView mListViewUsedToMeasure;
    private ListPopupWindow mPopup;
    private int mPopupHorizontalMargin;
    private int mPopupMaxHeight;
    private int mPopupVerticalMargin;
    private int mPopupWidth;
    private int mScreenWidth;
    private final float mSuitableFontSize;
    private ViewTreeObserver mTreeObserver;
    private int mUsedSpace;
    private static final int ITEM_LAYOUT = R$layout.coui_navigation_popup_item;
    private static final int POPUP_WINDOW_BACKGROUND = R$drawable.coui_navigation_popup_bg;
    private List<COUINavigationItemView> mMenuList = new ArrayList();
    private List<COUINavigationItemView> mVisibleMenus = new ArrayList();
    private final MenuAdapter mAdapter = new MenuAdapter();

    /* loaded from: classes5.dex */
    public class MenuAdapter extends BaseAdapter {
        public MenuAdapter() {
        }

        private void setIcon(ImageView imageView, COUINavigationItemView cOUINavigationItemView) {
            int i;
            MenuItemImpl itemData = cOUINavigationItemView.getItemData();
            Drawable icon = itemData.getIcon();
            if (icon != null) {
                imageView.setVisibility(0);
                if (icon instanceof AnimatedStateListDrawable) {
                    int[] iArr = new int[1];
                    if (itemData.isChecked()) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    iArr[0] = i * 16842912;
                    imageView.setImageState(iArr, true);
                } else {
                    Drawable.ConstantState constantState = icon.getConstantState();
                    if (constantState != null) {
                        icon = constantState.newDrawable();
                    }
                    Drawable mutate = DrawableCompat.wrap(icon).mutate();
                    DrawableCompat.setTintList(mutate, COUINavigationPopupMenu.this.mAnchor.getIconTintList());
                    icon = mutate;
                }
            } else {
                imageView.setVisibility(8);
            }
            imageView.setImageDrawable(icon);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return COUINavigationPopupMenu.this.mVisibleMenus.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return (long) i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            boolean z = false;
            if (view == null) {
                view = COUINavigationPopupMenu.this.mInflater.inflate(COUINavigationPopupMenu.ITEM_LAYOUT, viewGroup, false);
            }
            if (i == 0) {
                view.setBackgroundResource(R$drawable.coui_popup_list_top_selector);
            } else if (i == getCount() - 1) {
                view.setBackgroundResource(R$drawable.coui_popup_list_bottom_selector);
            } else {
                view.setBackgroundResource(R$drawable.coui_popup_list_center_selector);
            }
            boolean isEnabled = ((COUINavigationItemView) COUINavigationPopupMenu.this.mVisibleMenus.get(i)).isEnabled();
            view.setEnabled(isEnabled);
            ImageView imageView = (ImageView) view.findViewById(R$id.popup_item_imageView);
            TextView textView = (TextView) view.findViewById(R$id.popup_item_textView);
            imageView.setEnabled(isEnabled);
            textView.setEnabled(isEnabled);
            setIcon(imageView, (COUINavigationItemView) COUINavigationPopupMenu.this.mVisibleMenus.get(i));
            textView.setText(((COUINavigationItemView) COUINavigationPopupMenu.this.mVisibleMenus.get(i)).getItemData().getTitle());
            textView.setTextColor(COUINavigationPopupMenu.this.mAnchor.getItemTextColor());
            textView.setTextSize(0, COUINavigationPopupMenu.this.mSuitableFontSize);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            if (ViewCompat.getLayoutDirection(viewGroup) == 1) {
                z = true;
            }
            if (z) {
                marginLayoutParams.rightMargin = COUINavigationPopupMenu.this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_navigation_popup_horizontal_margin);
            } else {
                marginLayoutParams.leftMargin = COUINavigationPopupMenu.this.mContext.getResources().getDimensionPixelSize(R$dimen.coui_navigation_popup_horizontal_margin);
            }
            return view;
        }

        @Override // android.widget.Adapter
        public MenuItemImpl getItem(int i) {
            return ((COUINavigationItemView) COUINavigationPopupMenu.this.mVisibleMenus.get(i)).getItemData();
        }
    }

    public COUINavigationPopupMenu(Context context, COUINavigationMenuView cOUINavigationMenuView) {
        this.mContext = context;
        this.mAnchor = cOUINavigationMenuView;
        cOUINavigationMenuView.addOnLayoutChangeListener(this);
        this.mInflater = LayoutInflater.from(context);
        if (ViewCompat.getLayoutDirection(cOUINavigationMenuView) == 1) {
            this.mDropDownGravity = 8388693;
        } else {
            this.mDropDownGravity = 8388693;
        }
        Resources resources = context.getResources();
        this.mSuitableFontSize = COUIChangeTextUtil.getSuitableFontSize((float) resources.getDimensionPixelSize(R$dimen.coui_navigation_popup_text_size), resources.getConfiguration().fontScale, 5);
        this.mPopupHorizontalMargin = resources.getDimensionPixelOffset(R$dimen.coui_navigation_popup_horizontal_margin);
        this.mPopupVerticalMargin = resources.getDimensionPixelOffset(R$dimen.coui_navigation_popup_vertical_margin);
        this.mUsedSpace = resources.getDimensionPixelSize(R$dimen.coui_navigation_popup_item_used_space);
        this.mPopupWidth = resources.getDimensionPixelOffset(R$dimen.coui_navigation_popup_item_min_width);
        this.mPopupMaxHeight = resources.getDimensionPixelOffset(R$dimen.coui_navigation_popup_max_height);
        if (resources.getConfiguration().orientation == 1) {
            this.mScreenWidth = resources.getDisplayMetrics().widthPixels;
        } else {
            this.mScreenWidth = resources.getDisplayMetrics().heightPixels;
        }
        ListView listView = new ListView(context);
        this.mListViewUsedToMeasure = listView;
        listView.setDivider(null);
        this.mListViewUsedToMeasure.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    private int measureHeightOfChildrenCompat(int i) {
        int i2;
        int i3;
        MenuAdapter menuAdapter = this.mAdapter;
        int count = menuAdapter.getCount();
        int i4 = 0;
        int i5 = 0;
        View view = null;
        for (int i6 = 0; i6 < count; i6++) {
            int itemViewType = menuAdapter.getItemViewType(i6);
            if (itemViewType != i5) {
                view = null;
                i5 = itemViewType;
            }
            view = menuAdapter.getView(i6, view, this.mListViewUsedToMeasure);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || (i3 = layoutParams.height) <= 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            } else {
                i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            view.measure(i, i2);
            i4 += view.getMeasuredHeight();
        }
        return i4;
    }

    private boolean tryShow() {
        boolean z;
        boolean z2;
        ListPopupWindow listPopupWindow = new ListPopupWindow(this.mContext, null, 0);
        this.mPopup = listPopupWindow;
        listPopupWindow.setOnDismissListener(this);
        this.mPopup.setOnItemClickListener(this);
        this.mPopup.setAdapter(this.mAdapter);
        this.mPopup.setModal(true);
        COUINavigationMenuView cOUINavigationMenuView = this.mAnchor;
        if (cOUINavigationMenuView == null) {
            return false;
        }
        if (this.mTreeObserver == null) {
            z = true;
        } else {
            z = false;
        }
        ViewTreeObserver viewTreeObserver = cOUINavigationMenuView.getViewTreeObserver();
        this.mTreeObserver = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
        this.mPopup.setAnchorView(cOUINavigationMenuView);
        this.mPopup.setDropDownGravity(this.mDropDownGravity);
        Rect rect = new Rect();
        Drawable drawable = this.mContext.getResources().getDrawable(POPUP_WINDOW_BACKGROUND);
        drawable.getPadding(rect);
        int i = this.mPopupWidth;
        int i2 = rect.left;
        int i3 = rect.right;
        int min = Math.min(i + i2 + i3, (this.mScreenWidth - (this.mPopupHorizontalMargin * 2)) + i2 + i3);
        this.mPopup.setContentWidth(min);
        int measureHeightOfChildrenCompat = measureHeightOfChildrenCompat(View.MeasureSpec.makeMeasureSpec((min - rect.right) - rect.left, 1073741824));
        this.mPopup.setBackgroundDrawable(drawable);
        int i4 = rect.top;
        int i5 = rect.bottom;
        int i6 = measureHeightOfChildrenCompat + i4 + i5;
        int i7 = this.mPopupMaxHeight;
        if (i6 >= i7) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mPopup.setHeight(Math.min(measureHeightOfChildrenCompat + i4 + i5, i7));
        this.mPopup.setInputMethodMode(2);
        int i8 = (-this.mPopupHorizontalMargin) + rect.right;
        int i9 = rect.bottom - this.mPopupVerticalMargin;
        this.mPopup.setHorizontalOffset(i8);
        this.mPopup.setVerticalOffset(i9);
        this.mPopup.show();
        ListView listView = this.mPopup.getListView();
        listView.setBackgroundDrawable(null);
        listView.setSelector(new ColorDrawable(0));
        listView.setOnKeyListener(this);
        if (z2) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) listView.getLayoutParams();
            marginLayoutParams.leftMargin = rect.left;
            marginLayoutParams.rightMargin = rect.right;
            listView.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    public void addMenuItem(COUINavigationItemView cOUINavigationItemView) {
        this.mMenuList.add(cOUINavigationItemView);
        MenuItemImpl itemData = cOUINavigationItemView.getItemData();
        if (itemData.isVisible()) {
            Paint paint = new Paint();
            paint.setTextSize(this.mSuitableFontSize);
            COUIChangeTextUtil.adaptBoldAndMediumFont(paint, true);
            this.mVisibleMenus.add(cOUINavigationItemView);
            this.mPopupWidth = (int) (Math.max((float) this.mPopupWidth, paint.measureText(itemData.getTitle().toString()) + ((float) this.mUsedSpace)) + 0.5f);
        }
    }

    public void clearMenuItems() {
        this.mMenuList.clear();
        this.mVisibleMenus.clear();
    }

    public void dismiss() {
        this.mPopup.dismiss();
    }

    public boolean isShowing() {
        ListPopupWindow listPopupWindow = this.mPopup;
        if (listPopupWindow == null || !listPopupWindow.isShowing()) {
            return false;
        }
        return true;
    }

    public void notifyMenuChange() {
        this.mVisibleMenus.clear();
        for (COUINavigationItemView cOUINavigationItemView : this.mMenuList) {
            MenuItemImpl itemData = cOUINavigationItemView.getItemData();
            if (itemData.isVisible() && itemData.isEnabled()) {
                this.mVisibleMenus.add(cOUINavigationItemView);
            }
        }
        this.mAdapter.notifyDataSetChanged();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.mTreeObserver;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.mTreeObserver = this.mAnchor.getViewTreeObserver();
            }
            this.mTreeObserver.removeGlobalOnLayoutListener(this);
            this.mTreeObserver = null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (isShowing()) {
            COUINavigationMenuView cOUINavigationMenuView = this.mAnchor;
            if (cOUINavigationMenuView == null || !cOUINavigationMenuView.isShown()) {
                dismiss();
            } else if (isShowing()) {
                this.mPopup.show();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.mVisibleMenus.get(i).isEnabled()) {
            this.mPopup.dismiss();
            this.mVisibleMenus.get(i).performClick();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ListPopupWindow listPopupWindow = this.mPopup;
        if (listPopupWindow != null && listPopupWindow.isShowing()) {
            this.mPopup.dismiss();
        }
    }

    public void setGravity(int i) {
        this.mDropDownGravity = i;
    }

    public void show() {
        if (!tryShow()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }
}
