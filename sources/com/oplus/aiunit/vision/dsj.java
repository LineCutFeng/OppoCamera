package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionAlbumSetTabFragment;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionPanelDialog;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumSetTabFragment.kt */
/* loaded from: classes8.dex */
public final class dsj extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ SelectionAlbumSetTabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dsj(SelectionAlbumSetTabFragment selectionAlbumSetTabFragment) {
        super(2);
        this.this$0 = selectionAlbumSetTabFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        Fragment parentFragment;
        SelectionAlbumSetTabFragment selectionAlbumSetTabFragment = this.this$0;
        int i3 = SelectionAlbumSetTabFragment.a1;
        g F = selectionAlbumSetTabFragment.K4().F();
        if (F != null) {
            Bundle bundle = new Bundle(selectionAlbumSetTabFragment.getArguments());
            bundle.putString("ALBUM_NAVIGATION_TRACK_PAGE_ID", "media_album");
            bundle.putParcelable("albumViewData.key", F.e(i));
            bundle.putBundle("albumModelBundle.key", F.b(i));
            Fragment parentFragment2 = selectionAlbumSetTabFragment.getParentFragment();
            SelectionAlbumFragment selectionAlbumFragment = null;
            Fragment parentFragment3 = (parentFragment2 == null || (parentFragment = parentFragment2.getParentFragment()) == null) ? null : parentFragment.getParentFragment();
            SelectionPanelDialog selectionPanelDialog = parentFragment3 instanceof SelectionPanelDialog ? (SelectionPanelDialog) parentFragment3 : null;
            if (selectionPanelDialog != null) {
                Fragment a2 = i58.a(new pkh("router://base/selection_album_fragment"));
                if (a2 instanceof SelectionAlbumFragment) {
                    selectionAlbumFragment = (SelectionAlbumFragment) a2;
                }
                if (selectionAlbumFragment != null) {
                    selectionAlbumFragment.setArguments(bundle);
                    selectionPanelDialog.V1(selectionAlbumFragment);
                    return;
                }
                return;
            }
            SelectionAlbumFragment selectionAlbumFragment2 = (SelectionAlbumFragment) BaseFragment.D2(selectionAlbumSetTabFragment, 1, R$id.base_fragment_container, new pkh("router://base/selection_album_fragment"), null, null, bundle, BaseFragment.B, 24);
        }
    }
}
