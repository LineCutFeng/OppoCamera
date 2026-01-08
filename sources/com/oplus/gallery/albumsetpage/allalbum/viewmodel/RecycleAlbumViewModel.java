package com.oplus.gallery.albumsetpage.allalbum.viewmodel;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gtj;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.sla;
import com.oplus.aiunit.vision.sue;
import com.oplus.aiunit.vision.vbb;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: RecycleAlbumViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/RecycleAlbumViewModel;", "Lcom/oplus/gallery/business_lib/viewmodel/AlbumViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class RecycleAlbumViewModel extends AlbumViewModel {
    public final sue u;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleAlbumViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        sue sue = new sue();
        sue.m(gtj.a(new Bundle(), "/Local/RecycleAlbum"));
        this.u = sue;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel
    public final vbb D(int i, qlc qlc) {
        long j;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        String fue = qlc.b.toString();
        long j2 = qlc.f13572a;
        int G = qlc.G();
        ExtraMap extraMap = new ExtraMap();
        if (!qlc.X()) {
            throw new RuntimeException("RecycleAlbumViewModel createViewData error while the item is not recycled");
        } else if (qlc instanceof qwb) {
            extraMap.putBoolean("isRecycle", true);
            qwb qwb = (qwb) qlc;
            long currentTimeMillis = (System.currentTimeMillis() - qwb.g0) / TextUtil.ONE_DAY;
            Intrinsics.checkNotNullParameter(qwb, "mediaItem");
            if (!Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE) || !qwb.S()) {
                j = 30;
            } else {
                j = 60;
            }
            long j3 = j - currentTimeMillis;
            if (currentTimeMillis >= 0) {
                j3 = RangesKt.coerceAtLeast(j3, 0L);
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String quantityString = context.getResources().getQuantityString(R$plurals.main_recycle_day_plurals, (int) j3, Long.valueOf(j3));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            extraMap.putString("recycleDurationText", quantityString);
            extraMap.putInt("localFileStatus", qwb.D());
            sue sue = this.u;
            fue fue2 = qwb.b;
            Intrinsics.checkNotNullExpressionValue(fue2, "getPath(...)");
            extraMap.putBoolean("isSelected", sue.i(fue2));
            extraMap.putLong("fileSize", qwb.x());
            extraMap.putLong("dateTakenInMs", qwb.q());
            Intrinsics.checkNotNull(fue);
            return new vbb(fue, i, j2, G, extraMap);
        } else {
            throw new RuntimeException("RecycleAlbumViewModel createViewData error while the item is not LocalMediaItem");
        }
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final sla<fue> getSelectionModel() {
        return this.u;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.ListViewModel
    public final Bundle getSpecifiedCount() {
        Bundle specifiedCount;
        a<qlc> aVar = this.n;
        if (aVar == null || (specifiedCount = aVar.getSpecifiedCount()) == null) {
            return new Bundle();
        }
        return specifiedCount;
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.AlbumViewModel, com.oplus.gallery.business_lib.viewmodel.base.ListViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "RecycleAlbumViewModel";
    }
}
