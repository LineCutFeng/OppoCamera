package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMyAlbumOnlyLocalImageSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class sai implements vka {
    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return hfd.e(bundle, "local_image");
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        return hfd.h(bundle, "local_image", strArr);
    }
}
