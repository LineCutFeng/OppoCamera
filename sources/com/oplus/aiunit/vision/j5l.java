package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ibi;
import com.oplus.aiunit.vision.yjj;
import com.oplus.andes.photos.kit.search.data.SegmentDataDateLocationType;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SqliteRequestBuilder.kt */
@SourceDebugExtension({"SMAP\nSqliteRequestBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SqliteRequestBuilder.kt\ncom/oplus/andes/photos/kit/search/request/SqliteRequestBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,820:1\n1549#2:821\n1620#2,3:822\n1747#2,3:825\n1855#2,2:828\n1747#2,3:831\n1747#2,3:834\n1774#2,4:837\n1774#2,4:841\n1855#2:845\n1855#2,2:846\n1856#2:848\n766#2:849\n857#2,2:850\n1#3:830\n*S KotlinDebug\n*F\n+ 1 SqliteRequestBuilder.kt\ncom/oplus/andes/photos/kit/search/request/SqliteRequestBuilder\n*L\n130#1:821\n130#1:822,3\n130#1:825,3\n274#1:828,2\n542#1:831,3\n543#1:834,3\n550#1:837,4\n553#1:841,4\n558#1:845\n559#1:846,2\n558#1:848\n587#1:849\n587#1:850,2\n*E\n"})
/* loaded from: classes7.dex */
public final class j5l implements zja<bbi, g5l> {

    /* renamed from: a  reason: collision with root package name */
    public static final List<Integer> f5760a = CollectionsKt.listOf((Object[]) new Integer[]{3840, 15});

