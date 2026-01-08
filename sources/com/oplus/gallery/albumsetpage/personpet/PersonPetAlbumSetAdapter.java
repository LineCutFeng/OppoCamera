package com.oplus.gallery.albumsetpage.personpet;

import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.otj;
import com.oplus.aiunit.vision.uln;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetAlbumSetAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/PersonPetAlbumSetAdapter;", "Lcom/oplus/aiunit/vision/uln;", "TViewData", "Lcom/oplus/gallery/standard_lib/baselist/view/BaseListAdapter;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PersonPetAlbumSetAdapter<TViewData extends uln> extends BaseListAdapter<TViewData> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonPetAlbumSetAdapter(jlb jlb, otj otj) {
        super(jlb, otj);
        Intrinsics.checkNotNullParameter(jlb, "layoutDetail");
        Intrinsics.checkNotNullParameter(otj, "configProvider");
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter, com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter
    public final String K() {
        return "PersonPetAlbumSetAdapter";
    }
}
