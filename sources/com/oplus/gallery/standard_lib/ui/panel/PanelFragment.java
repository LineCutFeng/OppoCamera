package com.oplus.gallery.standard_lib.ui.panel;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelDragListener;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.ti7;
import com.oplus.gallery.foundation.ui.R$id;
import com.oplus.gallery.foundation.ui.R$menu;
import com.oplus.gallery.foundation.ui.R$string;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.panel.R$dimen;

/* loaded from: classes10.dex */
public class PanelFragment extends COUIPanelFragment {
    private static final int CLICK_INTERVAL;
    public static final int DEFAULT_MENU_RIGHT_ITEM_ID = R$id.save;
    private static final String TAG;
    private static final int TRANSPARENT_WHITE;
    private Fragment mContentFragment;
    private DialogInterface.OnKeyListener mDialogOnKeyListener;
    private MenuItem.OnMenuItemClickListener mMenuLeftBtnListener;
    private MenuItem.OnMenuItemClickListener mMenuRightBtnListener;
    private View.OnTouchListener mOnTouchOutsideListener;
    private COUIPanelDragListener mPanelDragListener;
    private PanelDialog mParentDialogFragment;
    private String mTitle;
    private boolean mPreventDismissEnable = false;
    private boolean mPreventDismissTrigger = false;
    private long mLastCancelTime = 0;
    private boolean mToolbarEnable = false;
    private boolean mDefaultMenuEnable = false;
    private int mMenuLayoutId = 0;
    private int mDragViewVisibility = 0;
    private Integer mBackgroundColor = null;
    private Integer mNavColor = null;

    /* loaded from: classes10.dex */
    public class a implements View.OnTouchListener {
        public a() {
            PanelFragment.this = r1;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PanelFragment panelFragment = PanelFragment.this;
            if (panelFragment.mParentDialogFragment != null && !panelFragment.mParentDialogFragment.l) {
                return true;
            }
            if (panelFragment.mPreventDismissEnable) {
                return panelFragment.onTouchOutSlideEvent(motionEvent);
            }
            if (panelFragment.mOnTouchOutsideListener != null) {
                return panelFragment.mOnTouchOutsideListener.onTouch(view, motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                panelFragment.dismiss();
            }
            return true;
        }
    }

    /* loaded from: classes10.dex */
    public class b implements DialogInterface.OnKeyListener {
        public b() {
            PanelFragment.this = r1;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            PanelFragment panelFragment = PanelFragment.this;
            if (panelFragment.mPreventDismissEnable) {
                return panelFragment.onPreventDismissKey(dialogInterface, i, keyEvent);
            }
            if (panelFragment.mDialogOnKeyListener != null) {
                return panelFragment.mDialogOnKeyListener.onKey(dialogInterface, i, keyEvent);
            }
            return false;
        }
    }

    /* loaded from: classes10.dex */
    public interface c {
        void s1(PanelFragment panelFragment);
    }

    public static int getPanelFinalNavColor(Activity activity, boolean z) {
        int i = 0;
        if (activity == null) {
            return 0;
        }
        if (activity.getWindow() != null) {
            i = activity.getWindow().getNavigationBarColor();
        }
        if (z) {
            z = !COUIDarkModeUtil.isNightMode(activity);
        }
        if (i != 0 || !z) {
            return i;
        }
        return 16777215;
    }

    private void initPreference(int i) {
        if (this.mContentFragment == null) {
            kg8.n(TAG, "Content fragment is null!");
            dismiss();
            return;
        }
        getChildFragmentManager().beginTransaction().replace(i, this.mContentFragment).commitAllowingStateLoss();
    }

