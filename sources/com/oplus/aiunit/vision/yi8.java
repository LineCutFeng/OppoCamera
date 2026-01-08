package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.Map;

/* compiled from: GalleryAlbumDataSync.java */
/* loaded from: classes9.dex */
public final class yi8 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile yi8 f12564a;

    public static boolean a(String str, Map map) {
        if (map == null || map.isEmpty()) {
            kg8.K("GalleryAlbumDataSync", "isAlbumInsideAlbumSyncDirsData, syncAlbumDirDataMap is null or empty", null);
            return false;
        }
        for (String str2 : map.keySet()) {
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : nll.b(str2)) {
                    if (str.equalsIgnoreCase(str3)) {
                        return true;
                    }
                }
                continue;
            }
        }
        kg8.e("GalleryAlbumDataSync", "isAlbumInsideAlbumSyncDirsData, not inside inputBucketPath=" + que.b.a(str), null);
        return false;
    }
}
