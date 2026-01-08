package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaTypeAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class bpc extends vi0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bpc(Bundle bundle, boolean z) {
        super(t1l.e0, "/Local/mediaGroup", z);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        wmc mediaSet = getMediaSet();
        if (mediaSet != null) {
            dpc dpc = new dpc(3);
            if (bundle.getBoolean("unsupportOlive")) {
                dpc.b = true;
            }
            if (bundle.getBoolean("unsupportPortraitBlur")) {
                dpc.c = true;
            }
            if (bundle.getBoolean("unsupportDolby")) {
                dpc.d = true;
            }
            mediaSet.d0(dpc);
        }
    }
}
