package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.file.utils.a;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedDayDBFilterCondition.kt */
/* loaded from: classes8.dex */
public final class y4h {
    public static StringBuilder a(boolean z, String[] strArr, int i, int i2) {
        String str;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            strArr = j6h.f5778a;
        }
        if ((i2 & 4) != 0) {
            i = 3;
        }
        Intrinsics.checkNotNullParameter(strArr, "pathArray");
        StringBuilder a2 = wdo.a("(");
        int i3 = i & 3;
        if (i3 == 1) {
            a2.append((CharSequence) c());
        } else if (i3 == 2) {
            a2.append((CharSequence) d());
        } else {
            a2.append("(" + ((Object) c()) + ')');
            a2.append(" OR ");
            a2.append("(" + ((Object) d()) + ')');
        }
        a2.append(") AND (");
        Intrinsics.checkNotNullParameter(strArr, "pathArray");
        String[] a3 = OplusEnvironment.a();
        StringBuilder a4 = wdo.a("(bucket_id");
        if (z) {
            str = " IN ";
        } else {
            str = " NOT IN ";
        }
        a4.append(str);
        a4.append("(");
        Intrinsics.checkNotNull(a3);
        for (String str2 : a3) {
            for (String str3 : strArr) {
                a4.append(a.e(str2 + str3));
                a4.append(",");
            }
        }
        a4.delete(a4.length() - 1, a4.length());
        a4.append(")");
        a4.append(")");
        a2.append((CharSequence) a4);
        a2.append(" OR (local_media._id IN ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)) AND relative_path LIKE  'DCIM/Camera/Cshot/%' )) AND (invalid IN (0,4)) AND ");
        a2.append(m65.q("local_media"));
        a2.append(" AND (");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        a2.append(MediaSetUtils.d(context, i, true));
        a2.append(")");
        return a2;
    }

    @JvmStatic
    public static final StringBuilder b() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) vxb.f());
        sb.append(" WHERE (");
        sb.append((CharSequence) a(false, null, 0, 7));
        sb.append(" AND (");
        sb.append((CharSequence) vxb.a());
        sb.append(" OR senior_score IS NULL) AND (similar_group_id > -1 OR similar_group_id IS NULL))");
        return sb;
    }

    public static StringBuilder c() {
        StringBuilder a2 = wdo.a("media_type = 1 AND mime_type != 'image/gif' AND mime_type != 'image/tiff' AND ");
        String[] strArr = j6h.f5778a;
        int intValue = ((Number) j6h.c.getValue()).intValue();
        int intValue2 = ((Number) j6h.d.getValue()).intValue();
        StringBuilder sb = new StringBuilder("((");
        sb.append("width <= " + intValue2);
        sb.append(" AND ");
        sb.append("width >= " + intValue);
        sb.append(" AND ");
        sb.append("height <= " + intValue2);
        sb.append(" AND ");
        sb.append("height >= " + intValue);
        sb.append(") OR (local_file_status < 4 AND local_file_status >= 1 AND ");
        sb.append("cloud_width <= " + intValue2);
        sb.append(" AND ");
        sb.append("cloud_width >= " + intValue);
        sb.append(" AND ");
        sb.append("cloud_height <= " + intValue2);
        sb.append(" AND ");
        sb.append("cloud_height >= " + intValue);
        sb.append("))");
        a2.append((CharSequence) sb);
        a2.append(" AND ");
        long longValue = ((Number) j6h.g.getValue()).longValue();
        long longValue2 = ((Number) j6h.h.getValue()).longValue();
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append("_size <= " + longValue2);
        sb2.append(" AND ");
        sb2.append("_size >= " + longValue);
        sb2.append(")");
        a2.append((CharSequence) sb2);
        a2.append(" AND ");
        a2.append((CharSequence) d0f.a("(width * ", ((Number) j6h.e.getValue()).floatValue(), " >= height AND width <= height * ", ((Number) j6h.f.getValue()).floatValue(), ")"));
        return a2;
    }

    public static StringBuilder d() {
        StringBuilder a2 = wdo.a("media_type = 3 AND ");
        String[] strArr = j6h.f5778a;
        long longValue = ((Number) j6h.i.getValue()).longValue();
        long longValue2 = ((Number) j6h.j.getValue()).longValue();
        StringBuilder sb = new StringBuilder("(");
        sb.append("_size <= " + longValue2);
        sb.append(" AND ");
        sb.append("_size >= " + longValue);
        sb.append(")");
        a2.append((CharSequence) sb);
        a2.append(" AND duration <= ");
        x63.a((Number) j6h.l.getValue(), a2, " AND duration >= ");
        a2.append(((Number) j6h.k.getValue()).intValue());
        return a2;
    }
}
