package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.SparseArray;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.x2b;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: GallerySyncAlbumAgent.java */
/* loaded from: classes9.dex */
public final class tt8 {
    public static volatile tt8 d;
    public boolean c = false;
    public final Context b = zt4.f13129a.getApplicationContext();

    /* renamed from: a  reason: collision with root package name */
    public final hs3 f10517a = hs3.b();

    public static void b(List list, HashMap hashMap) {
        boolean z;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            o05 o05 = (o05) list.get(i);
            h.z.getClass();
            if (h.B) {
                kg8.e("GallerySyncAlbumAgent", "processRecoveryDataFromServer, dirInfoMetaData=" + o05, null);
            }
            n05 n05 = (n05) o05.f11770a;
            boolean z2 = true;
            if (o05.getSysStatus() != 0 || n05 == null) {
                StringBuilder sb = new StringBuilder("processRecoveryDataFromServer  continue sysRecordId: ");
                sb.append(o05.getSysRecordId());
                sb.append(" sysStatus:");
                sb.append(o05.getSysStatus());
                sb.append("customAlbumFields not null : ");
                if (n05 == null) {
                    z2 = false;
                }
                sb.append(z2);
                kg8.K("GallerySyncAlbumAgent", sb.toString(), null);
            } else {
                String d2 = n05.d();
                if (d2 != null) {
                    o05 o052 = (o05) hashMap.getOrDefault(d2, null);
                    if (o052 == null) {
                        hashMap.put(d2, o05);
                    } else {
                        if (n05.g().intValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (((n05) o052.f11770a).g().intValue() != 1) {
                            z2 = false;
                        }
                        if (z && !z2) {
                            hashMap.replace(d2, o05);
                        } else if ((z || !z2) && o05.getSysVersion() > o052.getSysVersion()) {
                            hashMap.replace(d2, o05);
                        }
                        kg8.e("GallerySyncAlbumAgent", "processRecoveryDataFromServer existMetaData dirPath: " + que.b.a(d2) + " switchStatus: " + z + "," + z2 + " sysVersion:" + o05.getSysVersion() + ", " + o052.getSysVersion(), null);
                    }
                }
            }
        }
    }

    public static tt8 d() {
        if (d == null) {
            synchronized (tt8.class) {
                if (d == null) {
                    d = new tt8();
                }
            }
        }
        return d;
    }

    public static e5i f(List list, boolean z) {
        int i;
        boolean z2;
        boolean z3 = false;
        if (list == null || list.isEmpty()) {
            return new e5i(true, 0);
        }
        if (bi8.o()) {
            kg8.e("GallerySyncAlbumAgent", "processBackupResultFromServer, " + list.size() + " items.", null);
        }
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            o05 o05 = (o05) list.get(i4);
            String operatorType = o05.getOperatorType();
            String sysRecordId = o05.getSysRecordId();
            long sysVersion = o05.getSysVersion();
            Integer num = o05.c;
            if (TextUtils.isEmpty(sysRecordId) || num == null) {
                i3 = 2;
            } else {
                ContentValues contentValues = new ContentValues();
                if (z) {
                    i = 3;
                } else {
                    i = 0;
                }
                contentValues.put("_operation", Integer.valueOf(i));
                if (Action.LIFE_CIRCLE_VALUE_CREATE.equals(operatorType)) {
                    contentValues.put("_global_id", sysRecordId);
                }
                contentValues.put("_sys_version", Long.valueOf(sysVersion));
                int o = qt3.o(contentValues, "_id=?", new String[]{num.toString()});
                i2 += o;
                if (bi8.o()) {
                    StringBuilder sb = new StringBuilder("processBackupResultFromServer, update itemId:");
                    sb.append(num);
                    sb.append(", operatorType:");
                    sb.append(operatorType);
                    sb.append(", success:");
                    if (o > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k3c.a(sb, z2, "GallerySyncAlbumAgent", null);
                }
            }
        }
        if (i2 == list.size()) {
            z3 = true;
        }
        return new e5i(z3, i3);
    }

