package com.oplus.gallery.sharepage.moreshare;

import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.support.appcompat.R$attr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasePanelFragment.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0017\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0001J\u0006\u0010\u0012\u001a\u00020\u0004¨\u0006\u0013"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/BasePanelFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "()V", "backToFirstPanel", "", "dismissPanel", "initContentLayout", "initOnBackKeyListener", "initToolbar", "initView", "panelView", "Landroid/view/View;", "onShow", "isShowOnFirstPanel", "", "(Ljava/lang/Boolean;)V", "replacePanelFragment", "panelFragment", "transparentMaskColor", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public class BasePanelFragment extends COUIPanelFragment {
    public final void backToFirstPanel() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
        } else {
            cOUIBottomSheetDialogFragment = null;
        }
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.backToFirstPanel();
        }
    }

    public final void dismissPanel() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        transparentMaskColor();
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
        } else {
            cOUIBottomSheetDialogFragment = null;
        }
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(View view) {
        initToolbar();
        initContentLayout();
        initOnBackKeyListener();
    }

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void onShow(Boolean bool) {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        Dialog dialog;
        super.onShow(bool);
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialog cOUIBottomSheetDialog = null;
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
        } else {
            cOUIBottomSheetDialogFragment = null;
        }
        if (cOUIBottomSheetDialogFragment != null) {
            dialog = cOUIBottomSheetDialogFragment.getDialog();
        } else {
            dialog = null;
        }
        if (dialog instanceof COUIBottomSheetDialog) {
            cOUIBottomSheetDialog = (COUIBottomSheetDialog) dialog;
        }
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setPanelBackgroundTintColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorSurfaceWithCard));
        }
    }

    public final void replacePanelFragment(COUIPanelFragment cOUIPanelFragment) {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        Intrinsics.checkNotNullParameter(cOUIPanelFragment, "panelFragment");
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
        } else {
            cOUIBottomSheetDialogFragment = null;
        }
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.replacePanelFragment(cOUIPanelFragment);
        }
    }

    public final void transparentMaskColor() {
        COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment;
        Dialog dialog;
        Fragment parentFragment = getParentFragment();
        COUIBottomSheetDialog cOUIBottomSheetDialog = null;
        if (parentFragment instanceof COUIBottomSheetDialogFragment) {
            cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) parentFragment;
        } else {
            cOUIBottomSheetDialogFragment = null;
        }
        if (cOUIBottomSheetDialogFragment != null) {
            dialog = cOUIBottomSheetDialogFragment.getDialog();
        } else {
            dialog = null;
        }
        if (dialog instanceof COUIBottomSheetDialog) {
            cOUIBottomSheetDialog = (COUIBottomSheetDialog) dialog;
        }
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.setOutsideMaskColor(0);
        }
    }

    public void initContentLayout() {
    }

    public void initOnBackKeyListener() {
    }

    public void initToolbar() {
    }
}