    private void initToolBarMenu(COUIToolbar cOUIToolbar, int i) {
        if (cOUIToolbar != null && i != 0) {
            cOUIToolbar.inflateMenu(i);
            cOUIToolbar.getMenu().findItem(R$id.cancel).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.gre
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return PanelFragment.this.lambda$initToolBarMenu$1(menuItem);
                }
            });
            cOUIToolbar.getMenu().findItem(R$id.save).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.hre
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return PanelFragment.this.lambda$initToolBarMenu$2(menuItem);
                }
            });
        }
    }

    private void initToolbar(COUIToolbar cOUIToolbar) {
        int i;
        cOUIToolbar.setEnabled(this.mToolbarEnable);
        if (this.mToolbarEnable) {
            i = 0;
        } else {
            i = 8;
        }
        cOUIToolbar.setVisibility(i);
        if (!TextUtils.isEmpty(this.mTitle)) {
            cOUIToolbar.setTitle(this.mTitle);
        }
        cOUIToolbar.setIsTitleCenterStyle(true);
        if (this.mDefaultMenuEnable) {
            this.mMenuLayoutId = R$menu.common_menu_cancel_save;
        }
        initToolBarMenu(cOUIToolbar, this.mMenuLayoutId);
    }

    public /* synthetic */ boolean lambda$initToolBarMenu$1(MenuItem menuItem) {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mMenuLeftBtnListener;
        if (onMenuItemClickListener != null) {
            return onMenuItemClickListener.onMenuItemClick(menuItem);
        }
        return false;
    }

    public /* synthetic */ boolean lambda$initToolBarMenu$2(MenuItem menuItem) {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.mMenuRightBtnListener;
        if (onMenuItemClickListener != null) {
            return onMenuItemClickListener.onMenuItemClick(menuItem);
        }
        return false;
    }

    public /* synthetic */ boolean lambda$setupPanelDragListener$0() {
        if (this.mPreventDismissEnable) {
            return onPanelDrag();
        }
        COUIPanelDragListener cOUIPanelDragListener = this.mPanelDragListener;
        if (cOUIPanelDragListener != null) {
            return cOUIPanelDragListener.onDragWhileEditing();
        }
        return false;
    }

    private boolean onPanelDrag() {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.mPreventDismissTrigger || currentTimeMillis - this.mLastCancelTime <= 2000) {
            return false;
        }
        kim.g(R$string.common_panel_first_drop_down);
        this.mLastCancelTime = currentTimeMillis;
        return true;
    }

    public boolean onPreventDismissKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (this.mParentDialogFragment == null) {
            return false;
        }
        boolean z = true;
        if (i == 4 && keyEvent != null && keyEvent.getAction() == 1 && this.mPreventDismissTrigger) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.mLastCancelTime > 2000) {
                kim.g(R$string.common_panel_first_click_back);
                this.mParentDialogFragment.doFeedbackAnimation();
                this.mLastCancelTime = currentTimeMillis;
                z = false;
            }
        }
        this.mParentDialogFragment.setCancelable(z);
        return false;
    }

    public boolean onTouchOutSlideEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return true;
        }
        if (!this.mPreventDismissTrigger) {
            dismiss();
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastCancelTime > 2000) {
            kim.g(R$string.common_panel_first_click_mask);
            PanelDialog panelDialog = this.mParentDialogFragment;
            if (panelDialog != null) {
                panelDialog.doFeedbackAnimation();
            }
            this.mLastCancelTime = currentTimeMillis;
            return true;
        }
        dismiss();
        return true;
    }

    public void setContentFragment(Fragment fragment) {
        this.mContentFragment = fragment;
        if (fragment instanceof c) {
            ((c) fragment).s1(this);
        }
    }

    public void setDefaultMenuEnable(boolean z) {
        this.mDefaultMenuEnable = z;
    }

    private void setupDialogOnKeyListener() {
        super.setDialogOnKeyListener(new b());
    }

    private void setupOnTouchOutSideListener() {
        super.setOutSideViewOnTouchListener(new a());
    }

    private void setupPanelDragListener() {
        super.setPanelDragListener(new ti7(this));
    }

    public void cancel() {
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null && !panelDialog.i && panelDialog.getDialog() != null) {
            panelDialog.getDialog().cancel();
        }
    }

    public void dismiss() {
        setDialogOnKeyListener(null);
        setPanelDragListener(null);
        setOnTouchOutsideListener(null);
        setMenuLeftBtnListener(null);
        setMenuRightBtnListener(null);
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null) {
            panelDialog.dismiss();
        }
    }

    public MenuItem findMenuItem(int i) {
        if (getToolbar() == null) {
            kg8.n(TAG, "findMenuItem. toolbar is null!");
            return null;
        } else if (getToolbar().getMenu() != null) {
            return getToolbar().getMenu().findItem(i);
        } else {
            kg8.n(TAG, "findMenuItem. toolbar.menu is null!");
            return null;
        }
    }

    public int getPanelDialogHeight() {
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null) {
            return ((COUIBottomSheetDialog) panelDialog.getDialog()).getDialogHeight();
        }
        return 0;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(View view) {
        super.initView(view);
        initToolbar(getToolbar());
        setDragViewVisibility(this.mDragViewVisibility);
        setupOnTouchOutSideListener();
        setupDialogOnKeyListener();
        setupPanelDragListener();
        initPreference(getContentResId());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mParentDialogFragment = (PanelDialog) getParentFragment();
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void onShow(Boolean bool) {
        super.onShow(bool);
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null && (panelDialog.getDialog() instanceof COUIBottomSheetDialog) && this.mBackgroundColor != null) {
            ((COUIBottomSheetDialog) this.mParentDialogFragment.getDialog()).setPanelBackgroundTintColor(this.mBackgroundColor.intValue());
            if (this.mNavColor != null) {
                ((COUIBottomSheetDialog) this.mParentDialogFragment.getDialog()).setNavColor(this.mNavColor.intValue());
            }
        }
    }

    public void setBackgroundColor(Integer num) {
        this.mBackgroundColor = num;
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null && (panelDialog.getDialog() instanceof COUIBottomSheetDialog) && this.mBackgroundColor != null) {
            ((COUIBottomSheetDialog) this.mParentDialogFragment.getDialog()).setPanelBackgroundTintColor(this.mBackgroundColor.intValue());
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void setDialogOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.mDialogOnKeyListener = onKeyListener;
    }

    public void setDragViewVisibility(int i) {
        this.mDragViewVisibility = i;
        if (getDragView() != null) {
            if (this.mDragViewVisibility == 4) {
                ViewGroup.LayoutParams layoutParams = getDragView().getLayoutParams();
                layoutParams.height = getContext().getResources().getDimensionPixelSize(R$dimen.coui_panel_drag_view_hide_height);
                getDragView().setLayoutParams(layoutParams);
            }
            getDragView().setVisibility(this.mDragViewVisibility);
        }
    }

    public void setIsShowInMaxHeight(boolean z) {
        PanelDialog panelDialog = this.mParentDialogFragment;
        if (panelDialog != null && panelDialog.getDialog() != null) {
            ((COUIBottomSheetDialog) this.mParentDialogFragment.getDialog()).setIsShowInMaxHeight(z);
        }
    }

    public void setMenuItemEnabled(boolean z, int i) {
        Menu menu;
        MenuItem findItem;
        COUIToolbar toolbar = getToolbar();
        if (toolbar != null && (menu = toolbar.getMenu()) != null && (findItem = menu.findItem(i)) != null) {
            findItem.setEnabled(z);
        }
    }

    public void setMenuLayoutId(int i) {
        this.mMenuLayoutId = i;
    }

    public void setMenuLeftBtnListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mMenuLeftBtnListener = onMenuItemClickListener;
    }

    public void setMenuRightBtnListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mMenuRightBtnListener = onMenuItemClickListener;
    }

    public void setNavColor(Integer num) {
        this.mNavColor = num;
    }

    public void setOnTouchOutsideListener(View.OnTouchListener onTouchListener) {
        this.mOnTouchOutsideListener = onTouchListener;
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        this.mPanelDragListener = cOUIPanelDragListener;
    }

    public void setParentDialogFragment(PanelDialog panelDialog) {
        this.mParentDialogFragment = panelDialog;
    }

    public void setPreventDismissEnable(boolean z) {
        this.mPreventDismissEnable = z;
    }

    public void setPreventDismissTrigger(boolean z) {
        this.mPreventDismissTrigger = z;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setToolbarEnable(boolean z) {
        int i;
        this.mToolbarEnable = z;
        COUIToolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setEnabled(z);
            if (this.mToolbarEnable) {
                i = 0;
            } else {
                i = 8;
            }
            toolbar.setVisibility(i);
        }
    }

    public void setToolbarVisibility(int i) {
        if (getToolbar() != null) {
            getToolbar().setVisibility(i);
        }
    }
}