    public final void a(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (qt3.l()) {
            SparseArray q = dg2.q(this.b, false);
            ArrayList arrayList = new ArrayList();
            int size = q.size();
            for (int i = 0; i < size; i++) {
                dg2.a aVar = (dg2.a) q.valueAt(i);
                if (aVar != null) {
                    String str = aVar.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (str.startsWith("/")) {
                            str = str.substring(1);
                        }
                        arrayList.add(str);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    Cursor n = qt3.n(null, "_switch_state = ? ", new String[]{Integer.toString(0)});
                    if (n != null && n.getCount() > 0) {
                        int columnIndex = n.getColumnIndex("_dir_name");
                        while (n.moveToNext()) {
                            if (arrayList.contains(n.getString(columnIndex))) {
                                n.close();
                                z2 = true;
                                break;
                            }
                        }
                    }
                    if (n != null) {
                        n.close();
                    }
                } catch (Exception e) {
                    kg8.o("CloudSyncProviderUtils", "isExitAlbumSyncSwitchClose: ", e);
                }
            }
            z2 = false;
            if (z2) {
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            qt3.i();
        } else {
            qt3.m();
        }
    }

    public final ArrayList<o05> c(Cursor cursor, ArrayList<String> arrayList) {
        boolean z;
        String str;
        Cursor cursor2 = cursor;
        ArrayList<o05> arrayList2 = new ArrayList<>();
        if (cursor2 == null || !cursor.moveToFirst()) {
            return arrayList2;
        }
        if (bi8.o()) {
            kg8.e("GallerySyncAlbumAgent", "getDirtyData, count = " + cursor.getCount(), null);
        }
        int columnIndex = cursor2.getColumnIndex("_id");
        int columnIndex2 = cursor2.getColumnIndex("_dir_name");
        int columnIndex3 = cursor2.getColumnIndex("_dir_path");
        int columnIndex4 = cursor2.getColumnIndex("_global_id");
        int columnIndex5 = cursor2.getColumnIndex("_dir_type");
        int columnIndex6 = cursor2.getColumnIndex("_switch_state");
        int columnIndex7 = cursor2.getColumnIndex("_create_time");
        int columnIndex8 = cursor2.getColumnIndex("_modify_time");
        int columnIndex9 = cursor2.getColumnIndex("_dir_file_count");
        int columnIndex10 = cursor2.getColumnIndex("_dir_content_type");
        int columnIndex11 = cursor2.getColumnIndex("_meta_data");
        int columnIndex12 = cursor2.getColumnIndex("_operation");
        int columnIndex13 = cursor2.getColumnIndex("_dir_display_name");
        String str2 = "GallerySyncAlbumAgent";
        int columnIndex14 = cursor2.getColumnIndex("_sys_version");
        while (true) {
            int i = cursor2.getInt(columnIndex);
            String string = cursor2.getString(columnIndex2);
            String string2 = cursor2.getString(columnIndex3);
            String string3 = cursor2.getString(columnIndex4);
            int i2 = cursor2.getInt(columnIndex5);
            int i3 = cursor2.getInt(columnIndex6);
            long j = cursor2.getLong(columnIndex7);
            long j2 = cursor2.getLong(columnIndex8);
            int i4 = cursor2.getInt(columnIndex9);
            int i5 = cursor2.getInt(columnIndex10);
            String string4 = cursor2.getString(columnIndex11);
            cursor2.getInt(columnIndex12);
            String string5 = cursor2.getString(columnIndex13);
            long j3 = cursor2.getLong(columnIndex14);
            n05 n05 = new n05();
            CloudMetaDataRecord cloudMetaDataRecord = new CloudMetaDataRecord();
            n05.k(Integer.valueOf(i));
            n05.l(string);
            n05.m(string2);
            n05.n(Integer.valueOf(i2));
            cloudMetaDataRecord.setSysRecordId(string3);
            n05.q(Integer.valueOf(i3));
            cloudMetaDataRecord.setSysCreateTime(j);
            n05.p(Long.valueOf(j2));
            n05.j(Integer.valueOf(i4));
            n05.h(Integer.valueOf(i5));
            n05.o(string4);
            n05.i(string5);
            cloudMetaDataRecord.setSysVersion(j3);
            o05 o05 = new o05(cloudMetaDataRecord, n05);
            o05.c = Integer.valueOf(i);
            Lazy lazy = a.f14171a;
            String md5 = CloudSyncManager.getMD5(string2);
            if (md5 == null) {
                md5 = "";
            }
            o05.setSysUniqueId(md5);
            arrayList2.add(o05);
            if (i3 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.c = true;
            }
            if (i3 == 1) {
                arrayList.add(string2);
            }
            if (bi8.o()) {
                str = str2;
                kg8.e(str, "getDirArray, backUp dirPath: " + string2 + " switchStatus: " + i3, null);
            } else {
                str = str2;
            }
            if (!cursor.moveToNext()) {
                return arrayList2;
            }
            cursor2 = cursor;
            str2 = str;
            columnIndex = columnIndex;
            columnIndex2 = columnIndex2;
            columnIndex3 = columnIndex3;
            columnIndex4 = columnIndex4;
            columnIndex5 = columnIndex5;
            columnIndex6 = columnIndex6;
            columnIndex7 = columnIndex7;
            columnIndex8 = columnIndex8;
            columnIndex9 = columnIndex9;
            columnIndex10 = columnIndex10;
            columnIndex13 = columnIndex13;
            columnIndex14 = columnIndex14;
        }
    }

    public final void e() {
        boolean z;
        kg8.e("GallerySyncAlbumAgent", "onMetaDataRecoveryStart", null);
        long currentTimeMillis = System.currentTimeMillis();
        if (yi8.f12564a == null) {
            synchronized (yi8.class) {
                if (yi8.f12564a == null) {
                    yi8.f12564a = new yi8();
                }
            }
        }
        yi8 yi8 = yi8.f12564a;
        Context context = this.b;
        synchronized (yi8) {
            if (qt3.j() == 0) {
                kg8.e("GalleryAlbumDataSync", "recoveryAlbumDirData, current dir is null", null);
            } else {
                SparseArray q = dg2.q(context, false);
                int i = 1;
                if (q.size() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    kg8.e("GalleryAlbumDataSync", "recoveryAlbumDirData, localBucketEntryArr dir is null", null);
                } else {
                    Map l = nll.l(context);
                    if (bi8.m()) {
                        for (Map.Entry entry : ((HashMap) l).entrySet()) {
                            kg8.e("GalleryAlbumDataSync", "recoveryAlbumDirData, local entry=[" + ((String) entry.getKey()) + "," + ((String) entry.getValue()) + "]", null);
                        }
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    int size = q.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        dg2.a aVar = (dg2.a) q.valueAt(i2);
                        if (aVar != null) {
                            String str = aVar.c;
                            if (!TextUtils.isEmpty(str)) {
                                String str2 = aVar.b;
                                String o = g48.p().o((long) aVar.f3254a);
                                if (str.startsWith("/")) {
                                    str = str.substring(i);
                                }
                                if (!yi8.a(str, l)) {
                                    int d2 = nll.d(str);
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("_switch_state", Integer.valueOf(d2));
                                    contentValues.put("_dir_name", str2);
                                    contentValues.put("_dir_path", str);
                                    contentValues.put("_create_time", Long.valueOf(currentTimeMillis2));
                                    contentValues.put("_configStatus", (Integer) 2);
                                    contentValues.put("_operation", (Integer) 1);
                                    contentValues.put("_dir_display_name", o);
                                    x2b.a aVar2 = new x2b.a();
                                    aVar2.f6623a = 2;
                                    aVar2.b = 4;
                                    aVar2.f = new ut4(contentValues);
                                    new x2b(aVar2).a();
                                    kg8.e("GalleryAlbumDataSync", "recoveryAlbumDirData, insert sync album, albumPath=" + que.b.a(str) + ", switchState=" + d2, null);
                                    i = 1;
                                }
                            }
                        }
                    }
                }
            }
        }
        xn.c(currentTimeMillis, new StringBuilder("onMetaDataRecoveryStart, cost time: "), "GallerySyncAlbumAgent", null);
    }
}
