package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.e5i;
import com.oplus.aiunit.vision.ixb;
import com.oplus.aiunit.vision.js3;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.n05;
import com.oplus.aiunit.vision.nll;
import com.oplus.aiunit.vision.o05;
import com.oplus.aiunit.vision.o6n;
import com.oplus.aiunit.vision.qll;
import com.oplus.aiunit.vision.qt3;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.s54;
import com.oplus.aiunit.vision.sum;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.tt8;
import com.oplus.aiunit.vision.ut1;
import com.oplus.aiunit.vision.wn;
import com.oplus.aiunit.vision.yla;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import com.oplus.cloudkitlib.metadata.c;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomAlbumFlow.kt */
/* loaded from: classes9.dex */
public final class d extends c<o05> {
    public final CloudDataType i;
    public final EnvConfig k;
    public final String l;
    public final String g = "albumDirInfo";
    public final String h = "albumDirInfo";
    public final LinkedHashMap j = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, h.k kVar, h.HandlerC0805h hVar) {
        super(context, kVar, hVar);
        EnvConfig envConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "syncAllow");
        Intrinsics.checkNotNullParameter(hVar, "metaDataSyncHandler");
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "PRIVATE");
        this.i = cloudDataType;
        h.z.getClass();
        if (h.B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        this.k = envConfig;
        this.l = "CustomAlbumFlow";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.o05>] */
    @Override // com.oplus.cloudkitlib.metadata.c
    public final e5i B(List<? extends o05> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "metadataList");
        tt8.d().getClass();
        Iterator<? extends o05> it = list.iterator();
        int i = 0;
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            String num = ((o05) it.next()).c.toString();
            ContentValues contentValues = new ContentValues();
            contentValues.putNull("_global_id");
            contentValues.put("_operation", (Integer) 1);
            contentValues.putNull("_sys_version");
            int o = qt3.o(contentValues, "_id=?", new String[]{num});
            i += o;
            if (bi8.o()) {
                sum.a("resetMetadata, updateCount is ", o, "GallerySyncAlbumAgent", null);
            }
        }
        if (i != list.size()) {
            z = false;
        }
        e5i e5i = new e5i(z, 0);
        Intrinsics.checkNotNullExpressionValue(e5i, "resetMetadata(...)");
        return e5i;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.o05>] */
    @Override // com.oplus.cloudkitlib.metadata.c
    public final e5i C(List<? extends o05> list) {
        Intrinsics.checkNotNullParameter(list, "metadataList");
        tt8.d().getClass();
        e5i f = tt8.f(list, true);
        Intrinsics.checkNotNullExpressionValue(f, "processBackupResultFromServer(...)");
        return f;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void a(List<o05> list, boolean z, long j, long j2) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "successList");
        StringBuilder sb = new StringBuilder("onMetaDataRecoverySuccess, listSize=");
        sb.append(list.size());
        sb.append(", hasMoreData=");
        sb.append(z);
        sb.append(", totalCount=");
        sb.append(j);
        kg8.e(this.l, lp6.b(sb, ", remainCount=", j2), null);
        tt8 d = tt8.d();
        d.f10517a.c("processRecoveryDataFromServer");
        HashMap hashMap = new HashMap();
        try {
            if (list.size() > 0) {
                kg8.e("GallerySyncAlbumAgent", "processRecoveryDataFromServer, packetArray size=" + list.size(), null);
                tt8.b(list, hashMap);
                if (hashMap.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList(hashMap.values());
                    nll.j(arrayList2, arrayList);
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        z2 = false;
                        if (!it.hasNext()) {
                            z3 = false;
                            break;
                        }
                        o05 o05 = (o05) it.next();
                        if (o05 != null) {
                            n05 n05 = (n05) o05.f11770a;
                            String d2 = n05.d();
                            int intValue = n05.g().intValue();
                            if (!(d2 == null || d2.equals("sync_all_album_0100") || intValue == 1)) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    d.a(z3);
                    if (arrayList.size() > 0) {
                        if (bi8.o()) {
                            kg8.F("GallerySyncAlbumAgent", "processRecoveryDataFromServer, backupOrRecoveryGallery");
                        }
                        if (!z) {
                            new qll();
                            if (list.size() > 1) {
                                z2 = true;
                            }
                            qll.d(z2);
                        }
                    }
                }
            } else {
                kg8.K("GallerySyncAlbumAgent", "processRecoveryDataFromServer, packetArray is null", null);
            }
        } catch (Exception e) {
            mq1.b("processRecoveryDataFromServer, error=", e, "GallerySyncAlbumAgent", null);
        }
        boolean z4 = anl.f2006a;
        anl.e(list.size(), "carc");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void b() {
        anl.i("abcst");
        tt8 d = tt8.d();
        d.getClass();
        kg8.e("GallerySyncAlbumAgent", "onMetaDataBackupStart", null);
        if (!AccountManager.f14172a.e()) {
            kg8.o("GallerySyncAlbumAgent", "onMetaDataBackupStart log out.", null);
        } else {
            d.c = false;
        }
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void c(List<o05> list) {
        Intrinsics.checkNotNullParameter(list, "successList");
        kg8.e(this.l, dic.a(list, new StringBuilder("onMetaDataBatchBackupServerResult ")), null);
        tt8.d().getClass();
        tt8.f(list, false);
        boolean z = anl.f2006a;
        anl.e(list.size(), "cabc");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final DirtyBackupData<o05> d() {
        tt8 d = tt8.d();
        d.getClass();
        DirtyBackupData<o05> dirtyBackupData = new DirtyBackupData<>();
        ArrayList arrayList = dirtyBackupData.f13281a;
        ArrayList<o05> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        String[] strArr = {"_id", "_dir_name", "_dir_path", "_dir_type", "_switch_state", "_global_id", "_create_time", "_modify_time", "_dir_file_count", "_dir_content_type", "_meta_data", "_operation", "_dir_display_name", "_sys_version"};
        d.f10517a.c("getDirtyData");
        try {
            Cursor n = qt3.n(strArr, "_operation IS NOT 0 AND _operation < 20", null);
            arrayList2 = d.c(n, arrayList3);
            if (n != null) {
                n.close();
            }
        } catch (Exception e) {
            mq1.b("getDirtyData, found exception: ", e, "GallerySyncAlbumAgent", null);
        }
        arrayList.addAll(arrayList2);
        kg8.e("GallerySyncAlbumAgent", "getAllData, data size=" + arrayList.size(), null);
        Intrinsics.checkNotNullExpressionValue(dirtyBackupData, "getAllData(...)");
        return dirtyBackupData;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void e(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.e(this.l, "onMetaDataRecoveryError " + cloudKitError, null);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, android.net.Uri, java.lang.String, java.lang.String[], java.lang.Integer] */
    @Override // com.oplus.cloudkitlib.metadata.b
    public final void f(lnl lnl) {
        int i;
        GalleryApplication galleryApplication;
        yla yla;
        Intrinsics.checkNotNullParameter(lnl, "result");
        tt8 d = tt8.d();
        d.getClass();
        th = 0;
        kg8.e("GallerySyncAlbumAgent", "onMetaDataRecoveryEnd", th);
        synchronized (nll.class) {
            i = 0;
            String[] g = nll.g(0);
            if (g != null && g.length > 0) {
                nll.f7645a = nll.e(g, 0, nll.a());
            }
            ArrayList arrayList = nll.f7645a;
            if (arrayList != null) {
                arrayList.clear();
            }
        }
        nll.h(true);
        synchronized (nll.class) {
            ArrayList a2 = nll.a();
            String[] g2 = nll.g(10);
            if (g2 == null || g2.length <= 0) {
                g2 = new String[0];
            }
            nll.e(g2, 3, a2);
        }
        synchronized (nll.class) {
            ArrayList a3 = nll.a();
            String[] g3 = nll.g(20);
            if (g3 == null || g3.length <= 0) {
                g3 = new String[0];
            }
            nll.e(g3, 4, a3);
        }
        if (d.c) {
            Context context = js3.c(d.b).f6018a;
            StringBuilder d2 = ut1.d(nll.h(false));
            if (d2.length() != 0) {
                ArrayList o = ixb.o(0, -1, "_file_upload_status = 1 AND _global_id IS NULL AND bucket_id IN " + d2.toString(), th, th);
                kg8.A("CloudSyncFileManager", "cancelCloseDirUploadFiles，closeSyncDirList.size: " + o.size());
                if (o.size() > 0) {
                    if (bi8.n()) {
                        kg8.C("CloudSyncFileManager", th, new s54(o, 1));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = o.iterator();
                    while (it.hasNext()) {
                        a aVar = (a) it.next();
                        if (aVar != null) {
                            arrayList2.add(new o6n(aVar, th));
                            if (arrayList2.size() > 100) {
                                h.z.getClass();
                                h.c.a().e(arrayList2);
                                arrayList2 = new ArrayList();
                            }
                        }
                    }
                    if (arrayList2.size() > 0) {
                        h.z.getClass();
                        h.c.a().e(arrayList2);
                    }
                }
            }
        }
        r8j.k(d.b, tr3.f10479a, "key_meta_dir_data_recovery_anchor", System.currentTimeMillis());
        Context context2 = this.f13282a;
        SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter(context2, "context");
        SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
        if (!CloudSyncTrackHelper.k(context2, "last_time_track_camera_dir_switch_state", 604800000)) {
            kg8.e("CloudSyncTrackHelper", "trackCameraSwitchState, not meet interval", th);
        } else {
            String[] strArr = {"dcim/camera,dcim/*", "dcim/camera"};
            HashMap hashMap = new HashMap();
            try {
                Cursor n = qt3.n(new String[]{"_dir_path", "_switch_state"}, m65.G(2, "_dir_path"), strArr);
                if (n != null && n.getCount() > 0) {
                    int columnIndex = n.getColumnIndex("_dir_path");
                    int columnIndex2 = n.getColumnIndex("_switch_state");
                    while (n.moveToNext()) {
                        hashMap.put(n.getString(columnIndex).toLowerCase(), Integer.valueOf(n.getInt(columnIndex2)));
                    }
                }
                if (n != null) {
                    n.close();
                }
            } catch (Exception e) {
                kg8.K("SyncAlbumConfigUtil", "getSwitchStateByDirPath, failed! error=", e);
            }
            Integer num = (Integer) hashMap.get("dcim/camera,dcim/*");
            Integer num2 = (Integer) hashMap.get("dcim/camera");
            kg8.e("CloudSyncTrackHelper", "trackCameraSwitchState, defaultDirState=" + num + ",customDirState=" + num2, th);
            if (!(num == null && num2 != null && num2.intValue() == 0)) {
                if (num != null && num.intValue() == 1 && num2 != null && num2.intValue() == 0) {
                    i = 1;
                } else if (num != null && num.intValue() == 0 && num2 != null && num2.intValue() == 0) {
                    i = 2;
                } else {
                    i = -1;
                }
            }
            if (i != -1) {
                CloudSyncTrackHelper.t(new CloudSyncTrackHelper.c(th, th, 101, i));
            }
            if (context2 instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) context2;
            } else {
                galleryApplication = th;
            }
            if (!(galleryApplication == null || (yla = (yla) galleryApplication.a(yla.class)) == null)) {
                try {
                    yla.X4(System.currentTimeMillis());
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.ALBUM_RECOVERY, lnl);
        boolean z = anl.f2006a;
        anl.h(lnl.b(), "smar");
        anl.f("arcst");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final wn g(CloudMetaDataRecord cloudMetaDataRecord) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        return new o05(cloudMetaDataRecord);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void h(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.e(this.l, "onMetaDataBackupError " + cloudKitError, null);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final List<o05> i(Map<DirtyBackupData.BackupDataErrorType, ? extends List<o05>> map) {
        Intrinsics.checkNotNullParameter(map, "errorMap");
        return CollectionsKt.emptyList();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void j() {
        String str = this.l;
        kg8.e(str, "onMetaDataRecoveryStart", null);
        anl.i("arcst");
        Context context = this.f13282a;
        if (tr3.a(context, "clear_sys_version_for_config_inconsistent", true)) {
            kg8.e(str, "clearConfigForInconsistent", null);
            n();
            tr3.d(context, "clear_sys_version_for_config_inconsistent", false);
        }
        tt8.d().e();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void k(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        tt8 d = tt8.d();
        d.getClass();
        kg8.e("GallerySyncAlbumAgent", "onMetaDataBackupEnd", null);
        long currentTimeMillis = System.currentTimeMillis();
        r8j.k(d.b, tr3.f10479a, "key_meta_dir_data_backup_anchor", currentTimeMillis);
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.ALBUM_BACKUP, lnl);
        boolean z = anl.f2006a;
        anl.h(lnl.b(), "smab");
        anl.f("abcst");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002a, code lost:
        if (r2 != null) goto L_0x002c;
     */
    @Override // com.oplus.cloudkitlib.metadata.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long o() {
        /*
            r2 = this;
            com.oplus.aiunit.vision.tt8 r2 = com.oplus.aiunit.vision.tt8.d()
            r2.getClass()
            java.lang.String[] r2 = com.oplus.aiunit.vision.m65.l()
            r0 = 0
            java.lang.String r1 = "_global_id IS NOT NULL"
            android.database.Cursor r2 = com.oplus.aiunit.vision.qt3.n(r2, r1, r0)
            r0 = 0
            if (r2 == 0) goto L_0x002a
            boolean r1 = r2.moveToNext()     // Catch: all -> 0x0020
            if (r1 == 0) goto L_0x002a
            int r0 = r2.getInt(r0)     // Catch: all -> 0x0020
            goto L_0x002c
        L_0x0020:
            r0 = move-exception
            r2.close()     // Catch: all -> 0x0025
            goto L_0x0029
        L_0x0025:
            r2 = move-exception
            r0.addSuppressed(r2)
        L_0x0029:
            throw r0
        L_0x002a:
            if (r2 == 0) goto L_0x002f
        L_0x002c:
            r2.close()
        L_0x002f:
            long r0 = (long) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.d.o():long");
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final CloudDataType p() {
        return this.i;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final EnvConfig r() {
        return this.k;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final LinkedHashMap s() {
        return this.j;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String t() {
        return this.g;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String v() {
        return this.l;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String w() {
        return this.h;
    }
}
