package com.oplus.aiunit.vision;

import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataRecoveryProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataRecoveryProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataRecoveryProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataRecoveryProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,650:1\n1194#2,2:651\n1222#2,4:653\n1855#2:657\n1855#2,2:658\n1856#2:660\n1549#2:661\n1620#2,3:662\n1855#2:665\n1856#2:667\n1549#2:668\n1620#2,3:669\n1549#2:672\n1620#2,3:673\n1855#2,2:680\n1855#2,2:682\n1855#2,2:684\n1864#2,3:690\n1549#2:693\n1620#2,3:694\n1#3:666\n37#4,2:676\n37#4,2:686\n215#5,2:678\n215#5,2:688\n*S KotlinDebug\n*F\n+ 1 MetadataRecoveryProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataRecoveryProcessor\n*L\n142#1:651,2\n142#1:653,4\n213#1:657\n219#1:658,2\n213#1:660\n290#1:661\n290#1:662,3\n328#1:665\n328#1:667\n361#1:668\n361#1:669,3\n363#1:672\n363#1:673,3\n483#1:680,2\n505#1:682,2\n544#1:684,2\n627#1:690,3\n639#1:693\n639#1:694,3\n363#1:676,2\n549#1:686,2\n384#1:678,2\n595#1:688,2\n*E\n"})
/* loaded from: classes9.dex */
public final class c0d {

    /* renamed from: a  reason: collision with root package name */
    public int f2610a;

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005b, code lost:
        if (r2.f2552a == true) goto L_0x005f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(java.util.LinkedHashMap r12) {
        /*
            java.util.Set r12 = r12.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L_0x0008:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x00c8
            java.lang.Object r0 = r12.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r1 = (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a) r1
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r0 = (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a) r0
            java.lang.String r2 = r0.d
            java.lang.String r3 = r1.d
            boolean r2 = kotlin.text.StringsKt.k(r2, r3)
            if (r2 == 0) goto L_0x002b
            goto L_0x0008
        L_0x002b:
            java.lang.String r2 = r0.F
            java.lang.String r3 = r1.d
            boolean r4 = android.text.TextUtils.isEmpty(r2)
            if (r4 != 0) goto L_0x0008
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L_0x0008
            com.oplus.aiunit.vision.tt7 r5 = new com.oplus.aiunit.vision.tt7
            r5.<init>(r2)
            com.oplus.aiunit.vision.tt7 r6 = new com.oplus.aiunit.vision.tt7
            r6.<init>(r3)
            boolean r7 = r1.p()
            boolean r8 = r1.q()
            long r9 = r1.f
            int r11 = r0.D
            com.oplus.aiunit.vision.bw7 r2 = com.oplus.aiunit.vision.nf3.e(r5, r6, r7, r8, r9, r11)
            r3 = 0
            if (r2 == 0) goto L_0x005e
            boolean r4 = r2.f2552a
            r5 = 1
            if (r4 != r5) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r5 = r3
        L_0x005f:
            if (r5 != 0) goto L_0x0008
            java.text.SimpleDateFormat r4 = com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper.f14198a
            r4 = 0
            if (r2 == 0) goto L_0x006d
            boolean r5 = r2.f2552a
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            goto L_0x006e
        L_0x006d:
            r5 = r4
        L_0x006e:
            if (r2 == 0) goto L_0x0072
            java.lang.String r4 = r2.b
        L_0x0072:
            java.lang.String r2 = "imageDbFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            java.lang.String r2 = "imageNetFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager r2 = com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager.f14172a
            com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager$a r2 = r2.c()
            java.lang.String r2 = r2.b()
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject
            r6.<init>()
            com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper$MediaLocalEntry r0 = com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper.e(r2, r0)
            java.lang.String r0 = com.oplus.aiunit.vision.ydb.h(r0)
            java.lang.String r7 = "recovery_conflict_local_file"
            r6.addProperty(r7, r0)
            com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper$MediaLocalEntry r0 = com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper.e(r2, r1)
            java.lang.String r0 = com.oplus.aiunit.vision.ydb.h(r0)
            java.lang.String r1 = "recovery_conflict_server_file"
            r6.addProperty(r1, r0)
            java.lang.String r0 = "recovery_conflict_rename"
            r6.addProperty(r0, r5)
            java.lang.String r0 = "recovery_conflict_rename_fail_reason"
            r6.addProperty(r0, r4)
            java.lang.String r0 = r6.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r1 = "recovery_rename_and_update_error"
            java.lang.String r2 = "recovery_metadata"
            com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper.u(r3, r1, r2, r0)
            goto L_0x0008
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c0d.b(java.util.LinkedHashMap):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v128, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v60, types: [java.lang.Throwable, java.lang.String[], java.lang.String] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0433  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x04bb  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x04c8  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0606  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x06d1  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x06db  */
    /* JADX WARNING: Removed duplicated region for block: B:243:0x089a  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x08a1  */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0a51  */
    /* JADX WARNING: Removed duplicated region for block: B:327:0x0bff  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x0c02  */
    /* JADX WARNING: Removed duplicated region for block: B:338:0x0ca2  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x0ce4  */
    /* JADX WARNING: Removed duplicated region for block: B:393:0x064c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:398:0x063e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0142  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.content.Context r33, java.util.ArrayList r34, java.util.List r35, int r36) {
        /*
        // Method dump skipped, instructions count: 3369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c0d.a(android.content.Context, java.util.ArrayList, java.util.List, int):void");
    }
}
