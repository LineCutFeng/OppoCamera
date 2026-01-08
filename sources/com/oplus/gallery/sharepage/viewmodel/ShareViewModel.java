package com.oplus.gallery.sharepage.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.fu1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.obb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.vei;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/viewmodel/ShareViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShareViewModel extends AlbumViewModel {
    public final String u = "Share";
    public fu1<qlc, vbb> v = new fu1<>(new vbb[16], new obb[32], -1, -1, 4, 8, 2, new vei(-1, -1), new vei(-1, -1), new vei(-1, -1), -1);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ShareViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    public final vbb D(int i, qlc qlc) {
        co7 co7;
        qwb l0;
        fue fue;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        vbb D = super.D(i, qlc);
        if (qlc instanceof co7) {
            co7 = (co7) qlc;
        } else {
            co7 = null;
        }
        if (!(co7 == null || (l0 = co7.l0()) == null || (fue = l0.b) == null)) {
            Intrinsics.checkNotNull(fue);
            String fue2 = fue.toString();
            Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
            D.setId(fue2);
            D.e.put("isSelected", Boolean.valueOf(this.m.i(fue)));
        }
        return D;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.u;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final fu1<qlc, vbb> getReloadInfo() {
        return this.v;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "ShareViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setReloadInfo(fu1<qlc, vbb> fu1) {
        Intrinsics.checkNotNullParameter(fu1, "<set-?>");
        this.v = fu1;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void onSetDataModel() {
    }
}
