package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* compiled from: MixWhereClause.java */
/* loaded from: classes8.dex */
public final class c1d {
    public static void a(ArrayList arrayList, StringBuilder sb, String[] strArr) {
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String str = (String) arrayList.get(i);
            if (!str.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                for (String str2 : strArr) {
                    sb2.setLength(0);
                    sb2.append(str2);
                    sb2.append("/");
                    sb2.append(str);
                    int e = a.e(sb2.toString());
                    sb.append(e);
                    sb.append(",");
                    arrayList2.add(Integer.valueOf(e));
                }
            }
        }
        if (sb.length() > 0 && sb.lastIndexOf(",") == sb.length() - 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static String b(ArrayList<String> arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                arrayList2.add(next.replace(ProxyConfig.MATCH_ALL_SCHEMES, "%"));
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            mu4.c(sb, "relative_path like '", (String) it2.next(), "' OR ");
        }
        return sb.toString();
    }

    public static String c(Context context, boolean z) {
        String[] a2 = OplusEnvironment.a();
        Resources resources = context.getResources();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        dhm.a(arrayList2, arrayList3, arrayList);
        if (z) {
            arrayList.addAll(arrayList2);
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && arrayList3.isEmpty()) {
            String[] stringArray = resources.getStringArray(R$array.model_camera_folders);
            for (String str : stringArray) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
            kg8.K("MixWhereClause", "getWhereClause from resource!!!", null);
        }
        String b = b(arrayList);
        boolean z2 = !TextUtils.isEmpty(b);
        if (z2) {
            Pattern pattern = m65.f7057a;
            mu4.c(sb, "(((((cshot_id = 0 ) AND ( ", b, "bucket_id IN (");
        } else {
            Pattern pattern2 = m65.f7057a;
            sb.append("(((((cshot_id = 0 ) AND bucket_id IN (");
        }
        a(arrayList, sb, a2);
        if (z2) {
            sb.append(")");
        }
        mu4.c(sb, "))  OR (", "_id", " in (");
        if (z) {
            ydo.a(sb, " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")", ")) AND (", "media_type");
            sb.append(" IN (");
            sb.append(1);
            sb.append(")");
            sb.append("))");
        } else {
            ydo.a(sb, " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")", ")) AND (", "media_type");
            sb.append(" IN (");
            sb.append(1);
            sb.append(",");
            sb.append(3);
            sb.append(")");
            sb.append("))");
            arrayList2.isEmpty();
            if (TextUtils.isEmpty(b(arrayList2))) {
                sb.append(" OR ( bucket_id IN (");
            } else {
                mu4.c(sb, " OR ", b, " ( bucket_id IN (");
            }
            a(arrayList2, sb, a2);
            sb.append(") AND ");
            sb.append("media_type");
            sb.append(" IN (");
            sb.append(1);
            sb.append("))");
            arrayList3.isEmpty();
            if (TextUtils.isEmpty(b(arrayList3))) {
                sb.append(" OR ( bucket_id IN (");
            } else {
                mu4.c(sb, " OR ", b, " ( bucket_id IN (");
            }
            a(arrayList3, sb, a2);
            sb.append(") AND ");
            sb.append("media_type");
            sb.append(" IN (");
            sb.append(3);
            sb.append("))");
        }
        sb.append(")");
        sb.append(" AND ");
        sb.append(m65.q("local_media"));
        sb.append(" AND ");
        sb.append("media_id > 0 ");
        String sb2 = sb.toString();
        if3.b("getWhereClause  where = ", sb2, "MixWhereClause", null);
        return sb2;
    }
}
