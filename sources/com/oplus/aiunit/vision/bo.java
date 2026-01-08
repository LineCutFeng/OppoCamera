package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.ICloudBackupMetaData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseError;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.cloudkitlib.metadata.BackupDataResult;
import com.oplus.cloudkitlib.metadata.a;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsMetadataFlow.kt */
@SourceDebugExtension({"SMAP\nAbsMetadataFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow$startBackupMetaData$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,476:1\n1855#2,2:477\n1855#2,2:479\n*S KotlinDebug\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow$startBackupMetaData$2\n*L\n232#1:477,2\n235#1:479,2\n*E\n"})
/* loaded from: classes7.dex */
public final class bo implements ICloudBackupMetaData {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a<wn<?>> f2448a;
    public final /* synthetic */ jnl b;
    public final /* synthetic */ List<wn<?>> c;

    public bo(a<wn<?>> aVar, jnl jnl, List<wn<?>> list) {
        this.f2448a = aVar;
        this.b = jnl;
        this.c = list;
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudBackupMetaData
    public final void onError(CloudDataType cloudDataType, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        a<wn<?>> aVar = this.f2448a;
        if (aVar.r() == EnvConfig.PROCESS_TEST) {
            String v = aVar.v();
            kg8.e(v, "onError " + cloudKitError, null);
        }
        this.b.a(new lnl(cloudKitError));
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudBackupMetaData
    public final void onSuccess(CloudDataType cloudDataType, List<? extends CloudBackupResponseRecord> list, List<? extends CloudBackupResponseError> list2) {
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        Intrinsics.checkNotNullParameter(list, "successData");
        Intrinsics.checkNotNullParameter(list2, "errorData");
        a<wn<?>> aVar = this.f2448a;
        if (aVar.r() == EnvConfig.PROCESS_TEST) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String v = aVar.v();
                kg8.e(v, "backup successData " + ((CloudBackupResponseRecord) it.next()), null);
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                String v2 = aVar.v();
                kg8.e(v2, "backup errorData " + ((CloudBackupResponseError) it2.next()), null);
            }
        }
        this.b.a(new lnl(new BackupDataResult(this.c, list, list2)));
    }
}
