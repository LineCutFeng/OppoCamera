package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.local.set.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: CardCaseWhereUtils.kt */
@SourceDebugExtension({"SMAP\nCardCaseWhereUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCaseWhereUtils.kt\ncom/oplus/gallery/business_lib/cardcase/utils/CardCaseWhereUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,681:1\n1855#2,2:682\n1855#2,2:686\n1855#2,2:688\n1855#2,2:690\n1855#2,2:692\n13309#3,2:684\n*S KotlinDebug\n*F\n+ 1 CardCaseWhereUtils.kt\ncom/oplus/gallery/business_lib/cardcase/utils/CardCaseWhereUtils\n*L\n293#1:682,2\n492#1:686,2\n518#1:688,2\n577#1:690,2\n674#1:692,2\n401#1:684,2\n*E\n"})
/* loaded from: classes8.dex */
public final class y63 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f12424a = "count(DISTINCT " + j("_id", "local_media") + ')';

    @JvmStatic
    public static final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        sb.append(" AND (cshot_id = 0 ) OR media_id IN ( SELECT media_id FROM local_media WHERE (cshot_id != 0 ) AND ((relative_path LIKE '");
        String str = x53.f11975a;
        sb.append(x53.f11975a);
        sb.append("') OR (relative_path LIKE '");
        sb.append(x53.b);
        sb.append("')) GROUP BY cshot_id HAVING _data =  MIN (_data))");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String b() {
        List<Integer> c = eg2.c();
        StringBuilder a2 = wdo.a("(bucket_id IN (");
        for (Integer num : c) {
            x63.a(num, a2, ",");
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        a2.append(")");
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    @JvmStatic
    public static final String c(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("local_media.");
        sb.append("bucket_id NOT IN (");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x63.a((Number) it.next(), sb, ",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        sb.append(")");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String d() {
        String str = " WHERE " + j("card_case_type", "local_media") + " = 0 AND " + c(eg2.c()) + " AND " + j("relative_path", "local_media") + " NOT LIKE '" + x53.f11975a + "' AND " + j("relative_path", "local_media") + " NOT LIKE '" + x53.b + "'";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @JvmStatic
    public static final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(m65.m("local_media"));
        sb.append(" AND (((local_media.cshot_id = 0 ) AND ");
        sb.append(j("bucket_id", "local_media"));
        sb.append(" IN (");
        for (Integer num : eg2.c()) {
            x63.a(num, sb, ",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        sb.append(")");
        sb.append(" OR ");
        sb.append("(");
        sb.append("(");
        sb.append(j("_id", "local_media"));
        sb.append(" IN ");
        sb.append("(");
        Pattern pattern = m65.f7057a;
        mu4.c(sb, " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")", ")");
        if (zt4.f13129a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        ArrayList n = dg2.n(CollectionsKt.listOf(c.H.c()));
        if (n.size() > 0) {
            sb.append(dg2.c("local_media", n));
        }
        sb.append(")");
        sb.append(")");
        sb.append(" AND ");
        sb.append(m65.q("local_media"));
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String f(String str) {
        Intrinsics.checkNotNullParameter(str, "projectWhere");
        StringBuilder sb = new StringBuilder(" SELECT ");
        sb.append(str);
        sb.append(" FROM local_media INNER JOIN scan_health ON ");
        sb.append(j("_data", "local_media"));
        sb.append(" = ");
        sb.append(j("_data", "scan_health"));
        sb.append(" AND ");
        tv9.f10545a.getClass();
        sb.append(tv9.c);
        sb.append(d());
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String g(String str, HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "sceneIdList");
        Intrinsics.checkNotNullParameter(str, "projectWhere");
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ");
        sb.append(str);
        sb.append(" FROM local_media INNER JOIN scan_label ON ");
        sb.append(j("_data", "local_media"));
        sb.append(" = ");
        sb.append(j("_data", "scan_label"));
        sb.append(" AND ");
        sb.append(j("media_type", "scan_label"));
        sb.append(" = 1 AND ");
        sb.append(j("is_recycled", "scan_label"));
        sb.append(" = 0  AND ");
        sb.append(m65.m("scan_label"));
        sb.append(" AND ");
        sb.append(j("is_manual", "scan_label"));
        sb.append(" = 0  AND ");
        sb.append(j("scene_id", "scan_label"));
        sb.append(" IN (");
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            x63.a((Number) it.next(), sb, ",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        sb.append(" AND ");
        sb.append(c(eg2.d()));
        sb.append(d());
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String h(HashSet hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, "sceneIdList");
        if (hashSet.isEmpty()) {
            return null;
        }
        StringBuilder a2 = wdo.a("DISTINCT ");
        String[] strArr = zj1.y;
        Intrinsics.checkNotNullExpressionValue(strArr, "PROJECT");
        for (int i = 0; i < 18; i++) {
            String str = strArr[i];
            Intrinsics.checkNotNull(str);
            a2.append(j(str, "local_media"));
            a2.append(",");
        }
        a2.deleteCharAt(a2.length() - 1);
        String sb = a2.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        Intrinsics.checkNotNullParameter(hashSet, "sceneIdList");
        Intrinsics.checkNotNullParameter(sb, "projectWhere");
        String str2 = g(sb, hashSet) + " UNION ALL " + f(sb);
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return str2;
    }

    @JvmStatic
    public static final String i(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "sceneIdList");
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT _data FROM scan_label WHERE (media_type = 1) AND (is_recycled = 0 ) AND (invalid IN (0,4)) AND (is_manual = 0 ) AND scene_id IN (");
        Pattern pattern = m65.f7057a;
        for (Number number : set) {
            x63.a(number, sb, ",");
        }
        sb.deleteCharAt(sb.length() - 1);
        sb.append(")");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final String j(String str, String str2) {
        return mu4.b(str2, FilenameUtils.EXTENSION_SEPARATOR, str);
    }
}
