package com.oplus.gallery.albumsetpage.travel.viewmodel;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nwm;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.wvm;
import com.oplus.aiunit.vision.y45;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.travel.viewdata.TravelAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.LongRange;

/* compiled from: TravelAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/travel/viewmodel/TravelAlbumSetViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumSetViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class TravelAlbumSetViewModel extends AlbumSetViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final String f13451a = "TravelAlbumSet";
    public final String b = "TravelAlbumSetLoad";
    public final sue c;

    /* compiled from: TravelAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ wmc $mediaSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wmc wmc, int i) {
            super(0);
            this.$mediaSet = wmc;
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCreateViewData. mediaSet: " + this.$mediaSet + ", index: " + this.$index;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.c("/Travel/TravelAllAlbumSet"));
        this.c = sue;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final String getAlbumsetTaskName() {
        return this.b;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.aiunit.vision.yca
    public final String getId() {
        return this.f13451a;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.c;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "TravelAlbumSetViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumSetViewModel
    public final AlbumViewData onCreateViewData(wmc wmc, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(wmc, "mediaSet");
        kg8.c("TravelAlbumSetViewModel", 3, new a(wmc, i));
        if (!(wmc instanceof wvm)) {
            return super.onCreateViewData(wmc, i);
        }
        wvm wvm = (wvm) wmc;
        String fue = wvm.b.toString();
        long j = wvm.f13572a;
        String E = wvm.E();
        String str = wvm.j;
        y45.f12397a.getClass();
        String e = y45.e(wmc);
        wvm wvm2 = (wvm) wmc;
        Bundle bundle = new Bundle();
        sue sue = this.c;
        fue fue2 = wvm2.b;
        Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
        bundle.putBoolean("isSelected", sue.i(fue2));
        bundle.putBoolean("isSupportDelete", MediaSetUtils.f(wmc));
        bundle.putBoolean("isSupportRename", MediaSetUtils.g(wmc));
        if ((wvm2.h() & 268435456) != 0) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("isSupportCreateMemory", z);
        bundle.putBoolean(AlbumViewData.SUPPORT_IS_SELF_ALBUM, false);
        bundle.putString("bucketPath", ((shc) wmc).k0());
        nwm nwm = nwm.f7818a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        nwm.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = wvm2.y;
        Intrinsics.checkNotNullParameter(str2, "travelId");
        String absolutePath = new File(new File(context.getFilesDir(), "travel"), eq.a(str2, ".jpg")).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        bundle.putString(AlbumViewData.SUPPORT_BLUR_BG, absolutePath);
        Long orDefault = wvm2.G0().getOrDefault("travel_start_time", 0L);
        Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
        long longValue = orDefault.longValue();
        Long orDefault2 = wvm2.G0().getOrDefault("travel_end_time", 0L);
        Intrinsics.checkNotNullExpressionValue(orDefault2, "getOrDefault(...)");
        LongRange longRange = new LongRange(longValue, orDefault2.longValue());
        String str3 = wvm2.y;
        Intrinsics.checkNotNull(fue);
        return new TravelAlbumViewData(fue, i, e, true, j, 0, E, str, null, null, null, bundle, longRange, str3, 1824, null);
    }
}
