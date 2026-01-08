package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.aim;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumTitleViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionAlbumSetTabViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionAlbumSetTabViewModel;", "Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionAlbumSetTabViewModel extends AllAlbumSetViewModel {
    public int U;
    public final String T = "SelectionAlbumSetTab";
    public final boolean V = bq4.e("feature_is_support_olive", false, 6);
    public final boolean W = bq4.e("feature_is_support_portraitblur", false, 6);
    public final a X = new a(this, getContext());

    /* compiled from: SelectionAlbumSetTabViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends g {
        public final /* synthetic */ SelectionAlbumSetTabViewModel h;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionAlbumSetTabViewModel selectionAlbumSetTabViewModel, Context context) {
            super(context);
            this.h = selectionAlbumSetTabViewModel;
        }

        @Override // com.oplus.gallery.albumsetpage.allalbum.ui.g
        public final LinkedHashMap g() {
            SelectionAlbumSetTabViewModel selectionAlbumSetTabViewModel = this.h;
            kg8.c("VirtualEntryBuilder", 3, new a(selectionAlbumSetTabViewModel));
            int i = selectionAlbumSetTabViewModel.U;
            if ((i & 3) == 3) {
                return h();
            }
            if ((i & 1) == 1) {
                return i();
            }
            if ((i & 4) == 4 || (i & 512) == 512) {
                return i();
            }
            return new LinkedHashMap();
        }

        public final LinkedHashMap i() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            SelectionAlbumSetTabViewModel selectionAlbumSetTabViewModel = this.h;
            if (selectionAlbumSetTabViewModel.V) {
                linkedHashMap.put(2, a(2));
            }
            if (selectionAlbumSetTabViewModel.W) {
                linkedHashMap.put(4, a(4));
            }
            linkedHashMap.put(5, a(5));
            linkedHashMap.put(6, a(6));
            linkedHashMap.put(7, a(7));
            linkedHashMap.put(10, a(10));
            linkedHashMap.put(11, a(11));
            return linkedHashMap;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionAlbumSetTabViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
    public final g F() {
        return this.X;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.T;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SelectionAlbumSetTabViewModel";
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (!(wmc instanceof aim)) {
            return super.onCreateViewData(wmc, i);
        }
        aim aim = (aim) wmc;
        String fue = aim.b.toString();
        long j = aim.f13572a;
        String E = aim.E();
        y45.f12397a.getClass();
        String e = y45.e(wmc);
        int b = MediaSetUtils.b(wmc);
        Intrinsics.checkNotNull(fue);
        return new AlbumTitleViewData(fue, i, e, j, E, b);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        super.setViewData(uln, bundle);
        this.U = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, this.U);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }
}
