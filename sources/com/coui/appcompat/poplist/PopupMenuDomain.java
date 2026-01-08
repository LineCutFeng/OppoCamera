package com.coui.appcompat.poplist;

import android.graphics.Rect;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.Domain;
import com.oplus.aiunit.vision.ci5;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class PopupMenuDomain extends Domain {
    private static final boolean COUI_DEBUG;
    private static final String TAG = "PopupMenuDomain";
    Rect mWindow = new Rect();
    Rect mAnchor = new Rect();
    Rect mMainMenu = new Rect();
    Rect mMainMenuRelocated = new Rect();
    Rect mSubMenu = new Rect();
    Rect mPopup = new Rect();
    Rect mSubMenuAnchor = new Rect();
    Rect mAnchorOutsets = new Rect();
    Rect mWindowBarriers = new Rect();
    int mGlobalOffsetX = 0;
    int mGlobalOffsetY = 0;
    boolean mSubMenuAnchorIsFirstItem = false;
    boolean mMainMenuCenterAlign = false;

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        COUI_DEBUG = z;
    }

    public void dump() {
        StringBuilder sb = new StringBuilder("mWindow = ");
        sb.append(this.mWindow);
        sb.append(" mAnchor = ");
        sb.append(this.mAnchor);
        sb.append(" mAnchorOutsets = ");
        sb.append(this.mAnchorOutsets);
        sb.append(" mWindowBarriers = ");
        sb.append(this.mWindowBarriers);
        sb.append(" mMainMenu = ");
        sb.append(this.mMainMenu);
        sb.append(" mMainMenuRelocated = ");
        sb.append(this.mMainMenuRelocated);
        sb.append(" mSubMenu = ");
        sb.append(this.mSubMenu);
        sb.append(" mSubMenuAnchor = ");
        sb.append(this.mSubMenuAnchor);
        sb.append(" mGlobalOffsetX = ");
        sb.append(this.mGlobalOffsetX);
        sb.append(" mGlobalOffsetY = ");
        ci5.a(sb, this.mGlobalOffsetY, TAG);
    }

    public void getAnchorRealRect(Rect rect) {
        Rect rect2 = this.mAnchor;
        int i = rect2.left;
        Rect rect3 = this.mAnchorOutsets;
        rect.set(i - rect3.left, rect2.top - rect3.top, rect2.right + rect3.right, rect2.bottom + rect3.bottom);
    }

    public void getAvailableRect(Rect rect) {
        Rect rect2 = this.mWindow;
        int i = rect2.left;
        Rect rect3 = this.mWindowBarriers;
        rect.set(i + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        if (COUI_DEBUG) {
            StringBuilder sb = new StringBuilder("PopupMenuDomain getAvailableRect mWindow.left ");
            sb.append(this.mWindow.left);
            sb.append(" mWindowBarriers.left ");
            sb.append(this.mWindowBarriers.left);
            sb.append(" mWindow.top ");
            sb.append(this.mWindow.top);
            sb.append(" mWindowBarriers.top ");
            sb.append(this.mWindowBarriers.top);
            sb.append(" mWindow.right ");
            sb.append(this.mWindow.right);
            sb.append(" mWindowBarriers.right ");
            sb.append(this.mWindowBarriers.right);
            sb.append(" mWindow.bottom ");
            sb.append(this.mWindow.bottom);
            sb.append(" mWindowBarriers.bottom ");
            ci5.a(sb, this.mWindowBarriers.bottom, TAG);
        }
    }

    public int getAvailableRectHeight() {
        Rect rect = this.mWindow;
        int i = rect.bottom;
        Rect rect2 = this.mWindowBarriers;
        return (i - rect2.bottom) - (rect.top + rect2.top);
    }

    public int getAvailableRectWidth() {
        Rect rect = this.mWindow;
        int i = rect.right;
        Rect rect2 = this.mWindowBarriers;
        return (i - rect2.right) - (rect.left + rect2.left);
    }

    public int getMainMenuEnterPivotX() {
        if (this.mMainMenuCenterAlign) {
            return this.mMainMenu.centerX();
        }
        return Math.min(Math.max(this.mAnchor.centerX(), this.mMainMenu.left), this.mMainMenu.right);
    }

    public int getMainMenuEnterPivotY() {
        if (this.mMainMenuCenterAlign) {
            return this.mMainMenu.centerY();
        }
        if (this.mMainMenu.centerY() > this.mAnchor.centerY()) {
            return this.mMainMenu.top;
        }
        return this.mMainMenu.bottom;
    }

    public int getSubMenuEnterPivotX() {
        Rect rect = this.mSubMenu;
        if (rect.left > this.mMainMenu.left) {
            return 0;
        }
        return rect.width();
    }

    public int getSubMenuEnterPivotY() {
        return this.mSubMenuAnchor.centerY() - this.mSubMenu.top;
    }

    public void reset() {
        this.mWindow.setEmpty();
        this.mAnchor.setEmpty();
        this.mMainMenu.setEmpty();
        this.mSubMenu.setEmpty();
        this.mPopup.setEmpty();
        this.mAnchorOutsets.setEmpty();
        this.mWindowBarriers.setEmpty();
        this.mMainMenuRelocated.setEmpty();
        this.mSubMenuAnchor.setEmpty();
    }
}
