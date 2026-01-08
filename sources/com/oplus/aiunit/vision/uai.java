package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMyAlbumOnlyRealAlbumSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class uai implements vka {
    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        boolean z = bundle.getBoolean("AlbumDistinct", false);
        bundle.putBoolean("AlbumDistinct", false);
        if (z) {
            str = "count(DISTINCT  album_id )";
        } else {
            str = "count(*)";
        }
        return hfd.d(bundle, new String[]{str}, "count(*)", 1);
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        hfd.k(bundle);
        return hfd.d(bundle, strArr, ProxyConfig.MATCH_ALL_SCHEMES, 1);
    }
}
