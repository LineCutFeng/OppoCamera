package com.coui.appcompat.panel;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.oplus.aiunit.vision.ci5;
import com.support.appcompat.R$anim;
import com.support.panel.R$dimen;
import com.support.panel.R$id;
import com.support.panel.R$layout;
import com.support.panel.R$style;

/* loaded from: classes5.dex */
public class COUIBottomSheetDialogFragment extends BottomSheetDialogFragment {
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final String SAVE_CAN_PULL_UP_KEY = "SAVE_CAN_PULL_UP_KEY_DRAGGABLE_KEY";
    private static final String SAVE_DRAGGABLE_KEY = "SAVE_DRAGGABLE_KEY";
    private static final String SAVE_FIRST_SHOW_COLLAPSED_KEY = "SAVE_FIRST_SHOW_COLLAPSED_KEY";
    private static final String SAVE_FRAME_RATE_KEY = "SAVE_FRAME_RATE_KEY";
    private static final String SAVE_HAS_SET_PEEK_HEIGHT_KEY = "SAVE_HAS_SET_PEEK_HEIGHT_KEY";
    private static final String SAVE_HAS_SET_SKIP_COLLAPSED_KEY = "SAVE_HAS_SET_SKIP_COLLAPSED_KEY";
    private static final String SAVE_IS_HANDLE_PANEL_KEY = "SAVE_IS_HANDLE_PANEL_KEY";
    private static final String SAVE_IS_IN_TINY_SCREEN_PANEL_KEY = "SAVE_IS_IN_TINY_SCREEN_PANEL_KEY";
    private static final String SAVE_PANEL_EDGE_TO_EDGE = "SAVE_PANEL_EDGE_TO_EDGE";
    private static final String SAVE_PANEL_HEIGHT_KEY = "SAVE_PANEL_HEIGHT_KEY";
    private static final String SAVE_PANEL_WIDTH_KEY = "SAVE_PANEL_WIDTH_KEY";
    private static final String SAVE_PEEK_HEIGHT_KEY = "SAVE_PEEK_HEIGHT_KEY";
    private static final String SAVE_REGISTER_CONFIGURATION_KEY = "SAVE_REGISTER_CONFIGURATION_KEY";
    private static final String SAVE_SHOW_IN_MAX_HEIGHT_KEY = "SAVE_SHOW_IN_MAX_HEIGHT_KEY";
    private static final String SAVE_SKIP_COLLAPSED_KEY = "SAVE_SKIP_COLLAPSED_KEY";
    private static final String SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION = "SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION";
    private static final String TAG = "COUIBottomSheetDialogFragment";
    private static final int UNSET_WIDTH = -1;
    @Deprecated
    private long mAlphaAnimDuration;
    private View mAnchorView;
    private BottomSheetBehavior<FrameLayout> mBehavior;
    private COUIBottomSheetDialog mBottomSheetDialog;
    private COUIBottomSheetDialog.BottomSheetDialogAnimatorListener mBottomSheetDialogAnimatorListener;
    private boolean mCanPullUp;
    private boolean mCouiPanelEdgeToEdgeEnable;
    private COUIPanelFragment mCurrentPanelFragment;
    private int mCurrentPanelHeight;
    private View mDialogFragmentView;
    private boolean mDisableSubExpand;
    @ColorInt
    @Deprecated
    private int mFinalNavColorAfterDismiss;
    private boolean mFirstShowCollapsed;
    private boolean mFrameRate;
    private boolean mGlobalDrag;
    private boolean mHasSetPeekHeight;
    private boolean mHasSetSkipCollapsed;
    private int mHideDragViewHeight;
    private InputMethodManager mInputMethodManager;
    private boolean mIsDraggable;
    @Deprecated
    private boolean mIsExecuteNavColorAnimAfterDismiss;
    private boolean mIsFullScreenInTinyScreen;
    private boolean mIsGestureNavigation;
    private boolean mIsHandlePanel;
    private boolean mIsInTinyScreen;
    private boolean mIsSavedInstanceState;
    private boolean mIsShowInMaxHeight;
    private OnDismissListener mOnDismissListener;
    private View mOutSideView;
    private ViewGroup mPanelContainer;
    private int mPanelHeight;
    private int mPanelWidth;
    private int mPeekHeight;
    private float mPhysicsDampingRatio;
    private float mPhysicsFrequency;
    private int mPreferWidth;
    private boolean mRegisterConfigurationChangeCallBack;
    private boolean mShouldRegisterWindowInsetsListener;
    private boolean mSkipCollapsed;
    private boolean mSupportExitBlockingAnimation;

