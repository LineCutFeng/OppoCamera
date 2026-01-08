package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.search.entry.SearchResultEntry;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleQueryResult.kt */
/* loaded from: classes9.dex */
public final class gsk {

    /* renamed from: a  reason: collision with root package name */
    public final String f4730a;
    @JvmField
    public final ArrayList b = new ArrayList();
    @JvmField
    public final ArrayList c = new ArrayList();
    @JvmField
    public final ArrayList d = new ArrayList();
    @JvmField
    public final ArrayList e = new ArrayList();
    @JvmField
    public final ArrayList f = new ArrayList();
    @JvmField
    public final ArrayList g = new ArrayList();
    @JvmField
    public final ArrayList h = new ArrayList();
    @JvmField
    public final ArrayList i = new ArrayList();
    @JvmField
    public final ArrayList j = new ArrayList();
    @JvmField
    public final ArrayList k = new ArrayList();
    @JvmField
    public final ArrayList l = new ArrayList();
    @JvmField
    public final ArrayList m = new ArrayList();

    public gsk(String str) {
        this.f4730a = str;
    }

    public static SearchResultEntry e(int i, String str, List list) {
        SearchResultEntry.a aVar = new SearchResultEntry.a();
        aVar.d = str;
        aVar.e = vmj.c(list);
        aVar.f = vmj.a(list);
        aVar.g = list;
        aVar.b = list.size();
        aVar.c = vmj.b(list);
        aVar.f14238a = i;
        return aVar.a();
    }

    public final void a(String str, int i, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "mediaIdEntryList");
        ArrayList arrayList2 = this.e;
        SearchResultEntry.a aVar = new SearchResultEntry.a();
        aVar.d = str;
        aVar.e = vmj.c(arrayList);
        aVar.f = vmj.a(arrayList);
        aVar.g = arrayList;
        aVar.b = arrayList.size();
        aVar.c = vmj.b(arrayList);
        aVar.l = i;
        aVar.f14238a = 4;
        arrayList2.add(aVar.a());
    }

    public final void b(HashSet hashSet) {
        boolean z;
        if (hashSet.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("Search.SingleQueryResult", "[appendGuideQueryResult] labelNames is empty!", null);
            return;
        }
        ArrayList arrayList = this.h;
        SearchResultEntry.a aVar = new SearchResultEntry.a();
        aVar.d = null;
        aVar.b = hashSet.size();
        aVar.c = hashSet.size();
        aVar.e = String.join(",", hashSet);
        aVar.f = String.join(",", hashSet);
        aVar.f14238a = 128;
        arrayList.add(aVar.a());
    }

    public final void c(String str, int i, int i2, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "mediaIdEntryList");
        Intrinsics.checkNotNullParameter(str, "name");
        ArrayList arrayList2 = this.f;
        SearchResultEntry.a aVar = new SearchResultEntry.a();
        aVar.g = arrayList;
        aVar.e = vmj.c(arrayList);
        aVar.f = vmj.a(arrayList);
        aVar.d = str;
        aVar.h = i;
        aVar.f14238a = 2;
        aVar.k = i2;
        arrayList2.add(aVar.a());
    }

    public final void d(int i, String str, List list) {
        boolean z;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("Search.SingleQueryResult", "[appendQueryResult], mediaIdEntryList is empty!", null);
            return;
        }
        if ((i & 1) != 0) {
            this.b.add(e(i, str, list));
        }
        if ((i & 16) != 0) {
            this.c.add(e(i, str, list));
        }
        if ((i & 32) != 0) {
            this.g.add(e(i, str, list));
        }
        int i2 = i & 8;
        ArrayList arrayList = this.d;
        if (i2 != 0) {
            arrayList.add(e(i, str, list));
        }
        if ((i & 64) != 0) {
            arrayList.add(e(i, str, list));
        }
        if ((i & 512) != 0) {
            this.j.add(e(i, str, list));
        }
        if ((i & 16384) != 0) {
            this.k.add(e(i, str, list));
        }
        if ((32768 & i) != 0) {
            this.l.add(e(i, str, list));
        }
        if ((262144 & i) != 0) {
            this.m.add(e(i, str, list));
        }
    }

    public final boolean f() {
        if (!this.c.isEmpty() || !this.f.isEmpty() || !this.g.isEmpty() || !this.d.isEmpty() || !this.j.isEmpty() || !this.e.isEmpty() || !this.b.isEmpty() || !this.i.isEmpty() || !this.k.isEmpty() || !this.l.isEmpty() || !this.m.isEmpty()) {
            return false;
        }
        return true;
    }
}
