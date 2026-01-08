package com.oplus.gallery.explorepage.person;

import android.app.Application;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OtherPersonAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/explorepage/person/OtherPersonAlbumSetViewModel;", "Lcom/oplus/gallery/explorepage/person/PersonAlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class OtherPersonAlbumSetViewModel extends PersonAlbumSetViewModel {
    public final String d = "OtherPersonAlbumSetLoad";
    public final sue e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OtherPersonAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/Person/PersonOtherAlbumSet"));
        this.e = sue;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.d;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.e;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "OtherPersonAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.explorepage.person.PersonAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }
}
