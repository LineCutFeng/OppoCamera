package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.rue;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: TypeFilterUtils.kt */
@SourceDebugExtension({"SMAP\nTypeFilterUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeFilterUtils.kt\ncom/oplus/gallery/business_lib/model/data/utils/TypeFilterUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,272:1\n1747#2,3:273\n766#2:276\n857#2,2:277\n766#2:279\n857#2,2:280\n766#2:282\n857#2,2:283\n766#2:285\n857#2,2:286\n766#2:288\n857#2,2:289\n766#2:291\n857#2,2:292\n766#2:294\n857#2,2:295\n766#2:297\n857#2,2:298\n766#2:300\n857#2,2:301\n766#2:303\n857#2,2:304\n766#2:306\n857#2,2:307\n766#2:309\n857#2,2:310\n766#2:312\n857#2,2:313\n766#2:315\n857#2,2:316\n766#2:318\n857#2,2:319\n766#2:321\n857#2,2:322\n766#2:324\n857#2,2:325\n766#2:327\n857#2,2:328\n1747#2,3:330\n1747#2,3:333\n1855#2,2:336\n766#2:338\n857#2,2:339\n1549#2:341\n1620#2,3:342\n*S KotlinDebug\n*F\n+ 1 TypeFilterUtils.kt\ncom/oplus/gallery/business_lib/model/data/utils/TypeFilterUtils\n*L\n68#1:273,3\n84#1:276\n84#1:277,2\n88#1:279\n88#1:280,2\n95#1:282\n95#1:283,2\n102#1:285\n102#1:286,2\n108#1:288\n108#1:289,2\n114#1:291\n114#1:292,2\n120#1:294\n120#1:295,2\n126#1:297\n126#1:298,2\n132#1:300\n132#1:301,2\n138#1:303\n138#1:304,2\n144#1:306\n144#1:307,2\n150#1:309\n150#1:310,2\n156#1:312\n156#1:313,2\n163#1:315\n163#1:316,2\n170#1:318\n170#1:319,2\n177#1:321\n177#1:322,2\n184#1:324\n184#1:325,2\n191#1:327\n191#1:328,2\n203#1:330,3\n204#1:333,3\n221#1:336,2\n265#1:338\n265#1:339,2\n268#1:341\n268#1:342,3\n*E\n"})
/* loaded from: classes8.dex */
public final class z1n {

    /* renamed from: a  reason: collision with root package name */
    public static final rue f12811a;

    static {
        rue rue = new rue();
        f12811a = rue;
        rue.a(1, t1l.M1.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(0, t1l.N1.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(1, z1l.b.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(0, z1l.c.e(ProxyConfig.MATCH_ALL_SCHEMES));
        String[] l = fue.l("/local/encrypt/image/item/*");
        rue.a aVar = rue.b;
        rue.a aVar2 = aVar;
        for (String str : l) {
            aVar2 = aVar2.a(str);
        }
        aVar2.b = 1;
        for (String str2 : fue.l("/local/encrypt/video/item/*")) {
            aVar = aVar.a(str2);
        }
        aVar.b = 0;
        rue.a(1, v1l.f.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(0, v1l.g.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(1, a5h.u0.e(ProxyConfig.MATCH_ALL_SCHEMES));
        rue.a(0, u5h.r0.e(ProxyConfig.MATCH_ALL_SCHEMES));
    }

    @JvmStatic
    public static final fue a(int i, fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        if ((i & 2048) != 0) {
            return b2l.a(fue, "FilterLocal");
        }
        return fue;
    }

    @JvmStatic
    public static final ArrayList b(List list) {
        ArrayList a2 = k90.a(list, "itemPaths");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fue fue = (fue) it.next();
            if (i(fue)) {
                a2.add(fue);
            }
        }
        return a2;
    }

    @JvmStatic
    public static final int c(List<fue> list) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(list, "paths");
        List<fue> list2 = list;
        boolean z3 = list2 instanceof Collection;
        if (!z3 || !list2.isEmpty()) {
            for (fue fue : list2) {
                String fue2 = fue.toString();
                Intrinsics.checkNotNullExpressionValue(fue2, "toString(...)");
                if (StringsKt__StringsKt.contains$default(fue2, "image", false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z3 || !list2.isEmpty()) {
            for (fue fue3 : list2) {
                String fue4 = fue3.toString();
                Intrinsics.checkNotNullExpressionValue(fue4, "toString(...)");
                if (StringsKt__StringsKt.contains$default(fue4, "video", false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z && z2) {
            return 3;
        }
        if (z) {
            return 1;
        }
        if (z2) {
            return 2;
        }
        return 0;
    }

    @JvmStatic
    public static final int d(int i, fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        ConcurrentHashMap<String, fue> concurrentHashMap = b2l.f2197a;
        Intrinsics.checkNotNullParameter(fue, "path");
        if (Intrinsics.areEqual(b2l.b.get(fue.toString()), "FilterLocal")) {
            return i | 2048;
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003d A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x000e A[SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int e(java.lang.Iterable r7) {
        /*
            java.lang.String r0 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x000e:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L_0x0041
            java.lang.Object r1 = r7.next()
            r2 = r1
            com.oplus.aiunit.vision.fue r2 = (com.oplus.aiunit.vision.fue) r2
            com.oplus.gallery.business_lib.model.data.base.MediaObject r2 = com.oplus.aiunit.vision.j45.g(r2)
            boolean r3 = r2 instanceof com.oplus.aiunit.vision.qlc
            if (r3 == 0) goto L_0x0026
            com.oplus.aiunit.vision.qlc r2 = (com.oplus.aiunit.vision.qlc) r2
            goto L_0x0027
        L_0x0026:
            r2 = 0
        L_0x0027:
            if (r2 == 0) goto L_0x003a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            r3 = 64
            long r5 = r2.O(r3)
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x003a
            r2 = 1
            goto L_0x003b
        L_0x003a:
            r2 = 0
        L_0x003b:
            if (r2 == 0) goto L_0x000e
            r0.add(r1)
            goto L_0x000e
        L_0x0041:
            int r7 = r0.size()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z1n.e(java.lang.Iterable):int");
    }

    @WorkerThread
    public static int f(Iterable iterable) {
        qlc qlc;
        boolean z;
        Intrinsics.checkNotNullParameter(iterable, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            MediaObject g = j45.g((fue) obj);
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            if (qlc != null) {
                z = vlc.r(qlc);
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @WorkerThread
    public static ArrayList g(Set set) {
        qlc qlc;
        int i;
        Intrinsics.checkNotNullParameter(set, "items");
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (true) {
            boolean z = false;
            qlc qlc2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            MediaObject g = j45.g((fue) next);
            if (g instanceof qlc) {
                qlc2 = (qlc) g;
            }
            if (qlc2 != null) {
                z = vlc.r(qlc2);
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            MediaObject g2 = j45.g((fue) it2.next());
            if (g2 instanceof qlc) {
                qlc = (qlc) g2;
            } else {
                qlc = null;
            }
            if (qlc != null) {
                i = qlc.s();
            } else {
                i = 0;
            }
            arrayList2.add(Integer.valueOf(i));
        }
        return arrayList2;
    }

    public static int h(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "items");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (j((fue) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static boolean i(fue fue) {
        if (f12811a.b(fue) == 1) {
            return true;
        }
        return false;
    }

    public static boolean j(fue fue) {
        if (f12811a.b(fue) == 0) {
            return true;
        }
        return false;
    }
}
