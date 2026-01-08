package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: SqliteRequest.java */
/* loaded from: classes7.dex */
public final class g5l extends dv1 {
    public String e;
    public float f;
    public int g;
    public int h = 1;

    public static String a(int i, String str) {
        boolean z;
        String str2;
        String str3 = "";
        if (TextUtils.isEmpty(str)) {
            yzb.h("SqliteRequest", "[buildSqlByEntity] entityValue is empty.");
            return str3;
        }
        u8j a2 = mt0.a(i);
        if (a2 == null) {
            yzb.h("SqliteRequest", "[buildSqlByEntity] " + st0.h(i) + ", sqliteFieldInfo == null.");
            return str3;
        }
        boolean z2 = false;
        if ((i & 15) <= 0 || i == 10) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder("(local_media.is_trashed = 0 ) AND (local_media.invalid IN (0,4)) AND ((cshot_id = 0 ) OR local_media._id IN ( SELECT _id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND ");
            StringBuilder sb3 = new StringBuilder();
            String str4 = a2.f10698a;
            sb3.append(str4);
            sb3.append(".");
            String str5 = a2.b;
            sb3.append(str5);
            sb2.append(sb3.toString());
            String sb4 = sb2.toString();
            if ((i & PsExtractor.VIDEO_STREAM_MASK) > 0 || i == 144 || i == 4096 || i == 160 || i == 1792) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str2 = v83.a(sb4, " IN (", str, ")");
            } else {
                if (i == 65536 || i == 131072) {
                    z2 = true;
                }
                if (z2) {
                    str2 = v83.a(sb4, " LIKE '%", str, "%'");
                } else {
                    str2 = v83.a(sb4, " = '", str, "'");
                }
            }
            if (i == 131072) {
                StringBuilder sb5 = new StringBuilder(", CASE  WHEN ");
                sb5.append(str4 + "." + str5);
                sb5.append(" = '");
                str3 = fu.a(sb5, str, "' OR title = '", str, "' THEN '1' ELSE '0' END AS andes_kit_match_type");
            }
            if (a2.d) {
                sb.append(" SELECT ");
                ydo.a(sb, mt0.c, str3, " FROM local_media WHERE ", str2);
                sb.append(" ORDER BY datetaken DESC ");
            } else {
                String str6 = mt0.c;
                if (Objects.equals(str4, "scan_label")) {
                    str6 = eq.a(str6, ",scan_label.score");
                }
                ydo.a(sb, " SELECT ", str6, str3, " FROM local_media INNER JOIN ");
                sb.append(str4);
                sb.append(" ON local_media.");
                ydo.a(sb, a2.e, " = ", str4, ".");
                ydo.a(sb, a2.f, " WHERE ", str2, " GROUP BY media_id ORDER BY datetaken DESC ");
            }
            return sb.toString();
        }
        u8j a3 = mt0.a(i);
        StringBuilder sb6 = new StringBuilder(" SELECT  DISTINCT ");
        sb6.append(mt0.c);
        sb6.append(" FROM local_media WHERE ((cshot_id = 0 ) OR local_media._id IN ( SELECT _id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data))) AND ");
        if (i != 4) {
            if (i == 9) {
                String[] split = str.split(",");
                if (split.length != 2) {
                    yzb.h("SqliteRequest", "[buildSqlByEntity] hour_range.length != 2.");
                    return str3;
                }
                String str7 = a3.b;
                mu4.c(sb6, "(", k73.b("strftime('%H',substr(", str7, ",1,length(", str7, ")-3),'unixepoch','localtime')"), " BETWEEN '");
                sb6.append(split[0]);
                sb6.append("' AND '");
                sb6.append(split[1]);
                sb6.append("')");
            } else if (i == 5 || i == 11) {
                String[] split2 = str.split(",");
                if (split2.length != 2) {
                    yzb.h("SqliteRequest", "[buildSqlByEntity] time_range.length != 2.");
                    return str3;
                }
                sb6.append("(");
                sb6.append(a3.b);
                sb6.append(" BETWEEN '");
                sb6.append(split2[0]);
                sb6.append("' AND '");
                sb6.append(split2[1]);
                sb6.append("')");
            } else if (i == 7) {
                String[] split3 = str.split(",");
                if (split3.length != 2) {
                    yzb.h("SqliteRequest", "[buildSqlByEntity] month_range.length != 2.");
                    return str3;
                }
                sb6.append(b(a3.b, c(split3)));
            } else {
                sb6.append("(");
                ydo.a(sb6, a3.b, " LIKE '%", str, "')");
            }
        }
        sb6.append(" AND (local_media.is_trashed = 0 ) AND (local_media.invalid IN (0,4)) ORDER BY datetaken DESC ");
        return sb6.toString();
    }

    public static String b(String str, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < arrayList.size(); i++) {
            if (i != 0) {
                sb.append(" OR ");
            }
            Pair pair = (Pair) arrayList.get(i);
            sb.append("(" + k73.b("cast(substr(", str, ",5,length(", str, ")) AS  INTEGER)") + " BETWEEN '" + ((String) pair.first) + "' AND '" + ((String) pair.second) + "')");
        }
        sb.append(")");
        return sb.toString();
    }

    public static ArrayList c(String[] strArr) {
        int i;
        int i2;
        Exception e;
        ArrayList arrayList = new ArrayList();
        if (strArr.length != 2) {
            yzb.h("SqliteRequest", "[getMonthTimePairs] month_range.length != 2.");
            return arrayList;
        }
        String str = strArr[0];
        String str2 = strArr[1];
        try {
            i2 = Integer.parseInt(str);
        } catch (Exception e2) {
            e = e2;
            i2 = -1;
        }
        try {
            i = Integer.parseInt(str2);
        } catch (Exception e3) {
            e = e3;
            yzb.c("SqliteRequest", k03.b("[getMonthTimePairs] parseInt error, start: ", str, ", end: ", str2), e);
            i = -1;
            if (i2 == -1) {
                if (i2 >= 1) {
                }
                yzb.h("SqliteRequest", "[getMonthTimePairs] timeRange invalid, startTime: " + i2 + ", endTime: " + i);
            }
            return arrayList;
        }
        if (!(i2 == -1 || i == -1)) {
            if (i2 >= 1 || i2 > 12 || i < 1 || i > 12) {
                yzb.h("SqliteRequest", "[getMonthTimePairs] timeRange invalid, startTime: " + i2 + ", endTime: " + i);
            } else {
                if (i2 <= i) {
                    arrayList.add(new Pair(str, str2));
                } else {
                    arrayList.add(new Pair(str, TrackHelper.VALUE_SOURCE_MESSENGER_1));
                    arrayList.add(new Pair("01", str2));
                }
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.dv1
    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("SqliteRequest{mQuerySql='");
        sb.append(this.e);
        sb.append("', mRawQuery='");
        sb.append(this.f3427a);
        sb.append("', mEntityType=(");
        sb.append(this.b);
        sb.append(st0.i(this.b));
        sb.append("), mRequest='");
        sb.append(this.c);
        sb.append("', mCompletedQuery='");
        sb.append(this.d);
        sb.append("', mCompositePositionType='");
        return cic.a(sb, this.g, "'}");
    }
}
