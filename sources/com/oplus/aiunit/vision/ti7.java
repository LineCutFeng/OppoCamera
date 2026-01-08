package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.panel.COUIPanelDragListener;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.toolbar.COUIActionMenuView;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.si7;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.settingpage.SettingsActivity;
import com.oplus.gallery.standard_lib.ui.panel.PanelFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ti7 implements n2l.a, COUIActionMenuView.OverflowMenuListener, haa, SettingsActivity.b, COUIPanelDragListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10360a;

    public /* synthetic */ ti7(Object obj) {
        this.f10360a = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        si7.e.invoke$lambda$1((si7) this.f10360a);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.z0.invoke$lambda$0((jle) this.f10360a);
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.b
    public final void d(FragmentActivity fragmentActivity) {
        int i = SettingsActivity.SettingFragment.R;
        ((SettingsActivity.SettingFragment) this.f10360a).W1(fragmentActivity);
    }

    @Override // com.coui.appcompat.panel.COUIPanelDragListener
    public final boolean onDragWhileEditing() {
        return ((PanelFragment) this.f10360a).lambda$setupPanelDragListener$0();
    }

    @Override // com.coui.appcompat.toolbar.COUIActionMenuView.OverflowMenuListener
    public final void onOverflowMenuPreShow(COUIPopupListWindow cOUIPopupListWindow) {
        List<PopupListItem> list;
        BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) this.f10360a;
        int i = BaseAlbumFragment.R1;
        Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
        baseAlbumFragment.E0 = cOUIPopupListWindow;
        if (cOUIPopupListWindow != null) {
            gh0 gh0 = baseAlbumFragment.U0;
            if (gh0 != null) {
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "moreMenuPopup");
                List<PopupListItem> itemList = cOUIPopupListWindow.getItemList();
                Intrinsics.checkNotNull(itemList);
                for (PopupListItem popupListItem : itemList) {
                    if (popupListItem.getId() == R$id.action_sort) {
                        popupListItem.setSubMenuItemList((ArrayList) CollectionsKt___CollectionsKt.toCollection(gh0.c().values(), new ArrayList()));
                    }
                }
            }
            de0 de0 = baseAlbumFragment.V0;
            if (de0 != null) {
                Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "menuPopup");
                de0.f = cOUIPopupListWindow;
                if (de0.c.L()) {
                    COUIPopupListWindow cOUIPopupListWindow2 = de0.f;
                    if (cOUIPopupListWindow2 != null) {
                        list = cOUIPopupListWindow2.getItemList();
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        for (PopupListItem popupListItem2 : list) {
                            if (popupListItem2.getId() == R$id.action_set_album_cover) {
                                popupListItem2.setSubMenuItemList((ArrayList) CollectionsKt___CollectionsKt.toCollection(((Map) de0.g.getValue()).values(), new ArrayList()));
                            }
                        }
                    }
                }
            }
        }
    }
}
