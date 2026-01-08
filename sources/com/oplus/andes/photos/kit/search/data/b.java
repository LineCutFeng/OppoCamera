package com.oplus.andes.photos.kit.search.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.pma;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.tul;
import com.oplus.aiunit.vision.xt0;
import com.oplus.aiunit.vision.yzb;
import com.oplus.aiunit.vision.zo5;
import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AndesSingleQueryResult.java */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13207a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final List<List<QueryResultEntry>> o;
    public final String p;
    public pma q;

    public b(String str) {
        ArrayList arrayList = new ArrayList();
        this.f13207a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.b = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.c = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        this.d = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        this.e = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        this.f = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        this.g = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        this.h = arrayList8;
        ArrayList arrayList9 = new ArrayList();
        this.i = arrayList9;
        ArrayList arrayList10 = new ArrayList();
        this.j = arrayList10;
        ArrayList arrayList11 = new ArrayList();
        this.k = arrayList11;
        ArrayList arrayList12 = new ArrayList();
        this.l = arrayList12;
        ArrayList arrayList13 = new ArrayList();
        this.m = arrayList13;
        ArrayList arrayList14 = new ArrayList();
        this.n = arrayList14;
        this.o = List.of((Object[]) new List[]{arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, arrayList, arrayList11, arrayList12, arrayList13, arrayList14});
        this.p = str;
    }

    public static QueryResultEntry g(int i, int i2, xt0 xt0, String str, List list) {
        QueryResultEntry.b bVar = new QueryResultEntry.b();
        bVar.d = str;
        bVar.e = i(list);
        bVar.f = h(list);
        bVar.b(list);
        bVar.b = list.size();
        bVar.c = list.size();
        bVar.l = xt0;
        bVar.f13205a = i;
        bVar.n = i2;
        return bVar.a();
    }

    public static String h(List<xt0> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).f12256a);
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static String i(List<xt0> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).b);
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public final void a(int i, int i2, int i3, xt0 xt0, String str, List list) {
        ArrayList arrayList = this.d;
        QueryResultEntry.b bVar = new QueryResultEntry.b();
        bVar.d = str;
        bVar.e = i(list);
        bVar.f = h(list);
        bVar.b(list);
        bVar.b = list.size();
        bVar.c = list.size();
        bVar.m = i;
        bVar.h = i2;
        bVar.l = xt0;
        bVar.f13205a = 4;
        bVar.n = i3;
        arrayList.add(bVar.a());
    }

    public final void b(int i, int i2, xt0 xt0, String str, List list) {
        if ((i & 8) != 0 || (i & 64) != 0) {
            ArrayList arrayList = this.c;
            if (arrayList.size() >= 5) {
                yzb.h("AndesSingleQueryResult", "[buildLabelQueryResult] mLabelResult.size() >= 5.");
                return;
            }
            list.sort(new tul(1));
            QueryResultEntry.b bVar = new QueryResultEntry.b();
            bVar.d = str;
            bVar.e = i(list);
            bVar.f = h(list);
            bVar.b(list);
            bVar.b = list.size();
            bVar.c = list.size();
            bVar.f13205a = i;
            bVar.h = i2;
            bVar.l = xt0;
            bVar.n = 3;
            arrayList.add(bVar.a());
        }
    }

    public final void c(int i, int i2, int i3, xt0 xt0, String str, List list) {
        int i4;
        ArrayList arrayList = this.h;
        QueryResultEntry.b bVar = new QueryResultEntry.b();
        bVar.d = str;
        bVar.e = i(list);
        bVar.f = h(list);
        bVar.b(list);
        bVar.b = i2;
        bVar.c = list.size();
        bVar.f13205a = 1024;
        bVar.h = i;
        if (xt0 == null) {
            i4 = -1;
        } else {
            i4 = xt0.f12256a;
        }
        bVar.i = i4;
        bVar.l = xt0;
        bVar.k = i;
        bVar.n = i3;
        arrayList.add(bVar.a());
    }

    public final void d(int i, int i2, xt0 xt0, String str, List list) {
        int i3;
        ArrayList arrayList = this.e;
        QueryResultEntry.b bVar = new QueryResultEntry.b();
        bVar.b(list);
        bVar.e = i(list);
        bVar.f = h(list);
        bVar.d = str;
        bVar.h = i;
        bVar.f13205a = 2;
        int i4 = -1;
        if (xt0 == null) {
            i3 = -1;
        } else {
            i3 = xt0.b;
        }
        bVar.i = i3;
        bVar.b = list.size();
        bVar.c = list.size();
        if (xt0 != null) {
            i4 = xt0.f12256a;
        }
        bVar.j = i4;
        bVar.l = xt0;
        bVar.n = i2;
        arrayList.add(bVar.a());
    }

    public final void e(int i, int i2, xt0 xt0, String str, List list) {
        if (list == null || list.isEmpty()) {
            yzb.a("AndesSingleQueryResult", "buildQueryResult, ids is empty!");
            return;
        }
        if ((i & 1) != 0) {
            this.f13207a.add(g(i, i2, xt0, str, list));
        }
        if ((i & 16) != 0) {
            this.b.add(g(i, i2, xt0, str, list));
        }
        if ((i & 32) != 0) {
            this.f.add(g(i, i2, xt0, str, list));
        }
        if ((i & 512) != 0) {
            this.i.add(g(i, i2, xt0, str, list));
        }
        if ((i & 16384) != 0) {
            this.j.add(g(i, i2, xt0, str, list));
        }
        int i3 = i & 256;
        ArrayList arrayList = this.l;
        if (i3 != 0) {
            arrayList.add(g(i, i2, xt0, str, list));
        }
        if ((524288 & i) != 0) {
            arrayList.add(g(i, i2, xt0, str, list));
        }
        if ((65536 & i) != 0) {
            arrayList.add(g(i, i2, xt0, str, list));
        }
        if ((32768 & i) != 0) {
            this.k.add(g(i, i2, xt0, str, list));
        }
        if ((131072 & i) != 0) {
            this.m.add(g(i, i2, xt0, str, list));
        }
        if ((262144 & i) != 0) {
            this.n.add(g(i, i2, xt0, str, list));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00da  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(com.oplus.aiunit.vision.ev1<com.oplus.aiunit.vision.xt0, ? extends com.oplus.aiunit.vision.dv1> r14) {
        /*
        // Method dump skipped, instructions count: 463
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.andes.photos.kit.search.data.b.f(com.oplus.aiunit.vision.ev1):void");
    }

    @NonNull
    public final String toString() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        StringBuilder sb = new StringBuilder("AndesSingleQueryResult{mKeyword='");
        sb.append(this.p);
        sb.append('\'');
        ArrayList arrayList = this.f13207a;
        String str14 = "";
        if (arrayList.isEmpty()) {
            str = str14;
        } else {
            str = zo5.a(", mOcrResult", arrayList);
        }
        sb.append(str);
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            str2 = str14;
        } else {
            str2 = zo5.a(", mDateResult=", arrayList2);
        }
        sb.append(str2);
        ArrayList arrayList3 = this.c;
        if (arrayList3.isEmpty()) {
            str3 = str14;
        } else {
            str3 = zo5.a(", mLabelResult=", arrayList3);
        }
        sb.append(str3);
        ArrayList arrayList4 = this.d;
        if (arrayList4.isEmpty()) {
            str4 = str14;
        } else {
            str4 = zo5.a(", mAlbumResult=", arrayList4);
        }
        sb.append(str4);
        ArrayList arrayList5 = this.e;
        if (arrayList5.isEmpty()) {
            str5 = str14;
        } else {
            str5 = zo5.a(", mPersonResult=", arrayList5);
        }
        sb.append(str5);
        ArrayList arrayList6 = this.f;
        if (arrayList6.isEmpty()) {
            str6 = str14;
        } else {
            str6 = zo5.a(", mLocationResult=", arrayList6);
        }
        sb.append(str6);
        ArrayList arrayList7 = this.g;
        if (arrayList7.isEmpty()) {
            str7 = str14;
        } else {
            str7 = zo5.a(", mLabelGuideResult=", arrayList7);
        }
        sb.append(str7);
        ArrayList arrayList8 = this.h;
        if (arrayList8.isEmpty()) {
            str8 = str14;
        } else {
            str8 = zo5.a(", mMemoriesAlbumResult=", arrayList8);
        }
        sb.append(str8);
        ArrayList arrayList9 = this.i;
        if (arrayList9.isEmpty()) {
            str9 = str14;
        } else {
            str9 = zo5.a(", mSpecialKeywordResult=", arrayList9);
        }
        sb.append(str9);
        ArrayList arrayList10 = this.j;
        if (arrayList10.isEmpty()) {
            str10 = str14;
        } else {
            str10 = zo5.a(", mFileNameKeywordResult=", arrayList10);
        }
        sb.append(str10);
        ArrayList arrayList11 = this.k;
        if (arrayList11.isEmpty()) {
            str11 = str14;
        } else {
            str11 = zo5.a(", mMultiModalSearchResult=", arrayList11);
        }
        sb.append(str11);
        ArrayList arrayList12 = this.l;
        if (arrayList12.isEmpty()) {
            str12 = str14;
        } else {
            str12 = zo5.a(", mIndexSearchResult=", arrayList12);
        }
        sb.append(str12);
        ArrayList arrayList13 = this.m;
        if (arrayList13.isEmpty()) {
            str13 = str14;
        } else {
            str13 = zo5.a(", mOcrSemanticResult=", arrayList13);
        }
        sb.append(str13);
        ArrayList arrayList14 = this.n;
        if (!arrayList14.isEmpty()) {
            str14 = zo5.a(", mCaptionResult=", arrayList14);
        }
        return q15.a(sb, str14, '}');
    }
}
