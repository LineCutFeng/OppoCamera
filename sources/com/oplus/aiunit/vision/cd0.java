package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumCacheSyncChecker.kt */
@SourceDebugExtension({"SMAP\nAlbumCacheSyncChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCacheSyncChecker.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheSyncChecker\n+ 2 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n76#2,4:1149\n215#3:1153\n216#3:1156\n1855#4,2:1154\n1855#4:1157\n1856#4:1159\n1855#4,2:1160\n1855#4,2:1162\n1#5:1158\n*S KotlinDebug\n*F\n+ 1 AlbumCacheSyncChecker.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheSyncChecker\n*L\n89#1:1149,4\n154#1:1153\n154#1:1156\n155#1:1154,2\n183#1:1157\n183#1:1159\n194#1:1160,2\n205#1:1162,2\n*E\n"})
/* loaded from: classes9.dex */
public final class cd0 {

    /* renamed from: a  reason: collision with root package name */
    public static final cd0 f2729a = new cd0();

    /* compiled from: AlbumCacheSyncChecker.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2730a;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.DELETE_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.INSERT_LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.UPDATE_LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2730a = iArr;
        }
    }

    public static void a(cge cge, dge dge, y6j y6j, boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        if (y6j.d) {
            cge.g(cge.h + i);
            return;
        }
        cge.f(cge.i + i);
        c(dge, i, y6j);
    }

    public static void b(cge cge, dge dge, y6j y6j, boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        cge.g(cge.h - i);
        cge.f(cge.i + i);
        c(dge, i, y6j);
    }

    public static void c(dge dge, int i, y6j y6j) {
        if (dge != null) {
            int i2 = dge.g + i;
            int i3 = 0;
            if (i2 < 0) {
                i2 = 0;
            }
            dge.g = i2;
            boolean l = y6j.l();
            boolean z = true;
            cd0 cd0 = f2729a;
            int i4 = y6j.p;
            if (l) {
                cd0.getClass();
                if (i4 > 0) {
                    i3 = 1;
                }
                if (i3 != 0) {
                    dge.f(dge.j + i);
                    return;
                }
                return;
            }
            int i5 = dge.h + i;
            if (i5 < 0) {
                i5 = 0;
            }
            dge.h = i5;
            cd0.getClass();
            if (i4 <= 0) {
                z = false;
            }
            if (z) {
                dge.e(dge.i + i);
            }
            if (y6j.e()) {
                int i6 = dge.k + i;
                if (i6 >= 0) {
                    i3 = i6;
                }
                dge.k = i3;
            } else if (((Boolean) y6j.G.getValue()).booleanValue()) {
                int i7 = dge.l + i;
                if (i7 >= 0) {
                    i3 = i7;
                }
                dge.l = i3;
            } else if (((Boolean) y6j.H.getValue()).booleanValue()) {
                int i8 = dge.m + i;
                if (i8 >= 0) {
                    i3 = i8;
                }
                dge.m = i3;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(com.oplus.aiunit.vision.dge r5, com.oplus.aiunit.vision.y6j r6, com.oplus.aiunit.vision.y6j r7) {
        /*
            com.oplus.aiunit.vision.cd0 r0 = com.oplus.aiunit.vision.cd0.f2729a
            r0.getClass()
            boolean r0 = r6.l()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0018
            int r0 = r6.p
            if (r0 <= 0) goto L_0x0013
            r0 = r2
            goto L_0x0014
        L_0x0013:
            r0 = r1
        L_0x0014:
            if (r0 == 0) goto L_0x0018
            r0 = r2
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            boolean r3 = r7.l()
            if (r3 == 0) goto L_0x002a
            int r3 = r7.p
            if (r3 <= 0) goto L_0x0025
            r3 = r2
            goto L_0x0026
        L_0x0025:
            r3 = r1
        L_0x0026:
            if (r3 == 0) goto L_0x002a
            r3 = r2
            goto L_0x002b
        L_0x002a:
            r3 = r1
        L_0x002b:
            r4 = -1
            if (r0 == r3) goto L_0x0039
            int r6 = r5.j
            if (r0 == 0) goto L_0x0033
            goto L_0x0034
        L_0x0033:
            r2 = r4
        L_0x0034:
            int r6 = r6 + r2
            r5.f(r6)
            return
        L_0x0039:
            boolean r0 = r6.l()
            if (r0 != 0) goto L_0x004a
            int r6 = r6.p
            if (r6 <= 0) goto L_0x0045
            r6 = r2
            goto L_0x0046
        L_0x0045:
            r6 = r1
        L_0x0046:
            if (r6 == 0) goto L_0x004a
            r6 = r2
            goto L_0x004b
        L_0x004a:
            r6 = r1
        L_0x004b:
            boolean r0 = r7.l()
            if (r0 != 0) goto L_0x005b
            int r7 = r7.p
            if (r7 <= 0) goto L_0x0057
            r7 = r2
            goto L_0x0058
        L_0x0057:
            r7 = r1
        L_0x0058:
            if (r7 == 0) goto L_0x005b
            r1 = r2
        L_0x005b:
            if (r6 == r1) goto L_0x0067
            int r7 = r5.i
            if (r6 == 0) goto L_0x0062
            goto L_0x0063
        L_0x0062:
            r2 = r4
        L_0x0063:
            int r7 = r7 + r2
            r5.e(r7)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cd0.d(com.oplus.aiunit.vision.dge, com.oplus.aiunit.vision.y6j, com.oplus.aiunit.vision.y6j):void");
    }

    public static Triple e(String str, int i, Map map) {
        String str2;
        b bVar;
        cge cge = (cge) map.get(Integer.valueOf(i));
        if (cge != null) {
            UseType useType = cge.q;
            UseType useType2 = UseType.UNKNOWN;
            if (useType == useType2) {
                cge.i(UseType.UPDATE);
            }
            ArrayList arrayList = cge.g;
            dge dge = null;
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            if (arrayList != null) {
                bVar = (b) arrayList.get(0);
            } else {
                bVar = null;
            }
            if (bVar instanceof dge) {
                dge = (dge) bVar;
            }
            if (dge != null) {
                if (dge.o == useType2) {
                    UseType useType3 = UseType.UPDATE;
                    Intrinsics.checkNotNullParameter(useType3, "<set-?>");
                    dge.o = useType3;
                }
                return new Triple(cge, dge, UseType.UPDATE);
            }
            kg8.c("AlbumCacheSyncChecker", 3, new pd0(i, cge));
            String str3 = cge.c;
            UseType useType4 = UseType.INSERT;
            int i2 = cge.f13970a;
            dge dge2 = new dge(i2, str3, str3, useType4);
            cge.b(i2);
            cge.a(dge2);
            return new Triple(cge, dge2, useType4);
        }
        kg8.c("AlbumCacheSyncChecker", 3, new qd0(i, str));
        if (str.length() <= 2) {
            str2 = str;
        } else {
            String substring = str.substring(2);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            str2 = substring;
        }
        int m = dm0.m(i);
        UseType useType5 = UseType.INSERT;
        cge cge2 = new cge(i, str2, str, m, useType5);
        map.put(Integer.valueOf(i), cge2);
        dge dge3 = new dge(i, str, str, useType5);
        cge2.b(i);
        cge2.a(dge3);
        return new Triple(cge2, dge3, useType5);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(com.oplus.aiunit.vision.cge r5, com.oplus.aiunit.vision.y6j r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L_0x0006
            java.lang.String r1 = r6.f12431a
            goto L_0x0007
        L_0x0006:
            r1 = r0
        L_0x0007:
            com.oplus.gallery.foundation.database.album.entry.CoverItem r2 = r5.n
            if (r2 == 0) goto L_0x0010
            java.lang.String r2 = r2.getFilePath()
            goto L_0x0011
        L_0x0010:
            r2 = r0
        L_0x0011:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            if (r1 != 0) goto L_0x005a
            com.oplus.gallery.foundation.database.album.entry.CoverItem r5 = r5.n
            if (r5 == 0) goto L_0x0021
            java.lang.String r5 = r5.getFilePath()
            goto L_0x0022
        L_0x0021:
            r5 = r0
        L_0x0022:
            r1 = 0
            if (r5 != 0) goto L_0x0026
            goto L_0x0055
        L_0x0026:
            if (r6 == 0) goto L_0x0055
            long r3 = r6.l
            boolean r3 = com.oplus.aiunit.vision.m65.I(r3)
            if (r3 == 0) goto L_0x003f
            java.lang.String r3 = r6.f12431a
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x003a
            r3 = r2
            goto L_0x003b
        L_0x003a:
            r3 = r1
        L_0x003b:
            if (r3 == 0) goto L_0x003f
            r3 = r2
            goto L_0x0040
        L_0x003f:
            r3 = r1
        L_0x0040:
            if (r3 == 0) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r6 = r0
        L_0x0044:
            if (r6 == 0) goto L_0x0055
            java.lang.String r6 = r6.f12431a
            java.lang.String r6 = com.oplus.gallery.standard_lib.file.utils.a.n(r6)
            java.lang.String r5 = com.oplus.gallery.standard_lib.file.utils.a.n(r5)
            boolean r5 = kotlin.text.StringsKt.k(r6, r5)
            goto L_0x0056
        L_0x0055:
            r5 = r1
        L_0x0056:
            if (r5 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r2 = r1
        L_0x005a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cd0.f(com.oplus.aiunit.vision.cge, com.oplus.aiunit.vision.y6j):boolean");
    }

    public static void g(cge cge, dge dge, Map map, LinkedHashMap linkedHashMap) {
        Unit unit;
        List<Pair> list = (List) map.get(OperationType.INSERT_LOCAL);
        cd0 cd0 = f2729a;
        if (list != null) {
            for (Pair pair : list) {
                Object first = pair.getFirst();
                if (!(!((y6j) first).h)) {
                    first = null;
                }
                y6j y6j = (y6j) first;
                if (y6j != null) {
                    cd0.getClass();
                    a(cge, dge, y6j, true);
                    k(y6j, new kd0(linkedHashMap, y6j));
                    OperationType operationType = OperationType.INSERT_LOCAL;
                    h(operationType, cge, dge, y6j, null);
                    j(linkedHashMap, operationType, y6j, null);
                }
            }
        }
        List<Pair> list2 = (List) map.get(OperationType.UPDATE_LOCAL);
        if (list2 != null) {
            for (Pair pair2 : list2) {
                y6j y6j2 = (y6j) pair2.getSecond();
                if (y6j2 != null) {
                    y6j y6j3 = (y6j) pair2.getFirst();
                    cd0.getClass();
                    boolean z = y6j3.h;
                    boolean z2 = y6j2.h;
                    if (!z && !z2) {
                        boolean z3 = y6j2.d;
                        boolean z4 = y6j3.d;
                        if (!z4 && !z3) {
                            d(dge, y6j3, y6j2);
                            Triple e = e("/.AllPicture", pr4.a(), linkedHashMap);
                            if (e.getThird() == UseType.INSERT) {
                                a((cge) e.getFirst(), (dge) e.getSecond(), y6j3, true);
                            } else {
                                d((dge) e.getSecond(), y6j3, y6j2);
                            }
                            l(y6j3, y6j2, new ld0(linkedHashMap, y6j3, y6j2));
                        } else if (z4 && z3) {
                            l(y6j3, y6j2, new md0(linkedHashMap, y6j3, y6j2));
                        } else if (z4) {
                            b(cge, dge, y6j2, false);
                            Triple e2 = e("/.AllPicture", pr4.a(), linkedHashMap);
                            b((cge) e2.getFirst(), (dge) e2.getSecond(), y6j2, false);
                            Triple e3 = e(pr4.w, pr4.s(), linkedHashMap);
                            a((cge) e3.getFirst(), (dge) e3.getSecond(), y6j3, true);
                            l(y6j3, y6j2, new od0(linkedHashMap, y6j3, y6j2));
                        } else {
                            b(cge, dge, y6j3, true);
                            Triple e4 = e("/.AllPicture", pr4.a(), linkedHashMap);
                            b((cge) e4.getFirst(), (dge) e4.getSecond(), y6j3, true);
                            Triple e5 = e(pr4.w, pr4.s(), linkedHashMap);
                            a((cge) e5.getFirst(), (dge) e5.getSecond(), y6j2, false);
                            l(y6j3, y6j2, new nd0(linkedHashMap, y6j3, y6j2));
                        }
                    } else if (z && z2) {
                        kg8.c("AlbumCacheSyncChecker", 5, new dd0(y6j3));
                    } else if (z) {
                        a(cge, dge, y6j2, false);
                        k(y6j2, new jd0(linkedHashMap, y6j2));
                    } else {
                        a(cge, dge, y6j3, true);
                        k(y6j3, new kd0(linkedHashMap, y6j3));
                    }
                    OperationType operationType2 = OperationType.UPDATE_LOCAL;
                    h(operationType2, cge, dge, (y6j) pair2.getFirst(), (y6j) pair2.getSecond());
                    j(linkedHashMap, operationType2, (y6j) pair2.getFirst(), (y6j) pair2.getSecond());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.c("AlbumCacheSyncChecker", 3, new sd0(pair2));
                }
            }
        }
        List<Pair> list3 = (List) map.get(OperationType.DELETE_LOCAL);
        if (list3 != null) {
            for (Pair pair3 : list3) {
                Object first2 = pair3.getFirst();
                if (!(!((y6j) first2).h)) {
                    first2 = null;
                }
                y6j y6j4 = (y6j) first2;
                if (y6j4 != null) {
                    cd0.getClass();
                    a(cge, dge, y6j4, false);
                    k(y6j4, new jd0(linkedHashMap, y6j4));
                    OperationType operationType3 = OperationType.DELETE_LOCAL;
                    h(operationType3, cge, dge, (y6j) pair3.getFirst(), null);
                    j(linkedHashMap, operationType3, (y6j) pair3.getFirst(), null);
                }
            }
        }
    }

    public static void h(OperationType operationType, cge cge, b bVar, y6j y6j, y6j y6j2) {
        if (TextUtils.isEmpty(cge.c)) {
            String str = y6j.c;
            int a2 = pr4.a();
            int i = cge.f13970a;
            if (i == a2) {
                str = "/.AllPicture";
            } else if (i == pr4.b()) {
                str = "/.AllVideos";
            } else if (i == pr4.i()) {
                str = "/.EnhanceText";
            } else if (i == pr4.k()) {
                str = "/.Favorites";
            } else if (i == pr4.h()) {
                str = "/.AllDolbySet";
            } else if (i == pr4.j()) {
                str = "/.AllFastVideo";
            } else if (i == pr4.x()) {
                str = "/.AllSlowMotion";
            } else if (i == pr4.m()) {
                str = "/.AllLogVideo";
            } else if (i == pr4.o()) {
                str = "/.AllOliveSet";
            } else if (i == pr4.l()) {
                str = "/.AllGifSet";
            } else if (i == pr4.q()) {
                str = "/.PortraitBlur";
            } else if (i == pr4.r()) {
                str = "/.AllRawSet";
            } else if (i == pr4.g()) {
                str = "/.AllCShotSet";
            } else if (i == pr4.p()) {
                str = "/.AllPanorama";
            }
            cge.c = str;
        }
        if (TextUtils.isEmpty(cge.b)) {
            cge.b = com.oplus.gallery.standard_lib.file.utils.a.i(cge.c);
        }
        if (TextUtils.isEmpty(bVar.c)) {
            bVar.c = y6j.c;
        }
        if (TextUtils.isEmpty(bVar.b)) {
            String i2 = com.oplus.gallery.standard_lib.file.utils.a.i(bVar.c);
            Intrinsics.checkNotNullExpressionValue(i2, "getBucketNameByBucketPath(...)");
            bVar.b = i2;
        }
        i(operationType, cge, y6j, y6j2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void i(com.oplus.gallery.foundation.database.trigger.operator.OperationType r12, com.oplus.aiunit.vision.cge r13, com.oplus.aiunit.vision.y6j r14, com.oplus.aiunit.vision.y6j r15) {
        /*
        // Method dump skipped, instructions count: 197
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cd0.i(com.oplus.gallery.foundation.database.trigger.operator.OperationType, com.oplus.aiunit.vision.cge, com.oplus.aiunit.vision.y6j, com.oplus.aiunit.vision.y6j):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0011, code lost:
        if (r5.e == true) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void j(java.util.LinkedHashMap r2, com.oplus.gallery.foundation.database.trigger.operator.OperationType r3, com.oplus.aiunit.vision.y6j r4, com.oplus.aiunit.vision.y6j r5) {
        /*
            com.oplus.aiunit.vision.td0 r0 = new com.oplus.aiunit.vision.td0
            r0.<init>(r2, r3, r4, r5)
            k(r4, r0)
            boolean r0 = r4.e
            if (r0 != 0) goto L_0x002f
            if (r5 == 0) goto L_0x0014
            boolean r0 = r5.e
            r1 = 1
            if (r0 != r1) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            if (r1 == 0) goto L_0x002f
            int r0 = com.oplus.aiunit.vision.pr4.k()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r2.get(r0)
            com.oplus.aiunit.vision.cge r2 = (com.oplus.aiunit.vision.cge) r2
            if (r2 == 0) goto L_0x002f
            com.oplus.aiunit.vision.cd0 r0 = com.oplus.aiunit.vision.cd0.f2729a
            r0.getClass()
            i(r3, r2, r4, r5)
        L_0x002f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cd0.j(java.util.LinkedHashMap, com.oplus.gallery.foundation.database.trigger.operator.OperationType, com.oplus.aiunit.vision.y6j, com.oplus.aiunit.vision.y6j):void");
    }

    public static void k(y6j y6j, Function2 function2) {
        function2.invoke(Integer.valueOf(pr4.a()), "/.AllPicture");
        if (y6j.d) {
            function2.invoke(Integer.valueOf(pr4.s()), pr4.w);
        }
        if (y6j.e) {
            function2.invoke(Integer.valueOf(pr4.k()), "/.Favorites");
        }
        if (y6j.l()) {
            function2.invoke(Integer.valueOf(pr4.b()), "/.AllVideos");
            if (y6j.b()) {
                function2.invoke(Integer.valueOf(pr4.h()), "/.AllDolbySet");
            }
            if (y6j.d()) {
                function2.invoke(Integer.valueOf(pr4.j()), "/.AllFastVideo");
            }
            if (y6j.k()) {
                function2.invoke(Integer.valueOf(pr4.x()), "/.AllSlowMotion");
            }
            if (y6j.f()) {
                function2.invoke(Integer.valueOf(pr4.m()), "/.AllLogVideo");
                return;
            }
            return;
        }
        if (y6j.c()) {
            function2.invoke(Integer.valueOf(pr4.i()), "/.EnhanceText");
        }
        if (y6j.g()) {
            function2.invoke(Integer.valueOf(pr4.o()), "/.AllOliveSet");
        }
        if (y6j.e()) {
            function2.invoke(Integer.valueOf(pr4.l()), "/.AllGifSet");
        }
        if (y6j.i()) {
            function2.invoke(Integer.valueOf(pr4.q()), "/.PortraitBlur");
        }
        if (y6j.j()) {
            function2.invoke(Integer.valueOf(pr4.r()), "/.AllRawSet");
        }
        if (y6j.a()) {
            function2.invoke(Integer.valueOf(pr4.g()), "/.AllCShotSet");
        }
        if (y6j.h()) {
            function2.invoke(Integer.valueOf(pr4.p()), "/.AllPanorama");
        }
    }

    public static void l(y6j y6j, y6j y6j2, Function4 function4) {
        boolean z = y6j2.e;
        boolean z2 = y6j.e;
        if (z2 || z) {
            function4.invoke(Boolean.valueOf(z2), Boolean.valueOf(z), Integer.valueOf(pr4.k()), "/.Favorites");
        }
        if (y6j.l() || y6j2.l()) {
            function4.invoke(Boolean.valueOf(y6j.l()), Boolean.valueOf(y6j2.l()), Integer.valueOf(pr4.b()), "/.AllVideos");
            if (y6j.b() || y6j2.b()) {
                function4.invoke(Boolean.valueOf(y6j.b()), Boolean.valueOf(y6j2.b()), Integer.valueOf(pr4.h()), "/.AllDolbySet");
            }
            if (y6j.d() || y6j2.d()) {
                function4.invoke(Boolean.valueOf(y6j.d()), Boolean.valueOf(y6j2.d()), Integer.valueOf(pr4.j()), "/.AllFastVideo");
            }
            if (y6j.k() || y6j2.k()) {
                function4.invoke(Boolean.valueOf(y6j.k()), Boolean.valueOf(y6j2.k()), Integer.valueOf(pr4.x()), "/.AllSlowMotion");
            }
            if (y6j.f() || y6j2.f()) {
                function4.invoke(Boolean.valueOf(y6j.f()), Boolean.valueOf(y6j2.f()), Integer.valueOf(pr4.m()), "/.AllLogVideo");
                return;
            }
            return;
        }
        if (y6j.c() || y6j2.c()) {
            function4.invoke(Boolean.valueOf(y6j.c()), Boolean.valueOf(y6j2.c()), Integer.valueOf(pr4.i()), "/.EnhanceText");
        }
        if (y6j.g() || y6j2.g()) {
            function4.invoke(Boolean.valueOf(y6j.g()), Boolean.valueOf(y6j2.g()), Integer.valueOf(pr4.o()), "/.AllOliveSet");
        }
        if (y6j.e() || y6j2.e()) {
            function4.invoke(Boolean.valueOf(y6j.e()), Boolean.valueOf(y6j2.e()), Integer.valueOf(pr4.l()), "/.AllGifSet");
        }
        if (y6j.i() || y6j2.i()) {
            function4.invoke(Boolean.valueOf(y6j.i()), Boolean.valueOf(y6j2.i()), Integer.valueOf(pr4.q()), "/.PortraitBlur");
        }
        if (y6j.j() || y6j2.j()) {
            function4.invoke(Boolean.valueOf(y6j.j()), Boolean.valueOf(y6j2.j()), Integer.valueOf(pr4.r()), "/.AllRawSet");
        }
        if (y6j.a() || y6j2.a()) {
            function4.invoke(Boolean.valueOf(y6j.a()), Boolean.valueOf(y6j2.a()), Integer.valueOf(pr4.g()), "/.AllCShotSet");
        }
        if (y6j.h() || y6j2.h()) {
            function4.invoke(Boolean.valueOf(y6j.h()), Boolean.valueOf(y6j2.h()), Integer.valueOf(pr4.p()), "/.AllPanorama");
        }
    }
}
