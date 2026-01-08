package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: DatabaseUtils.java */
/* loaded from: classes9.dex */
public final class m65 {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f7057a = Pattern.compile("(?i)(DCIM/Camera/)");
    public static final Pattern b = Pattern.compile("(?i)^/storage/(?:emulated/[0-9]+/|[^/]+/)(DCIM/Camera/)[^/]+$");
    public static final Pattern c = Pattern.compile("(?i)(DCIM/Camera/Cshot/)([1-9][0-9]*)/");
    public static final Pattern d = Pattern.compile("(?i)(DCIM/Camera/Cshot/)([1-9][0-9]*)/|(DCIM/MyAlbums/[^/]+/Cshot/)([1-9][0-9]*)/|(Pictures/MyCollections/[^/]+/Cshot/)([1-9][0-9]*)/");
    public static final Pattern e = Pattern.compile("(DCIM/Camera/)|(DCIM/MyAlbums/[^/]+/)|(Pictures/MyCollections/[^/]+/)");
    public static final Pattern f = Pattern.compile(".+/(DCIM/Camera/|DCIM/MyAlbums/[^/]+/|Pictures/MyCollections/[^/]+/)IMG_\\d{8}_\\d{6}_\\d{3}\\..+");
    public static final Pattern g = Pattern.compile("IMG_\\d{8}_\\d{6}_\\d{3}\\..+");
    public static final Pattern h = Pattern.compile("^\\s*SELECT\\b.*", 2);
    public static final String i = oj5.j.f().toLowerCase();
    public static final String j = oj5.k.f().toLowerCase();
    public static final String k = oj5.l.f().toLowerCase();
    public static final String l = oj5.i.f().toLowerCase();
    public static final String[] m = {"count(*)"};
    public static final String[] n = {"count(_id)"};
    public static final String[] o = {"media_type", "count(*)"};

    static {
        fo7.h("test.gallery.db.migrate", false);
        fo7.h("test.gallery.db.statistic.open", true);
    }

    public static String A(boolean z) {
        if (z) {
            return w("local_media");
        }
        return q("local_media");
    }

    public static int B(Integer num, Cursor cursor) {
        if (J(num)) {
            return cursor.getInt(num.intValue());
        }
        return 0;
    }

    public static String[] C(Collection collection) {
        String str;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        if (collection.size() <= 999) {
            String[] strArr = new String[collection.size()];
            int i2 = 0;
            for (Object obj : collection) {
                int i3 = i2 + 1;
                if (obj == null) {
                    str = "";
                } else {
                    str = obj.toString();
                }
                strArr[i2] = str;
                i2 = i3;
            }
            return strArr;
        }
        throw new IllegalArgumentException("getWhereArgs too many, count:" + collection.size());
    }

