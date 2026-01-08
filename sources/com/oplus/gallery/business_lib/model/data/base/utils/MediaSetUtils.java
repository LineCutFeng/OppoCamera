package com.oplus.gallery.business_lib.model.data.base.utils;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cle;
import com.oplus.aiunit.vision.dhm;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.efk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.ydo;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class MediaSetUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final NameComparator f13575a = new NameComparator();
    public static final int b;

    /* loaded from: classes8.dex */
    public static class NameComparator implements Comparator<wmc>, Serializable {
        public int compare(wmc wmc, wmc wmc2) {
            int compareToIgnoreCase = wmc.E().compareToIgnoreCase(wmc2.E());
            if (compareToIgnoreCase != 0) {
                return compareToIgnoreCase;
            }
            return wmc.b.toString().compareTo(wmc2.b.toString());
        }
    }

    static {
        oj5 oj5 = oj5.f;
        String g = OplusEnvironment.g();
        Objects.requireNonNull(g);
        b = a.e(oj5.b(g));
    }

    @Nullable
    public static String a(int i, @Nullable String str) {
        String str2;
        if ((i & 2048) != 2048) {
            return str;
        }
        DownloadSpec[] values = DownloadSpec.values();
        int i2 = 0;
        for (int length = values.length - 1; length >= 0; length--) {
            DownloadSpec downloadSpec = values[length];
            if (!e01.c().K(downloadSpec)) {
                i2 = downloadSpec.getLocalFileStatus();
            }
        }
        if (TextUtils.isEmpty(str)) {
            str2 = m65.v(i2);
        } else {
            str2 = "(" + m65.v(i2) + " AND (" + str + "))";
        }
        return str2;
    }

    public static int b(wmc wmc) {
        if ((wmc instanceof shc) && wmc.T()) {
            return ((shc) wmc).i0();
        }
        if (wmc instanceof cle) {
            ((cle) wmc).getClass();
            return 0;
        } else if (!(wmc instanceof efk)) {
            return -1;
        } else {
            ((efk) wmc).getClass();
            return 0;
        }
    }

    public static String c(String[] strArr, String str, String str2, String str3, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (String str4 : strArr) {
            sb.append("local_media.");
            sb.append(str4);
            sb.append(",");
        }
        if (sb.lastIndexOf(",") == sb.length() - 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return m65.t(sb.toString(), new Pair("local_media", str), new Pair("_data", "_data"), str2, GalleryOpenProvider.COLUMN_MEDIA_ID, str3, i, i2);
    }

    public static String d(Context context, int i, boolean z) {
        String[] a2 = OplusEnvironment.a();
        Resources resources = context.getResources();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        dhm.a(arrayList2, arrayList3, arrayList);
        if (arrayList.isEmpty() && arrayList2.isEmpty() && arrayList3.isEmpty()) {
            String[] stringArray = resources.getStringArray(R$array.model_camera_folders);
            for (String str : stringArray) {
                Pattern pattern = m65.f7057a;
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            kg8.G(3, "MediaSetUtils", "getWhereClause from resource!!!");
        }
        String n = m65.n(arrayList);
        boolean z2 = !TextUtils.isEmpty(n);
        if (z2) {
            sb.append("(((((cshot_id = 0 ) AND ");
            if (z) {
                sb.append("relative_path NOT IN ( SELECT album_hide_on_time_line_page.relative_path FROM album_hide_on_time_line_page) AND ");
            }
            mu4.c(sb, "( ", n, "bucket_id IN (");
        } else {
            sb.append("(((((cshot_id = 0 ) AND bucket_id IN (");
        }
        m65.a(arrayList, sb, a2);
        if (z2) {
            sb.append(")");
        }
        ydo.a(sb, "))  OR (", "local_media", ".", "_id");
        mu4.c(sb, " in (", " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")");
        if (z) {
            sb.append(" AND ");
            sb.append(" NOT EXISTS ( SELECT  1  FROM album_hide_on_time_line_page AS patterns WHERE local_media.relative_path LIKE patterns.relative_path || 'Cshot/%/' COLLATE NOCASE AND SUBSTR(local_media.relative_path, LENGTH(patterns.relative_path || 'Cshot/') +  1 ) GLOB '[1-9][0-9]*/*')");
        }
        mu4.c(sb, ")) AND (", "media_type", " IN (");
        int i2 = i & 3;
        if (i2 == 1) {
            sb.append(1);
            sb.append(")");
            sb.append(")))");
        } else if (i2 == 2) {
            sb.append(3);
            sb.append(")");
            sb.append(")))");
        } else {
            u61.b(sb, 1, ",", 3, ")");
            sb.append("))");
            if (TextUtils.isEmpty(m65.n(arrayList2))) {
                sb.append(" OR ( bucket_id IN (");
            } else {
                mu4.c(sb, " OR ", n, " ( bucket_id IN (");
            }
            m65.a(arrayList2, sb, a2);
            sb.append(") AND ");
            sb.append("media_type");
            sb.append(" IN (");
            sb.append(1);
            sb.append("))");
            if (TextUtils.isEmpty(m65.n(arrayList3))) {
                sb.append(" OR ( bucket_id IN (");
            } else {
                mu4.c(sb, " OR ", n, " ( bucket_id IN (");
            }
            m65.a(arrayList3, sb, a2);
            sb.append(") AND ");
            sb.append("media_type");
            sb.append(" IN (");
            sb.append(3);
            sb.append("))");
            sb.append(")");
        }
        return a(i, sb.toString());
    }

    public static boolean e(wmc wmc) {
        if (wmc == null || !(wmc instanceof r)) {
            return false;
        }
        String k0 = ((r) wmc).k0();
        String str = a.f15554a;
        if (k0 == null || k0.isEmpty()) {
            return false;
        }
        if (k0.equalsIgnoreCase("/DCIM/Screenshots") || k0.equalsIgnoreCase("/Pictures/Screenshots")) {
            return true;
        }
        return false;
    }

    public static boolean f(wmc wmc) {
        if (wmc != null && (wmc.h() & 2147483648L) == 2147483648L) {
            return true;
        }
        return false;
    }

    public static boolean g(wmc wmc) {
        if (wmc != null && (wmc.h() & 68719476736L) == 68719476736L) {
            return true;
        }
        return false;
    }
}
