package com.coui.appcompat.bottomfloatingtoolbar;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
interface IBottomFloatingToolbarItemViewAnimator {
    default List<View> getAnimatingViews() {
        return new ArrayList();
    }

    default boolean isRunningAnimation() {
        return false;
    }

    default void animationRollBack() {
    }

    default void skipAnimation() {
    }

    default void updateAllAnimatingViews() {
    }

    default void setAttachAnimation(Runnable runnable) {
    }

    default void setItemList(ArrayList<View> arrayList) {
    }

    default void setLayoutAnimation(Runnable runnable) {
    }

    default void handleOverflowItem(COUIBottomFloatingToolbarItemView cOUIBottomFloatingToolbarItemView, boolean z) {
    }

    default void onMenuViewWidthChanged(int i, int i2) {
    }
}
