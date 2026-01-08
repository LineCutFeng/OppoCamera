package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tqa;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpecifiedIdListAlbumModel.kt */
/* loaded from: classes9.dex */
public final class l3l extends dh0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l3l(fue fue, int i, ArrayList<String> arrayList, int i2, boolean z) {
        super(fue, "/Local/IdListAlbum", false);
        shc shc;
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(arrayList, "idList");
        MediaObject g = j45.g(fue);
        shc shc2 = null;
        if (g instanceof shc) {
            shc = (shc) g;
        } else {
            shc = null;
        }
        if (shc != null) {
            shc.d0(new tqa.a(i, i2, z, arrayList));
            shc2 = shc;
        }
        this.f12730a = shc2;
    }
}
