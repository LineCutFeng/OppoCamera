package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.ovc;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.datatmp.R$array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: MemoriesProviderHelper.java */
/* loaded from: classes8.dex */
public final class gvc {

    /* compiled from: MemoriesProviderHelper.java */
    /* loaded from: classes8.dex */
    public class a implements s7a<Void, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f4766a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(boolean z) {
            this.f4766a = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues convert(Void r2) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_cover", Integer.valueOf(this.f4766a ? 1 : 0));
            return contentValues;
        }
    }

    /* compiled from: MemoriesProviderHelper.java */
    /* loaded from: classes8.dex */
    public static class b {
        public static final String[] h = {"_data", "is_recycled"};

        /* renamed from: a  reason: collision with root package name */
        public String f4767a = null;
        public boolean b = false;
        public float c = 0.0f;
        public boolean d = false;
        public boolean e = false;
        public boolean f = false;
        public int g = 0;

        public final String toString() {
            return "path: " + this.f4767a + ", score: " + this.c + ", recycled: " + this.b;
        }
    }

    public static Cursor A(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            kg8.G(3, "MemoriesProviderHelper", "[queryMediaData] pathList is empty");
            return null;
        }
        String q = q(arrayList);
        if (q == null) {
            kg8.G(3, "MemoriesProviderHelper", "[queryMediaData] whereClause is empty");
            return null;
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_data", "datetaken", "media_type"};
        aVar.g = q;
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    public static void B(int i, String str, boolean z) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 4;
        aVar.g = "set_id = " + i + " AND _data = \"" + str + "\"";
        aVar.f = new a(z);
        aVar.a().a();
    }

    public static void C(int i, String str) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 3;
        aVar.g = bic.a("_id=", i);
        aVar.f = new fvc(str);
        new h6n(aVar).a().intValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:109:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void D() {
        /*
        // Method dump skipped, instructions count: 615
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.D():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 7, insn: 0x00fd: MOVE  (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:44:0x00fd
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static void E() {
        /*
        // Method dump skipped, instructions count: 258
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.E():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b4 A[LOOP:1: B:24:0x00ac->B:26:0x00b4, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void F(java.lang.String r10, int r11, int r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 334
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.F(java.lang.String, int, int, boolean):void");
    }

    public static void a(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            kg8.K("MemoriesProviderHelper", "buildDeleteOperation, deleteList is empty!", null);
            return;
        }
        StringBuilder a2 = wdo.a("_data IN (");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a2.append("\"");
            a2.append(((b) it.next()).f4767a);
            a2.append("\",");
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 4;
        aVar.f = a2.toString();
        arrayList2.add(new ld5(aVar));
    }

    public static b b(Cursor cursor, int i, int i2, int i3, HashMap hashMap, HashMap hashMap2) {
        ns7 ns7;
        String string = cursor.getString(i);
        cursor.getLong(i2);
        int i4 = cursor.getInt(i3);
        b bVar = new b();
        bVar.f4767a = string;
        if (i4 == 1 && (ns7 = (ns7) hashMap.get(string)) != null) {
            bVar.c = ns7.f7746a;
            bVar.f = ns7.b;
            bVar.g = ns7.c;
        }
        Boolean bool = (Boolean) hashMap2.get(string);
        if (bool != null) {
            bool.booleanValue();
        }
        return bVar;
    }

    public static int c(int i) {
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 3;
        aVar.e.put("no-notify", "1");
        aVar.f = "_id=" + i;
        return j35.b.b(aVar.a());
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00de  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.oplus.aiunit.vision.qlc> d(java.util.List<com.oplus.aiunit.vision.qlc> r8, java.util.List<java.lang.Integer> r9) {
        /*
        // Method dump skipped, instructions count: 255
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.d(java.util.List, java.util.List):java.util.List");
    }

    public static HashMap<String, ArrayList<Long>> e(Context context) {
        Throwable th;
        Exception e;
        HashMap<String, ArrayList<Long>> hashMap = new HashMap<>();
        Cursor cursor = null;
        try {
            try {
                Pattern pattern = m65.f7057a;
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = new String[]{"_data", "group_id"};
                aVar.g = r(context) + " AND (invalid IN (0,4)) AND is_recycled != 1 AND no_face != 1 AND group_id > 2";
                aVar.k = "group_id";
                aVar.m = new e93();
                Cursor cursor2 = (Cursor) j35.b.c(aVar.b());
                if (cursor2 != null) {
                    try {
                        int columnIndex = cursor2.getColumnIndex("_data");
                        int columnIndex2 = cursor2.getColumnIndex("group_id");
                        while (cursor2.moveToNext()) {
                            String string = cursor2.getString(columnIndex);
                            long j = cursor2.getLong(columnIndex2);
                            ArrayList<Long> arrayList = hashMap.get(string);
                            if (arrayList == null) {
                                ArrayList<Long> arrayList2 = new ArrayList<>();
                                arrayList2.add(Long.valueOf(j));
                                hashMap.put(string, arrayList2);
                            } else if (!arrayList.contains(Long.valueOf(j))) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursor2;
                        kg8.M("MemoriesProviderHelper", e);
                        yfa.a(cursor);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursor2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                yfa.a(cursor2);
            } catch (Exception e3) {
                e = e3;
            }
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static ebi<Cursor> f(String str) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id", "_data", "media_score"};
        aVar.g = str;
        aVar.m = new e93();
        return aVar.b();
    }

    public static StringBuilder g(HashMap hashMap, ArrayList arrayList) {
        StringBuilder a2 = wdo.a("_data IN (");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            a2.append("\"");
            a2.append(bVar.f4767a);
            a2.append("\",");
            hashMap.put(bVar.f4767a, bVar);
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        return a2;
    }

    public static ArrayList<qlc> h(Context context, ovc.b bVar, int i) {
        Throwable th;
        Exception e;
        Cursor cursor;
        ArrayList<qlc> arrayList = new ArrayList<>();
        if (bVar == null) {
            return arrayList;
        }
        Cursor cursor2 = null;
        try {
            try {
                String str = m(context) + " AND datetaken BETWEEN " + bVar.f8241a + " AND " + bVar.b + " AND " + m65.q("local_media") + " AND media_id > 0 ";
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = qwb.h0();
                aVar.g = str;
                aVar.m = new e93();
                cursor = (Cursor) aVar.b().a();
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.I("MemoriesProviderHelper", "getItemListFromLocalMedia, e: " + e);
                    yfa.a(cursor2);
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() > i) {
                    int columnIndex = cursor.getColumnIndex("media_type");
                    while (cursor.moveToNext()) {
                        if (cursor.getInt(columnIndex) == 1) {
                            arrayList.add(qwb.j0(uvb.q0.c(cursor.getInt(0)), cursor));
                        }
                    }
                    yfa.a(cursor);
                    return arrayList;
                }
            }
            yfa.a(cursor);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static ArrayList<qlc> i(Context context, long j, ovc.b bVar, int i) {
        Cursor cursor;
        Throwable th;
        Cursor cursor2;
        Exception e;
        try {
            ArrayList arrayList = new ArrayList();
            cursor2 = null;
            try {
                String r = r(context);
                String str = r.replace("_data ", "local_media._data ") + " AND " + m65.m("scan_face") + " AND is_recycled != 1 AND group_id = " + j + " AND datetaken BETWEEN " + bVar.f8241a + " AND " + bVar.b;
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.h = new e93();
                aVar.f = "SELECT local_media._id FROM local_media INNER JOIN scan_face ON local_media._data=scan_face._data WHERE " + str;
                aVar.g = null;
                cursor = (Cursor) j35.b.d(new gfi(aVar));
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.M("MemoriesProviderHelper", e);
                    yfa.a(cursor2);
                    return l(context, arrayList);
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() > i) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    while (cursor.moveToNext()) {
                        arrayList.add(Integer.valueOf(cursor.getInt(columnIndex)));
                    }
                    yfa.a(cursor);
                    return l(context, arrayList);
                }
            }
            yfa.a(cursor);
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static ArrayList<qlc> j(Context context, ArrayList<String> arrayList, ovc.b bVar, int i) {
        Cursor cursor;
        Throwable th;
        Exception e;
        ArrayList arrayList2 = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                String str = q(arrayList) + " AND " + r(context);
                String str2 = str.replace("_data ", "local_media._data ") + " AND " + m65.m("scan_face") + " AND is_recycled != 1  AND datetaken BETWEEN " + bVar.f8241a + " AND " + bVar.b + " GROUP BY media_id";
                gfi.a aVar = new gfi.a();
                aVar.f6623a = 0;
                aVar.b = 20;
                aVar.h = new e93();
                aVar.f = "SELECT local_media._id FROM local_media INNER JOIN scan_face ON local_media._data=scan_face._data WHERE " + str2;
                aVar.g = null;
                cursor = (Cursor) j35.b.d(new gfi(aVar));
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.M("MemoriesProviderHelper", e);
                    yfa.a(cursor2);
                    return l(context, arrayList2);
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() > i) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    while (cursor.moveToNext()) {
                        arrayList2.add(Integer.valueOf(cursor.getInt(columnIndex)));
                    }
                    yfa.a(cursor);
                    return l(context, arrayList2);
                }
            }
            yfa.a(cursor);
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static long k(int i) {
        String a2 = bic.a("type = ", i);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 3;
        aVar.f = new String[]{"taken"};
        aVar.g = a2;
        aVar.k = "taken DESC";
        aVar.l = "0,1";
        aVar.m = new t0c("taken");
        Long l = (Long) j35.b.c(aVar.b());
        if (l == null) {
            return 0;
        }
        return l.longValue();
    }

    public static ArrayList<qlc> l(Context context, ArrayList<Integer> arrayList) {
        Throwable th;
        Cursor cursor;
        Exception e;
        Cursor cursor2 = null;
        if (arrayList.size() == 0) {
            return null;
        }
        ArrayList<qlc> arrayList2 = new ArrayList<>();
        try {
            try {
                StringBuilder sb = new StringBuilder("_id IN (");
                Iterator<Integer> it = arrayList.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().intValue());
                    sb.append(",");
                }
                sb.replace(sb.length() - 1, sb.length(), ")");
                sb.append(" AND ");
                sb.append(s(context));
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = qwb.h0();
                aVar.g = sb.toString();
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    cursor2 = cursor;
                    kg8.M("MemoriesProviderHelper", e);
                    yfa.a(cursor2);
                    return arrayList2;
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    int columnIndex = cursor.getColumnIndex("media_type");
                    while (cursor.moveToNext()) {
                        if (cursor.getInt(columnIndex) == 1) {
                            arrayList2.add(qwb.j0(uvb.q0.c(cursor.getInt(0)), cursor));
                        }
                    }
                    yfa.a(cursor);
                    return arrayList2;
                }
            }
            yfa.a(cursor);
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    public static String m(Context context) {
        String[] a2 = OplusEnvironment.a();
        StringBuilder sb = new StringBuilder();
        Pattern pattern = m65.f7057a;
        sb.append("(((cshot_id = 0 ) AND bucket_id IN (");
        ArrayList arrayList = new ArrayList();
        dg2.b(arrayList, context.getResources().getStringArray(R$array.model_camera_folders));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            for (String str : a2) {
                StringBuilder a3 = wdo.a(str);
                a3.append(tt7.c);
                a3.append((String) arrayList.get(i));
                sb.append(com.oplus.gallery.standard_lib.file.utils.a.e(a3.toString()));
                sb.append(",");
            }
        }
        int lastIndexOf = sb.lastIndexOf(",");
        if (lastIndexOf != -1) {
            sb.delete(lastIndexOf, sb.length());
        }
        sb.append("))");
        sb.append(" OR (_id in (");
        Pattern pattern2 = m65.f7057a;
        sb.append(" SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)");
        sb.append("))");
        sb.append(" OR (cshot_id = 0 AND ");
        ArrayList arrayList2 = new ArrayList();
        dg2.b(arrayList2, context.getResources().getStringArray(R$array.model_myalbums_folders));
        sb.append(dg2.o(arrayList2, a2));
        sb.append("))");
        sb.append(" AND media_type = 1");
        sb.append(" AND " + s(context));
        sb.append(" AND ");
        sb.append("media_id > 0 ");
        sb.append(" AND ");
        sb.append(m65.q("local_media"));
        return sb.toString();
    }

    public static String n(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        StringBuilder a2 = wdo.a(" _id IN (");
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            String str = ((fue) it.next()).b;
            if (str != null && !str.isEmpty()) {
                i++;
                a2.append("\"");
                a2.append(str);
                a2.append("\",");
            }
        }
        if (i > 0) {
            k35.b(a2, -1);
        }
        a2.append(")");
        return a2.toString();
    }

    public static long o(int i, String str) {
        StringBuilder sb = new StringBuilder("type IN (");
        sb.append(i);
        if (i == 3002) {
            sb.append(",9003");
        }
        sb.append(")");
        if (str != null) {
            mu4.c(sb, " AND group_id = \"", str, "\"");
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 3;
        aVar.f = new String[]{"taken"};
        aVar.g = sb.toString();
        aVar.k = "taken DESC";
        aVar.l = "0,1";
        aVar.m = new t0c("taken");
        Long l = (Long) j35.b.c(aVar.b());
        if (l == null) {
            return 0;
        }
        return l.longValue();
    }

    public static HashMap<String, Boolean> p(String str) {
        Throwable th;
        Exception e;
        boolean z;
        HashMap<String, Boolean> hashMap = new HashMap<>();
        Cursor cursor = null;
        try {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 6;
                aVar.f = new String[]{"_data", "is_single_face"};
                aVar.g = str + ") GROUP BY (_data";
                aVar.m = new e93();
                Cursor cursor2 = (Cursor) j35.b.c(aVar.b());
                if (cursor2 != null) {
                    try {
                        if (cursor2.getCount() > 0) {
                            int columnIndex = cursor2.getColumnIndex("_data");
                            int columnIndex2 = cursor2.getColumnIndex("is_single_face");
                            while (cursor2.moveToNext()) {
                                String string = cursor2.getString(columnIndex);
                                if (cursor2.getInt(columnIndex2) == 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                hashMap.put(string, Boolean.valueOf(z));
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursor2;
                        kg8.I("MemoriesProviderHelper", "getSingleFaceMap exception:" + e);
                        yfa.a(cursor);
                        return hashMap;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursor2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                yfa.a(cursor2);
            } catch (Exception e3) {
                e = e3;
            }
            return hashMap;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String q(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder a2 = wdo.a(" _data IN (");
        for (String str : list) {
            mu4.c(a2, "\"", str, "\",");
        }
        a2.deleteCharAt(a2.length() - 1);
        a2.append(")");
        return a2.toString();
    }

    public static String r(Context context) {
        int i = R$array.model_memories_scan_folders;
        ArrayList arrayList = new ArrayList();
        dg2.b(arrayList, context.getResources().getStringArray(i));
        return dg2.o(arrayList, OplusEnvironment.a());
    }

    public static String s(Context context) {
        StringBuilder a2 = wdo.a("mime_type IN (");
        String[] stringArray = context.getResources().getStringArray(R$array.model_memories_support_types);
        for (String str : stringArray) {
            if (ax9.d() || !t0d.i(str)) {
                mu4.c(a2, "\"", str, "\",");
            }
        }
        int lastIndexOf = a2.lastIndexOf(",");
        if (lastIndexOf != -1) {
            a2.deleteCharAt(lastIndexOf);
        }
        a2.append(")");
        return a2.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0065, code lost:
        if (r9.getCount() == 0) goto L_0x006c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean t(com.oplus.aiunit.vision.ovc.b r9, int r10) {
        /*
            java.lang.String r0 = " AND "
            java.lang.String r1 = "SELECT scan_label.scene_id, local_media.datetaken FROM scan_label INNER JOIN local_media ON local_media._data=scan_label._data WHERE "
            java.lang.String r2 = " AND scene_id = "
            java.lang.String r3 = "hasLabelExistInDateRange exception:"
            java.lang.String r4 = "datetaken BETWEEN "
            r5 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.<init>(r4)     // Catch: Exception -> 0x0073, all -> 0x0070
            long r7 = r9.f8241a     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r7)     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r0)     // Catch: Exception -> 0x0073, all -> 0x0070
            long r7 = r9.b     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r7)     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r2)     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r10)     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r0)     // Catch: Exception -> 0x0073, all -> 0x0070
            java.lang.String r9 = com.oplus.aiunit.vision.cjj.f2821a     // Catch: Exception -> 0x0073, all -> 0x0070
            r6.append(r9)     // Catch: Exception -> 0x0073, all -> 0x0070
            java.lang.String r9 = r6.toString()     // Catch: Exception -> 0x0073, all -> 0x0070
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: Exception -> 0x0073, all -> 0x0070
            r10.<init>(r1)     // Catch: Exception -> 0x0073, all -> 0x0070
            r10.append(r9)     // Catch: Exception -> 0x0073, all -> 0x0070
            com.oplus.aiunit.vision.gfi$a r9 = new com.oplus.aiunit.vision.gfi$a     // Catch: Exception -> 0x0073, all -> 0x0070
            r9.<init>()     // Catch: Exception -> 0x0073, all -> 0x0070
            r0 = 0
            r9.f6623a = r0     // Catch: Exception -> 0x0073, all -> 0x0070
            r1 = 20
            r9.b = r1     // Catch: Exception -> 0x0073, all -> 0x0070
            com.oplus.aiunit.vision.e93 r1 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0073, all -> 0x0070
            r1.<init>()     // Catch: Exception -> 0x0073, all -> 0x0070
            r9.h = r1     // Catch: Exception -> 0x0073, all -> 0x0070
            java.lang.String r10 = r10.toString()     // Catch: Exception -> 0x0073, all -> 0x0070
            r9.f = r10     // Catch: Exception -> 0x0073, all -> 0x0070
            r9.g = r5     // Catch: Exception -> 0x0073, all -> 0x0070
            com.oplus.aiunit.vision.gfi r10 = new com.oplus.aiunit.vision.gfi     // Catch: Exception -> 0x0073, all -> 0x0070
            r10.<init>(r9)     // Catch: Exception -> 0x0073, all -> 0x0070
            com.oplus.aiunit.vision.j35 r9 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0073, all -> 0x0070
            java.lang.Object r9 = r9.d(r10)     // Catch: Exception -> 0x0073, all -> 0x0070
            android.database.Cursor r9 = (android.database.Cursor) r9     // Catch: Exception -> 0x0073, all -> 0x0070
            if (r9 == 0) goto L_0x006c
            int r10 = r9.getCount()     // Catch: Exception -> 0x006a, all -> 0x0068
            if (r10 != 0) goto L_0x0087
            goto L_0x006c
        L_0x0068:
            r10 = move-exception
            goto L_0x008f
        L_0x006a:
            r10 = move-exception
            goto L_0x0076
        L_0x006c:
            com.oplus.aiunit.vision.yfa.a(r9)
            return r0
        L_0x0070:
            r9 = move-exception
            r10 = r9
            goto L_0x008e
        L_0x0073:
            r9 = move-exception
            r10 = r9
            r9 = r5
        L_0x0076:
            java.lang.String r0 = "MemoriesProviderHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: all -> 0x008c
            r1.<init>(r3)     // Catch: all -> 0x008c
            r1.append(r10)     // Catch: all -> 0x008c
            java.lang.String r10 = r1.toString()     // Catch: all -> 0x008c
            com.oplus.aiunit.vision.kg8.K(r0, r10, r5)     // Catch: all -> 0x008c
        L_0x0087:
            com.oplus.aiunit.vision.yfa.a(r9)
            r9 = 1
            return r9
        L_0x008c:
            r10 = move-exception
            r5 = r9
        L_0x008e:
            r9 = r5
        L_0x008f:
            com.oplus.aiunit.vision.yfa.a(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.t(com.oplus.aiunit.vision.ovc$b, int):boolean");
    }

    public static boolean u(ovc.b bVar, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i));
        return v(bVar, arrayList);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0085, code lost:
        if (r7.getCount() == 0) goto L_0x008c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean v(com.oplus.aiunit.vision.ovc.b r7, java.util.ArrayList r8) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x00b8
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto L_0x000b
            goto L_0x00b8
        L_0x000b:
            r1 = 0
            r2 = 1
            java.lang.String[] r3 = new java.lang.String[r2]     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r4 = "type"
            r3[r0] = r4     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: Exception -> 0x0092, all -> 0x0090
            r4.<init>()     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r5 = "start_time <= "
            r4.append(r5)     // Catch: Exception -> 0x0092, all -> 0x0090
            long r5 = r7.f8241a     // Catch: Exception -> 0x0092, all -> 0x0090
            r4.append(r5)     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r5 = " AND end_time >= "
            r4.append(r5)     // Catch: Exception -> 0x0092, all -> 0x0090
            long r5 = r7.b     // Catch: Exception -> 0x0092, all -> 0x0090
            r4.append(r5)     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r7 = " AND type IN ("
            r4.append(r7)     // Catch: Exception -> 0x0092, all -> 0x0090
            java.util.Iterator r7 = r8.iterator()     // Catch: Exception -> 0x0092, all -> 0x0090
        L_0x0037:
            boolean r8 = r7.hasNext()     // Catch: Exception -> 0x0092, all -> 0x0090
            if (r8 == 0) goto L_0x004c
            java.lang.Object r8 = r7.next()     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch: Exception -> 0x0092, all -> 0x0090
            r4.append(r8)     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r8 = ","
            r4.append(r8)     // Catch: Exception -> 0x0092, all -> 0x0090
            goto L_0x0037
        L_0x004c:
            int r7 = r4.length()     // Catch: Exception -> 0x0092, all -> 0x0090
            int r7 = r7 - r2
            r4.deleteCharAt(r7)     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r7 = ")"
            r4.append(r7)     // Catch: Exception -> 0x0092, all -> 0x0090
            com.oplus.aiunit.vision.ebi$a r7 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0092, all -> 0x0090
            r7.<init>()     // Catch: Exception -> 0x0092, all -> 0x0090
            r7.f6623a = r0     // Catch: Exception -> 0x0092, all -> 0x0090
            r8 = 3
            r7.b = r8     // Catch: Exception -> 0x0092, all -> 0x0090
            r7.f = r3     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.String r8 = r4.toString()     // Catch: Exception -> 0x0092, all -> 0x0090
            r7.g = r8     // Catch: Exception -> 0x0092, all -> 0x0090
            com.oplus.aiunit.vision.e93 r8 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0092, all -> 0x0090
            r8.<init>()     // Catch: Exception -> 0x0092, all -> 0x0090
            r7.m = r8     // Catch: Exception -> 0x0092, all -> 0x0090
            com.oplus.aiunit.vision.ebi r8 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0092, all -> 0x0090
            r8.<init>(r7)     // Catch: Exception -> 0x0092, all -> 0x0090
            com.oplus.aiunit.vision.j35 r7 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0092, all -> 0x0090
            java.lang.Object r7 = r7.c(r8)     // Catch: Exception -> 0x0092, all -> 0x0090
            android.database.Cursor r7 = (android.database.Cursor) r7     // Catch: Exception -> 0x0092, all -> 0x0090
            if (r7 == 0) goto L_0x008c
            int r8 = r7.getCount()     // Catch: Exception -> 0x008a, all -> 0x0088
            if (r8 != 0) goto L_0x00ab
            goto L_0x008c
        L_0x0088:
            r8 = move-exception
            goto L_0x00b4
        L_0x008a:
            r8 = move-exception
            goto L_0x0095
        L_0x008c:
            com.oplus.aiunit.vision.yfa.a(r7)
            return r0
        L_0x0090:
            r7 = move-exception
            goto L_0x00b2
        L_0x0092:
            r7 = move-exception
            r8 = r7
            r7 = r1
        L_0x0095:
            java.lang.String r0 = "MemoriesProviderHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00af
            r3.<init>()     // Catch: all -> 0x00af
            java.lang.String r4 = "hasMemoriesCreatedInDateRange exception: "
            r3.append(r4)     // Catch: all -> 0x00af
            r3.append(r8)     // Catch: all -> 0x00af
            java.lang.String r8 = r3.toString()     // Catch: all -> 0x00af
            com.oplus.aiunit.vision.kg8.K(r0, r8, r1)     // Catch: all -> 0x00af
        L_0x00ab:
            com.oplus.aiunit.vision.yfa.a(r7)
            return r2
        L_0x00af:
            r8 = move-exception
            r1 = r7
            r7 = r8
        L_0x00b2:
            r8 = r7
            r7 = r1
        L_0x00b4:
            com.oplus.aiunit.vision.yfa.a(r7)
            throw r8
        L_0x00b8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.v(com.oplus.aiunit.vision.ovc$b, java.util.ArrayList):boolean");
    }

    public static boolean w(int i) {
        Throwable th;
        Exception e;
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("taken BETWEEN ");
                ovc.b n = ovc.n(0);
                sb.append(n.f8241a);
                sb.append(" AND ");
                sb.append(n.b);
                sb.append(" AND type/1000 = ");
                sb.append(i);
                if (i == 1) {
                    sb.append(" AND type != 1006");
                }
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 3;
                aVar.f = new String[]{"type", "taken"};
                aVar.g = sb.toString();
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(aVar.b());
            } catch (Exception e2) {
                e = e2;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    cursor2 = cursor;
                    e = e3;
                    kg8.I("MemoriesProviderHelper", "hasMemoriesCreatedInThisWeek, e: " + e);
                    yfa.a(cursor2);
                    return true;
                } catch (Throwable th2) {
                    cursor2 = cursor;
                    th = th2;
                    yfa.a(cursor2);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    yfa.a(cursor);
                    return true;
                }
            }
            yfa.a(cursor);
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0088, code lost:
        if (r6.getCount() == 0) goto L_0x008f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean x(com.oplus.aiunit.vision.ovc.b r6, java.util.ArrayList r7) {
        /*
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            r0 = 0
            r2 = 1
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Exception -> 0x0095, all -> 0x0093
            r3.<init>()     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r4 = "taken BETWEEN "
            r3.append(r4)     // Catch: Exception -> 0x0095, all -> 0x0093
            long r4 = r6.f8241a     // Catch: Exception -> 0x0095, all -> 0x0093
            r3.append(r4)     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r4 = " AND "
            r3.append(r4)     // Catch: Exception -> 0x0095, all -> 0x0093
            long r4 = r6.b     // Catch: Exception -> 0x0095, all -> 0x0093
            r3.append(r4)     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r6 = " AND type IN ("
            r3.append(r6)     // Catch: Exception -> 0x0095, all -> 0x0093
            java.util.Iterator r6 = r7.iterator()     // Catch: Exception -> 0x0095, all -> 0x0093
        L_0x002d:
            boolean r7 = r6.hasNext()     // Catch: Exception -> 0x0095, all -> 0x0093
            if (r7 == 0) goto L_0x0042
            java.lang.Object r7 = r6.next()     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.Integer r7 = (java.lang.Integer) r7     // Catch: Exception -> 0x0095, all -> 0x0093
            r3.append(r7)     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r7 = ","
            r3.append(r7)     // Catch: Exception -> 0x0095, all -> 0x0093
            goto L_0x002d
        L_0x0042:
            int r6 = r3.length()     // Catch: Exception -> 0x0095, all -> 0x0093
            int r6 = r6 - r2
            r3.deleteCharAt(r6)     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r6 = ")"
            r3.append(r6)     // Catch: Exception -> 0x0095, all -> 0x0093
            com.oplus.aiunit.vision.ebi$a r6 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x0095, all -> 0x0093
            r6.<init>()     // Catch: Exception -> 0x0095, all -> 0x0093
            r6.f6623a = r1     // Catch: Exception -> 0x0095, all -> 0x0093
            r7 = 3
            r6.b = r7     // Catch: Exception -> 0x0095, all -> 0x0093
            r7 = 2
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r4 = "type"
            r7[r1] = r4     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r4 = "taken"
            r7[r2] = r4     // Catch: Exception -> 0x0095, all -> 0x0093
            r6.f = r7     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.String r7 = r3.toString()     // Catch: Exception -> 0x0095, all -> 0x0093
            r6.g = r7     // Catch: Exception -> 0x0095, all -> 0x0093
            com.oplus.aiunit.vision.e93 r7 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x0095, all -> 0x0093
            r7.<init>()     // Catch: Exception -> 0x0095, all -> 0x0093
            r6.m = r7     // Catch: Exception -> 0x0095, all -> 0x0093
            com.oplus.aiunit.vision.ebi r7 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x0095, all -> 0x0093
            r7.<init>(r6)     // Catch: Exception -> 0x0095, all -> 0x0093
            com.oplus.aiunit.vision.j35 r6 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x0095, all -> 0x0093
            java.lang.Object r6 = r6.c(r7)     // Catch: Exception -> 0x0095, all -> 0x0093
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch: Exception -> 0x0095, all -> 0x0093
            if (r6 == 0) goto L_0x008f
            int r7 = r6.getCount()     // Catch: Exception -> 0x008d, all -> 0x008b
            if (r7 != 0) goto L_0x00ae
            goto L_0x008f
        L_0x008b:
            r7 = move-exception
            goto L_0x00b7
        L_0x008d:
            r7 = move-exception
            goto L_0x0098
        L_0x008f:
            com.oplus.aiunit.vision.yfa.a(r6)
            return r1
        L_0x0093:
            r6 = move-exception
            goto L_0x00b5
        L_0x0095:
            r6 = move-exception
            r7 = r6
            r6 = r0
        L_0x0098:
            java.lang.String r1 = "MemoriesProviderHelper"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00b2
            r3.<init>()     // Catch: all -> 0x00b2
            java.lang.String r4 = "hasSpecifiedMemoriesCreated exception:"
            r3.append(r4)     // Catch: all -> 0x00b2
            r3.append(r7)     // Catch: all -> 0x00b2
            java.lang.String r7 = r3.toString()     // Catch: all -> 0x00b2
            com.oplus.aiunit.vision.kg8.K(r1, r7, r0)     // Catch: all -> 0x00b2
        L_0x00ae:
            com.oplus.aiunit.vision.yfa.a(r6)
            return r2
        L_0x00b2:
            r7 = move-exception
            r0 = r6
            r6 = r7
        L_0x00b5:
            r7 = r6
            r6 = r0
        L_0x00b7:
            com.oplus.aiunit.vision.yfa.a(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.x(com.oplus.aiunit.vision.ovc$b, java.util.ArrayList):boolean");
    }

    public static int y(ArrayList arrayList, Context context, int i) {
        Cursor cursor;
        Throwable th;
        Exception e;
        int i2 = 0;
        if (arrayList == null || arrayList.isEmpty()) {
            kg8.G(3, "MemoriesProviderHelper", "insertManualMeta, pathList is empty!");
            return 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Cursor cursor2 = null;
        try {
            try {
                String n = n(arrayList);
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"_data", "datetaken", "media_type"};
                aVar.g = n;
                aVar.k = "quality_score DESC, RANDOM()";
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
            } catch (Throwable th2) {
                th = th2;
                cursor = cursor2;
            }
            try {
                try {
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th3) {
                th = th3;
                yfa.a(cursor);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        }
        if (cursor == null) {
            kg8.G(3, "MemoriesProviderHelper", "insertManualMeta, cursor is null!");
            yfa.a(cursor);
            return 0;
        }
        int columnIndex = cursor.getColumnIndex("_data");
        int columnIndex2 = cursor.getColumnIndex("datetaken");
        int columnIndex3 = cursor.getColumnIndex("media_type");
        int count = cursor.getCount();
        int i3 = 0;
        while (true) {
            int i4 = 40;
            try {
                if (i2 > count / 40) {
                    break;
                }
                int i5 = 1;
                while (true) {
                    if (i5 <= i4) {
                        if (!cursor.moveToNext()) {
                            kg8.b("MemoriesProviderHelper", 3, "insertManualMeta break!");
                            break;
                        }
                        kg8.E("MemoriesProviderHelper", "insertManualMeta tagId:" + i5 + ",index:" + i2);
                        b bVar = new b();
                        bVar.f4767a = cursor.getString(columnIndex);
                        cursor.getLong(columnIndex2);
                        cursor.getInt(columnIndex3);
                        if (i3 < 5) {
                            if (i3 == 0) {
                                bVar.e = true;
                            } else {
                                bVar.d = true;
                            }
                            i3++;
                        }
                        if (i2 == 0) {
                            bVar.f = true;
                        }
                        bVar.g = i5;
                        arrayList2.add(bVar);
                        i5++;
                        i4 = 40;
                    } else {
                        break;
                    }
                }
                i2++;
            } catch (Exception e4) {
                e = e4;
                i2 = i3;
                cursor2 = cursor;
                kg8.G(3, "MemoriesProviderHelper", "insertManualMeta exception:" + e);
                yfa.a(cursor2);
                i3 = i2;
                StringBuilder sb = new StringBuilder("insertManualMeta, collection entries time: ");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                sb.append("ms");
                kg8.b("MemoriesProviderHelper", 3, sb.toString());
                int z = z(arrayList2, context, i);
                kg8.b("MemoriesProviderHelper", 3, "insertManualMeta, pathList.size: " + arrayList.size() + ", insert.size: " + z + ", coverCount:" + i3 + ", time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                return z;
            }
        }
        yfa.a(cursor);
        StringBuilder sb = new StringBuilder("insertManualMeta, collection entries time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append("ms");
        kg8.b("MemoriesProviderHelper", 3, sb.toString());
        int z = z(arrayList2, context, i);
        kg8.b("MemoriesProviderHelper", 3, "insertManualMeta, pathList.size: " + arrayList.size() + ", insert.size: " + z + ", coverCount:" + i3 + ", time: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
        return z;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(23:4|123|5|6|128|7|(4:138|9|(2:12|10)|140)|22|(2:136|23)|(3:121|25|(17:27|28|(5:31|(1:147)(4:33|(1:37)|38|(2:40|148)(2:41|146))|42|134|29)|145|52|53|(1:55)(4:56|(2:59|57)|141|60)|132|61|(1:63)|64|(7:67|(2:69|(1:71)(4:72|73|144|76))|75|143|76|130|65)|142|80|(7:82|(2:85|83)|119|86|87|(1:89)|99)(2:104|(1:106))|107|149))|45|53|(0)(0)|132|61|(0)|64|(2:130|65)|142|80|(0)(0)|107|149) */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01c8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01c9, code lost:
        r11 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x02b1  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x017c A[Catch: Exception -> 0x01c8, TRY_LEAVE, TryCatch #13 {Exception -> 0x01c8, blocks: (B:61:0x0165, B:63:0x017c), top: B:132:0x0165 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0186 A[Catch: Exception -> 0x01bf, TryCatch #11 {Exception -> 0x01bf, blocks: (B:65:0x0183, B:67:0x0186, B:69:0x0192, B:71:0x019a, B:72:0x019e), top: B:130:0x0183 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int z(java.util.ArrayList r20, android.content.Context r21, int r22) {
        /*
        // Method dump skipped, instructions count: 791
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gvc.z(java.util.ArrayList, android.content.Context, int):int");
    }
}
