package com.coui.appcompat.poplist;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.coui.appcompat.poplist.COUIContextMenu;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.support.poplist.R$integer;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class COUIClickSelectMenu {
    private static final String TAG = "COUIClickSelectMenu";
    private boolean mEnable;
    private PreciseClickHelper mHelper;
    private InputMethodManager mInputManager;
    private PreciseClickHelper.OnPreciseClickListener mListener;
    private COUIContextMenu.MenuShowStateListener mMenuShowStateListener;
    private final COUIPopupListWindow mPopup;

    public COUIClickSelectMenu(Context context) {
        this(context, null);
    }

    public void dismiss() {
        this.mPopup.dismiss();
    }

    public COUIPopupListWindow getPopup() {
        return this.mPopup;
    }

    public void registerForClickSelectItems(@NonNull View view, ArrayList<PopupListItem> arrayList) {
        if (arrayList.size() > 0) {
            this.mPopup.setItemList(arrayList);
            view.setClickable(true);
            view.setLongClickable(true);
            this.mPopup.setAnchorView(view);
            PreciseClickHelper preciseClickHelper = this.mHelper;
            if (preciseClickHelper == null || preciseClickHelper.getTargetView() != view) {
                this.mHelper = new PreciseClickHelper(view, new PreciseClickHelper.OnPreciseClickListener() { // from class: com.coui.appcompat.poplist.COUIClickSelectMenu.1
                    /* access modifiers changed from: private */
                    public /* synthetic */ void lambda$onClick$0(View view2, int i, int i2) {
                        COUIClickSelectMenu.this.setPopupShow(view2, i, i2);
                    }

                    @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
                    public void onClick(View view2, int i, int i2) {
                        if (COUIClickSelectMenu.this.mListener != null) {
                            COUIClickSelectMenu.this.mListener.onClick(view2, i, i2);
                        }
                        if (COUIClickSelectMenu.this.mInputManager == null || !COUIClickSelectMenu.this.mInputManager.hideSoftInputFromWindow(view2.getWindowToken(), 0)) {
                            COUIClickSelectMenu.this.setPopupShow(view2, i, i2);
                            return;
                        }
                        view2.postDelayed(new a(this, view2, i, i2), (long) view2.getContext().getResources().getInteger(R$integer.support_menu_click_select_time));
                    }
                });
            } else {
                Log.w(TAG, "ItemView is same, no need to create PreciseClickHelper");
            }
        }
    }

    @Deprecated
    public void setEnableAddExtraWidth(boolean z) {
        COUIPopupListWindow cOUIPopupListWindow;
        if (this.mEnable && (cOUIPopupListWindow = this.mPopup) != null) {
            cOUIPopupListWindow.setEnableAddExtraWidth(z);
        }
    }

    public void setHelperEnabled(boolean z) {
        PreciseClickHelper preciseClickHelper = this.mHelper;
        if (preciseClickHelper != null) {
            this.mEnable = z;
            if (z) {
                preciseClickHelper.setup();
            } else {
                preciseClickHelper.unSet();
            }
        }
    }

    @Deprecated
    public void setMaxShowItemCount(int i) {
        COUIPopupListWindow cOUIPopupListWindow = this.mPopup;
        if (cOUIPopupListWindow != null) {
            cOUIPopupListWindow.setMaxShowItemCount(i);
        }
    }

    public void setMenuShowStateListener(COUIContextMenu.MenuShowStateListener menuShowStateListener) {
        this.mMenuShowStateListener = menuShowStateListener;
        this.mPopup.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.coui.appcompat.poplist.COUIClickSelectMenu.2
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (COUIClickSelectMenu.this.mMenuShowStateListener != null) {
                    COUIClickSelectMenu.this.mMenuShowStateListener.onDismiss();
                }
            }
        });
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mPopup.setOnItemClickListener(onItemClickListener);
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mListener = onPreciseClickListener;
    }

    public void setPopupShow(View view) {
        setPopupShow(view, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public void setPopupState(boolean z) {
        if (!z || !this.mEnable) {
            dismiss();
            return;
        }
        this.mPopup.show();
        COUIContextMenu.MenuShowStateListener menuShowStateListener = this.mMenuShowStateListener;
        if (menuShowStateListener != null) {
            menuShowStateListener.onShow();
        }
    }

    public void setSubMenuItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.mPopup.setSubMenuClickListener(onItemClickListener);
    }

    public COUIClickSelectMenu(Context context, View view) {
        this.mEnable = true;
        COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(context);
        this.mPopup = cOUIPopupListWindow;
        if (view != null) {
            cOUIPopupListWindow.setAnchorView(view);
        }
        this.mInputManager = (InputMethodManager) context.getSystemService("input_method");
    }

    public void setPopupShow(View view, int i, int i2) {
        if (this.mEnable) {
            this.mPopup.show(view, i, i2);
            COUIContextMenu.MenuShowStateListener menuShowStateListener = this.mMenuShowStateListener;
            if (menuShowStateListener != null) {
                menuShowStateListener.onShow();
            }
        }
    }

    @Deprecated
    public void registerForClickSelectItems(@NonNull View view, ArrayList<PopupListItem> arrayList, int i) {
        registerForClickSelectItems(view, arrayList);
        this.mPopup.setSelectItemColor(i);
    }
}