    /* loaded from: classes5.dex */
    public interface OnDismissListener {
        void onDismiss();
    }

    public COUIBottomSheetDialogFragment() {
        this.mAlphaAnimDuration = 100;
        this.mIsSavedInstanceState = false;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mIsDraggable = true;
        this.mCanPullUp = true;
        this.mIsShowInMaxHeight = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mPhysicsFrequency = Float.MIN_VALUE;
        this.mPhysicsDampingRatio = Float.MIN_VALUE;
        this.mAnchorView = null;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mPreferWidth = -1;
        this.mHasSetPeekHeight = false;
        this.mHasSetSkipCollapsed = false;
        this.mIsHandlePanel = false;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
    }

    /* access modifiers changed from: private */
    public int getFragmentHeight(Fragment fragment) {
        if (fragment == null || fragment.getView() == null) {
            return 0;
        }
        return fragment.getView().getHeight();
    }

    /* access modifiers changed from: private */
    public void hideKeyboard(View view) {
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager != null && inputMethodManager.isActive()) {
            this.mInputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private void initBottomSheetDialogSize() {
        int i = this.mPanelWidth;
        if (i != 0) {
            this.mBottomSheetDialog.setWidth(i);
        }
        int i2 = this.mPanelHeight;
        if (i2 != 0) {
            this.mBottomSheetDialog.setHeight(i2);
            setCurrentPanelHeight(this.mPanelHeight);
        }
    }

    private void initFragment() {
        if (this.mCurrentPanelFragment != null) {
            if (!this.mIsSavedInstanceState) {
                getChildFragmentManager().beginTransaction().replace(R$id.first_panel_container, this.mCurrentPanelFragment).commitNow();
            }
            COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
            Boolean bool = Boolean.TRUE;
            cOUIPanelFragment.setShowOnFirstPanel(bool);
            this.mCurrentPanelFragment.onAdd(bool);
            setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
        }
        this.mPanelContainer.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.1
            @Override // java.lang.Runnable
            public void run() {
                if (COUIBottomSheetDialogFragment.this.mCurrentPanelFragment != null) {
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                    cOUIBottomSheetDialogFragment.mOutSideView = cOUIBottomSheetDialogFragment.mBottomSheetDialog.findViewById(R$id.touch_outside);
                    if (COUIBottomSheetDialogFragment.this.mOutSideView != null) {
                        COUIBottomSheetDialogFragment.this.mOutSideView.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.1.1
                            @Override // android.view.View.OnTouchListener
                            public boolean onTouch(View view, MotionEvent motionEvent) {
                                if (motionEvent != null && motionEvent.getAction() == 1) {
                                    COUIBottomSheetDialogFragment.this.mBottomSheetDialog.dismiss();
                                }
                                return true;
                            }
                        });
                    }
                    COUIBottomSheetDialogFragment.this.mIsSavedInstanceState = false;
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = COUIBottomSheetDialogFragment.this;
                    cOUIBottomSheetDialogFragment2.setPanelListener(cOUIBottomSheetDialogFragment2.mCurrentPanelFragment);
                    COUIBottomSheetDialogFragment.this.mBottomSheetDialog.setDragableLinearLayout(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getDraggableLinearLayout(), false);
                    COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onShow(Boolean.TRUE);
                }
            }
        });
    }

    private void preShowPanel(final COUIPanelFragment cOUIPanelFragment) {
        if (!getChildFragmentManager().getFragments().contains(cOUIPanelFragment) && !cOUIPanelFragment.isAdded()) {
            getChildFragmentManager().beginTransaction().setCustomAnimations(R$anim.coui_open_slide_enter, R$anim.coui_open_slide_exit, R$anim.coui_close_slide_enter, R$anim.coui_close_slide_exit).hide(this.mCurrentPanelFragment).add(R$id.first_panel_container, cOUIPanelFragment).commit();
            cOUIPanelFragment.onAdd(Boolean.FALSE);
        }
        getChildFragmentManager().beginTransaction().setCustomAnimations(R$anim.coui_open_slide_enter, R$anim.coui_open_slide_exit, R$anim.coui_close_slide_enter, R$anim.coui_close_slide_exit).hide(this.mCurrentPanelFragment).show(cOUIPanelFragment).addToBackStack(null).commit();
        if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
            this.mBottomSheetDialog.getAdjustResizeHelper().recoveryScrollingParentViewPaddingBottom(this.mCurrentPanelFragment.getDraggableLinearLayout());
        }
        this.mPanelContainer.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.4
            @Override // java.lang.Runnable
            public void run() {
                COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onHide(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getShowOnFirstPanel());
                COUIBottomSheetDialogFragment.this.mCurrentPanelFragment = cOUIPanelFragment;
                COUIBottomSheetDialogFragment.this.mBottomSheetDialog.setDragableLinearLayout(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getDraggableLinearLayout(), true);
                COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onShow(Boolean.FALSE);
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                cOUIBottomSheetDialogFragment.setPanelListener(cOUIBottomSheetDialogFragment.mCurrentPanelFragment);
            }
        });
    }

    private void setDialogOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnKeyListener(onKeyListener);
        }
    }

    private void setOnBackInvokedLocalListener(COUIBottomSheetDialog.OnBackInvokedLocalListener onBackInvokedLocalListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnBackInvokedLocalListener(onBackInvokedLocalListener);
        }
    }

    private void setOnTouchOutSideViewListener(View.OnTouchListener onTouchListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOutSideViewTouchListener(onTouchListener);
        }
    }

    private void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null && (cOUIBottomSheetDialog.getBehavior() instanceof COUIBottomSheetBehavior)) {
            ((COUIBottomSheetBehavior) this.mBottomSheetDialog.getBehavior()).setPanelDragListener(cOUIPanelDragListener);
        }
    }

    /* access modifiers changed from: private */
    public void setPanelListener(COUIPanelFragment cOUIPanelFragment) {
        if (cOUIPanelFragment != null) {
            setPanelDragListener(cOUIPanelFragment.getDragPanelListener());
            setOnTouchOutSideViewListener(cOUIPanelFragment.getOutSideViewOnTouchListener());
            setDialogOnKeyListener(cOUIPanelFragment.getDialogOnKeyListener());
            setOnBackInvokedLocalListener(cOUIPanelFragment.getOnBackInvokedLocalListener());
        }
    }

    private void setUpViewHeight(View view, boolean z) {
        int i;
        if (view != null) {
            if (z || this.mPanelHeight != 0) {
                i = -1;
            } else {
                i = -2;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    public void backToFirstPanel() {
        if (this.mCurrentPanelFragment != null) {
            setCancelable(false);
            hideKeyboard(this.mDialogFragmentView);
            final int indexOf = getChildFragmentManager().getFragments().indexOf(this.mCurrentPanelFragment);
            final COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
            if (indexOf > 0) {
                getChildFragmentManager().beginTransaction().setCustomAnimations(R$anim.coui_close_slide_enter, R$anim.coui_close_slide_exit).show((COUIPanelFragment) getChildFragmentManager().getFragments().get(indexOf - 1)).hide(this.mCurrentPanelFragment).commitNow();
            }
            if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
                this.mBottomSheetDialog.getAdjustResizeHelper().recoveryScrollingParentViewPaddingBottom(this.mCurrentPanelFragment.getDraggableLinearLayout());
            }
            this.mPanelContainer.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    if (indexOf > 0) {
                        COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onHide(Boolean.FALSE);
                        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                        cOUIBottomSheetDialogFragment.mCurrentPanelFragment = (COUIPanelFragment) cOUIBottomSheetDialogFragment.getChildFragmentManager().getFragments().get(indexOf - 1);
                        COUIBottomSheetDialogFragment.this.mBottomSheetDialog.setDragableLinearLayout(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getDraggableLinearLayout(), true);
                        COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.onShow(COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.getShowOnFirstPanel());
                        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = COUIBottomSheetDialogFragment.this;
                        cOUIBottomSheetDialogFragment2.setPanelListener(cOUIBottomSheetDialogFragment2.mCurrentPanelFragment);
                        COUIBottomSheetDialogFragment.this.mCurrentPanelFragment.setPanelFragmentAnimationListener(new COUIPanelFragment.PanelFragmentAnimationListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.2.1
                            @Override // com.coui.appcompat.panel.COUIPanelFragment.PanelFragmentAnimationListener
                            public void onAnimationEnd() {
                                if (cOUIPanelFragment.isAdded()) {
                                    cOUIPanelFragment.onAbandon(Boolean.FALSE);
                                    COUIBottomSheetDialogFragment.this.getChildFragmentManager().beginTransaction().remove(cOUIPanelFragment).commitAllowingStateLoss();
                                }
                            }
                        });
                    }
                }
            });
            this.mPanelContainer.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialogFragment.this.setCancelable(true);
                }
            });
        }
    }

    public void delPreferWidth() {
        this.mPreferWidth = -1;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.delPreferWidth();
        }
        Log.d(TAG, "delPreferWidth");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
            if (this.mPreferWidth != -1) {
                this.mBottomSheetDialog.delPreferWidth();
                return;
            }
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    public void doFeedbackAnimation() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.doFeedbackAnimation();
        }
    }

    @Deprecated
    public long getAlphaAnimDuration() {
        return this.mAlphaAnimDuration;
    }

    public COUIBottomSheetDialog getBottomSheetDialog() {
        return this.mBottomSheetDialog;
    }

    public int getCurrentPanelHeight() {
        return this.mCurrentPanelHeight;
    }

    public boolean getIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    public int getPeekHeight() {
        return this.mPeekHeight;
    }

    public boolean isFirstShowCollapsed() {
        return this.mFirstShowCollapsed;
    }

    public boolean isSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mBottomSheetDialog != null && this.mCurrentPanelHeight != 0 && getContext() != null) {
            this.mBottomSheetDialog.setHeight(Math.min(this.mCurrentPanelHeight, COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), configuration)));
            this.mBottomSheetDialog.updateLayoutWhileConfigChange(configuration);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        if (bundle != null) {
            this.mIsSavedInstanceState = true;
            this.mIsInTinyScreen = bundle.getBoolean(SAVE_IS_IN_TINY_SCREEN_PANEL_KEY, false);
            this.mIsDraggable = bundle.getBoolean(SAVE_DRAGGABLE_KEY, true);
            this.mPeekHeight = bundle.getInt(SAVE_PEEK_HEIGHT_KEY, 0);
            this.mSkipCollapsed = bundle.getBoolean(SAVE_SKIP_COLLAPSED_KEY, true);
            this.mFirstShowCollapsed = bundle.getBoolean(SAVE_FIRST_SHOW_COLLAPSED_KEY, false);
            this.mCanPullUp = bundle.getBoolean(SAVE_CAN_PULL_UP_KEY, true);
            this.mIsShowInMaxHeight = bundle.getBoolean(SAVE_SHOW_IN_MAX_HEIGHT_KEY, false);
            this.mRegisterConfigurationChangeCallBack = bundle.getBoolean(SAVE_REGISTER_CONFIGURATION_KEY, true);
            this.mIsHandlePanel = bundle.getBoolean(SAVE_IS_HANDLE_PANEL_KEY, false);
            this.mHasSetPeekHeight = bundle.getBoolean(SAVE_HAS_SET_PEEK_HEIGHT_KEY, false);
            this.mHasSetSkipCollapsed = bundle.getBoolean(SAVE_HAS_SET_SKIP_COLLAPSED_KEY, false);
            this.mFrameRate = bundle.getBoolean(SAVE_FRAME_RATE_KEY, true);
            this.mCouiPanelEdgeToEdgeEnable = bundle.getBoolean(SAVE_PANEL_EDGE_TO_EDGE, false);
            this.mSupportExitBlockingAnimation = bundle.getBoolean(SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION, false);
        }
        boolean isGestureNavigation = COUINavigationBarUtil.isGestureNavigation(requireContext());
        this.mIsGestureNavigation = isGestureNavigation;
        if (this.mIsHandlePanel) {
            if (!this.mHasSetPeekHeight) {
                if (isGestureNavigation) {
                    this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_default_peek_height_in_gesture);
                } else {
                    this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_panel_default_peek_height);
                }
            }
            if (!this.mHasSetSkipCollapsed) {
                this.mSkipCollapsed = false;
            }
        }
        if (getActivity() != null) {
            COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(getActivity(), R$style.DefaultBottomSheetDialog, this.mPhysicsFrequency, this.mPhysicsDampingRatio);
            this.mBottomSheetDialog = cOUIBottomSheetDialog;
            View view = this.mAnchorView;
            if (view != null) {
                cOUIBottomSheetDialog.setAnchorView(view);
            }
            this.mBottomSheetDialog.setIsInTinyScreen(this.mIsInTinyScreen, this.mIsFullScreenInTinyScreen);
            this.mBottomSheetDialog.setDisableSubExpand(this.mDisableSubExpand);
            this.mBottomSheetDialog.setBottomSheetDialogAnimatorListener(this.mBottomSheetDialogAnimatorListener);
        }
        this.mBottomSheetDialog.setShouldRegisterWindowInsetsListener(this.mShouldRegisterWindowInsetsListener);
        this.mBottomSheetDialog.setShowInDialogFragment(true);
        this.mBottomSheetDialog.setPeekHeight(this.mPeekHeight);
        this.mBottomSheetDialog.setIsHandlePanel(this.mIsHandlePanel);
        this.mBottomSheetDialog.setSkipCollapsed(this.mSkipCollapsed);
        this.mBottomSheetDialog.setFirstShowCollapsed(this.mFirstShowCollapsed);
        this.mBottomSheetDialog.setCanPullUp(this.mCanPullUp);
        this.mBottomSheetDialog.setIsShowInMaxHeight(this.mIsShowInMaxHeight);
        this.mBottomSheetDialog.setFrameRate(this.mFrameRate);
        this.mBottomSheetDialog.setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        this.mBottomSheetDialog.setSupportExitBlockingAnimation(this.mSupportExitBlockingAnimation);
        this.mBottomSheetDialog.setRegisterConfigurationChangeCallBack(this.mRegisterConfigurationChangeCallBack);
        this.mBottomSheetDialog.setHideDragViewHeight(this.mHideDragViewHeight);
        int i = this.mPreferWidth;
        if (i != -1) {
            this.mBottomSheetDialog.setPreferWidth(i);
        }
        initBottomSheetDialogSize();
        BottomSheetBehavior<FrameLayout> behavior = this.mBottomSheetDialog.getBehavior();
        this.mBehavior = behavior;
        behavior.setDraggable(this.mIsDraggable);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) bottomSheetBehavior).setGlobalDrag(this.mGlobalDrag);
        }
        return this.mBottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.mIsShowInMaxHeight) {
            this.mDialogFragmentView = View.inflate(getActivity(), R$layout.coui_bottom_sheet_dialog_max_height, null);
        } else {
            this.mDialogFragmentView = View.inflate(getActivity(), R$layout.coui_bottom_sheet_dialog, null);
        }
        return this.mDialogFragmentView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        COUIPanelFragment cOUIPanelFragment = this.mCurrentPanelFragment;
        if (cOUIPanelFragment != null) {
            cOUIPanelFragment.onAbandon(cOUIPanelFragment.getShowOnFirstPanel());
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOnKeyListener(null);
            this.mBottomSheetDialog.setOnBackInvokedLocalListener(null);
            this.mBottomSheetDialog.setOutSideViewTouchListener(null);
            OnDismissListener onDismissListener = this.mOnDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) bottomSheetBehavior).setPanelDragListener(null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(SAVE_PANEL_HEIGHT_KEY, this.mPanelHeight);
        bundle.putInt(SAVE_PANEL_WIDTH_KEY, this.mPanelWidth);
        bundle.putBoolean(SAVE_DRAGGABLE_KEY, this.mIsDraggable);
        bundle.putInt(SAVE_PEEK_HEIGHT_KEY, this.mPeekHeight);
        bundle.putBoolean(SAVE_SKIP_COLLAPSED_KEY, this.mSkipCollapsed);
        bundle.putBoolean(SAVE_FIRST_SHOW_COLLAPSED_KEY, this.mFirstShowCollapsed);
        bundle.putBoolean(SAVE_CAN_PULL_UP_KEY, this.mCanPullUp);
        bundle.putBoolean(SAVE_SHOW_IN_MAX_HEIGHT_KEY, this.mIsShowInMaxHeight);
        bundle.putBoolean(SAVE_IS_IN_TINY_SCREEN_PANEL_KEY, this.mIsInTinyScreen);
        bundle.putBoolean(SAVE_REGISTER_CONFIGURATION_KEY, this.mRegisterConfigurationChangeCallBack);
        bundle.putBoolean(SAVE_IS_HANDLE_PANEL_KEY, this.mIsHandlePanel);
        bundle.putBoolean(SAVE_HAS_SET_PEEK_HEIGHT_KEY, this.mHasSetPeekHeight);
        bundle.putBoolean(SAVE_HAS_SET_SKIP_COLLAPSED_KEY, this.mHasSetSkipCollapsed);
        bundle.putBoolean(SAVE_FRAME_RATE_KEY, this.mFrameRate);
        bundle.putBoolean(SAVE_PANEL_EDGE_TO_EDGE, this.mCouiPanelEdgeToEdgeEnable);
        bundle.putBoolean(SAVE_SUPPORT_EXIT_BLOCKING_ANIMATION, this.mSupportExitBlockingAnimation);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior instanceof COUIBottomSheetBehavior) {
            bottomSheetBehavior.addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.5
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onStateChanged(@NonNull View view, int i) {
                    if (i == 5) {
                        COUIBottomSheetDialogFragment.this.dismissAllowingStateLoss();
                    }
                    if (i == 2 && ((COUIBottomSheetBehavior) COUIBottomSheetDialogFragment.this.mBehavior).isCanHideKeyboard()) {
                        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                        cOUIBottomSheetDialogFragment.hideKeyboard(cOUIBottomSheetDialogFragment.mDialogFragmentView);
                    }
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public void onSlide(@NonNull View view, float f) {
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getActivity() != null) {
            this.mInputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        }
        ViewGroup viewGroup = (ViewGroup) this.mDialogFragmentView.findViewById(R$id.first_panel_container);
        this.mPanelContainer = viewGroup;
        if (viewGroup != null) {
            if (bundle != null) {
                this.mIsSavedInstanceState = true;
                this.mPanelHeight = bundle.getInt(SAVE_PANEL_HEIGHT_KEY, 0);
                this.mPanelWidth = bundle.getInt(SAVE_PANEL_WIDTH_KEY, 0);
                initBottomSheetDialogSize();
            }
            initFragment();
        }
    }

    public void replacePanelFragment(COUIPanelFragment cOUIPanelFragment) {
        if (cOUIPanelFragment != null && this.mPanelContainer != null) {
            if (this.mBottomSheetDialog.getAdjustResizeHelper() != null) {
                this.mBottomSheetDialog.getAdjustResizeHelper().setIgnoreHideKeyboardAnim(true);
            }
            hideKeyboard(this.mDialogFragmentView);
            preShowPanel(cOUIPanelFragment);
        }
    }

    @Deprecated
    public void setAlphaAnimDuration(long j) {
        this.mAlphaAnimDuration = j;
    }

    public void setAnchorView(View view) {
        this.mAnchorView = view;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null && view != null) {
            cOUIBottomSheetDialog.setAnchorView(view);
        }
    }

    public void setBottomSheetDialogAnimatorListener(COUIBottomSheetDialog.BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener) {
        this.mBottomSheetDialogAnimatorListener = bottomSheetDialogAnimatorListener;
    }

    public void setCanPullUp(boolean z) {
        this.mCanPullUp = z;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setCanPullUp(z);
        }
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z) {
        this.mCouiPanelEdgeToEdgeEnable = z;
    }

    public void setCurrentPanelHeight(int i) {
        this.mCurrentPanelHeight = i;
    }

    public void setDisableSubExpand(boolean z) {
        this.mDisableSubExpand = z;
    }

    public void setDraggable(boolean z) {
        if (this.mIsDraggable != z) {
            this.mIsDraggable = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setDraggable(z);
            }
        }
    }

    @Deprecated
    public void setExecuteNavColorAnimAfterDismiss(boolean z) {
        this.mIsExecuteNavColorAnimAfterDismiss = z;
        if (getDialog() instanceof COUIBottomSheetDialog) {
            ((COUIBottomSheetDialog) getDialog()).setExecuteNavColorAnimAfterDismiss(z);
        }
    }

    @Deprecated
    public void setFinalNavColorAfterDismiss(@ColorInt int i) {
        this.mFinalNavColorAfterDismiss = i;
        if (getDialog() instanceof COUIBottomSheetDialog) {
            ((COUIBottomSheetDialog) getDialog()).setFinalNavColorAfterDismiss(i);
        }
    }

    public void setFirstShowCollapsed(boolean z) {
        this.mFirstShowCollapsed = z;
    }

    public void setFrameRate(boolean z) {
        this.mFrameRate = z;
    }

    public void setGlobalDrag(boolean z) {
        this.mGlobalDrag = z;
    }

    public void setHeight(int i) {
        this.mPanelHeight = i;
        if (this.mBottomSheetDialog != null) {
            initBottomSheetDialogSize();
        }
        if (this.mCurrentPanelFragment != null) {
            setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
        }
    }

    public void setHideDragViewHeight(int i) {
        this.mHideDragViewHeight = i;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setHideDragViewHeight(i);
        }
    }

    public void setIsHandlePanel(boolean z) {
        this.mIsHandlePanel = z;
    }

    public void setIsInTinyScreen(boolean z, boolean z2) {
        this.mIsInTinyScreen = z;
        this.mIsFullScreenInTinyScreen = z2;
        if (z) {
            setIsShowInMaxHeight(true);
        }
    }

    public void setIsShowInMaxHeight(boolean z) {
        this.mIsShowInMaxHeight = z;
    }

    public void setMainPanelFragment(COUIPanelFragment cOUIPanelFragment) {
        this.mCurrentPanelFragment = cOUIPanelFragment;
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setPanelFragment(final COUIPanelFragment cOUIPanelFragment, Boolean bool) {
        this.mCurrentPanelFragment = cOUIPanelFragment;
        this.mBottomSheetDialog.setDragableLinearLayout(cOUIPanelFragment.getDraggableLinearLayout(), true);
        this.mPanelContainer.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialogFragment.6
            @Override // java.lang.Runnable
            public void run() {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = COUIBottomSheetDialogFragment.this;
                cOUIBottomSheetDialogFragment.mCurrentPanelHeight = cOUIBottomSheetDialogFragment.getFragmentHeight(cOUIPanelFragment);
            }
        });
        setUpViewHeight(this.mPanelContainer, this.mIsShowInMaxHeight);
    }

    public void setPeekHeight(int i) {
        this.mPeekHeight = i;
        this.mHasSetPeekHeight = true;
    }

    public void setPreferWidth(int i) {
        this.mPreferWidth = i;
        ci5.a(new StringBuilder("setPreferWidth =："), this.mPreferWidth, TAG);
    }

    public void setShouldRegisterWindowInsetsListener(boolean z) {
        this.mShouldRegisterWindowInsetsListener = z;
    }

    public void setSkipCollapsed(boolean z) {
        this.mSkipCollapsed = z;
        this.mHasSetSkipCollapsed = true;
    }

    public void setSupportExitBlockingAnimation(boolean z) {
        if (this.mSupportExitBlockingAnimation != z) {
            this.mSupportExitBlockingAnimation = z;
            COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.setSupportExitBlockingAnimation(z);
            }
        }
    }

    public void setWidth(int i) {
        this.mPanelWidth = i;
        if (this.mBottomSheetDialog != null) {
            initBottomSheetDialogSize();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(@NonNull FragmentManager fragmentManager, @Nullable String str) {
        show(fragmentManager, str, null);
    }

    public boolean updateFollowHandPanelLocation() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog == null) {
            return false;
        }
        return cOUIBottomSheetDialog.updateFollowHandPanelLocation();
    }

    public void show(@NonNull FragmentManager fragmentManager, @Nullable String str, View view) {
        COUIBottomSheetDialog cOUIBottomSheetDialog;
        if (!isAdded()) {
            int i = this.mPreferWidth;
            if (!(i == -1 || (cOUIBottomSheetDialog = this.mBottomSheetDialog) == null)) {
                cOUIBottomSheetDialog.setPreferWidth(i);
            }
            if (this.mCurrentPanelFragment == null) {
                this.mCurrentPanelFragment = new COUIPanelFragment();
            }
            this.mCurrentPanelFragment.setIsInTinyScreen(this.mIsInTinyScreen);
            this.mAnchorView = view;
            super.show(fragmentManager, str);
        }
    }

    public void dismiss(boolean z) {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.mBottomSheetDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss(z);
            if (this.mPreferWidth != -1) {
                this.mBottomSheetDialog.delPreferWidth();
                return;
            }
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            Log.e(TAG, e.getMessage(), e);
        }
    }

    public COUIBottomSheetDialogFragment(float f, float f2) {
        this.mAlphaAnimDuration = 100;
        this.mIsSavedInstanceState = false;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mIsDraggable = true;
        this.mCanPullUp = true;
        this.mIsShowInMaxHeight = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mAnchorView = null;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mPreferWidth = -1;
        this.mHasSetPeekHeight = false;
        this.mHasSetSkipCollapsed = false;
        this.mIsHandlePanel = false;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mPhysicsFrequency = f;
        this.mPhysicsDampingRatio = f2;
    }
}
