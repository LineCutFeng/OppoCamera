package com.oplus.aiunit.vision;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResolveInfoModel.kt */
/* loaded from: classes10.dex */
public final class kwi {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f6500a;
    public final List<ResolveInfo> b;
    public final List<ResolveInfo> c;
    public final Map<String, String> d;
    public final List<? extends ViewGroup> e;

    public /* synthetic */ kwi(Intent intent, List list, List list2, HashMap hashMap) {
        this(intent, list, list2, hashMap, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r9v5. Raw type applied. Possible types: java.util.List<android.content.pm.ResolveInfo> */
    public static kwi a(kwi kwi, ArrayList arrayList, List list, List list2, int i) {
        Intent intent;
        Map<String, String> map = null;
        if ((i & 1) != 0) {
            intent = kwi.f6500a;
        } else {
            intent = null;
        }
        List list3 = arrayList;
        if ((i & 2) != 0) {
            list3 = kwi.b;
        }
        if ((i & 4) != 0) {
            list = kwi.c;
        }
        if ((i & 8) != 0) {
            map = kwi.d;
        }
        if ((i & 16) != 0) {
            list2 = kwi.e;
        }
        Intrinsics.checkNotNullParameter(list3, "dataList");
        return new kwi(intent, list3, list, map, list2);
    }

    public final List<ResolveInfo> b() {
        return this.b;
    }

    public final Intent c() {
        return this.f6500a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwi)) {
            return false;
        }
        kwi kwi = (kwi) obj;
        if (Intrinsics.areEqual(this.f6500a, kwi.f6500a) && Intrinsics.areEqual(this.b, kwi.b) && Intrinsics.areEqual(this.c, kwi.c) && Intrinsics.areEqual(this.d, kwi.d) && Intrinsics.areEqual(this.e, kwi.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        Intent intent = this.f6500a;
        if (intent == null) {
            i = 0;
        } else {
            i = intent.hashCode();
        }
        int a2 = ra3.a(this.b, i * 31, 31);
        List<ResolveInfo> list = this.c;
        if (list == null) {
            i2 = 0;
        } else {
            i2 = list.hashCode();
        }
        int i5 = (a2 + i2) * 31;
        Map<String, String> map = this.d;
        if (map == null) {
            i3 = 0;
        } else {
            i3 = map.hashCode();
        }
        int i6 = (i5 + i3) * 31;
        List<? extends ViewGroup> list2 = this.e;
        if (list2 != null) {
            i4 = list2.hashCode();
        }
        return i6 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolveInfoData(intent=");
        sb.append(this.f6500a);
        sb.append(", dataList=");
        sb.append(this.b);
        sb.append(", aiDataList=");
        sb.append(this.c);
        sb.append(", applabelMap=");
        sb.append(this.d);
        sb.append(", viewCache=");
        return irl.a(sb, this.e, ')');
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends android.content.pm.ResolveInfo> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.content.pm.ResolveInfo> */
    /* JADX WARN: Multi-variable type inference failed */
    public kwi(Intent intent, List<? extends ResolveInfo> list, List<? extends ResolveInfo> list2, Map<String, String> map, List<? extends ViewGroup> list3) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        this.f6500a = intent;
        this.b = list;
        this.c = list2;
        this.d = map;
        this.e = list3;
    }
}