    public static StringBuilder D(String str, List list) {
        int i2;
        if (list == null) {
            i2 = 0;
        } else {
            i2 = list.size();
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            return sb;
        }
        sb.append(str);
        sb.append(" IN (");
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("?,");
        }
        if (sb.lastIndexOf(",") == sb.length() - 1) {
            k35.b(sb, -1);
        }
        sb.append(")");
        return sb;
    }

    @Nullable
    public static String E(String str, Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        StringBuilder b2 = hbd.b(str, " IN (");
        for (Object obj : collection) {
            b2.append("\"");
            b2.append(obj);
            b2.append("\",");
        }
        b2.delete(b2.length() - 1, b2.length()).append(")");
        return b2.toString();
    }

    public static String F(String str, Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        StringBuilder b2 = hbd.b(str, " NOT IN (");
        for (Object obj : collection) {
            b2.append("\"");
            b2.append(obj);
            b2.append("\",");
        }
        b2.delete(b2.length() - 1, b2.length()).append(")");
        return b2.toString();
    }

    public static String G(int i2, String str) {
        if (i2 <= 0) {
            return null;
        }
        if (i2 <= 999) {
            StringBuilder b2 = hbd.b(str, " IN (");
            for (int i3 = 0; i3 < i2; i3++) {
                b2.append("?,");
            }
            b2.deleteCharAt(b2.length() - 1).append(")");
            return b2.toString();
        }
        throw new IllegalArgumentException(bic.a("getWhereQueryIn too many, count:", i2));
    }

    public static String H(int i2, String str) {
        if (i2 <= 0) {
            return null;
        }
        if (i2 <= 999) {
            StringBuilder b2 = hbd.b(str, " NOT IN (");
            for (int i3 = 0; i3 < i2; i3++) {
                b2.append("?,");
            }
            b2.deleteCharAt(b2.length() - 1).append(")");
            return b2.toString();
        }
        throw new IllegalArgumentException(bic.a("getWhereQueryNotIn too many, count:", i2));
    }

    public static boolean I(long j2) {
        if (j2 == 0 || j2 == -1) {
            return false;
        }
        return true;
    }

    public static boolean J(Integer num) {
        if (num == null || num.intValue() <= -1) {
            return false;
        }
        return true;
    }

    public static boolean K(int i2) {
        if (i2 == 0 || i2 == 4) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean L(java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L_0x0009
        L_0x0007:
            r0 = r1
            goto L_0x0039
        L_0x0009:
            java.lang.String r0 = r6.toLowerCase()
            java.lang.String r2 = com.oplus.aiunit.vision.m65.i
            boolean r3 = r0.equals(r2)
            if (r3 != 0) goto L_0x0007
            java.lang.String r3 = com.oplus.aiunit.vision.m65.j
            boolean r4 = r0.equals(r3)
            if (r4 != 0) goto L_0x0007
            java.lang.String r4 = com.oplus.aiunit.vision.m65.k
            boolean r5 = r0.equals(r4)
            if (r5 != 0) goto L_0x0007
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L_0x0038
            boolean r2 = r0.contains(r3)
            if (r2 != 0) goto L_0x0038
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L_0x0038
            goto L_0x0007
        L_0x0038:
            r0 = 1
        L_0x0039:
            if (r0 != 0) goto L_0x003c
            return r1
        L_0x003c:
            java.util.regex.Pattern r0 = com.oplus.aiunit.vision.m65.d
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r6 = r6.matches()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m65.L(java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean M(java.lang.String r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            goto L_0x0025
        L_0x0008:
            java.lang.String r0 = r3.toLowerCase()
            java.lang.String r2 = com.oplus.aiunit.vision.m65.l
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L_0x0027
            java.lang.String r2 = com.oplus.aiunit.vision.m65.j
            boolean r2 = r0.contains(r2)
            if (r2 != 0) goto L_0x0027
            java.lang.String r2 = com.oplus.aiunit.vision.m65.k
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L_0x0025
            goto L_0x0027
        L_0x0025:
            r0 = r1
            goto L_0x0028
        L_0x0027:
            r0 = 1
        L_0x0028:
            if (r0 != 0) goto L_0x002b
            return r1
        L_0x002b:
            java.util.regex.Pattern r0 = com.oplus.aiunit.vision.m65.e
            java.util.regex.Matcher r3 = r0.matcher(r3)
            boolean r3 = r3.matches()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.m65.M(java.lang.String):boolean");
    }

    public static ContentValues[] N(int i2, ArrayList arrayList) {
        ContentValues[] contentValuesArr;
        int size = arrayList.size();
        if (size <= i2) {
            contentValuesArr = new ContentValues[size];
        } else {
            size = i2;
            contentValuesArr = new ContentValues[i2];
        }
        for (int i3 = 0; i3 < size; i3++) {
            contentValuesArr[i3] = (ContentValues) arrayList.remove(0);
        }
        return contentValuesArr;
    }

    public static SQLiteDatabase O(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File databasePath = context.getDatabasePath(str);
        if (databasePath.exists()) {
            return SQLiteDatabase.openDatabase(databasePath.getPath(), null, 0);
        }
        kg8.d("g_db.DatabaseUtils", "openDatabase, old db is null. dbName: " + str);
        return null;
    }

    public static StringBuilder P(String str, String[] strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr == null || strArr.length <= 0) {
            kg8.n("g_db.DatabaseUtils", "projectionsToString fieldArray is null.");
        } else {
            for (String str2 : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(".");
                }
                sb.append(str2);
                sb.append(",");
            }
            if (sb.lastIndexOf(",") == sb.length() - 1) {
                k35.b(sb, -1);
            }
        }
        return sb;
    }

    public static void Q(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z;
        boolean z2;
        String str2;
        String concat = str.concat("_backup");
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='" + concat + "'", null);
        boolean z3 = true;
        if (!rawQuery.moveToFirst() || rawQuery.getCount() <= 0) {
            z = false;
        } else {
            z = true;
        }
        rawQuery.close();
        if (!z) {
            kg8.b("g_db.DatabaseUtils", 3, "Temporary table " + concat + " does not exist, no data to restore.");
            return;
        }
        Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='" + str + "'", null);
        if (!rawQuery2.moveToFirst() || rawQuery2.getCount() <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        rawQuery2.close();
        if (!z2) {
            kg8.b("g_db.DatabaseUtils", 3, "New table " + str + " does not exist, cannot restore data.");
            return;
        }
        String[] z4 = z(sQLiteDatabase, str);
        String[] z5 = z(sQLiteDatabase, concat);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (String str3 : z4) {
            int length = z5.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    String str4 = z5[i2];
                    if (str3.equals(str4)) {
                        if (!z3) {
                            sb.append(", ");
                            sb2.append(", ");
                        }
                        sb.append(str3);
                        sb2.append(str4);
                        z3 = false;
                    } else {
                        i2++;
                    }
                }
            }
        }
        if (sb.length() == 0) {
            kg8.b("g_db.DatabaseUtils", 3, k73.b("No common columns found between ", concat, " and ", str, ", cannot restore data."));
            str2 = null;
        } else {
            str2 = "INSERT INTO " + str + " (" + ((Object) sb) + ") SELECT " + ((Object) sb2) + " FROM " + concat;
        }
        if (str2 == null || str2.isEmpty()) {
            kg8.b("g_db.DatabaseUtils", 3, "restoreSql is null or empty, cannot restore data. table ".concat(str));
            return;
        }
        sQLiteDatabase.execSQL(str2);
        kg8.b("g_db.DatabaseUtils", 3, "Data restored from temporary table " + concat + " to new table " + str + ".");
    }

    public static void a(ArrayList arrayList, StringBuilder sb, String[] strArr) {
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) arrayList.get(i2);
            if (!str.endsWith(ProxyConfig.MATCH_ALL_SCHEMES)) {
                for (String str2 : strArr) {
                    sb2.setLength(0);
                    sb2.append(str2);
                    sb2.append("/");
                    sb2.append(str);
                    int e2 = a.e(sb2.toString());
                    sb.append(e2);
                    sb.append(",");
                    arrayList2.add(Integer.valueOf(e2));
                }
            }
        }
        if (sb.length() > 0 && sb.lastIndexOf(",") == sb.length() - 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return k73.b("(", str, " AND ", str2, ")");
    }

    public static void c(SQLiteDatabase sQLiteDatabase, String str) {
        boolean z;
        String concat = str.concat("_backup");
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name='" + str + "'", null);
        rawQuery.moveToFirst();
        boolean z2 = true;
        if (rawQuery.getCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        rawQuery.close();
        if (!z) {
            kg8.b("g_db.DatabaseUtils", 3, "Table " + str + " does not exist, no backup needed.");
            return;
        }
        Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT COUNT(*) FROM ".concat(str), null);
        rawQuery2.moveToFirst();
        if (rawQuery2.getInt(0) <= 0) {
            z2 = false;
        }
        rawQuery2.close();
        if (!z2) {
            kg8.b("g_db.DatabaseUtils", 3, "Table " + str + " exists but has no data, no backup needed.");
            return;
        }
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS " + concat + " AS SELECT * FROM " + str);
        StringBuilder sb = new StringBuilder("Data backed up to temporary table ");
        sb.append(concat);
        sb.append(".");
        kg8.b("g_db.DatabaseUtils", 3, sb.toString());
    }

    @Nullable
    public static Bundle d(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String[] strArr) {
        if (str == null && strArr == null && str2 == null && str3 == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("android:query-arg-sql-selection", str);
        }
        if (strArr != null) {
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("android:query-arg-sql-sort-order", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            bundle.putString("android:query-arg-sql-limit", str3);
        }
        return bundle;
    }

    public static boolean e(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File databasePath = context.getDatabasePath(str);
            if (!databasePath.exists()) {
                kg8.d("g_db.DatabaseUtils", "deleteDatabase, old db is null. dbName: " + str);
                return false;
            }
            boolean deleteDatabase = SQLiteDatabase.deleteDatabase(databasePath);
            kg8.d("g_db.DatabaseUtils", "deleteDatabase, dbName: " + str + ", result: " + deleteDatabase);
            return deleteDatabase;
        } catch (Exception e2) {
            kg8.I("g_db.DatabaseUtils", "deleteDatabase, error: " + e2);
            return false;
        }
    }

    public static void f(SQLiteDatabase sQLiteDatabase) {
        try {
            Cursor query = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type is 'trigger'", null, null, null, null);
            while (query.moveToNext()) {
                String string = query.getString(0);
                if (!TextUtils.isEmpty(string) && !string.startsWith("sqlite_") && !string.equalsIgnoreCase("android_metadata")) {
                    sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS " + query.getString(0));
                }
            }
            query.close();
        } catch (Exception e2) {
            kg8.o("g_db.DatabaseUtils", "dropDatabase triggers, error:", e2);
        }
        try {
            Cursor query2 = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type is 'view'", null, null, null, null);
            while (query2.moveToNext()) {
                String string2 = query2.getString(0);
                if (!TextUtils.isEmpty(string2) && !string2.startsWith("sqlite_") && !string2.equalsIgnoreCase("android_metadata")) {
                    sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + query2.getString(0));
                }
            }
            query2.close();
        } catch (Exception e3) {
            kg8.o("g_db.DatabaseUtils", "dropDatabase views, error:", e3);
        }
        try {
            Cursor query3 = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type is 'index'", null, null, null, null);
            while (query3.moveToNext()) {
                String string3 = query3.getString(0);
                if (!TextUtils.isEmpty(string3) && !string3.startsWith("sqlite_") && !string3.equalsIgnoreCase("android_metadata")) {
                    sQLiteDatabase.execSQL("DROP INDEX IF EXISTS " + query3.getString(0));
                }
            }
            query3.close();
        } catch (Exception e4) {
            kg8.o("g_db.DatabaseUtils", "dropDatabase indexes, error:", e4);
        }
        try {
            Cursor query4 = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type is 'table'", null, null, null, null);
            while (query4.moveToNext()) {
                String string4 = query4.getString(0);
                if (!TextUtils.isEmpty(string4) && !string4.startsWith("sqlite_") && !string4.equalsIgnoreCase("android_metadata")) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + query4.getString(0));
                }
            }
            query4.close();
        } catch (Exception e5) {
            kg8.o("g_db.DatabaseUtils", "dropDatabase tables, error:", e5);
        }
    }

    public static void g(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    public static void h(SQLiteDatabase sQLiteDatabase, String str) {
        g(sQLiteDatabase, str.concat("_backup"));
    }

    public static void i(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (Exception e2) {
            kg8.l("g_db.DatabaseUtils", 3, "execSQLSafe error: ", e2);
        }
    }

    @Nullable
    public static String j(Integer num, Cursor cursor) {
        if (J(num)) {
            return cursor.getString(num.intValue());
        }
        return null;
    }

    public static String[] k() {
        return (String[]) o.clone();
    }

    public static String[] l() {
        return (String[]) m.clone();
    }

    public static String m(String str) {
        return if3.a("(", str, ".invalid IN (0,4))");
    }

    public static String n(ArrayList<String> arrayList) {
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

    public static String o(ArrayList<String> arrayList) {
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
            mu4.c(sb, "local_media.relative_path like '", (String) it2.next(), "' OR ");
        }
        return sb.toString();
    }

    public static String p(String str, Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        StringBuilder b2 = hbd.b(str, " IN (");
        for (Object obj : collection) {
            b2.append(obj);
            b2.append(",");
        }
        b2.delete(b2.length() - 1, b2.length()).append(")");
        return b2.toString();
    }

    public static String q(@Nullable String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "is_trashed";
        } else {
            str2 = eq.a(str, ".is_trashed");
        }
        return if3.a("(", str2, "=0)");
    }

    public static int r(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(File.separator) + 1) <= 0) {
            return 0;
        }
        if (!g.matcher(str.substring(lastIndexOf)).matches()) {
            return 0;
        }
        return str.substring(0, lastIndexOf + 19).hashCode();
    }

    public static String s(String str, Pair<String, String> pair, Pair<String, String> pair2, String str2, String str3) {
        return t(str, pair, pair2, str2, str3, null, -1, -1);
    }

    public static String t(String str, Pair<String, String> pair, Pair<String, String> pair2, String str2, String str3, String str4, int i2, int i3) {
        StringBuilder a2 = yxh.a(" SELECT ", str, " FROM ");
        a2.append((String) pair.first);
        a2.append(" INNER JOIN ");
        a2.append((String) pair.second);
        a2.append(" ON ");
        a2.append((String) pair.first);
        a2.append(".");
        a2.append((String) pair2.first);
        a2.append(" = ");
        a2.append((String) pair.second);
        a2.append(".");
        a2.append((String) pair2.second);
        a2.append(" WHERE ");
        a2.append(str2);
        if (!TextUtils.isEmpty(str3)) {
            a2.append(" GROUP BY ");
            a2.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            a2.append(" ORDER BY ");
            a2.append(str4);
        }
        if (i3 > 0 && i2 >= 0) {
            a2.append(" LIMIT ");
            a2.append(i2);
            a2.append(",");
            a2.append(i3);
        }
        return a2.toString();
    }

    public static String u(Integer num, Cursor cursor) {
        if (!J(num)) {
            return "";
        }
        String string = cursor.getString(num.intValue());
        Pattern pattern = jyl.f6094a;
        if (string == null) {
            return "";
        }
        return string;
    }

    public static String v(int i2) {
        return onb.a("((local_media.media_id > 0 ) AND (local_media.local_file_status >= ", i2, "))");
    }

    public static String w(@Nullable String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "is_trashed";
        } else {
            str2 = eq.a(str, ".is_trashed");
        }
        return if3.a("(", str2, "=1)");
    }

    public static String x(boolean z) {
        if (z) {
            return "date_modified ASC, local_media._id ASC";
        }
        return "date_modified DESC, local_media._id DESC";
    }

    public static String y(boolean z) {
        if (z) {
            return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END ASC, local_media._id ASC";
        }
        return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }

    public static String[] z(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(" + str + ")", null);
        int i2 = 0;
        if (rawQuery == null) {
            return new String[0];
        }
        int columnIndex = rawQuery.getColumnIndex("name");
        String[] strArr = new String[rawQuery.getCount()];
        while (rawQuery.moveToNext()) {
            strArr[i2] = rawQuery.getString(columnIndex);
            i2++;
        }
        rawQuery.close();
        return strArr;
    }
}
