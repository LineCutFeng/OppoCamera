package com.oplus.aiunit.vision;

import android.os.Environment;
import kotlin.Lazy;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetSyncConstant.kt */
/* loaded from: classes9.dex */
public final class kj0 {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static final String f6343a;
    @JvmField
    public static final String b;
    @JvmField
    public static final String c;
    @JvmField
    public static final String d;
    @JvmField
    public static final String e;
    @JvmField
    public static final String f;
    @JvmField
    public static final String g;

    static {
        boolean z;
        String str;
        String str2 = "/" + Environment.DIRECTORY_PICTURES;
        f6343a = str2;
        String str3 = "/" + Environment.DIRECTORY_MOVIES;
        b = str3;
        String str4 = "/" + Environment.DIRECTORY_DOWNLOADS;
        c = str4;
        String lowerCase = str2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        d = lowerCase;
        String lowerCase2 = str3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        e = lowerCase2;
        String lowerCase3 = str4.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
        f = lowerCase3;
        StringBuilder sb = new StringBuilder(" SELECT ");
        String[] h0 = qwb.h0();
        String[] strArr = {"COUNT (CASE WHEN is_trashed = 1 THEN 1 ELSE NULL END) AS trashedCount", "COUNT (CASE WHEN is_trashed != 1 THEN 1 ELSE NULL END) AS totalCount", "COUNT (CASE WHEN is_trashed != 1 AND media_type = 1 THEN 1 ELSE NULL END) AS imgCount", "COUNT (CASE WHEN is_trashed != 1 AND media_type = 1 AND media_id > 0 THEN 1 ELSE NULL END) AS imgLocalCount", "COUNT (CASE WHEN is_trashed != 1 AND media_type = 3 AND media_id > 0 THEN 1 ELSE NULL END) AS videoLocalCount", "COUNT (CASE WHEN is_trashed != 1 AND media_type = 1  AND mime_type COLLATE NOCASE = 'image/gif' THEN 1 ELSE NULL END) AS gifCount", "COUNT (CASE WHEN is_trashed != 1 AND mime_type COLLATE NOCASE = 'image/jpeg' THEN 1 ELSE NULL END) AS jpegCount", "COUNT (CASE WHEN is_trashed != 1 AND (mime_type COLLATE NOCASE = 'image/heif' OR mime_type COLLATE NOCASE = 'image/heic') THEN 1 ELSE NULL END) AS heifCount", " MAX (generation_modified) AS maxModifiedTime", "is_trashed"};
        StringBuilder sb2 = new StringBuilder();
        if (h0 != null) {
            int length = h0.length;
            z = true;
            int i = 0;
            while (i < length) {
                String str5 = h0[i];
                if (!z) {
                    sb2.append(",");
                }
                sb2.append(str5);
                i++;
                z = false;
            }
        } else {
            z = true;
        }
        int i2 = 0;
        while (i2 < 10) {
            String str6 = strArr[i2];
            if (!z) {
                sb2.append(",");
            }
            sb2.append(str6);
            i2++;
            z = false;
        }
        sb.append(sb2.toString());
        sb.append(" FROM local_media WHERE %s GROUP BY bucket_id HAVING ((");
        Lazy lazy = dm0.f3326a;
        String str7 = "(date_modified)";
        if (!h01.f()) {
            str = str7;
        } else {
            str = "( CASE  WHEN is_trashed = 1 THEN 0 WHEN datetaken IS NOT NULL AND datetaken > 0  THEN datetaken ELSE date_modified END)";
        }
        sb.append(str);
        sb.append(" * 1000000 + _id) =  MAX (");
        if (!(!h01.f())) {
            str7 = "( CASE  WHEN is_trashed = 1 THEN 0 WHEN datetaken IS NOT NULL AND datetaken > 0  THEN datetaken ELSE date_modified END)";
        }
        g = vdo.a(sb, str7, " * 1000000 + _id)) ORDER BY date_modified DESC ");
    }
}
