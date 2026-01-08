package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AlbumSetTabViewModel;", "Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AlbumSetTabViewModel extends AllAlbumSetViewModel {
    public final g T = new g(getContext());

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumSetTabViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
    public final g F() {
        return this.T;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "AlbumSetTabViewModel";
    }
}
