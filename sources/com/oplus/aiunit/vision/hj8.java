package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: GalleryFileSyncAgent.java */
/* loaded from: classes9.dex */
public final class hj8 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5103a;
    public long b = 0;
    public long c = 0;

    /* compiled from: GalleryFileSyncAgent.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f5104a;
        public final Uri b;

        public a(boolean z, Uri uri) {
            this.f5104a = z;
            this.b = uri;
        }
    }

    public hj8(Context context) {
        this.f5103a = context.getApplicationContext();
    }

    public static void a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_sync_percent", (Integer) 1);
        contentValues.put("_file_sync_count", Integer.valueOf(w90.h(aVar.K, 1, aVar.L)));
        contentValues.put("_file_sync_time", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("_file_download_status", (Integer) 2);
        contentValues.put("_file_upload_status", (Integer) 2);
        boolean z = false;
        contentValues.put("_operation", (Integer) 0);
        if (new tt7(aVar.F).t() == aVar.i()) {
            z = true;
        }
        if (z) {
            contentValues.put("local_file_status", (Integer) 8);
            d(aVar.F, aVar);
        } else {
            contentValues.put("local_file_status", (Integer) 4);
            e(aVar, aVar.F, true);
        }
        ixb.f5668a.r(aVar.D, contentValues);
    }

    public static void b(us5 us5, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, int i, boolean z) {
        ContentValues contentValues = new ContentValues();
        int i2 = aVar.K;
        long j = aVar.L;
        if (i > 0) {
            contentValues.put("_file_sync_count", Integer.valueOf(w90.h(i2, i, j)));
            contentValues.put("_file_sync_time", Long.valueOf(System.currentTimeMillis()));
        } else if (z) {
            if (i2 > 0) {
                i2--;
            }
            contentValues.put("_file_sync_count", Integer.valueOf(i2));
        }
        contentValues.put("_latest_file_usage_time", Long.valueOf(System.currentTimeMillis()));
        int i3 = 0;
        contentValues.put("_sync_percent", (Integer) 0);
        if (aVar.S != 1) {
            i3 = 2;
        }
        contentValues.put("_file_download_status", Integer.valueOf(i3));
        contentValues.put("_file_upload_status", (Integer) 2);
        ixb.f5668a.r(us5.f, contentValues);
    }

    public static void c(us5 us5, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, boolean z, bw7 bw7) {
        Object[] objArr;
        Object[] objArr2;
        if (bi8.o()) {
            kg8.e("GalleryFileSyncAgent", "[updateDbWhenDownloadSuccess] spec=" + us5.f10956a + " filePath =  " + aVar.F, null);
            StringBuilder sb = new StringBuilder("[updateDbWhenDownloadSuccess] size= ");
            cu5 cu5 = us5.h;
            sb.append(cu5.c);
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            sb.append(aVar.i());
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            sb.append(aVar.x);
            kg8.e("GalleryFileSyncAgent", sb.toString(), null);
            kg8.e("GalleryFileSyncAgent", "[updateDbWhenDownloadSuccess] width= " + cu5.f2991a + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + aVar.j() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + aVar.A, null);
            StringBuilder sb2 = new StringBuilder("[updateDbWhenDownloadSuccess] height= ");
            sb2.append(cu5.b);
            sb2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            sb2.append(aVar.g());
            sb2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            d3c.a(sb2, aVar.n, "GalleryFileSyncAgent", null);
        }
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        if (bw7 != null) {
            contentValues = nf3.c(bw7, aVar.q());
        }
        contentValues.put("_file_download_status", (Integer) 2);
        contentValues.put("_file_upload_status", (Integer) 2);
        contentValues.put("_file_sync_count", (Integer) 0);
        contentValues.put("_file_sync_time", Long.valueOf(currentTimeMillis));
        contentValues.put("_latest_file_usage_time", Long.valueOf(currentTimeMillis));
        contentValues.put("_sync_percent", (Integer) 0);
        boolean z2 = true;
        if (z) {
            if (!gzc.j(aVar.F, aVar)) {
                kg8.K("GalleryFileSyncAgent", "updateUploadDataIfNeed, not match, imageFile = " + aVar, null);
                aVar.H = 3;
                tt7 tt7 = new tt7(aVar.F);
                aVar.x = tt7.t();
                aVar.f = tt7.r();
                BitmapFactory.Options j = w85.j(aVar.F);
                aVar.A = j.outWidth;
                aVar.n = j.outHeight;
                aVar.a();
                aVar.d(true);
                aVar.p = nvk.b(aVar) ? 1 : 0;
                ixb.f5668a.r(aVar.D, aVar.v(true));
                objArr = 1;
            } else {
                objArr = null;
            }
            if (objArr != null) {
                contentValues.put("_operation", (Integer) 3);
            }
            contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(aVar.i()));
            contentValues.put("width", Integer.valueOf(aVar.j()));
            contentValues.put("height", Integer.valueOf(aVar.g()));
            contentValues.put("local_file_status", (Integer) 8);
            long m = aVar.m();
            if ((NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS & m) == 0 && (m & 8192) == 0) {
                objArr2 = null;
            } else {
                objArr2 = 1;
            }
            if (objArr2 != null) {
                contentValues.put("sync_status", (Integer) 1);
            }
        } else {
            tt7 tt72 = new tt7(aVar.F);
            if (tt72.e()) {
                contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt72.t()));
            } else {
                contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(us5.h.c));
            }
            contentValues.put("width", Integer.valueOf(us5.h.f2991a));
            contentValues.put("height", Integer.valueOf(us5.h.b));
            contentValues.put("local_file_status", Integer.valueOf(us5.f10956a.getLocalFileStatus()));
        }
        if (aVar.H < 20) {
            z2 = false;
        }
        if (z2) {
            contentValues.put("_operation", (Integer) 0);
        }
        ixb.f5668a.r(us5.f, contentValues);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(java.lang.String r5, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r6) {
        /*
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.ImageFileMetaData r0 = r6.l()
            if (r0 == 0) goto L_0x000b
            int r0 = r0.getMOrientation()
            goto L_0x000d
        L_0x000b:
            int r0 = r6.v
        L_0x000d:
            boolean r1 = r6.o
            if (r1 == 0) goto L_0x009f
            java.util.regex.Pattern r1 = com.oplus.gallery.foundation.exif.raw.b.f13975a
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r2 = "ExifUtils"
            if (r1 == 0) goto L_0x0023
            r1 = 0
            java.lang.String r3 = "writeExifOrientation, path is null"
            com.oplus.aiunit.vision.kg8.K(r2, r3, r1)
            goto L_0x0061
        L_0x0023:
            com.oplus.aiunit.vision.ahe r1 = new com.oplus.aiunit.vision.ahe
            r1.<init>()
            int r3 = com.oplus.aiunit.vision.ahe.l
            short r4 = com.oplus.aiunit.vision.ahe.h(r0)
            java.lang.Short r4 = java.lang.Short.valueOf(r4)
            com.oplus.aiunit.vision.ehe r3 = r1.a(r3, r4)
            if (r3 == 0) goto L_0x0061
            com.oplus.aiunit.vision.zge r4 = r1.f1933a
            r4.a(r3)
            r1.e(r5)     // Catch: FileNotFoundException -> 0x005a, IOException -> 0x004e, Exception -> 0x0042
            r1 = 1
            goto L_0x0062
        L_0x0042:
            r1 = move-exception
            java.lang.String r3 = "writeExifOrientation, err cannot set exif "
            com.oplus.aiunit.vision.kg8.o(r2, r3, r1)
            boolean r1 = com.oplus.gallery.foundation.exif.raw.b.x(r0, r5)
            goto L_0x0062
        L_0x004e:
            r1 = move-exception
            java.lang.String r3 = "writeExifOrientation, IOException cannot set exif "
            com.oplus.aiunit.vision.kg8.o(r2, r3, r1)
            boolean r1 = com.oplus.gallery.foundation.exif.raw.b.x(r0, r5)
            goto L_0x0062
        L_0x005a:
            r1 = move-exception
            java.lang.String r3 = "writeExifOrientation, cannot find file to set exif "
            com.oplus.aiunit.vision.kg8.o(r2, r3, r1)
        L_0x0061:
            r1 = 0
        L_0x0062:
            if (r1 == 0) goto L_0x009f
            com.oplus.aiunit.vision.tt7 r1 = new com.oplus.aiunit.vision.tt7
            r1.<init>(r5)
            android.content.ContentValues r5 = new android.content.ContentValues
            r5.<init>()
            com.oplus.aiunit.vision.ut7 r2 = com.oplus.aiunit.vision.ut7.j()
            boolean r3 = r6.p()
            r2.getClass()
            java.lang.String r2 = com.oplus.aiunit.vision.ut7.k(r3, r1)
            java.lang.String r3 = "_md5"
            r5.put(r3, r2)
            long r1 = r1.t()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r2 = "_size"
            r5.put(r2, r1)
            java.lang.String r1 = "orientation"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.put(r1, r0)
            com.oplus.aiunit.vision.ixb r0 = com.oplus.aiunit.vision.ixb.f5668a
            int r6 = r6.D
            r0.r(r6, r5)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hj8.d(java.lang.String, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r12, java.lang.String r13, boolean r14) {
        /*
        // Method dump skipped, instructions count: 248
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hj8.e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a, java.lang.String, boolean):boolean");
    }
}
