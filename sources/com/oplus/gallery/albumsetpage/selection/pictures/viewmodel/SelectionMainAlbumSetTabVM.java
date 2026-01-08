package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.ax1;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.hw5;
import com.oplus.aiunit.vision.ld7;
import com.oplus.aiunit.vision.mn4;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xsl;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.local.set.c;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionMainAlbumSetTabVM.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionMainAlbumSetTabVM;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionMainAlbumSetTabVM extends AlbumSetViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final String f13428a = "SelectionAlbumSetTab";
    public final String b = "SelectionAlbumSetTab";
    public final sue c = new sue();
    public final String d = "SelectionMainAlbumSetTabVMLoad";
    public final Lazy e = LazyKt.lazy(new a(this));
    public int f;

    /* compiled from: SelectionMainAlbumSetTabVM.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<C0636a> {
        final /* synthetic */ SelectionMainAlbumSetTabVM this$0;

        /* compiled from: SelectionMainAlbumSetTabVM.kt */
        /* renamed from: com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionMainAlbumSetTabVM$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0636a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ SelectionMainAlbumSetTabVM f13429a;

            public C0636a(SelectionMainAlbumSetTabVM selectionMainAlbumSetTabVM) {
                this.f13429a = selectionMainAlbumSetTabVM;
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final ld7 a() {
                return new ld7(true, null, 6);
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return this.f13429a.d;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SelectionMainAlbumSetTabVM selectionMainAlbumSetTabVM) {
            super(0);
            this.this$0 = selectionMainAlbumSetTabVM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0636a invoke() {
            return new C0636a(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionMainAlbumSetTabVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.d;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.aiunit.vision.yca
    public final String getContainer() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13428a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "SelectionMainAlbumSetTabVM";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.e.getValue();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final void setViewData(uln uln, Bundle bundle) {
        Intrinsics.checkNotNullParameter(uln, "viewData");
        Intrinsics.checkNotNullParameter(bundle, "modelBundle");
        this.f = bundle.getInt(RequestParamConstant.RSP_KEY_MODE, this.f);
        boolean isPositiveOrderFromSetting = isPositiveOrderFromSetting();
        Bundle bundle2 = new Bundle(bundle);
        bundle2.putString("model_name", getContext().getString(R$string.common_set_label_local_albums));
        bundle2.putBoolean("is_positive_order", isPositiveOrderFromSetting);
        Unit unit = Unit.INSTANCE;
        setDataModel(new mn4("SelectionMainAlbumSetTabVM", "/complex/selectionAlbumSetTab", false, isPositiveOrderFromSetting, y45.d(new Bundle(), "/Mtp/MtpAlbumSet"), y45.d(bundle2, "Local/CacheMyAlbum")));
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final ax1 createThumbnailTask(wmc wmc, AlbumViewData albumViewData, StyleData styleData) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(albumViewData, "viewData");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        hw5 hw5 = null;
        if (Intrinsics.areEqual(wmc != null ? wmc.g() : null, c.class.getName()) && (drawable = AppCompatResources.getDrawable(getContext(), R$drawable.common_ic_card_case)) != null) {
            hw5 = AlbumSetViewModel.createDrawableThumbnailTask$default(this, drawable, null, 2, null);
        }
        return hw5 == null ? super.createThumbnailTask(wmc, albumViewData, styleData) : hw5;
    }
}
