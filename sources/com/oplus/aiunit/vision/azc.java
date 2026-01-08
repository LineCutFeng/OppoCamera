package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.gson.JsonObject;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataBackupProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataBackupProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataBackupProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupProcessor\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,820:1\n372#2,7:821\n372#2,7:828\n1855#3,2:835\n1855#3,2:837\n1855#3,2:839\n1855#3:841\n766#3:842\n857#3,2:843\n1855#3,2:845\n1856#3:847\n1855#3,2:848\n766#3:852\n857#3,2:853\n1855#3,2:855\n37#4,2:850\n*S KotlinDebug\n*F\n+ 1 MetadataBackupProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupProcessor\n*L\n192#1:821,7\n199#1:828,7\n287#1:835,2\n647#1:837,2\n665#1:839,2\n693#1:841\n698#1:842\n698#1:843,2\n701#1:845,2\n693#1:847\n721#1:848,2\n737#1:852\n737#1:853,2\n751#1:855,2\n737#1:850,2\n*E\n"})
/* loaded from: classes9.dex */
public final class azc {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2159a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* compiled from: MetadataBackupProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[performOperationLocalMetadataUpdate] not need update metadata.";
        }
    }

    public static void a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
        aaj.a();
        qka g = aaj.b().g(aVar.d, aVar.i(), aVar.s, aVar.l);
        if (bi8.o()) {
            kg8.e("MetadataBackupProcessor", "[performOperationLocalFileDeleted] safe file info=" + g, null);
        }
        if (g != null && g.isDeleted()) {
            aVar.H = 2;
            aVar.w = 0;
        } else if (g == null || !aVar.r(g)) {
            aVar.w = 1;
            aVar.g = System.currentTimeMillis();
            aVar.T = 0;
            aVar.H = 3;
        } else {
            aVar.H = 6;
            aVar.w = 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x020a, code lost:
        if (r0 <= 0) goto L_0x020c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r11, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r12) {
        /*
        // Method dump skipped, instructions count: 636
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.azc.e(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: com.oplus.aiunit.vision.ixb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Throwable, java.lang.String] */
    public static boolean f(long j, ArrayList arrayList) {
        int i;
        boolean z;
        Cursor c;
        String str;
        if (arrayList.isEmpty()) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar = (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a) it.next();
            aVar.b();
            hashMap.put(aVar.F, aVar.v(false));
            if (aVar.H == 2) {
                arrayList2.add(aVar.F);
            }
            if (bi8.o()) {
                kg8.F("MetadataBackupProcessor", "[processUpdateData] update imageFile: " + aVar);
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        while (true) {
            th = 0;
            if (i >= 3) {
                break;
            }
            if (j > 0) {
                str = aw.a("generation_modified < ", j);
            } else {
                str = th;
            }
            int d = ixb.f5668a.d("_data", str, hashMap);
            if (d > 0) {
                intRef.element = d;
                break;
            }
            i++;
            Thread.sleep(1000);
        }
        int i2 = intRef.element;
        if (i2 <= 0) {
            SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
            CloudSyncTrackHelper.q(i2, arrayList);
        }
        if (intRef.element >= arrayList.size() || !(!arrayList2.isEmpty()) || (c = ixb.f5668a.c(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a.Z, m65.G(arrayList2.size(), "_data"), m65.C(arrayList2), th)) == null) {
            z = false;
        } else {
            Cursor cursor = c;
            try {
                Cursor cursor2 = cursor;
                int columnIndex = cursor2.getColumnIndex("_operation");
                while (cursor2.moveToNext()) {
                    int i3 = cursor2.getInt(columnIndex);
                    ArrayList arrayList3 = new ArrayList();
                    if (i3 != 2) {
                        arrayList3.add(new com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a(cursor2, false));
                        SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
                        CloudSyncTrackHelper.q(arrayList3.size(), arrayList3);
                    }
                }
                z = false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(cursor, th);
                }
            }
        }
        kg8.H("MetadataBackupProcessor", 3, new dzc(arrayList, intRef, currentTimeMillis));
        if (intRef.element > 0) {
            return true;
        }
        return z;
    }

    public static void g(int i, int i2, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            String a2 = bic.a("local_file_status < 4 AND invalid = ", i);
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.e.put("no-notify", "1");
            aVar.g = m65.E("bucket_id", arrayList) + " AND " + a2;
            aVar.f = new s7a(i2) { // from class: com.oplus.aiunit.vision.xyc

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f12326a;

                {
                    this.f12326a = r1;
                }

                @Override // com.oplus.aiunit.vision.s7a
                public final Object convert(Object obj) {
                    Void r2 = (Void) obj;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("invalid", Integer.valueOf(this.f12326a));
                    return contentValues;
                }
            };
            kg8.i("MetadataBackupProcessor", new fzc(i, i2, arrayList, new h6n(aVar).a()), 2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r23, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a r24) {
        /*
            r22 = this;
            r0 = r23
            r1 = r24
            boolean r2 = r0.c(r0)
            r3 = 0
            java.lang.String r4 = "MetadataBackupProcessor"
            r5 = 1
            if (r2 == 0) goto L_0x0027
            boolean r2 = com.oplus.aiunit.vision.bi8.o()
            if (r2 == 0) goto L_0x0025
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "[performOperationLocalMetadataUpdate] update db localImageFile="
            r2.<init>(r6)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.F(r4, r2)
        L_0x0025:
            r2 = r5
            goto L_0x0028
        L_0x0027:
            r2 = r3
        L_0x0028:
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r6)
            com.oplus.aiunit.vision.gzc$a r14 = new com.oplus.aiunit.vision.gzc$a
            java.lang.String r13 = r0.d
            int r8 = r0.v
            int r9 = r0.w
            long r10 = r0.g
            int r12 = r0.B
            r7 = r14
            r7.<init>(r8, r9, r10, r12, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r6)
            java.lang.String r7 = "localUserOperableData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r6)
            com.oplus.aiunit.vision.gzc$a r7 = new com.oplus.aiunit.vision.gzc$a
            java.lang.String r8 = r1.d
            int r9 = r1.v
            int r10 = r1.w
            long r11 = r1.g
            int r13 = r1.B
            r15 = r7
            r16 = r9
            r17 = r10
            r18 = r11
            r20 = r13
            r21 = r8
            r15.<init>(r16, r17, r18, r20, r21)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r14)
            r7 = r7 ^ r5
            r8 = 0
            if (r7 != 0) goto L_0x0085
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r6)
            java.lang.String r6 = "localImageFile"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r6)
            long r6 = r1.h
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 > 0) goto L_0x0080
            long r6 = r0.h
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L_0x0080
            r3 = r5
        L_0x0080:
            if (r3 == 0) goto L_0x0083
            goto L_0x0085
        L_0x0083:
            r5 = r2
            goto L_0x009f
        L_0x0085:
            boolean r2 = com.oplus.aiunit.vision.bi8.o()
            if (r2 == 0) goto L_0x009c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[performOperationLocalMetadataUpdate] update cloud metadata localImageFile="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.oplus.aiunit.vision.kg8.F(r4, r2)
        L_0x009c:
            r2 = 3
            r0.H = r2
        L_0x009f:
            if (r5 == 0) goto L_0x00b3
            long r2 = r0.g
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto L_0x00ab
            long r1 = r1.g
            r0.g = r1
        L_0x00ab:
            r1 = r22
            java.util.ArrayList r1 = r1.b
            r1.add(r0)
            goto L_0x00c0
        L_0x00b3:
            boolean r0 = com.oplus.aiunit.vision.bi8.o()
            if (r0 == 0) goto L_0x00c0
            com.oplus.aiunit.vision.azc$a r0 = com.oplus.aiunit.vision.azc.a.INSTANCE
            r1 = 2
            r2 = 0
            com.oplus.aiunit.vision.kg8.P(r4, r2, r0, r1)
        L_0x00c0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.azc.b(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x0751  */
    /* JADX WARNING: Removed duplicated region for block: B:277:0x0928  */
    /* JADX WARNING: Removed duplicated region for block: B:337:0x0afc A[Catch: all -> 0x0b0f, TryCatch #10 {all -> 0x0b0f, blocks: (B:318:0x0aa0, B:334:0x0aec, B:335:0x0af6, B:337:0x0afc, B:338:0x0b07), top: B:380:0x0aa0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x0b2e  */
    /* JADX WARNING: Removed duplicated region for block: B:351:0x0b30  */
    /* JADX WARNING: Removed duplicated region for block: B:355:0x0b55  */
    /* JADX WARNING: Removed duplicated region for block: B:359:0x0b71  */
    /* JADX WARNING: Removed duplicated region for block: B:362:0x0ba6 A[LOOP:2: B:98:0x033a->B:362:0x0ba6, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:386:0x00a6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:388:0x0093 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:393:0x034c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0b6e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:428:0x0754 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0304  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0315  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c(android.content.Context r44, boolean r45, kotlin.jvm.functions.Function0<java.lang.Boolean> r46) {
        /*
        // Method dump skipped, instructions count: 2999
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.azc.c(android.content.Context, boolean, kotlin.jvm.functions.Function0):boolean");
    }

    public final void d(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar, com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar2) {
        boolean z;
        boolean z2;
        boolean z3;
        if (bi8.o()) {
            kg8.F("MetadataBackupProcessor", "[processLocalFileNotExist] localImageFile=" + aVar);
        }
        int i = aVar.S;
        boolean z4 = true;
        if (i >= 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (aVar.T == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (i < 4) {
                    z4 = false;
                }
                if (!z4) {
                    b(aVar, aVar2);
                    return;
                }
                SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                Intrinsics.checkNotNullParameter(aVar, "localImageFile");
                Intrinsics.checkNotNullParameter(aVar2, "cloudImageFile");
                String b = AccountManager.f14172a.c().b();
                JsonObject jsonObject = new JsonObject();
                SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
                jsonObject.addProperty("local_meta_data_info", ydb.h(CloudSyncTrackHelper.e(b, aVar)));
                jsonObject.addProperty("cloud_meta_data_info", ydb.h(CloudSyncTrackHelper.e(b, aVar2)));
                String jsonElement = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
                CloudSyncTrackHelper.u(0, "backup_prepare_file_delete_error", "backup_metadata", jsonElement);
                return;
            }
        }
        if (!aVar.q() || aVar.T != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            aVar.H = 2;
        } else {
            a(aVar);
        }
        aVar.E = 0;
        aVar.x = 0;
        aVar.A = 0;
        aVar.n = 0;
        aVar.S = 1;
        this.b.add(aVar);
    }
}
