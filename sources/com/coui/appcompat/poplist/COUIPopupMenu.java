package com.coui.appcompat.poplist;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.MenuRes;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import com.coui.appcompat.poplist.PopupListItem;
import com.support.poplist.R$style;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class COUIPopupMenu {
    private final Context mContext;
    private final MenuBuilder mMenu;
    private OnMenuItemClickListener mMenuItemClickListener;
    private OnDismissListener mOnDismissListener;
    private COUIPopupListWindow mPopup;
    private HashMap<Integer, Integer> mRedDotMap;

    /* loaded from: classes5.dex */
    public interface OnDismissListener {
        void onDismiss();
    }

    /* loaded from: classes5.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public COUIPopupMenu(Context context) {
        this(context, null);
    }

    public void dismiss() {
        this.mPopup.dismiss();
    }

    @Deprecated
    public void dismissImmediatly() {
        this.mPopup.superDismiss();
    }

    public Menu getMenu() {
        return this.mMenu;
    }

    public MenuInflater getMenuInflater() {
        return new MenuInflater(this.mContext);
    }

    public COUIPopupListWindow getPopup() {
        return this.mPopup;
    }

    public void inflate(@MenuRes int i) {
        ArrayList<PopupListItem> arrayList;
        int i2;
        Integer num;
        String str;
        getMenuInflater().inflate(i, this.mMenu);
        if (this.mMenu.getNonActionItems().size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            PopupListItem.Builder builder = new PopupListItem.Builder();
            for (int i3 = 0; i3 < this.mMenu.getNonActionItems().size(); i3++) {
                MenuItemImpl menuItemImpl = this.mMenu.getNonActionItems().get(i3);
                if (menuItemImpl.hasSubMenu()) {
                    arrayList = new ArrayList<>();
                    SubMenu subMenu = menuItemImpl.getSubMenu();
                    for (int i4 = 0; i4 < subMenu.size(); i4++) {
                        MenuItem item = subMenu.getItem(i4);
                        PopupListItem.Builder icon = builder.reset().setIcon(item.getIcon());
                        if (item.getTitle() != null) {
                            str = item.getTitle().toString();
                        } else {
                            str = "";
                        }
                        icon.setTitle(str).setIsChecked(item.isChecked()).setGroupId(item.getGroupId());
                        arrayList.add(builder.build());
                    }
                } else {
                    arrayList = null;
                }
                int i5 = -1;
                if (!this.mRedDotMap.containsKey(Integer.valueOf(menuItemImpl.getItemId())) || (num = this.mRedDotMap.get(Integer.valueOf(menuItemImpl.getItemId()))) == null) {
                    i2 = -1;
                } else {
                    i2 = num.intValue();
                }
                PopupListItem.Builder redDotAmount = builder.reset().setIcon(menuItemImpl.getIcon()).setTitle(menuItemImpl.getTitle().toString()).setIsChecked(menuItemImpl.isChecked()).setRedDotAmount(i2);
                if (i2 != -1) {
                    i5 = 0;
                }
                redDotAmount.setHintType(i5).setSubMenuItemList(arrayList).setGroupId(menuItemImpl.getGroupId());
                arrayList2.add(builder.build());
            }
            this.mPopup.setItemList(arrayList2);
        }
    }

    public boolean isShowing() {
        COUIPopupListWindow cOUIPopupListWindow = this.mPopup;
        if (cOUIPopupListWindow != null) {
            return cOUIPopupListWindow.isShowing();
        }
        return false;
    }

    public void setAnchorView(View view) {
        this.mPopup.setAnchorView(view);
    }

    public void setMenuRedDot(int i, int i2) {
        if (this.mPopup.getItemList().size() > 0 && this.mMenu.findItem(i) != null) {
            int indexOf = this.mMenu.getNonActionItems().indexOf(this.mMenu.findItem(i));
            if (indexOf >= 0) {
                this.mPopup.getItemList().get(indexOf).setRedDotAmount(i2);
            }
        } else if (i2 == -1) {
            this.mRedDotMap.remove(Integer.valueOf(i));
        } else {
            this.mRedDotMap.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
        this.mPopup.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.coui.appcompat.poplist.COUIPopupMenu.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (COUIPopupMenu.this.mOnDismissListener != null) {
                    COUIPopupMenu.this.mOnDismissListener.onDismiss();
                }
            }
        });
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.mMenuItemClickListener = onMenuItemClickListener;
        this.mMenu.setCallback(new MenuBuilder.Callback() { // from class: com.coui.appcompat.poplist.COUIPopupMenu.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
                if (COUIPopupMenu.this.mMenuItemClickListener != null) {
                    return COUIPopupMenu.this.mMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            public void onMenuModeChange(MenuBuilder menuBuilder) {
            }
        });
    }

    public void show() {
        this.mPopup.show();
    }

    public COUIPopupMenu(Context context, View view) {
        this(context, view, 0);
    }

    public void show(View view) {
        setAnchorView(view);
        show();
    }

    public COUIPopupMenu(Context context, View view, int i) {
        this(context, view, i, R.attr.popupMenuStyle, R$style.Widget_COUI_PopupMenu);
    }

    public COUIPopupMenu(Context context, View view, int i, int i2, int i3) {
        this.mRedDotMap = new HashMap<>();
        this.mContext = context;
        this.mMenu = new MenuBuilder(context);
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        this.mPopup = cOUIPopupListWindow;
        if (view != null) {
            cOUIPopupListWindow.setAnchorView(view);
        }
    }
}
