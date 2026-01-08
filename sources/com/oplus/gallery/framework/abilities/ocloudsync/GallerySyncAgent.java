package com.oplus.gallery.framework.abilities.ocloudsync;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cg2;
import com.oplus.aiunit.vision.do1;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e5i;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.gf2;
import com.oplus.aiunit.vision.gfi;
import com.oplus.aiunit.vision.hj8;
import com.oplus.aiunit.vision.hw8;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.js3;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nu7;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.ou7;
import com.oplus.aiunit.vision.pu7;
import com.oplus.aiunit.vision.qj8;
import com.oplus.aiunit.vision.qu7;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.tu3;
import com.oplus.aiunit.vision.ujc;
import com.oplus.aiunit.vision.us5;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.wt3;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.xkc;
import com.oplus.aiunit.vision.xn;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.ykc;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zt8;
import com.oplus.aiunit.vision.zu3;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.metadata.BackupEndErrorDataInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.metadata.BackupPrepareMetaDataErrorInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.metadata.MetadataReportInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes9.dex */
public enum GallerySyncAgent {
    INSTANCE;
    
    private static final String TAG = "GallerySyncAgent";
    private final Context mAppContext;
    private final zu3 mCloudSyncTrigger = new zu3();
    private final hj8 mGalleryFileSyncAgent;
    private final rj8 mGalleryMetadataSyncAgent;

