package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AccessManager.kt */
@SourceDebugExtension({"SMAP\nAccessManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessManager.kt\ncom/oplus/andes/photos/kit/utils/AccessManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,384:1\n1#2:385\n2661#3,7:386\n1747#3,3:393\n1083#4,2:396\n*S KotlinDebug\n*F\n+ 1 AccessManager.kt\ncom/oplus/andes/photos/kit/utils/AccessManager\n*L\n198#1:386,7\n364#1:393,3\n381#1:396,2\n*E\n"})
/* loaded from: classes7.dex */
public final class gs {
    @JvmStatic
    public static final boolean a(bbi bbi) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(bbi, "queryParseData");
        ArrayList arrayList2 = bbi.b;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it = bbi.b.iterator();
            while (it.hasNext()) {
                rqj rqj = (rqj) it.next();
                ArrayList arrayList3 = rqj.f9581a;
                if (!(arrayList3 == null || (arrayList = rqj.b) == null || arrayList3.size() != arrayList.size())) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        String str = (String) arrayList3.get(i);
                        List list = (List) arrayList.get(i);
                        Intrinsics.checkNotNull(str);
                        int i2 = 0;
                        while (true) {
                            if (i2 >= str.length()) {
                                z = false;
                                break;
                            } else if (Character.isDigit(str.charAt(i2))) {
                                z = true;
                                break;
                            } else {
                                i2++;
                            }
                        }
                        if (z) {
                            Intrinsics.checkNotNull(list);
                            List<Integer> list2 = list;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                for (Integer num : list2) {
                                    if ((num.intValue() & 15) > 0) {
                                        z3 = true;
                                        continue;
                                    } else {
                                        z3 = false;
                                        continue;
                                    }
                                    if (z3) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                            if (!z2) {
                                return true;
                            }
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean b(bbi bbi) {
        boolean z;
        y8l y8l;
        Intrinsics.checkNotNullParameter(bbi, "queryParseData");
        String b = lda.b("[isCaptionSearchEnable] true, query: ", bbi.f2293a);
        long currentTimeMillis = System.currentTimeMillis();
        if (!pq4.f8611a.f) {
            b = if3.a("[isCaptionSearchEnable] false, query: ", bbi.f2293a, ", isCaptionSearchEnabled() == false");
            z = false;
        } else {
            z = true;
        }
        yzb.a("AccessManager", b);
        Lazy<yjj> lazy = yjj.b;
        yjj a2 = yjj.b.a();
        at0 at0 = at0.c;
        if (z) {
            y8l = d9l.c;
        } else {
            y8l = z8l.c;
        }
        a2.b(at0, y8l, q8l.c, System.currentTimeMillis() - currentTimeMillis, b);
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0082  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean c() {
        /*
            com.oplus.aiunit.vision.nn5 r0 = com.oplus.aiunit.vision.nn5.b.f7665a
            boolean r1 = r0.h
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x000c
            java.lang.String r1 = "[isDmpSearchEnable] false, temporaryDmpEnable==false."
            r4 = r2
            goto L_0x000e
        L_0x000c:
            r1 = 0
            r4 = r3
        L_0x000e:
            com.oplus.dmp.sdk.SearchManager r5 = r0.f7663a
            java.lang.String r6 = "DmpProxy"
            if (r5 != 0) goto L_0x001a
            java.lang.String r5 = "[isRemoteServiceAvailable] mSearchManager == null."
            com.oplus.aiunit.vision.yzb.h(r6, r5)
            goto L_0x0025
        L_0x001a:
            boolean r5 = r5.isRemoteServiceAvailable()
            if (r5 != 0) goto L_0x0027
            java.lang.String r5 = "[isRemoteServiceAvailable] mSearchManager.isRemoteServiceAvailable() == false."
            com.oplus.aiunit.vision.yzb.h(r6, r5)
        L_0x0025:
            r5 = r2
            goto L_0x002d
        L_0x0027:
            java.lang.String r5 = "[isRemoteServiceAvailable] isRemoteServiceAvailable == true."
            com.oplus.aiunit.vision.yzb.a(r6, r5)
            r5 = r3
        L_0x002d:
            if (r5 != 0) goto L_0x0032
            java.lang.String r1 = "[isDmpSearchEnable] false, RemoteService unavailable."
            r4 = r2
        L_0x0032:
            com.oplus.aiunit.vision.zu0 r5 = com.oplus.aiunit.vision.pq4.f8611a
            boolean r5 = r5.b
            if (r5 != 0) goto L_0x003b
            java.lang.String r1 = "[isDmpSearchEnable] false, ConfigProvider.isIndexSearchEnabled==false."
            r4 = r2
        L_0x003b:
            float r5 = r0.g
            com.oplus.aiunit.vision.p8a r7 = r0.e
            float r7 = r7.a()
            int r5 = java.lang.Float.compare(r5, r7)
            if (r5 < 0) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r3 = r2
        L_0x004b:
            java.lang.String r5 = "[isSyncDataReachesThreshold] "
            java.lang.String r7 = ", mCurrentSyncRatio: "
            java.lang.StringBuilder r5 = com.oplus.aiunit.vision.ddo.a(r5, r3, r7)
            float r7 = r0.g
            r5.append(r7)
            java.lang.String r7 = ", dataSyncThreshold: "
            r5.append(r7)
            com.oplus.aiunit.vision.p8a r7 = r0.e
            float r7 = r7.a()
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.yzb.a(r6, r5)
            if (r3 != 0) goto L_0x0072
            java.lang.String r1 = "[isDmpSearchEnable] false, isSyncDataReachesThreshold==false."
            r4 = r2
        L_0x0072:
            java.lang.String r3 = "media_index"
            com.oplus.aiunit.vision.m0b r0 = r0.b(r3)
            if (r0 != 0) goto L_0x007e
            java.lang.String r1 = "[isDmpSearchEnable] false, IndexProvider == null."
            r9 = r1
            goto L_0x0080
        L_0x007e:
            r9 = r1
            r2 = r4
        L_0x0080:
            if (r9 == 0) goto L_0x0098
            java.lang.String r0 = "AccessManager"
            com.oplus.aiunit.vision.yzb.a(r0, r9)
            kotlin.Lazy<com.oplus.aiunit.vision.yjj> r0 = com.oplus.aiunit.vision.yjj.b
            com.oplus.aiunit.vision.yjj r3 = com.oplus.aiunit.vision.yjj.b.a()
            com.oplus.aiunit.vision.ct0 r4 = com.oplus.aiunit.vision.ct0.c
            com.oplus.aiunit.vision.z8l r5 = com.oplus.aiunit.vision.z8l.c
            com.oplus.aiunit.vision.q8l r6 = com.oplus.aiunit.vision.q8l.c
            r7 = -1
            r3.b(r4, r5, r6, r7, r9)
        L_0x0098:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gs.c():boolean");
    }

    @JvmStatic
    public static final boolean d() {
        boolean z;
        String str;
        y8l y8l;
        if (!pq4.f8611a.c) {
            str = "[isSqliteSearchEnable] false(isSqliteSearchEnabled==false).";
            z = false;
        } else {
            str = "[isSqliteSearchEnable] true.";
            z = true;
        }
        yzb.a("AccessManager", str);
        Lazy<yjj> lazy = yjj.b;
        yjj a2 = yjj.b.a();
        et0 et0 = et0.c;
        if (z) {
            y8l = d9l.c;
        } else {
            y8l = z8l.c;
        }
        a2.b(et0, y8l, q8l.c, -1, str);
        return z;
    }
}
