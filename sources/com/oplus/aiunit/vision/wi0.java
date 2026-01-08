package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapController;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetReloadAllTask.kt */
/* loaded from: classes8.dex */
public abstract class wi0 extends cu1<wmc, AlbumViewData, wi0> {
    public final String p = "AlbumSetReloadAllTask";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wi0(a<wmc> aVar, bu1<wmc, AlbumViewData> bu1, boolean z, jpi<wmc, AlbumViewData, wi0> jpi) {
        super(aVar, bu1, z, jpi);
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(bu1, "reloadInfo");
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.obb' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.obb, int, java.lang.Object, long] */
    @Override // com.oplus.aiunit.vision.cu1
    public final obb<wmc> o(obb<wmc> obb, int i, wmc wmc, long j) {
        boolean z;
        wmc wmc2 = wmc;
        Intrinsics.checkNotNullParameter(wmc2, MapController.ITEM_LAYER_TAG);
        wmc2.q();
        wmc2.s();
        if (obb == null || obb.c != wmc2.f13572a) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return obb;
        }
        return new obb<>(i, wmc2.f13572a, j, wmc2);
    }

    @Override // com.oplus.aiunit.vision.cu1
    public final String q() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.cu1
    public final void r(List<? extends wmc> list) {
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.j.prepareCoverItems(0, list.size());
    }
}
