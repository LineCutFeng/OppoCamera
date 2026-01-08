package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesProviderHelper.java */
/* loaded from: classes8.dex */
public final class as7 extends ut1 {

    /* compiled from: FavoritesProviderHelper.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f2057a = null;
        public int b = 0;
    }

    public static long g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a) it.next()).f2057a);
        }
        if (arrayList2.isEmpty()) {
            return 0;
        }
        int[] iArr = new int[1];
        long currentTimeMillis = System.currentTimeMillis();
        tr7 tr7 = new Function1(iArr) { // from class: com.oplus.aiunit.vision.tr7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int[] f10482a;

            {
                this.f10482a = r1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List list = (List) obj;
                int[] iArr2 = this.f10482a;
                int i = iArr2[0];
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = ut1.c(list.size(), "_data").toString();
                aVar.h = (String[]) list.toArray(new String[0]);
                aVar.f = new vr7(0);
                iArr2[0] = aVar.a().a().intValue() + i;
                return Collections.emptyList();
            }
        };
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        Intrinsics.checkNotNullParameter(tr7, "onBatch");
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        Intrinsics.checkNotNullParameter(tr7, "onBatch");
        new lz1(arrayList2, 999, tr7).a();
        StringBuilder sb = new StringBuilder("batchAddToFavorites count: ");
        sb.append(iArr[0]);
        sb.append(" , cost: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append("ms");
        kg8.b("FavoritesProviderHelper", 3, sb.toString());
        return (long) iArr[0];
    }

    public static List<String> h() {
        List list;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = new String[]{"_data"};
            aVar.g = "is_favorite = 1";
            aVar.k = "datetaken DESC, _data DESC";
            aVar.m = new z51();
            list = (List) aVar.b().a();
        } catch (Exception e) {
            kg8.j(3, "FavoritesProviderHelper", "getAllPathList exception: " + e);
            list = null;
        }
        return (List) Optional.ofNullable(list).orElse(new ArrayList());
    }

    public static int i(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return 0;
        }
        int[] iArr = new int[1];
        long currentTimeMillis = System.currentTimeMillis();
        sr7 sr7 = new Function1(iArr) { // from class: com.oplus.aiunit.vision.sr7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int[] f10047a;

            {
                this.f10047a = r1;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List list = (List) obj;
                int[] iArr2 = this.f10047a;
                int i = iArr2[0];
                h6n.a aVar = new h6n.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.g = ut1.c(list.size(), "_data").toString();
                aVar.h = (String[]) list.toArray(new String[0]);
                aVar.f = new wr7(0);
                iArr2[0] = aVar.a().a().intValue() + i;
                return Collections.emptyList();
            }
        };
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(sr7, "onBatch");
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(sr7, "onBatch");
        new lz1(arrayList, 999, sr7).a();
        StringBuilder sb = new StringBuilder("batchRemoveFromFavorites count: ");
        sb.append(iArr[0]);
        sb.append(" , cost: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append("ms");
        kg8.b("FavoritesProviderHelper", 3, sb.toString());
        return iArr[0];
    }
}
