package com.oplus.gallery.albumsetpage.personpet.viewmodel;

import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.l3f;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.personpet.PersonPetAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionPersonPetAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/personpet/viewmodel/SelectionPersonPetAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionPersonPetAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionPersonPetAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/SelectionPersonPetAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionPersonPetAlbumSetViewModel extends AlbumSetViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final sue f13379a = new sue();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionPersonPetAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.f13379a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        boolean equals = uwe.class.getName().equals(wmc.g());
        sue sue = this.f13379a;
        if (equals) {
            String fue = wmc.b.toString();
            y45.f12397a.getClass();
            String e = y45.e(wmc);
            boolean T = wmc.T();
            long j = wmc.f13572a;
            String E = wmc.E();
            String G = wmc.G();
            uwe uwe = (uwe) wmc;
            long j2 = uwe.B;
            Bundle bundle = new Bundle();
            fue fue2 = uwe.b;
            Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
            bundle.putBoolean("isSelected", sue.i(fue2));
            if ((uwe.h() & 268435456) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("isSupportCreateMemory", z2);
            Intrinsics.checkNotNull(fue);
            return new PersonPetAlbumViewData(fue, i, e, T, j, 0, E, null, G, null, null, null, bundle, j2, 3744, null);
        } else if (!l3f.class.getName().equals(wmc.g())) {
            return super.onCreateViewData(wmc, i);
        } else {
            String fue3 = wmc.b.toString();
            y45.f12397a.getClass();
            String e2 = y45.e(wmc);
            boolean T2 = wmc.T();
            long j3 = wmc.f13572a;
            String E2 = wmc.E();
            String G2 = wmc.G();
            l3f l3f = (l3f) wmc;
            long j4 = l3f.E;
            Bundle bundle2 = new Bundle();
            fue fue4 = l3f.b;
            Intrinsics.checkNotNullExpressionValue(fue4, "getPath(...)");
            bundle2.putBoolean("isSelected", sue.i(fue4));
            if ((l3f.h() & 268435456) != 0) {
                z = true;
            } else {
                z = false;
            }
            bundle2.putBoolean("isSupportCreateMemory", z);
            Intrinsics.checkNotNull(fue3);
            return new PersonPetAlbumViewData(fue3, i, e2, T2, j3, 0, E2, null, G2, null, null, null, bundle2, j4, 3744, null);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        super.setViewData(uln, bundle);
        a<wmc> model = getModel();
        if (model != null) {
            this.f13379a.m(model);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        List<qlc> s = wmc != null ? wmc.s() : null;
        if (s == null || s.isEmpty()) {
            return null;
        }
        return super.createThumbnailTask(wmc, albumViewData, styleData);
    }
}
