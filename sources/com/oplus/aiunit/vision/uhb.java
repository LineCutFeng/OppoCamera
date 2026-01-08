package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.tg2;
import com.oplus.aiunit.vision.x2b;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;
import java.util.regex.Pattern;

/* compiled from: LabelCloudHelper.java */
/* loaded from: classes8.dex */
public final class uhb {

    /* compiled from: LabelCloudHelper.java */
    /* loaded from: classes8.dex */
    public class a implements s7a<Void, ContentValues> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ContentValues f10812a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(ContentValues contentValues) {
            this.f10812a = contentValues;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.s7a
        public final ContentValues convert(Void r1) {
            return this.f10812a;
        }
    }

    public static void a() {
        Cursor cursor;
        try {
            kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB delete SCAN_LABEL_BACKUP", null);
            d(11);
            try {
                cursor = (Cursor) j35.b.c(g(10, null));
            } catch (Exception e) {
                kg8.o("LabelCloudHelper", "convertCloudToLocalDataInDB, Exception = " + e, null);
            }
            if (cursor != null) {
                try {
                    if (cursor.getCount() != 0) {
                        kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB copyDbDataFromScanLabelToBackup", null);
                        b(cursor);
                        cursor.close();
                        u7n.b(null, 11, 0);
                        try {
                            Cursor cursor2 = (Cursor) j35.b.c(g(11, null));
                            if (!(cursor2 == null || cursor2.getCount() == 0)) {
                                kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB update scene_id in SCAN_LABEL_BACKUP", null);
                                k(cursor2, new mhb(), Boolean.TRUE);
                                u7n.b(null, 11, 0);
                                zhb.j(false);
                                try {
                                    kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB copyDbDataFromBackupToScanLabel", null);
                                    d(10);
                                    tg2.a aVar = new tg2.a();
                                    aVar.f6623a = 0;
                                    aVar.b = 10;
                                    aVar.f = new thb();
                                    aVar.a().a();
                                    d(11);
                                } catch (Exception e2) {
                                    kg8.o("LabelCloudHelper", "convertCloudToLocalDataInDB, Exception = " + e2, null);
                                }
                                cursor2.close();
                                return;
                            }
                            kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB, backupReq cursor is null!", null);
                            if (cursor2 != null) {
                                cursor2.close();
                                return;
                            }
                            return;
                        } catch (Exception e3) {
                            mq1.b("convertCloudToLocalDataInDB, Exception = ", e3, "LabelCloudHelper", null);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            kg8.e("LabelCloudHelper", "convertCloudToLocalDataInDB, scanLabelReq cursor is null!", null);
            if (cursor != null) {
                cursor.close();
            }
        } finally {
            u7n.b(null, 11, 0);
        }
    }

    public static void b(Cursor cursor) {
        int i;
        List<sib> list;
        int i2;
        ArrayList<sib> e = sib.e(cursor);
        int size = e.size();
        sum.a("copyDbDataFromScanLabelToBackup, req labelInfoList.size:", size, "LabelCloudHelper", null);
        int i3 = 0;
        while (size > 0) {
            if (size > 500) {
                i = i3 + 500;
                list = e.subList(i3, i);
                size -= 500;
            } else {
                i = i3 + size;
                list = e.subList(i3, i);
                size -= size;
            }
            ArrayList arrayList = new ArrayList();
            for (sib sib : list) {
                ContentValues d = sib.d(sib);
                d.put("_id", Integer.valueOf(sib.p));
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 11;
                aVar.e.put("no-notify", "1");
                aVar.f = new a(d);
                arrayList.add(new x2b(aVar));
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(arrayList);
            oz1[] a2 = new nz1(aVar2).a();
            StringBuilder sb = new StringBuilder("convertCloudToLocalDataInDB, results.size: ");
            if (a2 != null) {
                i2 = a2.length;
            } else {
                i2 = 0;
            }
            d3c.a(sb, i2, "LabelCloudHelper", null);
            i3 = i;
        }
    }

    public static void c() {
        try {
            d(10);
        } catch (Exception e) {
            mq1.b("deleteLocalLabelDB, Exception = ", e, "LabelCloudHelper", null);
        }
        kg8.F("LabelCloudHelper", "deleteLocalLabelDB, count is 0");
    }

    public static void d(int i) {
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = i;
        aVar.a().a();
    }

    public static synchronized void e(Context context) {
        Cursor cursor;
        synchronized (uhb.class) {
            kg8.e("LabelCloudHelper", "fillBackupLocalSceneDB start", null);
            Pattern pattern = xij.f12138a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("pref_search", 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (sharedPreferences.getInt("backup_local_label_state", -1) == 1) {
                kg8.F("LabelCloudHelper", "fillBackupLocalSceneDB, backup data has completed!");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            try {
                cursor = (Cursor) j35.b.c(g(10, null));
            } catch (Exception e) {
                kg8.o("LabelCloudHelper", "fillBackupLocalSceneDB, Exception = " + e, null);
            }
            if (cursor != null) {
                try {
                    if (cursor.getCount() != 0) {
                        edit.putInt("backup_local_label_state", 0);
                        edit.apply();
                        b(cursor);
                        kg8.F("LabelCloudHelper", "fillBackupLocalSceneDB end, cost time is " + (System.currentTimeMillis() - currentTimeMillis));
                        edit.putInt("backup_local_label_state", 1);
                        edit.apply();
                        tjb.f().j(context, true);
                        cursor.close();
                        u7n.b(null, 11, 0);
                        return;
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            kg8.e("LabelCloudHelper", "fillBackupLocalSceneDB, cursor is null!", null);
            edit.putBoolean("has_cloud_sync", true);
            edit.putInt("backup_local_label_state", 1);
            edit.apply();
            tjb.f().j(context, true);
            if (cursor != null) {
                cursor.close();
            }
            u7n.b(null, 11, 0);
        }
    }

    public static String f(Context context) {
        return context.getFilesDir() + "/cloud/dictionary";
    }

    public static ebi<Cursor> g(int i, String[] strArr) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = i;
        aVar.f = strArr;
        aVar.m = new e93();
        return aVar.b();
    }

    public static boolean h(Context context) {
        tt7 tt7 = new tt7(f(context));
        if (!tt7.p()) {
            i(context);
            kg8.K("LabelCloudHelper", "isExistCloudDictionary, path is not directory!", null);
            return false;
        }
        tt7[] u = tt7.u();
        if (u == null || u.length == 0) {
            i(context);
            kg8.e("LabelCloudHelper", "isExistCloudDictionary, dictFiles is null!", null);
            return false;
        }
        Pattern pattern = xij.f12138a;
        int i = context.getSharedPreferences("pref_search", 0).getInt("server_dictionary_count", 0);
        int length = u.length;
        if (length == i || i == 0) {
            for (tt7 tt72 : u) {
                String j = tt72.j();
                if (j.endsWith("en_us.dic") || j.endsWith("zh_cn.dic")) {
                    return true;
                }
            }
            kg8.e("LabelCloudHelper", "isExistCloudDictionary, not find default dict!", null);
            return false;
        }
        i(context);
        kg8.K("LabelCloudHelper", "isExistCloudDictionary, dictFileCount is " + length + "dictCloudCount is " + i, null);
        return false;
    }

    public static void i(Context context) {
        Pattern pattern = xij.f12138a;
        SharedPreferences.Editor edit = context.getSharedPreferences("pref_search", 0).edit();
        edit.putLong("server_dictionary_version", -1);
        edit.apply();
    }

    public static synchronized void j(Context context) {
        Cursor cursor;
        synchronized (uhb.class) {
            kg8.e("LabelCloudHelper", "updateBackupLocalSceneDB start", null);
            long currentTimeMillis = System.currentTimeMillis();
            try {
                cursor = (Cursor) j35.b.c(g(11, null));
            } catch (Exception e) {
                kg8.o("LabelCloudHelper", "updateBackupLocalSceneDB, Exception = " + e, null);
            }
            if (cursor != null) {
                try {
                    if (cursor.getCount() != 0) {
                        k(cursor, new rhb(), Boolean.TRUE);
                        u7n.b(null, 11, 0);
                        try {
                            d(10);
                            tg2.a aVar = new tg2.a();
                            aVar.f6623a = 0;
                            aVar.b = 10;
                            aVar.f = new thb();
                            aVar.a().a();
                            d(11);
                        } catch (Exception e2) {
                            kg8.o("LabelCloudHelper", "updateBackupLocalSceneDB, Exception = " + e2, null);
                        }
                        kg8.F("LabelCloudHelper", "updateBackupLocalSceneDB end, cost time is " + (System.currentTimeMillis() - currentTimeMillis));
                        Pattern pattern = xij.f12138a;
                        SharedPreferences.Editor edit = context.getSharedPreferences("pref_search", 0).edit();
                        edit.putBoolean("has_cloud_sync", true);
                        edit.apply();
                        tjb.f().j(context, true);
                        cursor.close();
                        return;
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            kg8.e("LabelCloudHelper", "updateBackupLocalSceneDB, cursor is null!", null);
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public static void k(Cursor cursor, ToIntFunction toIntFunction, Boolean bool) {
        int i;
        List<sib> list;
        int i2;
        String str;
        ArrayList<sib> e = sib.e(cursor);
        int size = e.size();
        sum.a("updateSceneIdInDB, req labelInfoList.size: ", size, "LabelCloudHelper", null);
        int i3 = 0;
        while (size > 0) {
            if (size > 500) {
                i = i3 + 500;
                list = e.subList(i3, i);
                size -= 500;
            } else {
                i = i3 + size;
                list = e.subList(i3, i);
                size -= size;
            }
            ArrayList arrayList = new ArrayList();
            for (sib sib : list) {
                sib.q = toIntFunction.applyAsInt(Integer.valueOf(sib.q));
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 11;
                if (bool.booleanValue()) {
                    str = "1";
                } else {
                    str = "0";
                }
                aVar.e.put("no-notify", str);
                aVar.f = new shb(sib);
                aVar.g = "_id = ? ";
                aVar.h = new String[]{String.valueOf(sib.p)};
                arrayList.add(new h6n(aVar));
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.f6623a = 0;
            aVar2.b(arrayList);
            oz1[] a2 = new nz1(aVar2).a();
            StringBuilder sb = new StringBuilder("updateSceneIdInDB, results.size: ");
            if (a2 != null) {
                i2 = a2.length;
            } else {
                i2 = 0;
            }
            sb.append(i2);
            kg8.F("LabelCloudHelper", sb.toString());
            i3 = i;
        }
    }
}
