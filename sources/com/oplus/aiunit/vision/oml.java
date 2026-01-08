package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.nz1;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: SyncHelper.java */
/* loaded from: classes9.dex */
public final class oml {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f8120a = {"/Tencent/tassistant/photon", "/Tencent/tassistant/file"};
    public static final String[] b = {"/Android/data"};

    public static oz1[] a(String str, ArrayList arrayList) {
        if (bi8.f2380a) {
            Iterator it = arrayList.iterator();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (it.hasNext()) {
                int i4 = ((l55) it.next()).c;
                if (i4 == 0) {
                    i++;
                } else if (i4 == 1) {
                    i2++;
                } else if (i4 == 2) {
                    i3++;
                }
            }
            kg8.e("SyncHelper", String.format(Locale.ENGLISH, "logForBatch %s insertCount:%d deleteCount:%d updateCount:%d", str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), null);
        }
        if (!arrayList.isEmpty()) {
            try {
                nz1.a aVar = new nz1.a();
                aVar.f6623a = 0;
                aVar.b(arrayList);
                return new nz1(aVar).a();
            } catch (Exception e) {
                kg8.o("SyncHelper", "applyBatch " + str + ", error:", e);
            }
        }
        return null;
    }

    public static String b(int i, int i2) {
        String str;
        StringBuilder a2 = wdo.a("(media_type=1 OR media_type=3)");
        if (i2 == i) {
            a2.append(" AND (_id=");
            a2.append(i2);
            a2.append(")");
        } else {
            if (i2 != Integer.MAX_VALUE) {
                a2.append(" AND (_id<=");
                a2.append(i2);
                a2.append(")");
            }
            if (i > 0) {
                a2.append(" AND (_id>=");
                a2.append(i);
                a2.append(")");
            }
        }
        a2.append(" AND ");
        StringBuilder sb = new StringBuilder("(");
        sb.append("_data not like '/data/%') AND ");
        Pattern pattern = m65.f7057a;
        StringBuilder sb2 = new StringBuilder("_size > 0  AND ");
        sb2.append(w07.d(w07.d("width > 0  AND height > 0 ") + " OR media_type = 3"));
        sb.append(w07.d(sb2.toString()));
        String[] a3 = OplusEnvironment.a();
        if (a3 == null || a3.length <= 0) {
            str = sb.toString();
        } else {
            sb.append(" and (bucket_id not in (");
            for (String str2 : a3) {
                String[] strArr = f8120a;
                for (int i3 = 0; i3 < 2; i3++) {
                    sb.append(a.e(str2 + strArr[i3]));
                    sb.append(",");
                }
            }
            sb.delete(sb.length() - 1, sb.length()).append("))");
            for (String str3 : a3) {
                String str4 = b[0];
                ydo.a(sb, " and (", "_data", " not like '", str3);
                sb.append(str4);
                sb.append("/%')");
            }
            str = sb.toString();
        }
        a2.append(str);
        return a2.toString();
    }

    public static void c(String str, Collection<zjc> collection) {
        String str2;
        Cursor cursor;
        if (!(collection == null || collection.isEmpty())) {
            collection.size();
            StringBuilder sb = new StringBuilder("_id");
            sb.append(" IN (");
            int i = 0;
            for (zjc zjc : collection) {
                int i2 = i + 1;
                if (i == 10) {
                    break;
                }
                kg8.n("SyncHelper", "uploadExceptionRecord notFound entry:" + zjc.toString());
                sb.append(zjc.b);
                sb.append(",");
                i = i2;
            }
            sb.replace(sb.length() - 1, sb.length(), ")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder("ownerList:");
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 3;
                aVar.b = 0;
                aVar.f = new String[]{"_id", "owner_package_name"};
                aVar.g = sb2;
                aVar.m = new e93();
                cursor = (Cursor) aVar.b().a();
                str2 = null;
            } catch (Exception e) {
                kg8.o("SyncHelper", "getOwnerLog error:", e);
            }
            if (cursor == null) {
                kg8.n("SyncHelper", "getOwnerLog query fail, where=" + sb2);
                if (cursor != null) {
                }
                StringBuilder a2 = yxh.a("uploadExceptionRecord, msg:", str, ", recordCount:");
                a2.append(collection.size());
                a2.append(", ownerLogStr:");
                a2.append(str2);
                kg8.n("SyncHelper", a2.toString());
            } else if (cursor.getCount() <= 0) {
                kg8.n("SyncHelper", "getOwnerLog query empty, where=" + sb2);
            } else {
                while (cursor.moveToNext()) {
                    sb3.append("{id=");
                    sb3.append(cursor.getInt(0));
                    sb3.append(", owner=");
                    sb3.append(cursor.getString(1));
                    sb3.append("},");
                }
                cursor.close();
                str2 = sb3.toString();
                StringBuilder a2 = yxh.a("uploadExceptionRecord, msg:", str, ", recordCount:");
                a2.append(collection.size());
                a2.append(", ownerLogStr:");
                a2.append(str2);
                kg8.n("SyncHelper", a2.toString());
            }
            cursor.close();
            StringBuilder a2 = yxh.a("uploadExceptionRecord, msg:", str, ", recordCount:");
            a2.append(collection.size());
            a2.append(", ownerLogStr:");
            a2.append(str2);
            kg8.n("SyncHelper", a2.toString());
        }
    }
}
