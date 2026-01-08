package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.local.set.e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotAlbumModel.kt */
/* loaded from: classes9.dex */
public final class en2 extends dh0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public en2(String str, ArrayList arrayList, String str2, fue fue, boolean z) {
        super(fue, str, false);
        e eVar;
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(arrayList, "bucketIdList");
        Intrinsics.checkNotNullParameter(str2, "bucketName");
        Intrinsics.checkNotNullParameter(fue, "path");
        shc mediaSet = getMediaSet();
        if (mediaSet instanceof e) {
            eVar = (e) mediaSet;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            int i = e.G;
            String y = m65.y(z);
            Intrinsics.checkNotNullExpressionValue(y, "getOrderClauseDateTaken(...)");
            eVar.C = new e.a(arrayList, y);
        }
    }
}
