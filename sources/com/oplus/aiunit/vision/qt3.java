package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* compiled from: CloudSyncProviderUtils.java */
/* loaded from: classes9.dex */
public final class qt3 extends qw1 {

    /* compiled from: CloudSyncProviderUtils.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9154a = "";
        public int b = -1;
    }

    public static ContentValues g() {
        ContentValues contentValues = new ContentValues();
        contentValues.putNull("_global_id");
        contentValues.putNull("_file_id");
        contentValues.putNull("_md5");
        contentValues.putNull("cloud_size");
        contentValues.putNull("cloud_width");
        contentValues.putNull("cloud_height");
        contentValues.putNull("_upload_data");
        contentValues.put("_file_md5_changed", (Integer) 0);
        contentValues.put("_file_download_status", (Integer) 0);
        contentValues.put("_file_upload_status", (Integer) 0);
        contentValues.putNull("_file_sync_count");
        contentValues.putNull("_file_sync_time");
        contentValues.put("_operation", (Integer) 0);
        contentValues.put("_sync_percent", (Integer) 0);
        contentValues.put("_latest_file_usage_time", (Integer) 0);
        contentValues.put("local_file_status", (Integer) 8);
        contentValues.put("_is_support_compressed", (Integer) 0);
        contentValues.put("_auto_download_origin", (Integer) 0);
        contentValues.putNull("_sys_version");
        contentValues.putNull("_file_check_payload");
        contentValues.putNull("_cloud_data_status");
        return contentValues;
    }

    public static boolean h(String str, String[] strArr) {
        long currentTimeMillis = System.currentTimeMillis();
        int f = ut1.f(0, 2, g(), str, strArr);
        kg8.f("CloudSyncProviderUtils", null, new Function0(f, currentTimeMillis) { // from class: com.oplus.aiunit.vision.jt3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f6039a;
            public final /* synthetic */ long b;

            {
                this.f6039a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StringBuilder sb = new StringBuilder("clearCloudColumnsValue, updateImages count=");
                sb.append(this.f6039a);
                sb.append(", cost time=");
                kg8 kg8 = kg8.f6299a;
                return gg8.a(System.currentTimeMillis(), this.b, sb);
            }
        });
        if (f > 0) {
            return true;
        }
        return false;
    }

    public static void i() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_modify_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("_operation", (Integer) 3);
        contentValues.put("_switch_state", (Integer) 0);
        o(contentValues, "_dir_path = ? ", new String[]{"sync_all_album_0100"});
    }

    public static int j() {
        Cursor n;
        try {
            n = n(m65.l(), null, null);
        } catch (Exception e) {
            mq1.b("getAllDirCount, e = ", e, "CloudSyncProviderUtils", null);
        }
        if (n == null || !n.moveToFirst()) {
            if (n != null) {
                n.close();
            }
            return 0;
        }
        int i = n.getInt(0);
        n.close();
        return i;
    }

    public static ArrayList k(boolean z, boolean z2) {
        String str;
        Cursor c;
        String str2 = "(local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2) AND " + m65.A(z);
        if (z2) {
            str = "local_file_status > 2";
        } else {
            str = "local_file_status = 4 AND (local_media.tagflags IS NOT NULL AND local_media.tagflags & 8388608 = 8388608)";
        }
        String a2 = fq.a(str2, " AND ", str);
        ArrayList arrayList = new ArrayList();
        try {
            c = ixb.f5668a.c(new String[]{"_data", GalleryOpenProvider.COLUMN_MEDIA_ID}, a2, null, "_id ASC  LIMIT 0,500");
        } catch (Exception e) {
            kg8.o("CloudSyncProviderUtils", "getNeedDeleteFilePath, e=", e);
        }
        if (c != null && c.getCount() > 0) {
            kg8.f("CloudSyncProviderUtils", null, new Function0(c) { // from class: com.oplus.aiunit.vision.mt3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Cursor f7321a;

                {
                    this.f7321a = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "getNeedDeleteFilePath, " + this.f7321a.getCount() + " item need to be deleted.";
                }
            });
            int columnIndex = c.getColumnIndex("_data");
            int columnIndex2 = c.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            while (c.moveToNext()) {
                String string = c.getString(columnIndex);
                if (!TextUtils.isEmpty(string)) {
                    a aVar = new a();
                    aVar.f9154a = string;
                    aVar.b = c.getInt(columnIndex2);
                    arrayList.add(aVar);
                }
            }
            c.close();
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        if (c != null) {
            c.close();
        }
        return arrayList2;
    }

    public static boolean l() {
        boolean z = true;
        boolean z2 = false;
        try {
            Cursor n = n(new String[]{"_switch_state"}, "_dir_path = ? ", new String[]{"sync_all_album_0100"});
            if (n != null && n.moveToFirst()) {
                if (n.getInt(0) != 1) {
                    z = false;
                }
                z2 = z;
            }
            if (n != null) {
                n.close();
            }
        } catch (Exception e) {
            kg8.o("CloudSyncProviderUtils", "getAllowSyncAllSwitch: ", e);
        }
        return z2;
    }

    public static void m() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_modify_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("_operation", (Integer) 3);
        contentValues.put("_switch_state", (Integer) 1);
        o(contentValues, "_switch_state = ? ", new String[]{Integer.toString(0)});
    }

    public static Cursor n(String[] strArr, String str, String[] strArr2) {
        return ut1.e(2, 4, strArr, str, strArr2, null);
    }

    public static int o(ContentValues contentValues, String str, String[] strArr) {
        return ut1.f(2, 4, contentValues, str, strArr);
    }

    public static void p(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar = (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a) it.next();
            aVar.p = 0;
            ContentValues contentValues = new ContentValues();
            contentValues.put("_is_support_compressed", (Integer) 0);
            contentValues.put("_upload_data", aVar.u(false));
            hashMap.put(aVar.F, contentValues);
        }
        ixb.f5668a.d("_data", null, hashMap);
    }
}
