package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.panel.DiySizePanelFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import com.support.panel.R$dimen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class en5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DiySizePanelFragment f3771a;

    public /* synthetic */ en5(DiySizePanelFragment diySizePanelFragment) {
        this.f3771a = diySizePanelFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        PanelFragment panelFragment;
        int i = DiySizePanelFragment.o;
        DiySizePanelFragment diySizePanelFragment = this.f3771a;
        Intrinsics.checkNotNullParameter(diySizePanelFragment, "this$0");
        COUIViewPager2 cOUIViewPager2 = diySizePanelFragment.k;
        if (cOUIViewPager2 != null) {
            Context requireContext = diySizePanelFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            if (ogj.l(requireContext) && (panelFragment = diySizePanelFragment.g) != null) {
                int dimensionPixelSize = cOUIViewPager2.getResources().getDimensionPixelSize(R$dimen.coui_bottom_sheet_margin_bottom_smallland_default) + cOUIViewPager2.getResources().getDimensionPixelSize(com.support.toolbar.R$dimen.toolbar_min_height);
                COUITabLayout cOUITabLayout = diySizePanelFragment.h;
                if (cOUITabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout = null;
                }
                int panelDialogHeight = panelFragment.getPanelDialogHeight() - (cOUITabLayout.getHeight() + dimensionPixelSize);
                if (cOUIViewPager2.getHeight() < panelDialogHeight) {
                    ViewGroup.LayoutParams layoutParams = cOUIViewPager2.getLayoutParams();
                    if (layoutParams != null) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                        layoutParams2.height = panelDialogHeight;
                        cOUIViewPager2.setLayoutParams(layoutParams2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
            }
        }
    }
}
