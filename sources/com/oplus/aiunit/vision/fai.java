package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.webkit.ProxyConfig;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryMediaTypeAllSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class fai implements vka {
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
        return c(bundle, "count(*)", new String[]{str});
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        epc.h(bundle);
        return c(bundle, ProxyConfig.MATCH_ALL_SCHEMES, strArr);
    }

    public final String c(Bundle bundle, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        Intrinsics.checkNotNullParameter(str, "defaultProjection");
        StringBuilder sb = new StringBuilder("(album.total_count > 0  AND ");
        sb.append(w07.d("album.flags & 32 = 32"));
        String a2 = epc.a(bundle);
        if (a2 != null) {
            sb.append(" AND ");
            sb.append(a2);
        }
        sb.append(")");
        t8j t8j = new t8j();
        t8j.i(epc.e(str, strArr));
        t8j.b(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        t8j.k(sb2);
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j.d("album.album_id");
        }
        epc.b(bundle, t8j);
        return t8j.toString();
    }
}
