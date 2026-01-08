package com.oplus.gallery.sharepage.moreshare;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.gn5;
import com.oplus.aiunit.vision.jm2;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$menu;
import com.oplus.gallery.sharepage.R$string;
import com.oplus.gallery.sharepage.moreshare.AllItemPanelFragment;
import com.support.appcompat.R$drawable;
import com.support.toolbar.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllItemPanelFragment.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/AllItemPanelFragment;", "Lcom/oplus/gallery/sharepage/moreshare/BasePanelFragment;", "()V", "allItemFragment", "Lcom/oplus/gallery/sharepage/moreshare/AllItemFragment;", "initContentLayout", "", "initOnBackKeyListener", "initToolbar", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class AllItemPanelFragment extends BasePanelFragment {
    private AllItemFragment allItemFragment;

    public static final boolean initOnBackKeyListener$lambda$5(AllItemPanelFragment allItemPanelFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(allItemPanelFragment, "this$0");
        if (i == 4 && keyEvent.getAction() == 1) {
            allItemPanelFragment.transparentMaskColor();
            allItemPanelFragment.dismissPanel();
        }
        return true;
    }

    public static final void initToolbar$lambda$3$lambda$0(AllItemPanelFragment allItemPanelFragment, View view) {
        Intrinsics.checkNotNullParameter(allItemPanelFragment, "this$0");
        allItemPanelFragment.dismissPanel();
    }

    public static final boolean initToolbar$lambda$3$lambda$2$lambda$1(AllItemPanelFragment allItemPanelFragment, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(allItemPanelFragment, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "it");
        allItemPanelFragment.replacePanelFragment(new EditPanelFragment());
        return true;
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initContentLayout() {
        AllItemFragment allItemFragment = new AllItemFragment();
        this.allItemFragment = allItemFragment;
        getChildFragmentManager().beginTransaction().replace(getContentResId(), allItemFragment).commit();
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initOnBackKeyListener() {
        setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.op0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return AllItemPanelFragment.initOnBackKeyListener$lambda$5(AllItemPanelFragment.this, dialogInterface, i, keyEvent);
            }
        });
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initToolbar() {
        COUIToolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setVisibility(0);
            toolbar.setTitle(toolbar.getContext().getResources().getString(R$string.all_items));
            toolbar.setIsTitleCenterStyle(false);
            toolbar.setTitleTextAppearance(requireContext(), R$style.TextAppearance_COUI_AppCompatSupport_Toolbar_Title_Panel_Second);
            toolbar.setNavigationIcon(ContextCompat.getDrawable(toolbar.getContext(), R$drawable.coui_back_arrow));
            toolbar.setNavigationOnClickListener(new jm2(this, 4));
            toolbar.inflateMenu(R$menu.menu_all_app_edit);
            toolbar.getMenu().findItem(R$id.menu_edit).setOnMenuItemClickListener(new gn5(this, 1));
        }
    }
}
