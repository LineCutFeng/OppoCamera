package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.ju5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.framework.abilities.data.sortablemodel.OtherAlbumSetModel;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OtherAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/OtherAlbumSetViewModel;", "Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/AllAlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class OtherAlbumSetViewModel extends AllAlbumSetViewModel {
    public final String T = "OtherAlbumSetLoad";
    public final sue U;

    /* compiled from: OtherAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ uln $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uln uln) {
            super(0);
            this.$viewData = uln;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setViewData, viewData: " + this.$viewData;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OtherAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/Local/OtherAlbumSet"));
        this.U = sue;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
    public final g F() {
        return null;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.T;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.U;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "OtherAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
    public final boolean notifyUserOrderUpdated(ju5 ju5, ju5 ju52) {
        Intrinsics.checkNotNullParameter(ju5, TypedValues.TransitionType.S_FROM);
        Intrinsics.checkNotNullParameter(ju52, TypedValues.TransitionType.S_TO);
        boolean notifyUserOrderUpdated = super.notifyUserOrderUpdated(ju5, ju52);
        if (notifyUserOrderUpdated) {
            Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/other_album_set");
            Intrinsics.checkNotNullExpressionValue(parse, "getContentUri(...)");
            notifyUri(parse);
        }
        return notifyUserOrderUpdated;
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
        kg8.z("OtherAlbumSetViewModel", null, new a(uln));
        bundle.putBoolean("is_positive_order", isPositiveOrderFromSetting());
        bundle.remove("path_str");
        com.oplus.gallery.framework.abilities.data.model.a d = y45.d(bundle, uln.getModelType());
        Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.sortablemodel.OtherAlbumSetModel");
        OtherAlbumSetModel otherAlbumSetModel = (OtherAlbumSetModel) d;
        Intrinsics.checkNotNullParameter(otherAlbumSetModel, "<set-?>");
        this.v = otherAlbumSetModel;
        setDataModel(d);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel
    public final void H() {
    }
}
