package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.ICloudRecoveryMetaData;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.cloudkitlib.metadata.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nAbsMetadataFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow$startRecoveryMetaData$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n1855#2,2:477\n1855#2:479\n1856#2:481\n1#3:480\n*S KotlinDebug\n*F\n+ 1 AbsMetadataFlow.kt\ncom/oplus/cloudkitlib/metadata/AbsMetadataFlow$startRecoveryMetaData$callback$1\n*L\n117#1:477,2\n123#1:479\n123#1:481\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.do  reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class AbsMetadataFlow implements ICloudRecoveryMetaData {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a<wn<?>> f3352a;
    public final /* synthetic */ jnl b;

    public AbsMetadataFlow(a<wn<?>> aVar, jnl jnl) {
        this.f3352a = aVar;
        this.b = jnl;
    }

    @Override // com.heytap.cloudkit.libsync.ext.ICloudRecoveryMetaData
    public final void onError(CloudDataType cloudDataType, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        Intrinsics.checkNotNullParameter(cloudKitError, "error");
        this.f3352a.e(cloudKitError);
        this.b.a(new lnl(cloudKitError));
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // com.heytap.cloudkit.libsync.ext.ICloudRecoveryMetaData
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSuccess(com.heytap.cloudkit.libsync.service.CloudDataType r17, java.util.List<? extends com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord> r18, boolean r19, long r20, long r22) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            com.oplus.aiunit.vision.jnl r2 = r0.b
            java.lang.String r3 = "cloudDataType"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            java.lang.String r3 = "cloudMetaDataRecords"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            com.oplus.cloudkitlib.metadata.a<com.oplus.aiunit.vision.wn<?>> r3 = r0.f3352a
            com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig r4 = r3.r()
            com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig r5 = com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig.PROCESS_TEST
            if (r4 != r5) goto L_0x0046
            r4 = r1
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0023:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0046
            java.lang.Object r5 = r4.next()
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord r5 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord) r5
            java.lang.String r6 = r3.v()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r9 = "[startRecoveryMetaData] onSuccess "
            r7.<init>(r9)
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            r7 = 0
            com.oplus.aiunit.vision.kg8.e(r6, r5, r7)
            goto L_0x0023
        L_0x0046:
            com.oplus.cloudkitlib.metadata.a<com.oplus.aiunit.vision.wn<?>> r0 = r0.f3352a
            r7 = 0
            r6 = 1
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x00c1
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: all -> 0x00c1
            r10.<init>()     // Catch: all -> 0x00c1
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: all -> 0x00c1
            java.util.Iterator r1 = r1.iterator()     // Catch: all -> 0x00c1
        L_0x0057:
            boolean r4 = r1.hasNext()     // Catch: all -> 0x00c1
            if (r4 == 0) goto L_0x006d
            java.lang.Object r4 = r1.next()     // Catch: all -> 0x00c1
            com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord r4 = (com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord) r4     // Catch: all -> 0x00c1
            com.oplus.aiunit.vision.wn r4 = r0.g(r4)     // Catch: all -> 0x00c1
            if (r4 == 0) goto L_0x0057
            r10.add(r4)     // Catch: all -> 0x00c1
            goto L_0x0057
        L_0x006d:
            r9 = r0
            r11 = r19
            r12 = r20
            r14 = r22
            r9.a(r10, r11, r12, r14)     // Catch: all -> 0x00c1
            com.heytap.cloudkit.libsync.ext.CloudSyncManager r4 = com.oplus.gallery.framework.abilities.ocloudsync.a.a()     // Catch: all -> 0x00c1
            java.lang.String r5 = r0.t()     // Catch: all -> 0x00c1
            java.lang.String r1 = r0.w()     // Catch: all -> 0x00c1
            r9 = 1
            long r10 = r0.o()     // Catch: all -> 0x00c1
            java.lang.String r12 = r0.q()     // Catch: all -> 0x00c1
            com.oplus.aiunit.vision.k09 r13 = new com.oplus.aiunit.vision.k09     // Catch: all -> 0x00c1
            android.content.Context r14 = r0.f13282a     // Catch: all -> 0x00c1
            com.oplus.aiunit.vision.sna r15 = r0.b     // Catch: all -> 0x00c1
            r13.<init>(r14, r15)     // Catch: all -> 0x00c1
            com.oplus.aiunit.vision.co r14 = new com.oplus.aiunit.vision.co     // Catch: all -> 0x00c1
            r14.<init>(r0)     // Catch: all -> 0x00c1
            r15 = r6
            r6 = r1
            r1 = r7
            r7 = r9
            r8 = r17
            r9 = r10
            r11 = r12
            r12 = r13
            r13 = r14
            r4.completeRecoveryMetaData(r5, r6, r7, r8, r9, r11, r12, r13)     // Catch: all -> 0x00bf
            if (r19 == 0) goto L_0x00b0
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl     // Catch: all -> 0x00bf
            r4 = 2
            r0.<init>(r15, r4)     // Catch: all -> 0x00bf
            goto L_0x00b5
        L_0x00b0:
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl     // Catch: all -> 0x00bf
            r0.<init>(r15, r1)     // Catch: all -> 0x00bf
        L_0x00b5:
            r2.a(r0)     // Catch: all -> 0x00bf
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x00bf
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x00bf
            goto L_0x00ce
        L_0x00bf:
            r0 = move-exception
            goto L_0x00c4
        L_0x00c1:
            r0 = move-exception
            r15 = r6
            r1 = r7
        L_0x00c4:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x00ce:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00e5
            java.lang.String r3 = r3.v()
            java.lang.String r4 = "[startRecoveryMetaData] onSuccess error during process "
            com.oplus.aiunit.vision.kg8.o(r3, r4, r0)
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            r0.<init>(r1, r15)
            r2.a(r0)
        L_0x00e5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.AbsMetadataFlow.onSuccess(com.heytap.cloudkit.libsync.service.CloudDataType, java.util.List, boolean, long, long):void");
    }
}
