package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.m95;
import com.oplus.aiunit.vision.nll;
import com.oplus.aiunit.vision.qt3;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.tt8;
import com.oplus.aiunit.vision.wn;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import com.oplus.cloudkitlib.metadata.d;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultAlbumFlow.kt */
/* loaded from: classes9.dex */
public final class e extends d<m95> {
    public final CloudDataType h;
    public final EnvConfig j;
    public final String k;
    public final String f = "albumDirInfo";
    public final String g = "albumDirInfo";
    public final LinkedHashMap i = new LinkedHashMap();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, h.k kVar) {
        super(context, kVar);
        EnvConfig envConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "syncAllow");
        CloudDataType cloudDataType = CloudDataType.PUBLIC;
        Intrinsics.checkNotNullExpressionValue(cloudDataType, "PUBLIC");
        this.h = cloudDataType;
        h.z.getClass();
        if (h.B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        this.j = envConfig;
        this.k = "DefaultAlbumFlow";
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void a(List<m95> list, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(list, "successList");
        String str = this.k;
        StringBuilder sb = new StringBuilder("onMetaDataRecoverySuccess, listSize=");
        sb.append(list.size());
        sb.append(", hasMoreData=");
        sb.append(z);
        sb.append(", totalCount=");
        sb.append(j);
        kg8.b(str, 3, lp6.b(sb, ", remainCount=", j2));
        tt8 d = tt8.d();
        d.getClass();
        if (list.isEmpty()) {
            kg8.e("GallerySyncAlbumAgent", "onConfigInfo is null", null);
        } else {
            kg8.e("GallerySyncAlbumAgent", "onConfigInfo", null);
            d.f10517a.c("onConfigInfo");
            Context context = d.b;
            synchronized (nll.class) {
                String str2 = tr3.f10479a;
                int d2 = r8j.d(context, str2, "key_sync_dir_config_version", 0);
                int j3 = qt3.j();
                try {
                    if (list.size() > 0) {
                        int sysProtocolVersion = (int) list.get(0).getSysProtocolVersion();
                        kg8.f("SyncAlbumConfigUtil", null, new Function0(d2, sysProtocolVersion, j3) { // from class: com.oplus.aiunit.vision.zkl

                            /* renamed from: a  reason: collision with root package name */
                            public final /* synthetic */ int f13041a;
                            public final /* synthetic */ int b;
                            public final /* synthetic */ int c;

                            {
                                this.f13041a = r1;
                                this.b = r2;
                                this.c = r3;
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return "updateSyncAlbumDirConfig, localConfigVersion: " + this.f13041a + " version: " + this.b + " size : " + this.c;
                            }
                        });
                        if (d2 != sysProtocolVersion || j3 < 25) {
                            nll.c(list);
                            r8j.j(context, str2, "key_sync_dir_config_version", sysProtocolVersion);
                        }
                    }
                } catch (Exception e) {
                    kg8.o("SyncAlbumConfigUtil", "updateSyncAlbumDirConfig, found exception : " + e.toString(), null);
                }
            }
        }
        boolean z2 = anl.f2006a;
        anl.e(list.size(), "carc");
    }

    @Override // com.oplus.cloudkitlib.metadata.d, com.oplus.cloudkitlib.metadata.b
    public final DirtyBackupData<m95> d() {
        return new DirtyBackupData<>();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void e(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.b(this.k, 3, "onMetaDataRecoveryError " + cloudKitError);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void f(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        anl.f("arcst");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final wn g(CloudMetaDataRecord cloudMetaDataRecord) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        return new m95(cloudMetaDataRecord);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e  */
    @Override // com.oplus.cloudkitlib.metadata.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j() {
        /*
            r11 = this;
            java.lang.String r0 = r11.k
            r1 = 3
            java.lang.String r2 = "onMetaDataRecoveryStart"
            com.oplus.aiunit.vision.kg8.b(r0, r1, r2)
            java.lang.String r2 = "arcst"
            com.oplus.aiunit.vision.anl.i(r2)
            java.lang.String r2 = "clear_sys_version_for_config_inconsistent"
            android.content.Context r3 = r11.f13282a
            r4 = 1
            boolean r2 = com.oplus.aiunit.vision.tr3.a(r3, r2, r4)
            if (r2 == 0) goto L_0x0020
            java.lang.String r2 = "clearConfigForInconsistent"
            com.oplus.aiunit.vision.kg8.b(r0, r1, r2)
            r11.n()
        L_0x0020:
            android.content.Context r2 = r3.getApplicationContext()
            r5 = 0
            r6 = 0
            java.lang.Class<com.oplus.aiunit.vision.m7a> r7 = com.oplus.aiunit.vision.m7a.class
            java.lang.String r8 = "CloudStatusPref"
            java.lang.String r9 = "default_album_data_version"
            if (r2 == 0) goto L_0x0056
            boolean r10 = r2 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r10 == 0) goto L_0x0056
            com.oplus.gallery.framework.app.GalleryApplication r2 = (com.oplus.gallery.framework.app.GalleryApplication) r2
            java.lang.AutoCloseable r2 = r2.a(r7)
            com.oplus.aiunit.vision.m7a r2 = (com.oplus.aiunit.vision.m7a) r2
            if (r2 == 0) goto L_0x004f
            java.lang.Integer r10 = r2.d4(r6, r9)     // Catch: all -> 0x0045
            int r10 = r10.intValue()     // Catch: all -> 0x0045
            goto L_0x0052
        L_0x0045:
            r11 = move-exception
            r2.close()     // Catch: all -> 0x004a
            goto L_0x004e
        L_0x004a:
            r0 = move-exception
            r11.addSuppressed(r0)
        L_0x004e:
            throw r11
        L_0x004f:
            if (r2 == 0) goto L_0x005b
            r10 = r6
        L_0x0052:
            r2.close()
            goto L_0x005c
        L_0x0056:
            java.lang.String r2 = "getIntConfig, configId = $configId, app is null or not instanceof GalleryApplication"
            com.oplus.aiunit.vision.kg8.l(r8, r1, r2, r5)
        L_0x005b:
            r10 = r6
        L_0x005c:
            if (r10 >= r4) goto L_0x009b
            java.lang.String r2 = "clearConfigForAlbumDataVersion"
            com.oplus.aiunit.vision.kg8.b(r0, r1, r2)
            java.lang.String r0 = com.oplus.aiunit.vision.tr3.f10479a
            java.lang.String r2 = "key_sync_dir_config_version"
            com.oplus.aiunit.vision.r8j.j(r3, r0, r2, r6)
            r11.n()
            android.content.Context r11 = r3.getApplicationContext()
            if (r11 == 0) goto L_0x0095
            boolean r0 = r11 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r0 == 0) goto L_0x0095
            com.oplus.gallery.framework.app.GalleryApplication r11 = (com.oplus.gallery.framework.app.GalleryApplication) r11
            java.lang.AutoCloseable r11 = r11.a(r7)
            com.oplus.aiunit.vision.m7a r11 = (com.oplus.aiunit.vision.m7a) r11
            if (r11 == 0) goto L_0x008f
            r11.z1(r4, r9)     // Catch: all -> 0x0085
            goto L_0x008f
        L_0x0085:
            r0 = move-exception
            r11.close()     // Catch: all -> 0x008a
            goto L_0x008e
        L_0x008a:
            r11 = move-exception
            r0.addSuppressed(r11)
        L_0x008e:
            throw r0
        L_0x008f:
            if (r11 == 0) goto L_0x009b
            r11.close()
            goto L_0x009b
        L_0x0095:
            java.lang.String r11 = "setIntConfig, configId = $configId, app is null or not instanceof GalleryApplication"
            com.oplus.aiunit.vision.kg8.l(r8, r1, r11, r5)
        L_0x009b:
            com.oplus.aiunit.vision.tt8 r11 = com.oplus.aiunit.vision.tt8.d()
            r11.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.e.j():void");
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final CloudDataType p() {
        return this.h;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final EnvConfig r() {
        return this.j;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final LinkedHashMap s() {
        return this.i;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String t() {
        return this.f;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String v() {
        return this.k;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String w() {
        return this.g;
    }
}
