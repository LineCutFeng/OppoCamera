package com.oplus.gallery.explorepage.person;

import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uwe;
import com.oplus.aiunit.vision.v1l;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/explorepage/person/PersonAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "explorepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPersonAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonAlbumSetViewModel.kt\ncom/oplus/gallery/explorepage/person/PersonAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
/* loaded from: classes8.dex */
public class PersonAlbumSetViewModel extends AlbumSetViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final String f13935a = "PersonAlbumSet";
    public final String b = "PersonAlbumSetLoad";
    public final sue c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PersonAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/Person/PersonAlbumSet"));
        this.c = sue;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public String getAlbumsetTaskName() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13935a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public sla<fue> getSelectionModel() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return "PersonAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (!uwe.class.getName().equals(wmc.g())) {
            return super.onCreateViewData(wmc, i);
        }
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
        sla<fue> selectionModel = getSelectionModel();
        fue fue2 = uwe.b;
        Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
        bundle.putBoolean("isSelected", selectionModel.i(fue2));
        if ((uwe.h() & 268435456) != 0) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("isSupportCreateMemory", z);
        Intrinsics.checkNotNull(fue);
        return new PersonAlbumViewData(fue, i, e, T, j, 0, E, G, null, null, null, bundle, j2, 1824, null);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItem(int i, boolean z) {
        fue fue;
        wmc cacheData = getCacheData(i);
        if (cacheData != null) {
            fue = cacheData.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            return false;
        }
        if (!Intrinsics.areEqual(v1l.b.toString(), fue.toString())) {
            return super.selectItem(i, z);
        }
        kg8.e(getTag(), "selectItem, item is disable to select", null);
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        List<qlc> s = wmc != null ? wmc.s() : null;
        if (s == null || s.isEmpty()) {
            return null;
        }
        if (!(wmc instanceof fle)) {
            return super.createThumbnailTask(wmc, albumViewData, styleData);
        }
        if (albumViewData.getSupportedAbilities() == null) {
            albumViewData.setSupportedAbilities(new Bundle());
            Unit unit = Unit.INSTANCE;
        }
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        if (supportedAbilities != null) {
            supportedAbilities.putBoolean("isOtherPersonAlbumSet", true);
        }
        return AlbumSetViewModel.createGridThumbnailTask$default(this, wmc, null, null, 6, null);
    }
}
