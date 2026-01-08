package com.oplus.gallery.albumsetpage.selection.albums.viewmodel;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.oplus.aiunit.vision.aim;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumTitleViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/albums/viewmodel/SelectionAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSelectionAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/selection/albums/viewmodel/SelectionAlbumSetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,169:1\n1#2:170\n*E\n"})
/* loaded from: classes8.dex */
public final class SelectionAlbumSetViewModel extends AlbumSetViewModel {
    public final Lazy c;
    public final Lazy d;

    /* renamed from: a  reason: collision with root package name */
    public final String f13388a = "SelectionAlbumSet";
    public final String b = "SelectionAlbumSetLoad";
    public final sue e = new sue();

    /* compiled from: SelectionAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Application $application;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            super(0);
            this.$application = application;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.$application.getResources().getDrawable(R$drawable.common_ic_card_case, null);
        }
    }

    /* compiled from: SelectionAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Application $application;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Application application) {
            super(0);
            this.$application = application;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.$application.getResources().getDrawable(R$drawable.base_button_add_to, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.c = LazyKt.lazy(new a(application));
        this.d = LazyKt.lazy(new b(application));
    }

    public static String C(AlbumViewData albumViewData, wmc wmc) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        if (MediaSetUtils.e(wmc)) {
            return "3";
        }
        if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/CameraAlbum")) {
            return "1";
        }
        if (Intrinsics.areEqual(albumViewData.getModelType(), "/Local/CardCaseAlbum")) {
            return "2";
        }
        if (wmc.U()) {
            return "4";
        }
        return "";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13388a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.e;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SelectionAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        if (!(wmc instanceof aim)) {
            return super.onCreateViewData(wmc, i);
        }
        aim aim = (aim) wmc;
        String fue = aim.b.toString();
        long j = aim.f13572a;
        String string = getContext().getString(R$string.model_title_more_album);
        y45.f12397a.getClass();
        String e = y45.e(wmc);
        int b2 = MediaSetUtils.b(wmc);
        Intrinsics.checkNotNull(fue);
        return new AlbumTitleViewData(fue, i, e, j, string, b2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean selectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        super.setViewData(uln, bundle);
        com.oplus.gallery.framework.abilities.data.model.a<wmc> model = getModel();
        if (model != null) {
            this.e.m(model);
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.nrj
    public final boolean unselectItems(Set<Integer> set, boolean z) {
        Intrinsics.checkNotNullParameter(set, "positions");
        return false;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        Bundle supportedAbilities = albumViewData.getSupportedAbilities();
        boolean z = true;
        if (supportedAbilities != null && supportedAbilities.getBoolean("isCreateNewAlbum", false)) {
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return AlbumSetViewModel.createDrawableThumbnailTask$default(this, (Drawable) value, null, 2, null);
        }
        if (Intrinsics.areEqual(wmc != null ? wmc.g() : null, c.class.getName())) {
            Object value2 = this.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return AlbumSetViewModel.createDrawableThumbnailTask$default(this, (Drawable) value2, null, 2, null);
        }
        List<qlc> s = wmc != null ? wmc.s() : null;
        if (s != null && !s.isEmpty()) {
            z = false;
        }
        if (z) {
            return null;
        }
        return super.createThumbnailTask(wmc, albumViewData, styleData);
    }
}
