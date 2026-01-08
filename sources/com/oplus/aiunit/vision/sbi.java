package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QueryShortcutOnlyRealAlbumSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class sbi implements vka {
    public static String c(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        StringBuilder sb = new StringBuilder();
        sb.append("(album.total_count  > 0  AND ");
        sb.append(w07.d("(album.flags & 1 == 1)"));
        String a2 = sjk.a(bundle);
        if (a2 != null) {
            sb.append(" AND ");
            sb.append(a2);
        }
        sb.append(")");
        sjk.c(bundle, sb);
        t8j t8j = new t8j();
        t8j.i(sjk.f(true, strArr));
        t8j.b("album_shortcut");
        Intrinsics.checkNotNullParameter(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM, "table");
        StringBuilder c = t8j.c();
        c.append(" INNER JOIN ");
        c.append(FFmpegMediaMetadataRetriever.METADATA_KEY_ALBUM);
        t8j.g("album_id = shortcut_album_id");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        t8j.k(sb2);
        if (bundle.getBoolean("AlbumDistinct", false)) {
            t8j.d("shortcut_album_id");
        }
        sjk.b(bundle, t8j);
        return t8j.toString();
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String a(Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        boolean z = bundle.getBoolean("AlbumDistinct", false);
        bundle.putBoolean("AlbumDistinct", false);
        if (z) {
            str = "count(DISTINCT  shortcut_album_id )";
        } else {
            str = "count(*)";
        }
        return c(bundle, new String[]{str});
    }

    @Override // com.oplus.aiunit.vision.vka
    public final String b(Bundle bundle, String[] strArr) {
        Intrinsics.checkNotNullParameter(bundle, "queryArgs");
        sjk.i(bundle);
        return c(bundle, strArr);
    }
}
