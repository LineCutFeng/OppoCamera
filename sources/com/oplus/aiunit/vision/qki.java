package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.heytap.addon.media.MediaFile;
import com.oplus.aiunit.vision.aca;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.recyclebinpage.fileoperation.FileOperationType;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RecycleDataManager.java */
/* loaded from: classes10.dex */
public final class qki {
    public static final Object d = new Object();
    public static final String[] e = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "local_file_status"};
    public static volatile qki f;

    /* renamed from: a  reason: collision with root package name */
    public final Handler f9036a = new Handler(Looper.getMainLooper());
    public HandlerThread b;
    public b c;

    /* compiled from: RecycleDataManager.java */
    /* loaded from: classes10.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public ContentValues f9037a;
        public long b;
        public int c;
        public int d;
        public String e;
        public int f;
        public long g;
        public int h;
        public int i;
        public String j;
        public int k;
    }

    /* compiled from: RecycleDataManager.java */
    /* loaded from: classes10.dex */
    public static class b extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                Object obj = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.a(zt4.f13129a, "RecycleDataManager->WorkHandler.refreshRecycler");
                qi8.d("refreshRecycler");
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                if (!bq4.c("is_first_update_recycle_time", false) && Boolean.TRUE.equals(e01.c().E0())) {
                    zt4.f13129a.getContentResolver().call("com.oplus.gallery.database.provider.gallery", "raw-execute", (String) null, yn.a("key_sql", " UPDATE local_media SET date_recycled = date_recycled - 2592000000 WHERE (local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2) AND " + m65.A(true)));
                    yla yla = (yla) ((GalleryApplication) zt4.f13129a).a(yla.class);
                    yla.A5();
                    yla.close();
                    d61.b(currentTimeMillis, new StringBuilder("updatedDateRecycle cost time = "), "RecycleDataManager", 3);
                }
                Context context = zt4.f13129a;
                kg8.G(3, "RecycleDataManager", "refreshRecycler");
                if (p0d.c.f8301a == 5) {
                    z = true;
                }
                if (z) {
                    synchronized (qki.d) {
                        bki.a(context);
                    }
                }
                kg8.e("RecycleDataManager", "refreshRecycler, end", null);
                qi8.g();
                LongBgTaskQuotaManager.d(zt4.f13129a, "RecycleDataManager->WorkHandler.refreshRecycler");
                return;
            }
            kg8.e("RecycleDataManager", "handleMessage, unknown message.", null);
        }
    }

    static {
        zt4.f13129a.getPackageName();
        Uri uri = jt8.f6042a;
    }

    public qki() {
        if (this.b == null || this.c == null) {
            HandlerThread handlerThread = new HandlerThread("RecycleBackgroundThread");
            this.b = handlerThread;
            handlerThread.start();
            this.c = new b(this.b.getLooper());
        }
    }

    public static String a(String str, ArrayList arrayList) {
        tt7 tt7;
        tt7 tt72 = new tt7(str);
        tt7 n = tt72.n();
        pv7.r(n);
        if (!o(tt72, arrayList)) {
            kg8.b("RecycleDataManager", 3, "buildUniqueFilePath, filePath conflict, path is " + str);
            String j = tt72.j();
            int lastIndexOf = j.lastIndexOf(".");
            String substring = j.substring(0, lastIndexOf);
            String substring2 = j.substring(lastIndexOf);
            int i = 1;
            while (true) {
                StringBuilder sb = new StringBuilder();
                sb.append(n.f());
                tt7 = new tt7(o58.a(sb, tt7.c, substring + "(" + i + ")", substring2));
                if (o(tt7, arrayList)) {
                    break;
                }
                i++;
            }
            tt72 = tt7;
        }
        return tt72.f();
    }

    public static void b(ArrayList<tt7> arrayList) {
        if (arrayList.size() > 0) {
            Iterator<tt7> it = arrayList.iterator();
            while (it.hasNext()) {
                tt7 next = it.next();
                if (next != null && next.e() && next.d()) {
                    kg8.e("RecycleDataManager", "deleteOtgFile, success", null);
                }
            }
        }
    }

    public static void c(ArrayList arrayList) {
        boolean z;
        if (!arrayList.isEmpty()) {
            boolean z2 = false;
            boolean z3 = false;
            int i = 0;
            while (!arrayList.isEmpty()) {
                try {
                    ld5.a aVar = new ld5.a();
                    aVar.f6623a = 3;
                    aVar.b = 0;
                    aVar.e.put("no-notify", "1");
                    aVar.f = g("_id", arrayList);
                    int intValue = new ld5(aVar).a().intValue();
                    ld5.a aVar2 = new ld5.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 0;
                    aVar2.e.put("no-notify", "1");
                    aVar2.f = g(GalleryOpenProvider.COLUMN_MEDIA_ID, (ArrayList) arrayList.clone());
                    Integer a2 = new ld5(aVar2).a();
                    if (intValue != a2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (a2.intValue() > 0) {
                        z2 = true;
                    }
                    if (intValue > 0) {
                        i++;
                    }
                    z3 = z;
                } catch (Exception e2) {
                    kg8.K("RecycleDataManager", "recycle deleteFromMediaDB, failOccurred. e=", e2);
                    z3 = true;
                }
            }
            if (z2) {
                u7n.b(null, 0, 0);
            }
            kg8.b("RecycleDataManager", 3, "recycle, fileNotExistCnt = " + i + " failOccurred = " + z3);
        }
    }

    public static ArrayList<String> d(Context context, String str, String[] strArr, boolean z, boolean z2) {
        boolean z3;
        Cursor cursor;
        Throwable th;
        String str2;
        String str3;
        String str4;
        kg8.G(3, "RecycleDataManager", x8b.a("enter deleteRecycled inSDCard=", z, " isFromCloud=", z2));
        if (!TextUtils.isEmpty(str) || !(strArr == null || strArr.length == 0)) {
            z3 = false;
        } else {
            z3 = true;
        }
        synchronized (d) {
            try {
                cursor = i(str, strArr);
                if (cursor != null) {
                    try {
                        if (cursor.getCount() >= 0) {
                            int columnIndex = cursor.getColumnIndex("_id");
                            int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                            int columnIndex3 = cursor.getColumnIndex("_data");
                            int columnIndex4 = cursor.getColumnIndex("tagflags");
                            int columnIndex5 = cursor.getColumnIndex("local_file_status");
                            ArrayList arrayList = new ArrayList();
                            while (cursor.moveToNext()) {
                                int i = cursor.getInt(columnIndex);
                                int i2 = cursor.getInt(columnIndex2);
                                String string = cursor.getString(columnIndex3);
                                int i3 = cursor.getInt(columnIndex4);
                                int i4 = cursor.getInt(columnIndex5);
                                wli wli = new wli(string, null, i, i2, -1, null, FileOperationType.MEDIASTORE, i3);
                                u(wli, i4, 0);
                                arrayList.add(wli);
                                columnIndex = columnIndex;
                            }
                            ArrayList c = new uli().c(context, arrayList, z2);
                            ICloudSyncProxyDM c2 = e01.c();
                            if (z3) {
                                str2 = "sync_type_delete_recycle_all";
                            } else {
                                str2 = "sync_type_delete_recycle_photo";
                            }
                            c2.t("sync_recycle", str2);
                            if (z2) {
                                str3 = "recycler_cloud_delete";
                            } else if (z3) {
                                str3 = "recycler_menu_delete_all";
                            } else {
                                str3 = "recycler_menu_delete";
                            }
                            ov7.a(context, str3, c);
                            if (!z2) {
                                if (z3) {
                                    str4 = "op_menu_delete_all";
                                } else {
                                    str4 = "op_menu_delete";
                                }
                                e01.c().H0(str4, c);
                            }
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            yfa.a(cursor);
                            return arrayList2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                kg8.G(3, "RecycleDataManager", "deleteRecycled, cursor is empty, do nothing");
                ArrayList<String> arrayList3 = new ArrayList<>();
                yfa.a(cursor);
                return arrayList3;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        }
    }

    public static ArrayList e(Context context, String str, List list) {
        boolean z;
        StringBuilder D = m65.D("_original_data", list);
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            String B0 = e01.c().B0();
            if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(B0)) {
                z = false;
            } else {
                z = true;
            }
            return d(context, D.toString(), strArr, false, z);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public static boolean f(Context context, boolean z) {
        OplusEnvironment.StorageType storageType;
        if (z) {
            storageType = OplusEnvironment.StorageType.SDCARD_STORAGE;
        } else {
            storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
        }
        StorageLimitHelper.State c = StorageLimitHelper.c(context, storageType);
        if (c == StorageLimitHelper.State.OK || !(context instanceof Activity)) {
            return false;
        }
        k().f9036a.post(new Runnable(context, storageType, c) { // from class: com.oplus.aiunit.vision.pki

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f8541a;
            public final /* synthetic */ OplusEnvironment.StorageType b;
            public final /* synthetic */ StorageLimitHelper.State c;

            {
                this.f8541a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                wcl.c(this.f8541a, this.b, this.c, R$string.base_restore_nospace);
            }
        });
        return true;
    }

    public static String g(String str, ArrayList arrayList) {
        int size = arrayList.size();
        if (size > 100) {
            size = 100;
        }
        StringBuilder sb = new StringBuilder(str.concat(" in ("));
        for (int i = 0; i < size; i++) {
            sb.append(arrayList.remove(0));
            sb.append(",");
        }
        int lastIndexOf = sb.lastIndexOf(",");
        if (lastIndexOf != -1) {
            sb.deleteCharAt(lastIndexOf);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    public static void h(Context context, String str, String[] strArr, ArrayList<Long> arrayList) {
        Closeable closeable;
        Throwable th;
        String sb;
        Cursor cursor;
        Exception e2;
        if (context != null) {
            arrayList.clear();
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = isEmpty;
            if (!isEmpty) {
                String str3 = " AND ";
                str = eq.a(str, str3);
                str2 = str3;
            }
            try {
                StringBuilder b2 = zm7.b(str, "(_id in ( SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)))");
                Pattern pattern = m65.f7057a;
                sb = b2.toString();
                closeable = null;
            } catch (Throwable th2) {
                closeable = str2;
                th = th2;
            }
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"_data", "width", "height", "cshot_id"};
                aVar.h = strArr;
                aVar.g = sb;
                aVar.k = "bucket_id";
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    try {
                        int columnIndex = cursor.getColumnIndex("_data");
                        int columnIndex2 = cursor.getColumnIndex("width");
                        int columnIndex3 = cursor.getColumnIndex("height");
                        int columnIndex4 = cursor.getColumnIndex("cshot_id");
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(columnIndex);
                            int i = cursor.getInt(columnIndex2);
                            int i2 = cursor.getInt(columnIndex3);
                            long j = cursor.getLong(columnIndex4);
                            if (rr2.e(i, i2, j, string)) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        kg8.K("RecycleDataManager", "getCShotFilterList error: " + e2, null);
                        yfa.a(cursor);
                        kg8.e("RecycleDataManager", "getCShotFilterList size: " + arrayList.size() + " filterList: " + arrayList, null);
                    }
                }
            } catch (Exception e4) {
                e2 = e4;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                yfa.a(closeable);
                throw th;
            }
            yfa.a(cursor);
            kg8.e("RecycleDataManager", "getCShotFilterList size: " + arrayList.size() + " filterList: " + arrayList, null);
        }
    }

    public static Cursor i(String str, String[] strArr) {
        String str2 = "((" + m65.w("local_media") + " AND (invalid IN (0,4))) OR invalid = 5)";
        if (!TextUtils.isEmpty(str)) {
            str2 = fq.a(str2, " AND ", str);
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = e;
        aVar.g = str2;
        aVar.h = strArr;
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    public static Cursor j(String str, String[] strArr, int i) {
        String str2;
        try {
            if (i == 1) {
                str2 = str + " AND media_type=1";
            } else if (i == 2) {
                str2 = str + " AND media_type=3";
            } else if (i != 3) {
                str2 = null;
            } else {
                str2 = str + " AND media_type IN (1, 3)";
            }
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = ali.b;
            aVar.g = str2;
            aVar.h = strArr;
            aVar.m = new e93();
            return (Cursor) aVar.b().a();
        } catch (Throwable th) {
            kg8.o("RecycleDataManager", "getDataFromDB: ", th);
            return null;
        }
    }

    public static qki k() {
        if (f == null) {
            synchronized (qki.class) {
                if (f == null) {
                    f = new qki();
                }
            }
        }
        return f;
    }

    @SuppressLint({"DefaultLocale"})
    public static String l(long j, String str) {
        return eq.a(str.substring(0, str.lastIndexOf("/") + 1), String.format(".%s-%d-%s", "trashed", Long.valueOf(j / 1000), com.oplus.gallery.standard_lib.file.utils.a.m(str)));
    }

    public static ArrayList m(Cursor cursor) {
        int i;
        alc a2;
        int i2;
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        String str = "media_type";
        int columnIndex3 = cursor.getColumnIndex(str);
        int columnIndex4 = cursor.getColumnIndex("_data");
        int columnIndex5 = cursor.getColumnIndex("cshot_id");
        int columnIndex6 = cursor.getColumnIndex("date_recycled");
        int columnIndex7 = cursor.getColumnIndex("invalid");
        int columnIndex8 = cursor.getColumnIndex("width");
        int columnIndex9 = cursor.getColumnIndex("height");
        int columnIndex10 = cursor.getColumnIndex("_global_id");
        int columnIndex11 = cursor.getColumnIndex("tagflags");
        while (cursor.moveToNext()) {
            a aVar = new a();
            aVar.c = cursor.getInt(columnIndex2);
            aVar.d = cursor.getInt(columnIndex);
            aVar.b = cursor.getLong(columnIndex5);
            aVar.e = cursor.getString(columnIndex4);
            aVar.g = System.currentTimeMillis();
            aVar.h = cursor.getInt(columnIndex8);
            aVar.i = cursor.getInt(columnIndex9);
            aVar.j = cursor.getString(columnIndex10);
            aVar.k = cursor.getInt(columnIndex11);
            if (cursor.getInt(columnIndex7) == 5) {
                aVar.g = cursor.getLong(columnIndex6);
            }
            ContentValues a3 = ali.a(cursor);
            long j = aVar.g;
            ContentValues contentValues = new ContentValues();
            String asString = a3.getAsString(GalleryOpenProvider.COLUMN_VOLUME_NAME);
            if (TextUtils.isEmpty(asString)) {
                asString = com.oplus.gallery.standard_lib.file.utils.a.q(a3.getAsString("_data"));
            }
            ali.c(GalleryOpenProvider.COLUMN_VOLUME_NAME, asString, contentValues);
            ali.b("is_trashed", 1, contentValues);
            ali.c("operation_time", String.valueOf(j), contentValues);
            ali.c("date_recycled", String.valueOf(j), contentValues);
            int i3 = cursor.getInt(columnIndex3);
            String string = cursor.getString(columnIndex4);
            if (!(i3 == 1 || i3 == 3 || (a2 = blc.a(string)) == null || (i2 = a2.b) == 0)) {
                if (MediaFile.isVideoFileType(i2)) {
                    kg8.e("RecycleDataManager", "checkMediaType, correct to video.", null);
                    i = 3;
                } else if (MediaFile.isImageFileType(i2)) {
                    kg8.e("RecycleDataManager", "checkMediaType, correct to image.", null);
                    i = 1;
                }
                ali.c(str, String.valueOf(i), contentValues);
                aVar.f = i;
                aVar.f9037a = contentValues;
                arrayList.add(aVar);
                arrayList = arrayList;
                str = str;
                columnIndex2 = columnIndex2;
                columnIndex = columnIndex;
                columnIndex5 = columnIndex5;
                columnIndex6 = columnIndex6;
            }
            i = i3;
            ali.c(str, String.valueOf(i), contentValues);
            aVar.f = i;
            aVar.f9037a = contentValues;
            arrayList.add(aVar);
            arrayList = arrayList;
            str = str;
            columnIndex2 = columnIndex2;
            columnIndex = columnIndex;
            columnIndex5 = columnIndex5;
            columnIndex6 = columnIndex6;
        }
        return arrayList;
    }

    public static Cursor n(String str, String[] strArr, String[] strArr2) {
        Cursor cursor;
        kg8.e("RecycleDataManager", "enter getRecycledDataFromDB", null);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = strArr;
            aVar.g = str + " AND (" + m65.A(true) + " or invalid = 5)";
            aVar.h = strArr2;
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Throwable th) {
            jq.a("getRecycledDataFromDB error:", th, "RecycleDataManager", null);
            cursor = null;
        }
        xn.c(currentTimeMillis, new StringBuilder("leave getRecycledDataFromDB cost time = "), "RecycleDataManager", null);
        return cursor;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean o(com.oplus.aiunit.vision.tt7 r3, java.util.ArrayList r4) {
        /*
            java.lang.String r0 = r3.f()
            boolean r4 = r4.contains(r0)
            r0 = 0
            if (r4 != 0) goto L_0x0059
            boolean r4 = r3.e()
            if (r4 != 0) goto L_0x0059
            java.lang.String r3 = r3.f()
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r4 = com.oplus.aiunit.vision.e01.c()
            boolean r4 = r4.m()
            r1 = 1
            if (r4 != 0) goto L_0x0021
            goto L_0x0055
        L_0x0021:
            com.oplus.aiunit.vision.ebi$a r4 = new com.oplus.aiunit.vision.ebi$a
            r4.<init>()
            r4.f6623a = r0
            r4.b = r0
            java.lang.String r2 = "count(*)"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r4.f = r2
            java.lang.String r2 = "_data = ? "
            r4.g = r2
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r4.h = r3
            com.oplus.aiunit.vision.gw4 r3 = new com.oplus.aiunit.vision.gw4
            r3.<init>()
            r4.m = r3
            java.lang.Object r3 = com.oplus.aiunit.vision.qci.a(r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r3 <= 0) goto L_0x0055
            r3 = r1
            goto L_0x0056
        L_0x0055:
            r3 = r0
        L_0x0056:
            if (r3 != 0) goto L_0x0059
            r0 = r1
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qki.o(com.oplus.aiunit.vision.tt7, java.util.ArrayList):boolean");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0029 */
    public static void p(Context context, int i, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            long currentTimeMillis = System.currentTimeMillis();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                aca aca = (aca) ((GalleryApplication) applicationContext).a(aca.class);
                if (aca != null) {
                    try {
                        try {
                            aca.a J0 = aca.J0();
                            aca.a.C0088a X2 = J0.X2(context, arrayList, i);
                            if (X2 == null || X2.f1863a != 1) {
                                kg8.w("RecycleDataManager", 3, "notifyPhotoStatusChanged failed. list.size:" + arrayList.size() + " photoStata:" + i);
                                i = i;
                                if (arrayList.size() == 1) {
                                    J0.q8(context, ((Integer) arrayList.get(0)).intValue(), i);
                                    i = i;
                                }
                            } else {
                                kg8.w("RecycleDataManager", 3, "notifyPhotoStatusChanged success. list.size:" + arrayList.size() + " photoStata:" + i);
                                i = i;
                            }
                        } catch (Exception e2) {
                            String str = "notifyPhotoStatusChanged photoStata:" + (i == 1 ? 1 : 0) + " error";
                            kg8.l("RecycleDataManager", 3, str, e2);
                            i = str;
                        }
                    } finally {
                        yfa.b(aca);
                    }
                } else {
                    return;
                }
            }
            d61.b(currentTimeMillis, new StringBuilder("notifyPhotoStatusChanged cost:"), "RecycleDataManager", 5);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(18:221|4|5|(3:225|7|(30:9|10|237|11|255|12|13|(9:253|16|17|251|18|(4:241|20|21|263)(10:26|27|28|247|29|(1:31)(1:32)|(1:34)(4:35|(2:245|37)|43|(4:45|46|58|264)(16:47|48|229|49|(3:239|51|(2:55|56))|61|(9:66|(7:72|(3:75|(1:77)(1:78)|(3:(1:81)(1:82)|83|265))|86|87|(3:89|233|90)(1:91)|92|(2:94|266)(2:95|262))|73|(0)|86|87|(0)(0)|92|(0)(0))|67|(8:69|72|(0)|86|87|(0)(0)|92|(0)(0))|73|(0)|86|87|(0)(0)|92|(0)(0)))|57|58|264)|96|243|14)|261|117|231|118|119|223|120|(7:122|257|123|124|249|125|126)(1:133)|134|227|135|136|259|168|169|(1:171)(1:(1:173))|(2:175|193)|194|195|(1:197)(1:198)|199|200))|165|235|166|167|259|168|169|(0)(0)|(0)|194|195|(0)(0)|199|200) */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x034f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x0352, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x0353, code lost:
        r11 = r2;
        r2 = r3;
        r3 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x035a, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x0360, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00f6, code lost:
        if (r0.contains(java.lang.Long.valueOf(r10)) != false) goto L_0x010f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x0316 A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0327  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x033a A[Catch: all -> 0x0423, TRY_LEAVE, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:188:0x0371 A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0382  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0395 A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x03b7  */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x03ba  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03db A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:207:0x03ec  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x03ff A[Catch: all -> 0x0423, TryCatch #1 {all -> 0x0423, blocks: (B:169:0x0310, B:171:0x0316, B:173:0x0329, B:175:0x033a, B:186:0x036b, B:188:0x0371, B:190:0x0384, B:192:0x0395, B:193:0x03a9, B:194:0x03b1, B:195:0x03b4, B:204:0x03d5, B:206:0x03db, B:208:0x03ee, B:210:0x03ff, B:211:0x041b, B:212:0x041e, B:215:0x0421), top: B:218:0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01c6 A[Catch: Exception -> 0x019a, all -> 0x0198, TryCatch #33 {Exception -> 0x019a, all -> 0x0198, blocks: (B:51:0x014a, B:55:0x016b, B:63:0x01ae, B:69:0x01ba, B:75:0x01c6, B:81:0x01d1, B:82:0x01db), top: B:239:0x014a }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0204  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x020e A[Catch: Exception -> 0x0234, all -> 0x0232, TryCatch #36 {Exception -> 0x0234, all -> 0x0232, blocks: (B:90:0x0200, B:92:0x0206, B:94:0x020e, B:95:0x0219), top: B:233:0x0200 }] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0219 A[Catch: Exception -> 0x0234, all -> 0x0232, TRY_LEAVE, TryCatch #36 {Exception -> 0x0234, all -> 0x0232, blocks: (B:90:0x0200, B:92:0x0206, B:94:0x020e, B:95:0x0219), top: B:233:0x0200 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList<java.lang.String> q(android.content.Context r29, int r30, java.lang.String r31, java.lang.String[] r32, boolean r33) {
        /*
        // Method dump skipped, instructions count: 1061
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qki.q(android.content.Context, int, java.lang.String, java.lang.String[], boolean):java.util.ArrayList");
    }

    public static ArrayList r(Context context, String str, List list) {
        long clearCallingIdentity;
        int i;
        boolean z;
        try {
            StringBuilder D = m65.D("_original_data", list);
            String[] strArr = new String[list.size()];
            list.toArray(strArr);
            ArrayList<String> arrayList = new ArrayList<>();
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                if (((String) y11.f.d.getValue()).equals(str)) {
                    i = 4;
                } else {
                    i = 3;
                }
                String B0 = e01.c().B0();
                if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase(B0)) {
                    z = false;
                } else {
                    z = true;
                }
                arrayList = q(context, i, D.toString(), strArr, z);
            } catch (Exception e2) {
                kg8.K("RecycleDataManager", "recycleByData, error: " + e2, null);
            }
            return arrayList;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public static HashMap s(Context context, List list) {
        StringBuilder D = m65.D("_original_data", list);
        String[] strArr = new String[list.size()];
        list.toArray(strArr);
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return t(context, D.toString(), strArr, false);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:67:0x01b7 A[Catch: all -> 0x0221, TRY_ENTER, TryCatch #9 {, blocks: (B:4:0x0025, B:6:0x002b, B:38:0x0151, B:43:0x015e, B:44:0x0175, B:46:0x017a, B:47:0x017f, B:48:0x0183, B:61:0x019a, B:67:0x01b7, B:72:0x01c4, B:73:0x01db, B:74:0x01e5, B:65:0x01ab), top: B:94:0x0025 }] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.HashMap t(android.content.Context r33, java.lang.String r34, java.lang.String[] r35, boolean r36) {
        /*
        // Method dump skipped, instructions count: 548
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qki.t(android.content.Context, java.lang.String, java.lang.String[], boolean):java.util.HashMap");
    }

    public static void u(wli wli, int i, int i2) {
        boolean z;
        int i3 = wli.d;
        if (i2 == 5) {
            ContentValues contentValues = wli.f;
            if (contentValues != null) {
                contentValues.put("invalid", (Integer) 4);
            }
            wli.a(FileOperationType.CAMERA);
        } else if (e01.c().A0(i)) {
            wli.a(FileOperationType.NONE);
        } else {
            Pattern pattern = m65.f7057a;
            if (i3 > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                wli.a(FileOperationType.FUSE);
            } else {
                wli.a(FileOperationType.MEDIASTORE);
            }
        }
    }

    public static void v(Context context, ArrayList<String> arrayList) {
        if (!arrayList.isEmpty()) {
            try {
                ArrayList<ContentProviderOperation> arrayList2 = new ArrayList<>();
                Uri contentUri = MediaStore.Files.getContentUri("external");
                ContentValues contentValues = new ContentValues();
                contentValues.put(GalleryOpenProvider.COLUMN_ITEM_MODIFIED, (Integer) 0);
                contentValues.put("media_type", (Integer) 0);
                Iterator<String> it = arrayList.iterator();
                while (it.hasNext()) {
                    ContentProviderOperation.Builder newUpdate = ContentProviderOperation.newUpdate(contentUri);
                    newUpdate.withValues(contentValues);
                    newUpdate.withSelection("_data=?", new String[]{it.next()});
                    arrayList2.add(newUpdate.build());
                }
                kg8.K("RecycleDataManager", "updateFolderMediaType, size: " + arrayList2.size(), null);
                context.getContentResolver().applyBatch("media", arrayList2);
            } catch (Exception e2) {
                kg8.M("RecycleDataManager", e2);
            }
        }
    }

    public static void w(SparseIntArray sparseIntArray) {
        if (sparseIntArray.size() != 0) {
            StringBuilder a2 = wdo.a("bucket_id IN (");
            int i = 0;
            for (int i2 = 0; i2 < sparseIntArray.size(); i2++) {
                i++;
                a2.append(sparseIntArray.valueAt(i2));
                a2.append(",");
            }
            if (i > 0) {
                k35.b(a2, -1);
            }
            a2.append(")");
            String sb = a2.toString();
            HashMap hashMap = new HashMap();
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 16;
                aVar.f = new String[]{"bucket_id", "attribute"};
                aVar.g = sb;
                aVar.m = new e93();
                Cursor cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    int columnIndex = cursor.getColumnIndex("bucket_id");
                    int columnIndex2 = cursor.getColumnIndex("attribute");
                    while (cursor.moveToNext()) {
                        hashMap.put(Integer.valueOf(cursor.getInt(columnIndex)), Integer.valueOf(cursor.getInt(columnIndex2)));
                    }
                }
                if (cursor != null) {
                    cursor.close();
                }
            } catch (Exception e2) {
                r6o.a("updateWhiteList error: ", e2, "RecycleDataManager", null);
            }
            if (hashMap.size() > 0) {
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                for (int i3 = 0; i3 < sparseIntArray.size(); i3++) {
                    int valueAt = sparseIntArray.valueAt(i3);
                    if (hashMap.containsKey(Integer.valueOf(valueAt))) {
                        if (((Integer) hashMap.get(Integer.valueOf(valueAt))).intValue() == 1) {
                            hashSet.add(Integer.valueOf(valueAt));
                        } else if (((Integer) hashMap.get(Integer.valueOf(valueAt))).intValue() == 2) {
                            hashSet2.add(Integer.valueOf(valueAt));
                        }
                    }
                }
                if (!hashSet.isEmpty()) {
                    zb0.q().p(hashSet);
                }
                if (!hashSet2.isEmpty()) {
                    zb0.q().o(hashSet2);
                }
            }
        }
    }
}
