package com.coui.appcompat.poplist;

import android.view.View;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public abstract class BasePopupMenuAnimationController {
    @Deprecated
    static final float DEFAULT_MAIN_MENU_ALPHA_SPRING_RESPONSE = 0.3f;
    static final float DEFAULT_MAIN_MENU_ENTER_ALPHA_END_VALUE = 1.0f;
    static final float DEFAULT_MAIN_MENU_ENTER_ALPHA_START_VALUE = 0.0f;
    static final float DEFAULT_MAIN_MENU_ENTER_SCALE_END_VALUE = 1.0f;
    static final float DEFAULT_MAIN_MENU_ENTER_SCALE_START_VALUE = 0.0f;
    @Deprecated
    static final float DEFAULT_MAIN_MENU_SCALE_SPRING_RESPONSE = 0.4f;
    static final float DEFAULT_MAIN_MENU_SPRING_BOUNCE = 0.2f;
    static final float DEFAULT_MAIN_MENU_SPRING_EXIT_ALPHA_RESPONSE = 0.25f;
    static final float DEFAULT_MAIN_MENU_SPRING_EXIT_BOUNCE = 0.0f;
    static final float DEFAULT_MAIN_MENU_SPRING_EXIT_SCALE_RESPONSE = 0.3f;
    static final float DEFAULT_MAIN_MENU_SPRING_RESPONSE = 0.35f;
    static final float DEFAULT_SPRING_FACTOR = 10000.0f;
    static final float DEFAULT_SUB_MENU_SPRING_BOUNCE = 0.0f;
    static final float DEFAULT_SUB_MENU_SPRING_RESPONSE = 0.35f;
    PopupMenuDomain mDomain;
    View mMainMenuRoot;
    OnMenuStateChangedListener mMenuStateChangedListener = null;
    View mRootView;
    View mSubMenuRoot;

    /* loaded from: classes5.dex */
    public interface OnMenuStateChangedListener {
        void onMainMenuAnimationCanceled();

        void onMainMenuEntered();

        void onMainMenuExited();

        void onMainMenuStartToEnter();

        void onMainMenuStartToExit();

        void onSubMenuAnimationCanceled();

        void onSubMenuEntered();

        void onSubMenuExited();

        void onSubMenuStartToEnter();

        void onSubMenuStartToExit();
    }

    public void setDomain(PopupMenuDomain popupMenuDomain) {
        this.mDomain = popupMenuDomain;
    }

    public void setMainMenuView(View view) {
        this.mMainMenuRoot = view;
    }

    public void setMenuRootView(View view) {
        this.mRootView = view;
    }

    public void setOnSubMenuStateChangedListener(OnMenuStateChangedListener onMenuStateChangedListener) {
        this.mMenuStateChangedListener = onMenuStateChangedListener;
    }

    public void setSubMenuView(View view) {
        this.mSubMenuRoot = view;
    }

    public void startMainMenuEnter(boolean z) {
    }

    public void startMainMenuExit(boolean z) {
    }

    public void startSubMenuEnter(boolean z) {
    }

    public void startSubMenuExit(boolean z) {
    }

    public final void startMainMenuEnter() {
        startMainMenuEnter(true);
    }

    public final void startMainMenuExit() {
        startMainMenuExit(true);
    }

    public final void startSubMenuEnter() {
        startSubMenuEnter(true);
    }

    public final void startSubMenuExit() {
        startSubMenuExit(true);
    }

    public void detach() {
    }

    public void stopAllAnimation() {
    }
}
