package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import java.util.ArrayList;

/* compiled from: SyncAlbumDataManager.java */
/* loaded from: classes9.dex */
public final class oll {
    public static volatile oll c;
    public static volatile SharedPreferences d;

    /* renamed from: a  reason: collision with root package name */
    public final Context f8109a;
    public final a b = new a(de3.a("CloudSyncAlbumData").getLooper());

    /* compiled from: SyncAlbumDataManager.java */
    /* loaded from: classes9.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0067  */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x0098  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x009c  */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.Handler
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r22) {
            /*
            // Method dump skipped, instructions count: 632
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oll.a.handleMessage(android.os.Message):void");
        }
    }

    /* compiled from: SyncAlbumDataManager.java */
    /* loaded from: classes9.dex */
    public interface b {
        void a();
    }

    public oll(Context context) {
        this.f8109a = context.getApplicationContext();
    }

    public static oll b(Context context) {
        if (c == null) {
            synchronized (oll.class) {
                if (c == null) {
                    c = new oll(context);
                }
            }
        }
        return c;
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor n = qt3.n(new String[]{"_dir_name", "_dir_path", "_switch_state", "_configStatus", "_dir_display_name", "_global_id"}, null, null);
            if (n != null && n.getCount() > 0) {
                int columnIndex = n.getColumnIndex("_dir_name");
                int columnIndex2 = n.getColumnIndex("_dir_path");
                int columnIndex3 = n.getColumnIndex("_dir_display_name");
                int columnIndex4 = n.getColumnIndex("_switch_state");
                int columnIndex5 = n.getColumnIndex("_configStatus");
                int columnIndex6 = n.getColumnIndex("_global_id");
                while (n.moveToNext()) {
                    String string = n.getString(columnIndex);
                    String string2 = n.getString(columnIndex2);
                    String string3 = n.getString(columnIndex3);
                    int i = n.getInt(columnIndex4);
                    int i2 = n.getInt(columnIndex5);
                    String string4 = n.getString(columnIndex6);
                    CloudMetaDataRecord cloudMetaDataRecord = new CloudMetaDataRecord();
                    n05 n05 = new n05();
                    n05.l(string);
                    n05.m(string2);
                    n05.n(0);
                    n05.q(Integer.valueOf(i));
                    cloudMetaDataRecord.setSysStatus(0);
                    cloudMetaDataRecord.setSysCreateTime(0);
                    cloudMetaDataRecord.setSysUpdateTime(0);
                    cloudMetaDataRecord.setSysRecordId(string4);
                    n05.n(1);
                    n05.j(0);
                    n05.i(string3);
                    o05 o05 = new o05(cloudMetaDataRecord, n05);
                    o05.b = Integer.valueOf(i2);
                    arrayList.add(o05);
                }
            }
            if (n != null) {
                n.close();
            }
        } catch (Exception e) {
            kg8.o("CloudSyncAlbumDataManager", "getSyncAlbumDir, e=", e);
        }
        return arrayList;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0073 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r15v1, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r8v14, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r8v15, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r8v20, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r8v21, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00db A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x004b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList<com.oplus.aiunit.vision.qub> a(java.util.List<com.oplus.aiunit.vision.wmc> r19, com.oplus.aiunit.vision.oll.b r20) {
        /*
        // Method dump skipped, instructions count: 442
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oll.a(java.util.List, com.oplus.aiunit.vision.oll$b):java.util.ArrayList");
    }
}
