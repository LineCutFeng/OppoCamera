package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.SharedAlbumDeleteItemRequest;
import com.oplus.sharealbum.bean.SharedAlbumDeleteItemResponse;
import com.oplus.sharealbum.state.CloudKitSharedState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumMetaDataSync.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumMetaDataSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMetaDataSync.kt\ncom/oplus/sharealbum/sharedsync/metadata/SharedAlbumMetaDataSync\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,160:1\n1855#2,2:161\n1855#2,2:163\n1855#2,2:165\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMetaDataSync.kt\ncom/oplus/sharealbum/sharedsync/metadata/SharedAlbumMetaDataSync\n*L\n50#1:161,2\n60#1:163,2\n122#1:165,2\n*E\n"})
/* loaded from: classes11.dex */
public class rek {

    /* compiled from: SharedAlbumMetaDataSync.kt */
    /* loaded from: classes11.dex */
    public static final class a implements bma<SharedAlbumDeleteItemResponse> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Set<String> f9403a;
        public final /* synthetic */ String b;
        public final /* synthetic */ rek c;

        public a(HashSet hashSet, String str, rek rek) {
            this.f9403a = hashSet;
            this.b = str;
            this.c = rek;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.bma
        public final void a(SharedAlbumDeleteItemResponse sharedAlbumDeleteItemResponse) {
            SharedAlbumDeleteItemResponse sharedAlbumDeleteItemResponse2 = sharedAlbumDeleteItemResponse;
            String str = this.b;
            Set<String> set = this.f9403a;
            if (sharedAlbumDeleteItemResponse2 != null) {
                if (!sharedAlbumDeleteItemResponse2.getAuthFails().isEmpty()) {
                    kg8.o("SharedAlbumMetaDataSync", "backupOnDelete authFails size:" + sharedAlbumDeleteItemResponse2.getAuthFails().size(), null);
                    set.removeAll(CollectionsKt.toSet(sharedAlbumDeleteItemResponse2.getAuthFails()));
                    bik.g(str, sharedAlbumDeleteItemResponse2.getFailIds());
                }
                if (!sharedAlbumDeleteItemResponse2.getFailIds().isEmpty()) {
                    kg8.o("SharedAlbumMetaDataSync", "backupOnDelete failIds size:" + sharedAlbumDeleteItemResponse2.getFailIds().size(), null);
                    set.removeAll(CollectionsKt.toSet(sharedAlbumDeleteItemResponse2.getFailIds()));
                }
            }
            if (!set.isEmpty()) {
                kg8.e("SharedAlbumMetaDataSync", "backupOnDelete success size:" + set.size(), null);
                Intrinsics.checkNotNullParameter(str, "albumId");
                Intrinsics.checkNotNullParameter(set, "globalIdList");
                if (!set.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : set) {
                        ld5.a aVar = new ld5.a();
                        aVar.f6623a = 0;
                        aVar.b = 29;
                        aVar.e.put("no-notify", "1");
                        aVar.f = "album_id = ?  AND global_id = ? ";
                        aVar.g = new String[]{str, str2};
                        ld5 ld5 = new ld5(aVar);
                        Intrinsics.checkNotNull(ld5);
                        arrayList.add(ld5);
                    }
                    nz1.a aVar2 = new nz1.a();
                    aVar2.b(arrayList);
                    new nz1(aVar2).a();
                    u7n.b(null, 29, 0);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.bma
        public final void b(int i, String str) {
            CloudKitSharedState cloudKitSharedState;
            kg8.o("SharedAlbumMetaDataSync", dl2.a("backupOnDelete code : ", i, "  message: ", str), null);
            String str2 = this.b;
            if (i == 360401) {
                bik.g(str2, CollectionsKt.toList(this.f9403a));
            }
            CloudKitSharedState.Companion.getClass();
            CloudKitSharedState[] values = CloudKitSharedState.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    cloudKitSharedState = CloudKitSharedState.FAIL;
                    break;
                }
                cloudKitSharedState = values[i2];
                if (cloudKitSharedState.code == i) {
                    break;
                }
                i2++;
            }
            this.c.getClass();
            rek.c(str2, true, cloudKitSharedState);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:43:0x005f */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.List] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.LinkedHashMap a(java.lang.String r13) {
        /*
            java.lang.String r0 = "albumId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r1 = "SharedAlbumMetaDataSync"
            java.lang.String r2 = "onGetBackupAddList"
            r3 = 0
            com.oplus.aiunit.vision.kg8.e(r1, r2, r3)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r2 = "create_time"
            java.lang.String[] r6 = new java.lang.String[]{r2}
            java.lang.String r7 = "album_id = ? "
            java.lang.String[] r8 = new java.lang.String[]{r13}
            java.lang.String r9 = "create_time ASC "
            r5 = 29
            r4 = 0
            android.database.Cursor r2 = com.oplus.aiunit.vision.ut1.e(r4, r5, r6, r7, r8, r9)
            java.lang.String r5 = "SharedDataProviderUtils"
            if (r2 == 0) goto L_0x0056
            int r6 = r2.getCount()     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            if (r6 > 0) goto L_0x0035
            goto L_0x0056
        L_0x0035:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            r3.<init>()     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
        L_0x003a:
            boolean r6 = r2.moveToNext()     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            if (r6 == 0) goto L_0x005f
            long r6 = r2.getLong(r4)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            java.lang.Long r8 = java.lang.Long.valueOf(r6)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            boolean r8 = r3.contains(r8)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            if (r8 != 0) goto L_0x003a
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            r3.add(r6)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            goto L_0x003a
        L_0x0056:
            java.lang.String r6 = "getCreateTimeByCursor cursor is null"
            com.oplus.aiunit.vision.kg8.o(r5, r6, r3)     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()     // Catch: UnsupportedOperationException -> 0x0068, all -> 0x0065
        L_0x005f:
            java.io.Closeable r2 = (java.io.Closeable) r2
            com.oplus.aiunit.vision.yfa.a(r2)
            goto L_0x0077
        L_0x0065:
            r13 = move-exception
            goto L_0x00e1
        L_0x0068:
            r3 = move-exception
            java.lang.String r6 = "getCreateTimeByCursor"
            com.oplus.aiunit.vision.kg8.o(r5, r6, r3)     // Catch: all -> 0x0065
            java.io.Closeable r2 = (java.io.Closeable) r2
            com.oplus.aiunit.vision.yfa.a(r2)
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0077:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r2 = r3.iterator()
        L_0x007d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00e0
            java.lang.Object r3 = r2.next()
            java.lang.Number r3 = (java.lang.Number) r3
            long r5 = r3.longValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r10 = "album_id = ?  AND create_time = ?  AND global_id IS NULL AND file_check != 4 AND file_check != 3"
            java.lang.String r3 = java.lang.String.valueOf(r5)
            java.lang.String[] r11 = new java.lang.String[]{r13, r3}
            r7 = 0
            r8 = 29
            r9 = 0
            r12 = 0
            android.database.Cursor r3 = com.oplus.aiunit.vision.ut1.e(r7, r8, r9, r10, r11, r12)
            java.util.List r3 = com.oplus.aiunit.vision.tck.a.a(r3)
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            r8 = 1
            r7 = r7 ^ r8
            if (r7 == 0) goto L_0x007d
            r7 = r3
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x00b9:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x00d6
            java.lang.Object r9 = r7.next()
            com.oplus.aiunit.vision.tck r9 = (com.oplus.aiunit.vision.tck) r9
            java.lang.String r9 = r9.f
            if (r9 == 0) goto L_0x00d2
            int r9 = r9.length()
            if (r9 != 0) goto L_0x00d0
            goto L_0x00d2
        L_0x00d0:
            r9 = r4
            goto L_0x00d3
        L_0x00d2:
            r9 = r8
        L_0x00d3:
            if (r9 == 0) goto L_0x00b9
            r8 = r4
        L_0x00d6:
            if (r8 == 0) goto L_0x007d
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r1.put(r5, r3)
            goto L_0x007d
        L_0x00e0:
            return r1
        L_0x00e1:
            java.io.Closeable r2 = (java.io.Closeable) r2
            com.oplus.aiunit.vision.yfa.a(r2)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rek.a(java.lang.String):java.util.LinkedHashMap");
    }

    public static void c(String str, boolean z, CloudKitSharedState cloudKitSharedState) {
        CloudKitSharedState cloudKitSharedState2;
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(cloudKitSharedState, "result");
        kg8.e("SharedAlbumMetaDataSync", "updateSyncState albumId: " + str + " result: " + cloudKitSharedState, null);
        ajk value = ajk.c.getValue();
        value.getClass();
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(cloudKitSharedState, "state");
        ReentrantLock reentrantLock = value.b;
        reentrantLock.lock();
        HashMap<String, ofk> hashMap = value.f1958a;
        ofk ofk = hashMap.get(str);
        if (ofk == null || (cloudKitSharedState2 = ofk.b) == null) {
            cloudKitSharedState2 = CloudKitSharedState.SUCCESS;
        }
        if (cloudKitSharedState != CloudKitSharedState.METADATA_END || cloudKitSharedState2 == CloudKitSharedState.METADATA_START) {
            hashMap.put(str, new ofk(z, cloudKitSharedState));
        } else {
            hashMap.put(str, new ofk(z, cloudKitSharedState2));
        }
        reentrantLock.unlock();
    }

    public final void b(String str, List<tck> list) {
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(list, "data");
        kg8.e("SharedAlbumMetaDataSync", "onMetaDataBackupDelete albumId = " + str + ", data.size = " + list.size(), null);
        HashSet hashSet = new HashSet();
        for (tck tck : list) {
            String str2 = tck.b;
            if (str2 == null) {
                str2 = "";
            }
            hashSet.add(str2);
        }
        a aVar = new a(hashSet, str, this);
        Intrinsics.checkNotNullParameter(str, "albumId");
        Intrinsics.checkNotNullParameter(hashSet, "delGids");
        Intrinsics.checkNotNullParameter(aVar, "sharedAlbumReqCallback");
        synchronized (f9i.class) {
            String a2 = e01.g().a();
            if (a2 != null) {
                String str3 = f6k.f4012a;
                Intrinsics.checkNotNullParameter(a2, "registerId");
                if (au3.d().o(false)) {
                    hn3.f5143a.getClass();
                    hn3.a(a2);
                }
            }
        }
        SharedAlbumDeleteItemRequest sharedAlbumDeleteItemRequest = new SharedAlbumDeleteItemRequest(str, hashSet);
        String str4 = xck.b;
        ((cma) xck.b.a().a()).t(sharedAlbumDeleteItemRequest).a(new ode(aVar));
    }
}
