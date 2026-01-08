package com.coui.appcompat.panel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/* loaded from: classes5.dex */
public abstract class COUIAbsPanelAdjustResizeHelper {
    private boolean mCouiPanelEdgeToEdgeEnable;

    public int getMarginBottomValue() {
        return -1;
    }

    public int getPaddingBottomOffset() {
        return -1;
    }

    public float getTranslateOffset() {
        return -1.0f;
    }

    public int getWindowType() {
        return -1;
    }

    public boolean isCouiPanelEdgeToEdgeEnable() {
        return this.mCouiPanelEdgeToEdgeEnable;
    }

    public boolean releaseData() {
        return false;
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        this.mCouiPanelEdgeToEdgeEnable = z;
    }

    public void resetInnerStatus() {
    }

    public void recoveryScrollingParentViewPaddingBottom(COUIPanelContentLayout cOUIPanelContentLayout) {
    }

    public void setIgnoreHideKeyboardAnim(boolean z) {
    }

    public void setWindowType(int i) {
    }

    public void adjustResize(Context context, ViewGroup viewGroup, WindowInsets windowInsets, View view, boolean z) {
    }
}
