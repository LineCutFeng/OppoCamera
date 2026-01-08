package com.oplus.gallery.sharepage.moreshare;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.MenuItem;
import androidx.lifecycle.ViewModelKt;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.b8k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$menu;
import com.oplus.gallery.sharepage.moreshare.EditPanelFragment;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import com.support.toolbar.R$style;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditPanelFragment.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/EditPanelFragment;", "Lcom/oplus/gallery/sharepage/moreshare/BasePanelFragment;", "()V", "cancelItem", "Landroid/view/MenuItem;", "doneItem", "editItemFragment", "Lcom/oplus/gallery/sharepage/moreshare/EditItemFragment;", "initContentLayout", "", "initOnBackKeyListener", "initToolbar", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EditPanelFragment extends BasePanelFragment {
    private MenuItem cancelItem;
    private MenuItem doneItem;
    private EditItemFragment editItemFragment;

    /* access modifiers changed from: private */
    public static final boolean initOnBackKeyListener$lambda$6(EditPanelFragment editPanelFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(editPanelFragment, "this$0");
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        editPanelFragment.backToFirstPanel();
        return false;
    }

    /* access modifiers changed from: private */
    public static final boolean initToolbar$lambda$4$lambda$1$lambda$0(EditPanelFragment editPanelFragment, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(editPanelFragment, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "it");
        editPanelFragment.backToFirstPanel();
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean initToolbar$lambda$4$lambda$3$lambda$2(EditPanelFragment editPanelFragment, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(editPanelFragment, "this$0");
        Intrinsics.checkNotNullParameter(menuItem, "it");
        EditItemFragment editItemFragment = editPanelFragment.editItemFragment;
        if (editItemFragment != null) {
            StringBuilder sb = new StringBuilder("onDoneButtonClick:");
            Lazy lazy = editItemFragment.G;
            sb.append(((ShareInnerViewModel) lazy.getValue()).d0);
            kg8.b("EditItemFragment", 3, sb.toString());
            ShareInnerViewModel shareInnerViewModel = (ShareInnerViewModel) lazy.getValue();
            shareInnerViewModel.getClass();
            kg8.b("ShareInnerViewModel", 3, "updateSharePinnedData: ");
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(shareInnerViewModel), Dispatchers.getIO(), null, new b8k(shareInnerViewModel, null), 2, null);
        }
        editPanelFragment.dismissPanel();
        return true;
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initContentLayout() {
        EditItemFragment editItemFragment = new EditItemFragment();
        this.editItemFragment = editItemFragment;
        getChildFragmentManager().beginTransaction().replace(getContentResId(), editItemFragment).commit();
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initOnBackKeyListener() {
        setDialogOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.w26
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return EditPanelFragment.initOnBackKeyListener$lambda$6(EditPanelFragment.this, dialogInterface, i, keyEvent);
            }
        });
    }

    @Override // com.oplus.gallery.sharepage.moreshare.BasePanelFragment
    public void initToolbar() {
        COUIToolbar toolbar = getToolbar();
        if (toolbar != null) {
            toolbar.setVisibility(0);
            toolbar.setTitle(toolbar.getContext().getResources().getString(R$string.common_text_edit));
            toolbar.setIsTitleCenterStyle(true);
            toolbar.setTitleTextAppearance(requireContext(), R$style.TextAppearance_COUI_AppCompatSupport_Toolbar_Title_Panel_Second);
            toolbar.inflateMenu(R$menu.menu_panel_edit);
            MenuItem findItem = toolbar.getMenu().findItem(R$id.menu_cancel);
            findItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.x26
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return EditPanelFragment.initToolbar$lambda$4$lambda$1$lambda$0(EditPanelFragment.this, menuItem);
                }
            });
            this.cancelItem = findItem;
            MenuItem findItem2 = toolbar.getMenu().findItem(R$id.menu_done);
            findItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.y26
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return EditPanelFragment.initToolbar$lambda$4$lambda$3$lambda$2(EditPanelFragment.this, menuItem);
                }
            });
            this.doneItem = findItem2;
        }
    }
}
