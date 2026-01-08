package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ConfigAddress.kt */
@SourceDebugExtension({"SMAP\nConfigAddress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigAddress.kt\ncom/oplus/gallery/business_lib/model/data/location/api/ConfigAddress\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1#2:335\n533#3,6:336\n*S KotlinDebug\n*F\n+ 1 ConfigAddress.kt\ncom/oplus/gallery/business_lib/model/data/location/api/ConfigAddress\n*L\n236#1:336,6\n*E\n"})
/* loaded from: classes8.dex */
public final class eq4 implements i7a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3800a;
    public final Map<Integer, String> b;

    public eq4(Map map, boolean z) {
        Intrinsics.checkNotNullParameter(map, "addressValues");
        this.f3800a = z;
        this.b = map;
    }

    public static boolean b(int i, ArrayList arrayList) {
        int min = Math.min(arrayList.size(), i);
        for (int i2 = 0; i2 < min; i2++) {
            if (!TextUtils.isEmpty((CharSequence) arrayList.get((arrayList.size() - i2) - 1))) {
                return true;
            }
        }
        return false;
    }

    public static String f(ArrayList arrayList) {
        Object obj;
        boolean z;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            String str = (String) obj;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                break;
            }
        }
        return (String) obj;
    }

    @Override // com.oplus.aiunit.vision.i7a
    public final String a(boolean z) {
        String str = this.b.get(3);
        if (str != null) {
            return str;
        }
        if (!z || !this.f3800a) {
            return null;
        }
        return d(z);
    }

    public final String c() {
        return this.b.get(0);
    }

    public final String d(boolean z) {
        String str = this.b.get(4);
        if (str != null) {
            return str;
        }
        if (!z || !this.f3800a) {
            return null;
        }
        return h(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x012f, code lost:
        if (r9 == false) goto L_0x0132;
     */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String e(java.lang.CharSequence r10, int r11, int r12, boolean r13) {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eq4.e(java.lang.CharSequence, int, int, boolean):java.lang.String");
    }

    public final boolean equals(Object obj) {
        eq4 eq4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eq4) && this.f3800a == (eq4 = (eq4) obj).f3800a && Intrinsics.areEqual(this.b, eq4.b)) {
            return true;
        }
        return false;
    }

    public final String g() {
        return this.b.get(1);
    }

    public final String h(boolean z) {
        Map<Integer, String> map = this.b;
        String str = map.get(5);
        if (str != null) {
            if (!(!StringsKt__StringsJVMKt.equals(str, map.get(0), true))) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        if (!z || !this.f3800a) {
            return null;
        }
        return map.get(6);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f3800a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConfigAddress(keepShow=");
        sb.append(this.f3800a);
        sb.append(", addressValues=");
        return q15.b(sb, this.b, ')');
    }
}
