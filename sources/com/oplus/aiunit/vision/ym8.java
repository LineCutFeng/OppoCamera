package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: GalleryScanDataManager.java */
/* loaded from: classes9.dex */
public final class ym8 {
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static ym8 d;

    /* renamed from: a  reason: collision with root package name */
    public boolean f12614a = false;

    public ym8() {
        m99.e = bq4.b("feature_is_support_pet_classify");
    }

    public static synchronized ym8 a() {
        ym8 ym8;
        synchronized (ym8.class) {
            if (d == null) {
                d = new ym8();
            }
            ym8 = d;
        }
        return ym8;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0096 */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(long r7, long r9) {
        /*
            java.lang.String r0 = "setDefaultCover, personId: "
            java.lang.String r1 = "GalleryScanDataManager"
            r2 = 0
            com.oplus.aiunit.vision.db1.a(r0, r9, r1, r2)
            java.lang.String r0 = " DESC"
            java.lang.String r1 = "group_id = "
            r3 = 6
            r4 = 0
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: all -> 0x0098
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0098
            r5.<init>()     // Catch: all -> 0x0098
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0098
            r6.<init>(r1)     // Catch: all -> 0x0098
            r6.append(r7)     // Catch: all -> 0x0098
            java.lang.String r7 = r6.toString()     // Catch: all -> 0x0098
            r5.append(r7)     // Catch: all -> 0x0098
            java.lang.String r7 = " AND is_default_cover = 1 "
            r5.append(r7)     // Catch: all -> 0x0098
            com.oplus.aiunit.vision.ebi$a r7 = new com.oplus.aiunit.vision.ebi$a     // Catch: all -> 0x0098
            r7.<init>()     // Catch: all -> 0x0098
            r7.f6623a = r4     // Catch: all -> 0x0098
            r8 = 8
            r7.b = r8     // Catch: all -> 0x0098
            java.lang.String[] r8 = com.oplus.aiunit.vision.yn8.f12624a     // Catch: all -> 0x0098
            r7.f = r8     // Catch: all -> 0x0098
            java.lang.String r8 = r5.toString()     // Catch: all -> 0x0098
            r7.g = r8     // Catch: all -> 0x0098
            java.lang.String r8 = "feature_is_support_pet_classify"
            boolean r8 = com.oplus.aiunit.vision.bq4.e(r8, r4, r3)     // Catch: all -> 0x0098
            if (r8 == 0) goto L_0x004a
            java.lang.String r8 = "face_cover_score"
            goto L_0x004c
        L_0x004a:
            java.lang.String r8 = "best_score"
        L_0x004c:
            java.lang.String r8 = r8.concat(r0)     // Catch: all -> 0x0098
            r7.k = r8     // Catch: all -> 0x0098
            com.oplus.aiunit.vision.e93 r8 = new com.oplus.aiunit.vision.e93     // Catch: all -> 0x0098
            r8.<init>()     // Catch: all -> 0x0098
            r7.m = r8     // Catch: all -> 0x0098
            com.oplus.aiunit.vision.ebi r8 = new com.oplus.aiunit.vision.ebi     // Catch: all -> 0x0098
            r8.<init>(r7)     // Catch: all -> 0x0098
            com.oplus.aiunit.vision.j35 r7 = com.oplus.aiunit.vision.j35.b     // Catch: all -> 0x0098
            java.lang.Object r7 = r7.c(r8)     // Catch: all -> 0x0098
            java.io.Closeable r7 = (java.io.Closeable) r7     // Catch: all -> 0x0098
            r8 = r7
            android.database.Cursor r8 = (android.database.Cursor) r8     // Catch: all -> 0x008d
            if (r8 == 0) goto L_0x0088
            int r0 = r8.getCount()     // Catch: all -> 0x008d
            if (r0 != 0) goto L_0x0072
            goto L_0x0088
        L_0x0072:
            java.util.ArrayList r8 = com.oplus.aiunit.vision.y15.a.a(r8)     // Catch: all -> 0x008d
            java.lang.Object r8 = r8.get(r4)     // Catch: all -> 0x008d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0086
            kotlin.io.CloseableKt.closeFinally(r7, r2)     // Catch: all -> 0x0096
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0096
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)     // Catch: all -> 0x0096
            goto L_0x00a4
        L_0x0086:
            r0 = move-exception
            goto L_0x0090
        L_0x0088:
            kotlin.io.CloseableKt.closeFinally(r7, r2)     // Catch: all -> 0x0098
            r8 = r2
            goto L_0x00b8
        L_0x008d:
            r8 = move-exception
            r0 = r8
            r8 = r2
        L_0x0090:
            throw r0     // Catch: all -> 0x0091
        L_0x0091:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r0)     // Catch: all -> 0x0096
            throw r1     // Catch: all -> 0x0096
        L_0x0096:
            r7 = move-exception
            goto L_0x009a
        L_0x0098:
            r7 = move-exception
            r8 = r2
        L_0x009a:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r7 = kotlin.Result.m99constructorimpl(r7)
        L_0x00a4:
            java.lang.Throwable r7 = kotlin.Result.m102exceptionOrNullimpl(r7)
            if (r7 == 0) goto L_0x00b6
            com.oplus.aiunit.vision.jp8 r0 = new com.oplus.aiunit.vision.jp8
            r0.<init>(r7)
            r7 = 4
            java.lang.String r1 = "GalleryScanPersonPetProviderHelper"
            r5 = 3
            com.oplus.aiunit.vision.kg8.s(r1, r5, r2, r0, r7)
        L_0x00b6:
            com.oplus.aiunit.vision.y15 r8 = (com.oplus.aiunit.vision.y15) r8
        L_0x00b8:
            if (r8 == 0) goto L_0x00c1
            long r0 = r8.f12357a
            int r7 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r7 != 0) goto L_0x00c1
            return
        L_0x00c1:
            if (r8 == 0) goto L_0x00c8
            long r7 = r8.f12357a
            com.oplus.aiunit.vision.yn8.v(r7, r4)
        L_0x00c8:
            r7 = 1
            com.oplus.aiunit.vision.yn8.v(r9, r7)
            com.oplus.aiunit.vision.u7n.b(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ym8.b(long, long):void");
    }

    public static <T extends cq1> HashMap<String, T> c(ArrayList<T> arrayList) {
        HashMap<String, T> hashMap = new HashMap<>();
        if (arrayList.size() > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                T t = arrayList.get(i);
                hashMap.put(t.f, t);
            }
        }
        return hashMap;
    }

    public static <T extends cq1> HashMap<String, T> d(List<T> list) {
        HashMap<String, T> hashMap = new HashMap<>();
        if (list != null && !list.isEmpty()) {
            list.forEach(new Consumer(hashMap) { // from class: com.oplus.aiunit.vision.wm8

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ HashMap f11762a;

                {
                    this.f11762a = r1;
                }

                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    cq1 cq1 = (cq1) obj;
                    this.f11762a.put(cq1.f.toLowerCase(), cq1);
                }
            });
        }
        return hashMap;
    }
}
