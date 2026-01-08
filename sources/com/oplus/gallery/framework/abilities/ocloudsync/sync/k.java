package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import androidx.core.provider.FontsContractCompat;
import com.google.gson.JsonObject;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.anl;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.ci8;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.dlc;
import com.oplus.aiunit.vision.e5i;
import com.oplus.aiunit.vision.elc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.mii;
import com.oplus.aiunit.vision.nd5;
import com.oplus.aiunit.vision.tyc;
import com.oplus.aiunit.vision.wn;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.ykc;
import com.oplus.aiunit.vision.zr3;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.cloudkitlib.metadata.DirtyBackupData;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.ocloudsync.GallerySyncAgent;
import com.oplus.gallery.framework.abilities.ocloudsync.metadata.BackupEndErrorDataInfo;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaFlow.kt */
@SourceDebugExtension({"SMAP\nMediaFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaFlow.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/MediaFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
/* loaded from: classes9.dex */
public final class k extends com.oplus.cloudkitlib.metadata.c<ykc> {
    public final CloudDataType i;
    public final EnvConfig l;
    public final mii<ykc> m;
    public final String g = "albumMetadata";
    public final String h = "albumMetadata";
    public final LinkedHashMap j = new LinkedHashMap();
    public final String k = "MediaFlow";

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMetaDataBackupStart";
        }
    }

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CloudKitError $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CloudKitError cloudKitError) {
            super(0);
            this.$error = cloudKitError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMetaDataRecoveryError " + this.$error;
        }
    }

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasMoreData;
        final /* synthetic */ long $remainCount;
        final /* synthetic */ List<ykc> $successList;
        final /* synthetic */ long $totalCount;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<ykc> list, boolean z, long j, long j2) {
            super(0);
            this.$successList = list;
            this.$hasMoreData = z;
            this.$totalCount = j;
            this.$remainCount = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onMetaDataRecoverySuccess onSuccess. count=");
            nd5.a(this.$successList, sb, ", hasMoreData=");
            sb.append(this.$hasMoreData);
            sb.append(", totalCount=");
            sb.append(this.$totalCount);
            sb.append(", remainCount");
            sb.append(this.$remainCount);
            return sb.toString();
        }
    }

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ lnl $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lnl lnl) {
            super(0);
            this.$result = lnl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMetaDataRecoveryEnd isSuccess=" + this.$result.b;
        }
    }

    /* compiled from: MediaFlow.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMetaDataRecoveryStart";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, h.r rVar, h.HandlerC0805h hVar) {
        super(context, rVar, hVar);
        EnvConfig envConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rVar, "metadataSyncAllow");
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
        this.l = envConfig;
        this.m = new mii<>(null, 3);
        l(BackupDataResult.BackupError.NEED_FETCH, new dlc(this));
        elc elc = new elc();
        l(BackupDataResult.BackupError.FILE_UPLOAD_EXPIRED, elc);
        l(BackupDataResult.BackupError.FILE_UPLOAD_NOT_MATCH, elc);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.ykc>] */
    @Override // com.oplus.cloudkitlib.metadata.c
    public final e5i B(List<? extends ykc> list) {
        Intrinsics.checkNotNullParameter(list, "metadataList");
        e5i cleanFileId = GallerySyncAgent.INSTANCE.cleanFileId(list, true);
        Intrinsics.checkNotNullExpressionValue(cleanFileId, "cleanFileId(...)");
        return cleanFileId;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.ykc>] */
    @Override // com.oplus.cloudkitlib.metadata.c
    public final e5i C(List<? extends ykc> list) {
        Intrinsics.checkNotNullParameter(list, "metadataList");
        e5i onMetadataBackupProcess = GallerySyncAgent.INSTANCE.onMetadataBackupProcess(list, true);
        Intrinsics.checkNotNullExpressionValue(onMetadataBackupProcess, "onMetadataBackupProcess(...)");
        return onMetadataBackupProcess;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void a(List<ykc> list, boolean z, long j, long j2) {
        Intrinsics.checkNotNullParameter(list, "successList");
        kg8.H(this.k, 3, new c(list, z, j, j2));
        this.m.f7194a = (int) j2;
        GallerySyncAgent.INSTANCE.onMetadataRecoveryProcess(list);
        boolean z2 = anl.f2006a;
        anl.e(list.size(), "cmdrc");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void b() {
        anl.i("mfmbcst");
        GallerySyncAgent.INSTANCE.onMetadataBackupStart();
        kg8.H(this.k, 3, a.INSTANCE);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void c(List<ykc> list) {
        Intrinsics.checkNotNullParameter(list, "successList");
        kg8.e(this.k, dic.a(list, new StringBuilder("onMetaDataBatchBackupServerResult successList:")), null);
        GallerySyncAgent.INSTANCE.onMetadataBackupProcess(list, false);
        boolean z = anl.f2006a;
        anl.e(list.size(), "cmdbc");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final DirtyBackupData<ykc> d() {
        DirtyBackupData<ykc> allDirtyMetadata = GallerySyncAgent.INSTANCE.getAllDirtyMetadata();
        Intrinsics.checkNotNullExpressionValue(allDirtyMetadata, "getAllDirtyMetadata(...)");
        return allDirtyMetadata;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void e(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.H(this.k, 3, new b(cloudKitError));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003d, code lost:
        if (r7 != null) goto L_0x006e;
     */
    @Override // com.oplus.cloudkitlib.metadata.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(com.oplus.aiunit.vision.lnl r18) {
        /*
        // Method dump skipped, instructions count: 416
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.k.f(com.oplus.aiunit.vision.lnl):void");
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final wn g(CloudMetaDataRecord cloudMetaDataRecord) {
        Intrinsics.checkNotNullParameter(cloudMetaDataRecord, "cloudMetaDataRecord");
        return new ykc(cloudMetaDataRecord);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void h(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        kg8.e(this.k, "onMetaDataBackupError " + cloudKitError, null);
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final List<ykc> i(Map<DirtyBackupData.BackupDataErrorType, ? extends List<ykc>> map) {
        Object obj;
        Intrinsics.checkNotNullParameter(map, "errorMap");
        String str = this.k;
        kg8.e(str, "onMetadataErrorProcess, start", null);
        if (map.isEmpty()) {
            kg8.e(str, "onMetadataErrorProcess, errorMap is empty, return", null);
            return CollectionsKt.emptyList();
        }
        tyc tyc = new tyc(map);
        try {
            Result.Companion companion = Result.Companion;
            tyc.b();
            tyc.c();
            tyc.d();
            tyc.e();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("MetadataBackupErrorProcessor", "process, error=", r3);
        }
        return tyc.h;
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void j() {
        kg8.H(this.k, 3, e.INSTANCE);
        anl.i("mfmrcst");
        GallerySyncAgent.INSTANCE.onMetadataRecoveryStart();
    }

    @Override // com.oplus.cloudkitlib.metadata.b
    public final void k(lnl lnl) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(lnl, "result");
        kg8.e(this.k, "onMetaDataBackupEnd isSuccess=" + lnl.b, null);
        GallerySyncAgent gallerySyncAgent = GallerySyncAgent.INSTANCE;
        gallerySyncAgent.onMetadataBackupEnd();
        Context context = this.f13282a;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = bi8.f2380a;
        if (z2) {
            if (z2) {
                z = ((Boolean) ci8.N.getValue()).booleanValue();
            } else {
                z = false;
            }
            if (z) {
                kg8.e("CloudDebugUtil", "trackSysVersionInvalidIfTestMode", null);
                CloudSyncTrackHelper.o(0, 0L, "test_record_id");
                CloudSyncTrackHelper.o(1, 0L, "test_record_id");
                CloudSyncTrackHelper.n(0, 1, "");
                CloudSyncTrackHelper.n(1, null, "");
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                CloudSyncTrackHelper.p(context);
            }
        }
        CloudDebugUtil.a(CloudDebugUtil.DebugStage.MEDIA_FILE_BACKUP, lnl);
        Integer num = lnl.d;
        if (num != null) {
            i = num.intValue();
        } else {
            i = lnl.c;
        }
        anl.h(i, "smfb");
        anl.f("mfmbcst");
        SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
        Intrinsics.checkNotNullParameter(lnl, "result");
        BackupEndErrorDataInfo backupEndErrorDataInfo = gallerySyncAgent.getBackupEndErrorDataInfo();
        if (!(backupEndErrorDataInfo.getDeleteMetaDataCount() == 0 && backupEndErrorDataInfo.getCloudDataNoSysVersionCount() == 0 && backupEndErrorDataInfo.getCloudDataNoGlobalIdMetaCount() == 0)) {
            kg8.l("CloudSyncTrackHelper", 3, "trackBackupMetaDataEndError result:" + lnl + ", " + backupEndErrorDataInfo, null);
            List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> tmpDeleteMetaList = gallerySyncAgent.getTmpDeleteMetaList(20);
            Intrinsics.checkNotNullExpressionValue(tmpDeleteMetaList, "getTmpDeleteMetaList(...)");
            List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> cloudDataNoSysVersionMetaList = gallerySyncAgent.getCloudDataNoSysVersionMetaList(20);
            List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> cloudDataNoGlobalIdMetaList = gallerySyncAgent.getCloudDataNoGlobalIdMetaList(20);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("is_success", Boolean.valueOf(lnl.b));
            jsonObject.addProperty(FontsContractCompat.Columns.RESULT_CODE, Integer.valueOf(lnl.c));
            CloudSyncTrackHelper.c(jsonObject, "temp_delete_total_count", backupEndErrorDataInfo.getDeleteMetaDataCount(), "expired_temp_delete_list", tmpDeleteMetaList);
            int cloudDataNoSysVersionCount = backupEndErrorDataInfo.getCloudDataNoSysVersionCount();
            Intrinsics.checkNotNull(cloudDataNoSysVersionMetaList);
            CloudSyncTrackHelper.c(jsonObject, "has_no_sysversion_total_count", cloudDataNoSysVersionCount, "has_no_sysversion_list", cloudDataNoSysVersionMetaList);
            int cloudDataNoGlobalIdMetaCount = backupEndErrorDataInfo.getCloudDataNoGlobalIdMetaCount();
            Intrinsics.checkNotNull(cloudDataNoGlobalIdMetaList);
            CloudSyncTrackHelper.c(jsonObject, "has_no_globalId_total_count", cloudDataNoGlobalIdMetaCount, "has_no_globalId_list", cloudDataNoGlobalIdMetaList);
            String jsonElement = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
            CloudSyncTrackHelper.u(0, "backup_metadata_end_error", "backup_metadata", jsonElement);
        }
        if (lnl.b) {
            ArrayList b2 = zr3.b();
            if (!b2.isEmpty()) {
                List<ykc> take = CollectionsKt.take(b2, 1000);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(take, 10));
                for (ykc ykc : take) {
                    arrayList.add(ykc.getSysRecordId());
                }
                CloudSyncTrackHelper.u(1, "backup_metadata_end_abandon_data_error", "backup_metadata", arrayList.toString());
            }
        }
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final long o() {
        return (long) GallerySyncAgent.INSTANCE.getBackedUpMetadataTotalCount();
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final CloudDataType p() {
        return this.i;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String q() {
        String h = ydb.h(GallerySyncAgent.INSTANCE.getLocalCloudMetaDataReportInfo());
        kg8.w(this.k, 3, "getCloudMetadataReportJsonInfo metadataReportInfoJson:" + h);
        return h;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final EnvConfig r() {
        return this.l;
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
        return this.k;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final String w() {
        return this.h;
    }

    @Override // com.oplus.cloudkitlib.metadata.a
    public final void x(lnl lnl) {
        Intrinsics.checkNotNullParameter(lnl, "result");
        boolean z = anl.f2006a;
        anl.h(lnl.b(), "st");
    }
}
