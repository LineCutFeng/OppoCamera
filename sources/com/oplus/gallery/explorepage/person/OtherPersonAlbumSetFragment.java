package com.oplus.gallery.explorepage.person;

import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.basebiz.R$menu;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtherPersonAlbumSetFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/explorepage/person/OtherPersonAlbumSetFragment;", "Lcom/oplus/gallery/explorepage/person/PersonAlbumSetFragment;", "<init>", "()V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class OtherPersonAlbumSetFragment extends PersonAlbumSetFragment {
    public final boolean L0 = true;

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment
    public final String J4() {
        return "more_face_album_set_page";
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment
    public final String K4() {
        String string = getString(R$string.base_hide_face_album_set);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment
    public final String L4() {
        return "/Person/PersonOtherAlbumSet";
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final boolean N3() {
        return this.L0;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment
    public final int P2() {
        return R$menu.main_selection_face_album_set_hidemode_split_tab;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment
    public final ListViewModel<wmc, AlbumViewData> e4() {
        return (ListViewModel) new ViewModelProvider(this).get(OtherPersonAlbumSetViewModel.class);
    }
}