    public static g5l a(bbi bbi) {
        Intrinsics.checkNotNullParameter(bbi, "queryParseData");
        g5l g5l = new g5l();
        g5l.b = 131072;
        String str = bbi.f2293a;
        Intrinsics.checkNotNullExpressionValue(str, "mRawQuery");
        g5l.e = g5l.a(131072, lt0.c(str));
        String str2 = bbi.f2293a;
        g5l.f3427a = str2;
        Intrinsics.checkNotNullExpressionValue(str2, "mRawQuery");
        g5l.c = str2;
        String str3 = bbi.f2293a;
        Intrinsics.checkNotNullExpressionValue(str3, "mRawQuery");
        g5l.d = str3;
        g5l.g = 2;
        String h = st0.h(g5l.b);
        String str4 = g5l.e;
        yzb.a("SqliteRequestBuilder", "[buildFileNameRequest] " + h + ", SQL:" + str4);
        return g5l;
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0241  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.g5l b(com.oplus.aiunit.vision.bbi r24) {
        /*
        // Method dump skipped, instructions count: 616
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j5l.b(com.oplus.aiunit.vision.bbi):com.oplus.aiunit.vision.g5l");
    }

    public static ArrayList c(String str) {
        ArrayList b = vk4.b(str, "rawQuery");
        if (!(StringsKt__StringsKt.contains$default("近30天", str, false, 2, (Object) null))) {
            return b;
        }
        g5l g5l = new g5l();
        g5l.b = 8;
        g5l.f3427a = str;
        g5l.d = "近30天";
        long currentTimeMillis = System.currentTimeMillis();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String a2 = dob.a(new Object[]{Long.valueOf((System.currentTimeMillis() - 2592000000L) / 1000), Long.valueOf(currentTimeMillis / 1000)}, 2, Locale.getDefault(), "%d,%d", "format(...)");
        g5l.c = a2;
        g5l.e = g5l.a(11, a2);
        if ("近30天".equals(str)) {
            g5l.g = 1;
        } else {
            g5l.g = 2;
        }
        String h = st0.h(g5l.b);
        String str2 = g5l.e;
        yzb.a("SqliteRequestBuilder", "[buildRecentlyRequest] " + h + ", SQL:" + str2);
        b.add(g5l);
        return b;
    }

    public static g5l d(ArrayList arrayList, float f, bbi bbi, rqj rqj) {
        int i;
        int i2;
        int i3;
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i4 = 1;
        boolean i5 = bbi.i(1);
        boolean b = gs.b(bbi);
        if (i5 && b) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    HashMap<String, List<Integer>> hashMap = ibi.b;
                    String str = ((chd) it.next()).c;
                    Intrinsics.checkNotNullExpressionValue(str, "entityStr");
                    Intrinsics.checkNotNullParameter(str, "word");
                    List<Integer> orDefault = ibi.b.getOrDefault(str, null);
                    if (orDefault != null) {
                        List<Integer> list = orDefault;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (Number number : list) {
                                if (number.intValue() == 1) {
                                    z8 = true;
                                    continue;
                                } else {
                                    z8 = false;
                                    continue;
                                }
                                if (z8) {
                                    z7 = true;
                                    continue;
                                    break;
                                }
                            }
                        }
                    }
                    z7 = false;
                    continue;
                    if (z7) {
                        z4 = true;
                        break;
                    }
                }
            }
            z4 = false;
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if ((((chd) it2.next()).f2796a & 61440) > 0) {
                        z6 = true;
                        continue;
                    } else {
                        z6 = false;
                        continue;
                    }
                    if (z6) {
                        z5 = true;
                        break;
                    }
                }
            }
            z5 = false;
            if (!z4 && z5) {
                yzb.a("SqliteRequestBuilder", "[buildRequest] fail, hasColorEntity=" + z4 + ", hasLabelEntity=" + z5);
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator it3 = arrayList.iterator();
            i = 0;
            while (it3.hasNext()) {
                if (Intrinsics.areEqual(((chd) it3.next()).b, "image") && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (arrayList.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it4 = arrayList.iterator();
            i2 = 0;
            while (it4.hasNext()) {
                if (((chd) it4.next()).f2796a == 2097152) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3 && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        Iterator it5 = arrayList.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it5.hasNext()) {
            List<Integer> list2 = ((chd) it5.next()).g;
            Intrinsics.checkNotNullExpressionValue(list2, "namesakeEntityTypes");
            for (Integer num : list2) {
                Intrinsics.checkNotNull(num);
                if (mt0.a(num.intValue()) != null) {
                    if (num.intValue() == 3145728 || num.intValue() == 2097152) {
                        i6++;
                    } else {
                        i7++;
                    }
                }
            }
        }
        if ((i6 == 0 && i7 == 0) || i == (i3 = i6 + i7) || i2 == i3) {
            return null;
        }
        if (bbi.i(6) || bbi.i(7)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                chd chd = (chd) obj;
                if (chd.f2796a == 3145728 || chd.g.contains(32)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    arrayList2.add(obj);
                }
            }
        } else {
            arrayList2 = arrayList;
        }
        SegmentDataDateLocationType b2 = bbi.b();
        if (b2 == SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION) {
            i4 = 3;
        } else if (b2 == SegmentDataDateLocationType.ONLY_LOCATION_SPECIAL_LABEL || b2 == SegmentDataDateLocationType.DATE_AND_LOCATION_SPECIAL_LABEL) {
            i4 = 2;
        }
        return e(false, arrayList2, f, rqj, i4, bbi);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0306, code lost:
        com.oplus.aiunit.vision.yzb.h(r10, "[buildMultiKeywordSql] fieldList.size != 2.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03cb, code lost:
        com.oplus.aiunit.vision.yzb.h(r10, "[buildMultiKeywordSql] resolution.length < 1 || resolution.length > 2");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03d2, code lost:
        com.oplus.aiunit.vision.yzb.h(r10, "[buildMultiKeywordSql] fieldList.size != 2.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x047e, code lost:
        if (r0.length() <= 2) goto L_0x0498;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0484, code lost:
        if (r12.length() <= 0) goto L_0x048c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0486, code lost:
        r2 = r12;
        r2.append(" AND ");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x048c, code lost:
        r2 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x048e, code lost:
        r2.append("(");
        r2.append((java.lang.CharSequence) r0);
        r2.append(")");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x0498, code lost:
        r2 = r12;
     */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01b2  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.g5l e(boolean r32, java.util.List r33, float r34, com.oplus.aiunit.vision.rqj r35, int r36, com.oplus.aiunit.vision.bbi r37) {
        /*
        // Method dump skipped, instructions count: 1345
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j5l.e(boolean, java.util.List, float, com.oplus.aiunit.vision.rqj, int, com.oplus.aiunit.vision.bbi):com.oplus.aiunit.vision.g5l");
    }

    public static g5l g(int i, int i2, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        Intrinsics.checkNotNullParameter(str2, "entityValue");
        Intrinsics.checkNotNullParameter(str3, "completedQuery");
        g5l g5l = new g5l();
        g5l.f3427a = str;
        g5l.b = i;
        g5l.c = str2;
        g5l.d = str3;
        g5l.e = g5l.a(i, str2);
        g5l.g = i2;
        String h = st0.h(i);
        String str4 = g5l.e;
        yzb.a("SqliteRequestBuilder", "[buildSingleWordSqlRequest] " + h + ", SQL:" + str4);
        return g5l;
    }

    public static boolean h(rqj rqj, int i, int i2) {
        float f;
        float f2;
        if (rqj.g != null) {
            int i3 = rqj.u - i;
            int i4 = rqj.t;
            int i5 = i4 - i2;
            if (i3 <= 0) {
                f2 = 1.0f;
            } else {
                f2 = ((float) i5) / ((float) i3);
            }
            float f3 = pq4.f8611a.u;
            StringBuilder a2 = bl2.a("[buildMultiWordSqlRequest2] sensitiveCount: ", rqj.q, ", keyLabelNerCount: ", i4, ", semanticTermCount: ");
            a2.append(i3);
            a2.append(", semanticClarityRatio: ");
            a2.append(f2);
            a2.append(", semanticClarityThreshold: ");
            a2.append(f3);
            yzb.a("SqliteRequestBuilder", a2.toString());
            yzb.a("SqliteRequestBuilder", "[canBuildMultiRequestByIdf] semanticTermCount=" + i3 + ", semanticClarityRatio=" + f2 + ", semanticClarityThreshold=" + f3);
            if (i3 <= 2) {
                if (f2 >= 1.0f) {
                    return true;
                }
            } else if (f2 >= f3) {
                return true;
            }
            return false;
        }
        int i6 = rqj.s;
        if (i6 <= 0) {
            f = 0.0f;
        } else {
            f = ((float) rqj.p) / ((float) i6);
        }
        float f4 = pq4.f8611a.t;
        StringBuilder a3 = bl2.a("[buildMultiWordSqlRequest2] sensitiveCount: ", rqj.q, ", abnormalCount: ", rqj.p, ", semanticTermCount: ");
        a3.append(i6);
        a3.append(", semanticAmbiguityRatio: ");
        a3.append(f);
        a3.append(", semanticAmbiguityThreshold: ");
        a3.append(f4);
        yzb.a("SqliteRequestBuilder", a3.toString());
        if (i6 <= 2) {
            if (f <= 0.0f) {
                return true;
            }
            yzb.a("SqliteRequestBuilder", "[canBuildMultiRequest] false: semanticTermCount(" + i6 + ") <= 2 && semanticAmbiguityRatio(" + f + ") > 0f.");
        } else if (f <= f4) {
            return true;
        } else {
            yzb.a("SqliteRequestBuilder", "[canBuildMultiRequest] false: semanticTermCount(" + i6 + ") > 2 && semanticAmbiguityRatio(" + f + ") > semanticAmbiguityThreshold(" + f4 + ").");
        }
        return false;
    }

    public final List<g5l> f(bbi bbi) {
        String str;
        ArrayList arrayList;
        String str2;
        String str3;
        ArrayList arrayList2;
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        int i;
        ArrayList arrayList3;
        String str4;
        String str5;
        int i2;
        String str6;
        boolean z4;
        g5l g5l;
        int i3;
        boolean z5;
        boolean z6;
        ArrayList arrayList4;
        String str7;
        char c;
        boolean z7;
        Intrinsics.checkNotNullParameter(bbi, "queryParseData");
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = bbi.c;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "mRawQuery";
            if (i4 >= size) {
                break;
            }
            y9i y9i = (y9i) arrayList6.get(i4);
            if (y9i.a()) {
                c = 1;
            } else {
                c = 2;
            }
            int i5 = y9i.b;
            char c2 = c;
            if ((i5 & 3840) > 0) {
                if (!y9i.a() || i5 == 1792) {
                    c2 = 0;
                } else if (bbi.i(5)) {
                    c2 = 2;
                } else {
                    c2 = 1;
                }
            }
            char c3 = c2;
            if ((i5 & 15) > 0) {
                c3 = y9i.a();
            }
            String str8 = y9i.f12460a;
            Intrinsics.checkNotNullExpressionValue(str8, str);
            String str9 = y9i.c;
            Intrinsics.checkNotNullExpressionValue(str9, "mEntityValue");
            String str10 = y9i.d;
            Intrinsics.checkNotNullExpressionValue(str10, "mCompletedQuery");
            int i6 = c3 ? 1 : 0;
            int i7 = c3 ? 1 : 0;
            int i8 = c3 ? 1 : 0;
            g5l g = g(i5, i6, str8, str9, str10);
            String str11 = g.e;
            Intrinsics.checkNotNullExpressionValue(str11, "mQuerySql");
            if (str11.length() > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7) {
                arrayList5.add(g);
            }
            i4++;
        }
        String str12 = "[buildSqliteRequest] completionRequests: " + arrayList5;
        String str13 = "SqliteRequestBuilder";
        yzb.a(str13, str12);
        Lazy<yjj> lazy = yjj.b;
        yjj a2 = yjj.b.a();
        mvi mvi = mvi.c;
        d9l d9l = d9l.c;
        q8l q8l = q8l.c;
        a2.b(mvi, d9l, q8l, -1, str12);
        float f2 = pq4.f8611a.t;
        int i9 = 4096;
        String str14 = "segmentCompleteRepeat(...)";
        if (f2 < 0.0f || f2 > 1.0f) {
            str3 = str13;
            arrayList = arrayList5;
            str2 = str;
            String str15 = str14;
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = bbi.b;
            if (arrayList8 != null) {
                int size2 = arrayList8.size();
                int i10 = 0;
                while (i10 < size2) {
                    rqj rqj = (rqj) bbi.b.get(i10);
                    int size3 = rqj.f9581a.size();
                    Boolean m = bbi.m();
                    Intrinsics.checkNotNullExpressionValue(m, str15);
                    if (m.booleanValue()) {
                        yzb.a(str3, "[buildMultiWordSqlRequest] segment and Completion are repeated");
                    } else {
                        if (size3 == 0) {
                            f = 1.0f;
                        } else {
                            f = ((float) rqj.p) / ((float) size3);
                        }
                        float f3 = pq4.f8611a.t;
                        StringBuilder a3 = bl2.a("[buildMultiWordSqlRequest] sensitiveCount: ", rqj.q, ", abnormalCount: ", rqj.p, ", termsCount: ");
                        a3.append(size3);
                        a3.append(", semanticAmbiguityRatio: ");
                        a3.append(f);
                        a3.append(", SemanticAmbiguityThreshold: ");
                        a3.append(f3);
                        yzb.a(str3, a3.toString());
                        if (!pq4.f8611a.z && rqj.q > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 || f > f3) {
                            yzb.a(str3, "[buildMultiWordSqlRequest] segmentData.disableWithSensitiveWord || semanticAmbiguityRatio > semanticAmbiguityThreshold");
                        } else {
                            List<chd> list = rqj.e;
                            Intrinsics.checkNotNullExpressionValue(list, "nerEntities");
                            Intrinsics.checkNotNull(rqj);
                            if (bbi.b() == SegmentDataDateLocationType.NOT_ONLY_DATE_AND_LOCATION) {
                                i = 3;
                            } else {
                                i = 1;
                            }
                            g5l e = e(true, list, 0.5f, rqj, i, bbi);
                            yzb.a(str3, "[buildMultiWordSqlRequest] " + st0.h(e.b) + ", SQL:" + e.e);
                            arrayList7.add(e);
                        }
                    }
                    i10++;
                    str15 = str15;
                }
                yzb.a(str3, "[buildMultiWordSqlRequest] sqliteRequestList: " + arrayList7);
            }
            arrayList2 = arrayList7;
            z2 = true;
            z = false;
        } else {
            arrayList2 = new ArrayList();
            ArrayList arrayList9 = bbi.b;
            if (arrayList9 == null) {
                z2 = true;
                z = false;
                str3 = str13;
                arrayList = arrayList5;
                str2 = str;
            } else {
                int size4 = arrayList9.size();
                int i11 = 0;
                while (i11 < size4) {
                    rqj rqj2 = (rqj) bbi.b.get(i11);
                    Boolean m2 = bbi.m();
                    Intrinsics.checkNotNullExpressionValue(m2, str14);
                    if (m2.booleanValue()) {
                        yzb.a(str13, "[buildMultiWordSqlRequest2] segment and Completion are repeated");
                    } else {
                        rqj2.getClass();
                        if (!pq4.f8611a.z && rqj2.q > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            yzb.a(str13, "[buildMultiWordSqlRequest2] segmentData.disableWithSensitiveWord() == true");
                        } else {
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = new ArrayList();
                            Iterator<chd> it = rqj2.e.iterator();
                            while (it.hasNext()) {
                                chd next = it.next();
                                boolean contains = next.g.contains(Integer.valueOf(i9));
                                ArrayList arrayList13 = new ArrayList();
                                int size5 = next.g.size();
                                int i12 = 0;
                                while (i12 < size5) {
                                    Integer num = next.g.get(i12);
                                    String str16 = next.h.get(i12);
                                    Iterator<Integer> it2 = f5760a.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z6 = false;
                                            break;
                                        }
                                        int intValue = it2.next().intValue();
                                        Intrinsics.checkNotNull(num);
                                        if ((intValue & num.intValue()) > 0) {
                                            z6 = true;
                                            break;
                                        }
                                    }
                                    if (!contains || !z6) {
                                        arrayList4 = arrayList5;
                                        str7 = str14;
                                    } else {
                                        arrayList4 = arrayList5;
                                        arrayList13.add(Integer.valueOf(i12));
                                        chd chd = new chd();
                                        str7 = str14;
                                        chd.f2796a = next.f2796a;
                                        chd.b = next.b;
                                        chd.c = next.c;
                                        chd.d = next.d;
                                        chd.e = next.e;
                                        chd.f = next.f;
                                        chd.g = next.g;
                                        chd.h = next.h;
                                        chd.i = next.i;
                                        chd.j = next.j;
                                        chd.k = next.k;
                                        chd.g = CollectionsKt.listOf(num);
                                        chd.h = CollectionsKt.listOf(str16);
                                        arrayList12.add(chd);
                                    }
                                    i12++;
                                    size5 = size5;
                                    str14 = str7;
                                    str = str;
                                    arrayList5 = arrayList4;
                                }
                                if (!arrayList13.isEmpty()) {
                                    Comparator reverseOrder = Collections.reverseOrder();
                                    Intrinsics.checkNotNullExpressionValue(reverseOrder, "reverseOrder(...)");
                                    CollectionsKt.sortWith(arrayList13, reverseOrder);
                                    Iterator it3 = arrayList13.iterator();
                                    while (it3.hasNext()) {
                                        Integer num2 = (Integer) it3.next();
                                        Intrinsics.checkNotNull(num2);
                                        if (num2.intValue() >= 0 && num2.intValue() < next.g.size()) {
                                            next.g.remove(num2.intValue());
                                            next.h.remove(num2.intValue());
                                        }
                                    }
                                }
                                if (!contains) {
                                    arrayList10.add(next);
                                } else {
                                    arrayList11.add(next);
                                }
                                i9 = 4096;
                                it = it;
                                size4 = size4;
                                str14 = str14;
                                str = str;
                                arrayList5 = arrayList5;
                            }
                            arrayList3 = arrayList5;
                            str4 = str;
                            str5 = str14;
                            i2 = size4;
                            arrayList12.size();
                            int size6 = arrayList12.size();
                            Intrinsics.checkNotNull(rqj2);
                            double d = 0.001d;
                            if (h(rqj2, size6, size6) && (!arrayList12.isEmpty())) {
                                yzb.a(str13, "[buildMultiWordSqlRequest2] canBuildMultiAlterRequest == true");
                                int size7 = arrayList11.size();
                                int i13 = 0;
                                while (i13 < size7) {
                                    Object obj = arrayList11.get(i13);
                                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                    chd chd2 = (chd) obj;
                                    Iterator it4 = arrayList12.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            i3 = size7;
                                            z5 = false;
                                            break;
                                        }
                                        i3 = size7;
                                        if (Intrinsics.areEqual(((chd) it4.next()).c, chd2.c)) {
                                            z5 = true;
                                            break;
                                        }
                                        size7 = i3;
                                    }
                                    if (!z5) {
                                        ArrayList arrayList14 = new ArrayList(arrayList10);
                                        arrayList14.add(chd2);
                                        arrayList14.addAll(arrayList12);
                                        g5l d2 = d(arrayList14, (float) (((((double) i13) * d) - (((double) arrayList11.size()) * 5.0E-4d)) + ((double) 1)), bbi, rqj2);
                                        if (d2 != null) {
                                            d2.h = 2;
                                        }
                                        if (d2 != null) {
                                            arrayList2.add(d2);
                                        }
                                    }
                                    i13++;
                                    d = 0.001d;
                                    size7 = i3;
                                }
                            }
                            if (!h(rqj2, 0, 0)) {
                                yzb.a(str13, "[buildMultiWordSqlRequest2] canBuildMultiRequest == false");
                                str6 = str13;
                                i11++;
                                i9 = 4096;
                                str13 = str6;
                                size4 = i2;
                                str14 = str5;
                                str = str4;
                                arrayList5 = arrayList3;
                            } else {
                                ArrayList arrayList15 = new ArrayList();
                                int size8 = arrayList11.size();
                                if (size8 == 0) {
                                    str6 = str13;
                                    arrayList10.addAll(arrayList12);
                                    g5l d3 = d(arrayList10, 0.5f, bbi, rqj2);
                                    if (d3 != null) {
                                        d3.h = 1;
                                    }
                                    if (d3 != null) {
                                        arrayList15.add(d3);
                                    }
                                } else if (size8 != 1) {
                                    int size9 = arrayList11.size();
                                    int i14 = 0;
                                    while (i14 < size9) {
                                        Object obj2 = arrayList11.get(i14);
                                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                        ArrayList arrayList16 = new ArrayList(arrayList10);
                                        arrayList16.add((chd) obj2);
                                        g5l d4 = d(arrayList16, (float) ((((double) i14) * 0.001d) - (((double) arrayList11.size()) * 5.0E-4d)), bbi, rqj2);
                                        if (d4 != null) {
                                            d4.h = 1;
                                        }
                                        if (d4 != null) {
                                            arrayList15.add(d4);
                                        }
                                        i14++;
                                        str13 = str13;
                                    }
                                    str6 = str13;
                                } else {
                                    Object obj3 = arrayList11.get(0);
                                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                    chd chd3 = (chd) obj3;
                                    HashMap<String, List<Integer>> hashMap = ibi.b;
                                    String str17 = chd3.c;
                                    Intrinsics.checkNotNullExpressionValue(str17, "entityStr");
                                    if (ibi.a.a(str17)) {
                                        ArrayList arrayList17 = new ArrayList(arrayList10);
                                        arrayList17.add(chd3);
                                        str6 = str13;
                                        g5l e2 = e(true, arrayList17, 0.5f, rqj2, 3, bbi);
                                        e2.h = 1;
                                        arrayList15.add(e2);
                                        arrayList17.remove(chd3);
                                        ArrayList arrayList18 = new ArrayList();
                                        Iterator it5 = arrayList12.iterator();
                                        while (it5.hasNext()) {
                                            chd chd4 = (chd) it5.next();
                                            Intrinsics.checkNotNull(chd4);
                                            arrayList17.add(chd4);
                                            if (chd4.g.stream().anyMatch(new h5l(i5l.INSTANCE, 0))) {
                                                g5l = e(true, arrayList17, 0.5f, rqj2, 2, bbi);
                                            } else {
                                                g5l = e(true, arrayList17, 0.5f, rqj2, 1, bbi);
                                            }
                                            g5l.h = 1;
                                            arrayList15.add(g5l);
                                            arrayList18.add(chd4);
                                        }
                                        arrayList17.removeAll(arrayList18);
                                    } else {
                                        str6 = str13;
                                        Iterator it6 = arrayList12.iterator();
                                        while (it6.hasNext()) {
                                            chd chd5 = (chd) it6.next();
                                            List<Integer> list2 = chd3.g;
                                            List<Integer> list3 = chd5.g;
                                            Intrinsics.checkNotNullExpressionValue(list3, "namesakeEntityTypes");
                                            list2.addAll(list3);
                                            List<String> list4 = chd3.h;
                                            List<String> list5 = chd5.h;
                                            Intrinsics.checkNotNullExpressionValue(list5, "namesakeEntityValues");
                                            list4.addAll(list5);
                                        }
                                        arrayList10.add(chd3);
                                        g5l d5 = d(arrayList10, 0.5f, bbi, rqj2);
                                        if (d5 != null) {
                                            d5.h = 1;
                                        }
                                        if (d5 != null) {
                                            arrayList15.add(d5);
                                        }
                                    }
                                }
                                arrayList2.addAll(arrayList15);
                                i11++;
                                i9 = 4096;
                                str13 = str6;
                                size4 = i2;
                                str14 = str5;
                                str = str4;
                                arrayList5 = arrayList3;
                            }
                        }
                    }
                    arrayList3 = arrayList5;
                    str4 = str;
                    str5 = str14;
                    i2 = size4;
                    str6 = str13;
                    i11++;
                    i9 = 4096;
                    str13 = str6;
                    size4 = i2;
                    str14 = str5;
                    str = str4;
                    arrayList5 = arrayList3;
                }
                str3 = str13;
                arrayList = arrayList5;
                str2 = str;
                z2 = true;
                z = false;
                yzb.a(str3, "[buildMultiWordSqlRequest2] sqliteRequestList: " + arrayList2);
            }
        }
        String str18 = "[buildSqliteRequest] multiSegmentsRequests: " + arrayList2;
        yzb.a(str3, str18);
        Lazy<yjj> lazy2 = yjj.b;
        yjj.b.a().b(mvi, d9l, q8l, -1, str18);
        ArrayList arrayList19 = new ArrayList();
        arrayList19.addAll(arrayList);
        arrayList19.addAll(arrayList2);
        String e3 = av8.e(bbi);
        if (e3 != null) {
            g5l g5l2 = new g5l();
            g5l2.b = 16384;
            g5l2.f3427a = bbi.f2293a;
            g5l2.e = g5l.a(4096, e3);
            g5l2.c = e3;
            String str19 = bbi.f2293a;
            Intrinsics.checkNotNullExpressionValue(str19, str2);
            g5l2.d = str19;
            g5l2.g = 3;
            ArrayList arrayList20 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList19, 10));
            Iterator it7 = arrayList19.iterator();
            while (it7.hasNext()) {
                arrayList20.add(((g5l) it7.next()).e);
            }
            if (!arrayList20.isEmpty()) {
                Iterator it8 = arrayList20.iterator();
                while (it8.hasNext()) {
                    if (Intrinsics.areEqual((String) it8.next(), g5l2.e)) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                arrayList19.add(g5l2);
            }
        }
        return arrayList19;
    }
}