    GallerySyncAgent() {
        Context context = zt4.f13129a;
        this.mAppContext = context;
        this.mGalleryFileSyncAgent = new hj8(context);
        this.mGalleryMetadataSyncAgent = new rj8(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0185  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.aiunit.vision.e5i cleanFileId(@androidx.annotation.NonNull java.util.List<com.oplus.aiunit.vision.ykc> r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 394
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.cleanFileId(java.util.List, boolean):com.oplus.aiunit.vision.e5i");
    }

    @WorkerThread
    public boolean executeCloudSync(String str) {
        int i;
        this.mCloudSyncTrigger.getClass();
        Intrinsics.checkNotNullParameter(str, "syncFrom");
        h.z.getClass();
        h a2 = h.c.a();
        if (Intrinsics.areEqual(str, "sync_type_start_album")) {
            i = 64;
        } else if (Intrinsics.areEqual(str, "sync_type_background_download")) {
            i = 512;
        } else {
            i = 0;
        }
        a2.getClass();
        kg8.c("GallerySyncManager", 3, zt8.INSTANCE);
        a2.l(i);
        return a2.f.b(0).b;
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x02f5  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0314  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x0152 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.cloudkitlib.metadata.DirtyBackupData<com.oplus.aiunit.vision.ykc> getAllDirtyMetadata() {
        /*
        // Method dump skipped, instructions count: 1465
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.getAllDirtyMetadata():com.oplus.cloudkitlib.metadata.DirtyBackupData");
    }

    public int getBackedUpMetadataTotalCount() {
        this.mGalleryMetadataSyncAgent.getClass();
        return ixb.f5668a.a();
    }

    public BackupEndErrorDataInfo getBackupEndErrorDataInfo() {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        BackupEndErrorDataInfo backupEndErrorDataInfo = new BackupEndErrorDataInfo(0, 0, 0, 7, null);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = " SELECT  COUNT(CASE WHEN _global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND _cloud_data_status = 2  THEN 1 END) AS delete_meta_data_count,COUNT(CASE WHEN _global_id IS NOT NULL AND _global_id IS NOT '' AND (_sys_version <= 0 )  THEN 1 END) AS cloud_data_no_sys_version_count,COUNT(CASE WHEN _sys_version > 0 AND (_global_id IS NULL OR _global_id IS '')  THEN 1 END) AS cloud_data_no_global_id_meta_count  FROM local_media";
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("delete_meta_data_count");
                int columnIndex2 = cursor3.getColumnIndex("cloud_data_no_sys_version_count");
                int columnIndex3 = cursor3.getColumnIndex("cloud_data_no_global_id_meta_count");
                if (cursor3.moveToNext()) {
                    backupEndErrorDataInfo.setDeleteMetaDataCount(cursor3.getInt(columnIndex));
                    backupEndErrorDataInfo.setCloudDataNoSysVersionCount(cursor3.getInt(columnIndex2));
                    backupEndErrorDataInfo.setCloudDataNoGlobalIdMetaCount(cursor3.getInt(columnIndex3));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return backupEndErrorDataInfo;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable, kotlin.jvm.internal.DefaultConstructorMarker] */
    public BackupPrepareMetaDataErrorInfo getBackupPrepareMetaDataErrorInfo(long j) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        StringBuilder sb = new StringBuilder(" SELECT COUNT(CASE WHEN ");
        ixb ixb2 = ixb.f5668a;
        sb.append("date_recycled < " + (System.currentTimeMillis() - 3456000000L) + " AND _global_id IS NOT NULL AND _global_id IS NOT '' AND _cloud_data_status = 2 ");
        sb.append(" THEN 1 END) AS expired_cloud_recycle_metadata_count,COUNT(CASE WHEN ");
        sb.append("_global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND _cloud_data_status = 2 AND _operation = 0 AND generation_modified < " + j + ' ');
        sb.append(" THEN 1 END) AS expired_tmp_delete_metadata_count FROM local_media");
        String sb2 = sb.toString();
        th = 0;
        BackupPrepareMetaDataErrorInfo backupPrepareMetaDataErrorInfo = new BackupPrepareMetaDataErrorInfo(0, 0, 3, th);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb2;
        Cursor cursor = (Cursor) cg2.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                int columnIndex = cursor3.getColumnIndex("expired_cloud_recycle_metadata_count");
                int columnIndex2 = cursor3.getColumnIndex("expired_tmp_delete_metadata_count");
                if (cursor3.moveToNext()) {
                    backupPrepareMetaDataErrorInfo.setExpiredCloudRecycleMetaDataCount(cursor3.getInt(columnIndex));
                    backupPrepareMetaDataErrorInfo.setExpiredTmpDeleteMetaDataCount(cursor3.getInt(columnIndex2));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return backupPrepareMetaDataErrorInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0089, code lost:
        if (r6 == false) goto L_0x00a5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<com.oplus.aiunit.vision.us5> getBatchDownloadFiles(com.oplus.gallery.business_lib.cloud.DownloadSpec r17, long r18, int r20) {
        /*
        // Method dump skipped, instructions count: 490
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.getBatchDownloadFiles(com.oplus.gallery.business_lib.cloud.DownloadSpec, long, int):java.util.ArrayList");
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x015c  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0168  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.oplus.aiunit.vision.o6n> getBatchUploadFiles(long r19, int r21) {
        /*
        // Method dump skipped, instructions count: 510
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.getBatchUploadFiles(long, int):java.util.List");
    }

    public List<a> getCloudDataNoGlobalIdMetaList(int i) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        String a2 = bic.a("SELECT * FROM local_media WHERE _sys_version > 0 AND (_global_id IS NULL OR _global_id IS '')  LIMIT ", i);
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = a2;
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(new a(cursor3, false));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public List<a> getCloudDataNoSysVersionMetaList(int i) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        String a2 = bic.a("SELECT * FROM local_media WHERE _global_id IS NOT NULL AND _global_id IS NOT '' AND (_sys_version <= 0 )  LIMIT ", i);
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = a2;
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(new a(cursor3, false));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public List<a> getExpiredCloudRecycleMetaDataList(int i) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        StringBuilder sb = new StringBuilder("SELECT * FROM local_media WHERE ");
        ixb ixb2 = ixb.f5668a;
        sb.append("date_recycled < " + (System.currentTimeMillis() - 3456000000L) + " AND _global_id IS NOT NULL AND _global_id IS NOT '' AND _cloud_data_status = 2 ");
        sb.append(" LIMIT ");
        sb.append(i);
        String sb2 = sb.toString();
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb2;
        Cursor cursor = (Cursor) cg2.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(new a(cursor3, false));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    public List<a> getExpiredTmpDeleteMetaList(int i, long j) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        StringBuilder sb = new StringBuilder("SELECT * FROM local_media WHERE ");
        ixb ixb2 = ixb.f5668a;
        sb.append("_global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND _cloud_data_status = 2 AND _operation = 0 AND generation_modified < " + j + ' ');
        sb.append(" LIMIT ");
        sb.append(i);
        String sb2 = sb.toString();
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = sb2;
        Cursor cursor = (Cursor) cg2.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(new a(cursor3, false));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v2, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, java.lang.String, java.lang.String[]] */
    public MetadataReportInfo getLocalCloudMetaDataReportInfo() {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        MetadataReportInfo metadataReportInfo = new MetadataReportInfo(0, 0, 0, 0, 0, false, 0, 0, 0, 511, null);
        metadataReportInfo.setOpenOptimizeSwitch(au3.d().p());
        th = 0;
        Cursor c = ixb.c((String[]) ixb.b.toArray(new String[0]), th, th, th);
        if (c != null) {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                int columnIndexOrThrow = cursor2.getColumnIndexOrThrow("cloud_data_normal_count");
                int columnIndexOrThrow2 = cursor2.getColumnIndexOrThrow("cloud_data_recycle_count");
                int columnIndexOrThrow3 = cursor2.getColumnIndexOrThrow("local_delete_count");
                int columnIndexOrThrow4 = cursor2.getColumnIndexOrThrow("local_file_data_count");
                int columnIndexOrThrow5 = cursor2.getColumnIndexOrThrow("cloud_file_local_data_count");
                int columnIndexOrThrow6 = cursor2.getColumnIndexOrThrow("not_file_cloud_data_count");
                int columnIndexOrThrow7 = cursor2.getColumnIndexOrThrow("thumbnail_file_cloud_data");
                int columnIndexOrThrow8 = cursor2.getColumnIndexOrThrow("original_file_cloud_data");
                while (cursor2.moveToNext()) {
                    metadataReportInfo.setCloudDataNormalCount(cursor2.getInt(columnIndexOrThrow));
                    metadataReportInfo.setCloudDataRecycleCount(cursor2.getInt(columnIndexOrThrow2));
                    metadataReportInfo.setLocalDeleteCount(cursor2.getInt(columnIndexOrThrow3));
                    metadataReportInfo.setLocalFileDataCount(cursor2.getInt(columnIndexOrThrow4));
                    metadataReportInfo.setCloudFileLocalDataCount(cursor2.getInt(columnIndexOrThrow5));
                    metadataReportInfo.setNotFileCloudDataCount(cursor2.getInt(columnIndexOrThrow6));
                    metadataReportInfo.setThumbnailFileCloudDataCount(cursor2.getInt(columnIndexOrThrow7));
                    metadataReportInfo.setOriginalFileCloudDataCount(cursor2.getInt(columnIndexOrThrow8));
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return metadataReportInfo;
    }

    public List<a> getTmpDeleteMetaList(int i) {
        this.mGalleryMetadataSyncAgent.getClass();
        ixb ixb = ixb.f5668a;
        String a2 = bic.a("SELECT * FROM local_media WHERE  _global_id IS NOT NULL AND _global_id IS NOT '' AND invalid = 1 AND _cloud_data_status = 2  LIMIT ", i);
        ArrayList arrayList = new ArrayList();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = a2;
        Cursor cursor = (Cursor) aVar.a().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    arrayList.add(new a(cursor3, false));
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasDirtyData() {
        /*
            r9 = this;
            com.oplus.aiunit.vision.rj8 r0 = r9.mGalleryMetadataSyncAgent
            r0.getClass()
            java.lang.String r0 = "_id"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.oplus.aiunit.vision.au3 r1 = com.oplus.aiunit.vision.au3.d()
            r1.getClass()
            com.oplus.gallery.framework.abilities.ocloudsync.StatusType r2 = com.oplus.gallery.framework.abilities.ocloudsync.StatusType.PRIVATE_SAFE_CLOUD_SUPPORT
            com.oplus.aiunit.vision.ut3 r1 = r1.e
            int r1 = r1.a(r2)
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x0020
            r1 = r3
            goto L_0x0021
        L_0x0020:
            r1 = r2
        L_0x0021:
            if (r1 != 0) goto L_0x0026
            java.lang.String r1 = "_operation IS NOT 0 AND _operation < 20 AND _file_id IS NOT NULL AND _operation IS NOT 6"
            goto L_0x0028
        L_0x0026:
            java.lang.String r1 = "_operation IS NOT 0 AND _operation < 20 AND _file_id IS NOT NULL"
        L_0x0028:
            java.lang.String r4 = " OR generation_modified >= "
            java.lang.StringBuilder r1 = com.oplus.aiunit.vision.zm7.b(r1, r4)
            android.content.Context r4 = com.oplus.aiunit.vision.zt4.f13129a
            java.lang.String r5 = com.oplus.aiunit.vision.tr3.f10479a
            java.lang.String r6 = "key_last_sync_time"
            r7 = 0
            long r4 = com.oplus.aiunit.vision.r8j.e(r4, r5, r6, r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.vision.hs3 r4 = com.oplus.aiunit.vision.hs3.b()
            java.lang.String r5 = "getDirtyCursor"
            r4.c(r5)
            com.oplus.aiunit.vision.ixb r4 = com.oplus.aiunit.vision.ixb.f5668a
            r5 = 0
            java.lang.String r6 = "_id LIMIT 1"
            android.database.Cursor r0 = r4.c(r0, r1, r5, r6)
            if (r0 == 0) goto L_0x0067
            int r1 = r0.getCount()     // Catch: all -> 0x005d
            if (r1 <= 0) goto L_0x0067
            r1 = r3
            goto L_0x0068
        L_0x005d:
            r9 = move-exception
            r0.close()     // Catch: all -> 0x0062
            goto L_0x0066
        L_0x0062:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x0066:
            throw r9
        L_0x0067:
            r1 = r2
        L_0x0068:
            if (r0 == 0) goto L_0x006d
            r0.close()
        L_0x006d:
            if (r1 != 0) goto L_0x0079
            com.oplus.aiunit.vision.hj8 r9 = r9.mGalleryFileSyncAgent
            android.content.Context r9 = r9.f5103a
            boolean r9 = com.oplus.aiunit.vision.vs3.q()
            if (r9 == 0) goto L_0x007a
        L_0x0079:
            r2 = r3
        L_0x007a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.hasDirtyData():boolean");
    }

    public void onBatchDownloadResults(List<us5> list) {
        this.mGalleryFileSyncAgent.getClass();
        kg8.e("GalleryFileSyncAgent", "[onBatchDownloadResults] count= " + list.size(), null);
        ujc.a a2 = ujc.a();
        synchronized (a2.f10836a) {
            ArrayList<String> arrayList = a2.b;
            MediaStoreScannerHelper.a(arrayList, MediaStoreScannerHelper.ScanScene.SCENE_LOGIN_CLOUD_SYNC);
            arrayList.clear();
            ujc.b = false;
        }
    }

    public void onBatchUploadResults(List<o6n> list) {
        this.mGalleryFileSyncAgent.getClass();
        kg8.d("GalleryFileSyncAgent", "[onBatchUploadResults] count=" + list.size());
    }

    public void onDownloadFailResult(us5 us5, lnl lnl) {
        boolean z;
        int i;
        this.mGalleryFileSyncAgent.getClass();
        a n = ixb.n("_id = " + us5.f);
        if (n == null) {
            kg8.K("GalleryFileSyncAgent", "[onDownloadFailResult] not found image in db.", null);
            return;
        }
        int i2 = lnl.c;
        boolean z2 = true;
        if (i2 == 1 || i2 == 1001 || i2 == 1010) {
            z = true;
        } else {
            z = false;
        }
        String str = us5.b;
        if (!z) {
            i = 0;
        } else if (TextUtils.isEmpty(str) || str.equals(new tt7(str).f())) {
            i = 5;
        } else {
            gf2.a(new StringBuilder("[onDownloadFailResult] invalid file path. itemId = "), us5.f, "GalleryFileSyncAgent", null);
            i = 10000;
        }
        int i3 = lnl.c;
        if (!(i3 == 1003 || i3 == 109 || i3 == 1004)) {
            z2 = false;
        }
        hj8.b(us5, n, i, z2);
        int i4 = us5.f;
        boolean isOrigin = us5.f10956a.isOrigin();
        CopyOnWriteArrayList<nu7> copyOnWriteArrayList = qu7.f9171a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new ou7(i4, 0, isOrigin, null, null), 2, null);
        kg8.o("GalleryFileSyncAgent", "[onDownloadFailResult] notify " + que.b.a(str) + " download state = 0", null);
    }

    public void onDownloadProgress(us5 us5, double d) {
        this.mGalleryFileSyncAgent.getClass();
        if (bi8.o()) {
            kg8.B("GalleryFileSyncAgent", "[onDownloadProgress] file=" + us5 + ", progress=" + d);
        }
        int i = us5.f;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_sync_percent", Double.valueOf(d));
        ixb.f5668a.r(i, contentValues);
        int i2 = (int) (d * 100.0d);
        CopyOnWriteArrayList<nu7> copyOnWriteArrayList = qu7.f9171a;
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new pu7(i, i2, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0336  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x033f  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x034a  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0351  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0354  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0469  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x046f  */
    /* JADX WARNING: Removed duplicated region for block: B:175:0x0483  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x048e  */
    /* JADX WARNING: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDownloadSuccessResult(com.oplus.aiunit.vision.us5 r27) {
        /*
        // Method dump skipped, instructions count: 1217
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.onDownloadSuccessResult(com.oplus.aiunit.vision.us5):void");
    }

    public void onLogin() {
        boolean g = au3.d().g(false, false);
        nl.f("[onLogin] syncEnabled:", g, TAG, null);
        if (g) {
            js3.c(this.mAppContext).getClass();
            js3.a();
            ujc.b = true;
        }
        au3 d = au3.d();
        d.getClass();
        d.h.post(new wt3(d, false));
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        do1.b("2006014013", tu3.INSTANCE);
    }

    public void onLogout(boolean z) {
        kg8.e(TAG, "[onLogout] clearData:" + z, null);
        au3 d = au3.d();
        d.getClass();
        d.h.post(new wt3(d, z));
    }

    public void onMetadataBackupEnd() {
        rj8 rj8 = this.mGalleryMetadataSyncAgent;
        rj8.getClass();
        kg8.d("GalleryMetadataSyncAgent", "[onMetaDataBackupEnd]");
        long currentTimeMillis = System.currentTimeMillis();
        r8j.k(rj8.f9505a, tr3.f10479a, "key_meta_data_backup_anchor", currentTimeMillis);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public e5i onMetadataBackupProcess(List<ykc> list, boolean z) {
        int i;
        String str;
        List<ykc> list2;
        long j;
        Throwable th;
        String str2;
        String sysRecordId;
        long sysVersion;
        int sysStatus;
        long j2;
        int i2;
        int i3;
        String str3;
        String str4;
        String str5;
        String operatorType;
        char c;
        rj8 rj8;
        long j3;
        int i4;
        e5i e5i;
        int i5;
        HashMap hashMap;
        String str6;
        int i6;
        List<ykc> list3 = list;
        rj8 rj82 = this.mGalleryMetadataSyncAgent;
        rj82.getClass();
        boolean z2 = false;
        String str7 = "GalleryMetadataSyncAgent";
        if (!e01.h().k()) {
            kg8.e(str7, "[onMetadataBackupProcess] recycle upgrade not end.", null);
            return new e5i(false, 0);
        }
        if (z) {
            i = 3;
        } else {
            i = 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap2 = new HashMap();
        try {
            int i7 = 0;
            int i8 = 0;
            for (ykc ykc : list) {
                try {
                    sysRecordId = ykc.getSysRecordId();
                    sysVersion = ykc.getSysVersion();
                    sysStatus = ykc.getSysStatus();
                    xkc xkc = (xkc) ykc.f11770a;
                    if (xkc != null) {
                        i3 = i7;
                        try {
                            Integer num = ykc.b;
                            if (num == null) {
                                str4 = "";
                            } else {
                                str4 = num.toString();
                            }
                            String b = xkc.b();
                            str5 = xkc.d();
                            i2 = i8;
                            str3 = b;
                        } catch (Throwable th2) {
                            th = th2;
                            j2 = currentTimeMillis;
                            list2 = list;
                            str = str7;
                            j = j2;
                            StringBuilder sb = new StringBuilder("[onMetadataBackupProcess] size:");
                            nd5.a(list2, sb, ", cost time:");
                            kg8 kg8 = kg8.f6299a;
                            xn.c(j, sb, str, null);
                            throw th;
                        }
                    } else {
                        i3 = i7;
                        i2 = i8;
                        str3 = null;
                        str4 = null;
                        str5 = null;
                    }
                    operatorType = ykc.getOperatorType();
                    if (bi8.o()) {
                        j2 = currentTimeMillis;
                        try {
                            kg8.e(str7, "[onMetadataBackupProcess] itemId=" + str4 + ", fileId=" + str3 + ", globalId=" + sysRecordId + ", sysRecordId=" + ykc.getSysRecordId() + ", sysVersion=" + sysVersion + ", uniqueId=" + ykc.getSysUniqueId() + ", operatorType=" + operatorType + ", targetOperation=" + i, null);
                        } catch (Throwable th3) {
                            th = th3;
                            list2 = list;
                            str = str7;
                            j = j2;
                            StringBuilder sb = new StringBuilder("[onMetadataBackupProcess] size:");
                            nd5.a(list2, sb, ", cost time:");
                            kg8 kg8 = kg8.f6299a;
                            xn.c(j, sb, str, null);
                            throw th;
                        }
                    } else {
                        j2 = currentTimeMillis;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str2 = str7;
                    j = currentTimeMillis;
                }
                try {
                    switch (operatorType.hashCode()) {
                        case -1708141616:
                            if (operatorType.equals("recycleAndReplace")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1352294148:
                            if (operatorType.equals(Action.LIFE_CIRCLE_VALUE_CREATE)) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1068795718:
                            if (operatorType.equals("modify")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -372993320:
                            if (operatorType.equals("createAndRecycle")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 587196648:
                            if (operatorType.equals("deleteAndReplace")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1094496948:
                            if (operatorType.equals("replace")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1482649834:
                            if (operatorType.equals("resumeAndReplace")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    switch (c) {
                        case 0:
                        case 1:
                            j3 = sysVersion;
                            str6 = sysRecordId;
                            str2 = str7;
                            j = j2;
                            i4 = i3;
                            rj8 = rj82;
                            i6 = i2;
                            i5 = i;
                            hashMap = hashMap2;
                            try {
                                e5i = rj8.a(i, sysStatus, j3, str6, str4);
                                break;
                            } catch (Throwable th5) {
                                th = th5;
                                list2 = list;
                                str = str2;
                                StringBuilder sb = new StringBuilder("[onMetadataBackupProcess] size:");
                                nd5.a(list2, sb, ", cost time:");
                                kg8 kg8 = kg8.f6299a;
                                xn.c(j, sb, str, null);
                                throw th;
                            }
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            j3 = sysVersion;
                            rj8 = rj82;
                            str2 = str7;
                            i6 = i2;
                            i4 = i3;
                            try {
                                e5i = rj82.c(i, sysStatus, j3, sysRecordId, str4);
                                str6 = sysRecordId;
                                ykc = ykc;
                                i5 = i;
                                hashMap = hashMap2;
                                j = j2;
                                break;
                            } catch (Throwable th6) {
                                th = th6;
                                list2 = list;
                                j = j2;
                                str = str2;
                                StringBuilder sb = new StringBuilder("[onMetadataBackupProcess] size:");
                                nd5.a(list2, sb, ", cost time:");
                                kg8 kg8 = kg8.f6299a;
                                xn.c(j, sb, str, null);
                                throw th;
                            }
                        case 6:
                            e5i = rj8.b(sysRecordId, str4, str3, str5);
                            j3 = sysVersion;
                            str6 = sysRecordId;
                            str2 = str7;
                            i5 = i;
                            hashMap = hashMap2;
                            j = j2;
                            i4 = i3;
                            rj8 = rj82;
                            i6 = i2;
                            break;
                        default:
                            j3 = sysVersion;
                            str6 = sysRecordId;
                            str2 = str7;
                            i5 = i;
                            hashMap = hashMap2;
                            j = j2;
                            rj8 = rj82;
                            i6 = i2;
                            i4 = i3 | 64;
                            e5i = null;
                            break;
                    }
                    if (e5i != null) {
                        if (e5i.f3550a) {
                            i6++;
                        }
                        i4 |= e5i.b;
                    }
                    if (e5i != null && !e5i.f3550a) {
                        CloudSyncTrackHelper.m(operatorType, i4, ykc, hashMap);
                    }
                    CloudSyncTrackHelper.o(0, Long.valueOf(j3), str6);
                    list3 = list;
                    i8 = i6;
                    currentTimeMillis = j;
                    z2 = false;
                    hashMap2 = hashMap;
                    i = i5;
                    i7 = i4;
                    str7 = str2;
                    rj82 = rj8;
                } catch (Throwable th7) {
                    th = th7;
                    str2 = str7;
                    j = j2;
                    list2 = list;
                    str = str2;
                    StringBuilder sb = new StringBuilder("[onMetadataBackupProcess] size:");
                    nd5.a(list2, sb, ", cost time:");
                    kg8 kg8 = kg8.f6299a;
                    xn.c(j, sb, str, null);
                    throw th;
                }
            }
            str2 = str7;
            j = currentTimeMillis;
            CloudSyncTrackHelper.r(hashMap2);
            StringBuilder sb2 = new StringBuilder("[onMetadataBackupProcess] size:");
            nd5.a(list, sb2, ", cost time:");
            kg8 kg82 = kg8.f6299a;
            sb2.append(System.currentTimeMillis() - j);
            kg8.e(str2, sb2.toString(), null);
            if (i8 == list.size()) {
                z2 = true;
            }
            return new e5i(z2, i7);
        } catch (Throwable th8) {
            th = th8;
            list2 = list3;
            str = str7;
            j = currentTimeMillis;
        }
    }

    public void onMetadataBackupStart() {
        this.mGalleryMetadataSyncAgent.getClass();
        kg8.d("GalleryMetadataSyncAgent", "[onMetaDataBackupStart]");
    }

    public boolean onMetadataRecoveryEnd() {
        rj8 rj8 = this.mGalleryMetadataSyncAgent;
        kg8.e("GalleryMetadataSyncAgent", "[onMetaDataRecoveryEnd] mIsDirty = " + rj8.c, null);
        long currentTimeMillis = System.currentTimeMillis();
        String str = tr3.f10479a;
        Context context = rj8.f9505a;
        r8j.k(context, str, "key_meta_data_recovery_anchor", currentTimeMillis);
        if (rj8.c) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ixb.h() > 1000) {
                kg8.b("CloudStatusPref", 3, "setHaveBulkFileNeedToDownload, haveBulkFileNeedToDownload = true");
                tr3.d(context, "have_bulk_cloud_files_need_to_download", true);
            }
            rj8.c = false;
            hw8.d(context);
        }
        kg8.e("GalleryMetadataSyncAgent", "[onMetaDataRecoveryEnd] end", null);
        return true;
    }

    public void onMetadataRecoveryProcess(List<ykc> list) {
        rj8 rj8 = this.mGalleryMetadataSyncAgent;
        rj8.getClass();
        new qj8(rj8, list).a();
    }

    public void onMetadataRecoveryStart() {
        this.mGalleryMetadataSyncAgent.getClass();
        kg8.d("GalleryMetadataSyncAgent", "[onMetaDataRecoveryStart]");
    }

    public void onUploadFailResult(o6n o6n, lnl lnl) {
        boolean z;
        this.mGalleryFileSyncAgent.getClass();
        a n = ixb.n("_id = " + o6n.f7912a.D);
        if (n == null) {
            kg8.K("GalleryFileSyncAgent", "[onUploadFailResult] not found image in db.", null);
            return;
        }
        ContentValues contentValues = new ContentValues();
        int i = lnl.c;
        boolean z2 = true;
        if (i == 1 || i == 1001 || i == 1010) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            contentValues.put("_file_sync_count", Integer.valueOf(w90.h(n.K, 5, n.L)));
            contentValues.put("_file_sync_time", Long.valueOf(System.currentTimeMillis()));
        } else {
            if (!(i == 1003 || i == 109 || i == 1004)) {
                z2 = false;
            }
            if (z2) {
                int i2 = n.K;
                if (i2 > 0) {
                    i2--;
                }
                contentValues.put("_file_sync_count", Integer.valueOf(i2));
            }
        }
        contentValues.put("_sync_percent", (Integer) 0);
        contentValues.put("_file_upload_status", (Integer) 0);
        contentValues.put("_file_download_status", (Integer) 2);
        contentValues.putNull("_file_id");
        contentValues.putNull("_file_check_payload");
        ixb.f5668a.r(o6n.f7912a.D, contentValues);
    }

    public void onUploadProgress(o6n o6n, double d) {
        this.mGalleryFileSyncAgent.getClass();
        if (bi8.o()) {
            kg8.B("GalleryFileSyncAgent", "[onUploadProgress] progress=" + d);
        }
        int i = o6n.f7912a.D;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_sync_percent", Double.valueOf(d));
        ixb.f5668a.r(i, contentValues);
    }

    public void onUploadSuccessResult(o6n o6n) {
        hj8 hj8 = this.mGalleryFileSyncAgent;
        hj8.getClass();
        kg8.d("GalleryFileSyncAgent", "onUploadSuccessResult");
        if (!tr3.c(hj8.f5103a)) {
            kg8.d("GalleryFileSyncAgent", "[onUploadSuccessResult] anchor is null.");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_file_download_status", (Integer) 2);
        contentValues.put("_file_upload_status", (Integer) 2);
        contentValues.put("_file_sync_count", (Integer) 0);
        contentValues.put("_file_sync_time", Long.valueOf(currentTimeMillis));
        contentValues.put("_file_id", o6n.f7912a.k);
        a aVar = o6n.f7912a;
        contentValues.put("_file_check_payload", aVar.Q);
        contentValues.put("local_file_status", (Integer) 8);
        ixb.f5668a.r(aVar.D, contentValues);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0037 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0009, B:6:0x0021, B:7:0x0027, B:9:0x002d, B:14:0x0039, B:16:0x004b, B:15:0x0042), top: B:22:0x0009 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean prepareBackupData(android.content.Context r7, boolean r8, kotlin.jvm.functions.Function0<java.lang.Boolean> r9) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.rj8 r6 = r6.mGalleryMetadataSyncAgent
            com.oplus.aiunit.vision.d0d r6 = r6.b
            java.lang.String r0 = "[metaDataBackup] cloud sync cost time "
            java.lang.String r1 = "[metaDataBackup] cloud sync cost time "
            monitor-enter(r6)
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)     // Catch: all -> 0x0082
            java.lang.String r2 = "allowContinue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r2)     // Catch: all -> 0x0082
            com.oplus.aiunit.vision.au3 r2 = com.oplus.aiunit.vision.au3.d()     // Catch: all -> 0x0082
            r3 = 0
            boolean r2 = r2.g(r3, r3)     // Catch: all -> 0x0082
            java.lang.String r4 = "MetadataSyncProcessor"
            r5 = 0
            if (r2 != 0) goto L_0x0027
            java.lang.String r2 = "allowMetaDataBackup, rejected due to [isAlbumSyncEnable] is false."
            com.oplus.aiunit.vision.kg8.e(r4, r2, r5)     // Catch: all -> 0x0082
            goto L_0x0032
        L_0x0027:
            boolean r2 = com.oplus.aiunit.vision.tr3.c(r7)     // Catch: all -> 0x0082
            if (r2 != 0) goto L_0x0034
            java.lang.String r2 = "allowMetaDataBackup, rejected due to no anchor."
            com.oplus.aiunit.vision.kg8.e(r4, r2, r5)     // Catch: all -> 0x0082
        L_0x0032:
            r2 = r3
            goto L_0x0035
        L_0x0034:
            r2 = 1
        L_0x0035:
            if (r2 != 0) goto L_0x0039
            monitor-exit(r6)
            goto L_0x0066
        L_0x0039:
            long r2 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0082
            com.oplus.aiunit.vision.p0d r4 = com.oplus.aiunit.vision.p0d.c     // Catch: all -> 0x0082
            r4.a(r7)     // Catch: all -> 0x0082
            com.oplus.aiunit.vision.aaj.a()     // Catch: all -> 0x0067
            com.oplus.aiunit.vision.azc r4 = r6.b     // Catch: all -> 0x0067
            boolean r7 = r4.c(r7, r8, r9)     // Catch: all -> 0x0067
            com.oplus.aiunit.vision.aaj.d()     // Catch: all -> 0x0082
            java.lang.String r8 = "MetadataSyncProcessor"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: all -> 0x0082
            r9.<init>(r0)     // Catch: all -> 0x0082
            long r0 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0082
            long r0 = r0 - r2
            r9.append(r0)     // Catch: all -> 0x0082
            java.lang.String r9 = r9.toString()     // Catch: all -> 0x0082
            com.oplus.aiunit.vision.kg8.e(r8, r9, r5)     // Catch: all -> 0x0082
            monitor-exit(r6)
            r3 = r7
        L_0x0066:
            return r3
        L_0x0067:
            r7 = move-exception
            com.oplus.aiunit.vision.aaj.d()     // Catch: all -> 0x0082
            java.lang.String r8 = "MetadataSyncProcessor"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: all -> 0x0082
            r9.<init>(r1)     // Catch: all -> 0x0082
            long r0 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x0082
            long r0 = r0 - r2
            r9.append(r0)     // Catch: all -> 0x0082
            java.lang.String r9 = r9.toString()     // Catch: all -> 0x0082
            com.oplus.aiunit.vision.kg8.e(r8, r9, r5)     // Catch: all -> 0x0082
            throw r7     // Catch: all -> 0x0082
        L_0x0082:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent.prepareBackupData(android.content.Context, boolean, kotlin.jvm.functions.Function0):boolean");
    }

    public void triggerMetaDataBackup(String str, String str2) {
        long j;
        zu3 zu3 = this.mCloudSyncTrigger;
        zu3.getClass();
        Intrinsics.checkNotNullParameter(str, "syncMode");
        Intrinsics.checkNotNullParameter(str2, "syncFrom");
        boolean g = au3.d().g(false, false);
        k3c.a(xdo.a("[notifySync] syncMode=", str, ", syncFrom=", str2, " isSwitchOn="), g, "CloudSyncTrigger", null);
        if (g) {
            if (Intrinsics.areEqual("sync_recycle", str)) {
                j = SDKConfig.CWR_TIME;
            } else {
                j = 1000;
            }
            ((zu3.b) zu3.f13139a.getValue()).a(j, str, str2);
        }
    }

    public void updateDownloadingState(boolean z) {
        hj8 hj8 = this.mGalleryFileSyncAgent;
        hj8.getClass();
        if (au3.d().o != z) {
            au3.d().o = z;
            if (z) {
                hj8.c = SystemClock.elapsedRealtime();
            } else if (hj8.c > 0) {
                hj8.c = 0;
            }
        }
    }

    public void updateUploadingState(boolean z) {
        hj8 hj8 = this.mGalleryFileSyncAgent;
        hj8.getClass();
        if (au3.d().n != z) {
            au3.d().n = z;
            if (z) {
                hj8.b = SystemClock.elapsedRealtime();
            } else if (hj8.b > 0) {
                hj8.b = 0;
            }
        }
    }
}
