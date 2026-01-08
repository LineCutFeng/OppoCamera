package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: AndesPrivateData.java */
/* loaded from: classes7.dex */
public final class vu0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f11418a;
    public final int b;
    public final String c;
    public String d;

    public vu0(String str, int i, String str2, String str3) {
        this.f11418a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    public static ArrayList a(List list) {
        vu0 vu0;
        String str;
        String str2;
        int i;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j4i j4i = (j4i) it.next();
                String str3 = j4i.b;
                if (str3 == null || (str = j4i.d) == null || (str2 = j4i.c) == null) {
                    yzb.a("AndesPrivateData", "[copyFromAndesPrivateEntry] privateEntry: " + j4i);
                    vu0 = null;
                } else {
                    Object obj = nb7.c.get(str3);
                    if (obj != null) {
                        i = ((Integer) obj).intValue();
                    } else {
                        i = 0;
                    }
                    vu0 = new vu0(str3, i, str2, str);
                }
                if (vu0 != null) {
                    arrayList.add(vu0);
                }
            }
        }
        return arrayList;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof vu0)) {
            return super.equals(obj);
        }
        vu0 vu0 = (vu0) obj;
        if (this.b != vu0.b || !Objects.equals(this.c, vu0.c) || !Objects.equals(this.d, vu0.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.b), this.c, this.d);
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("AndesPrivateData{type='");
        sb.append(this.f11418a);
        sb.append("', entityType=");
        int i = this.b;
        sb.append(i);
        sb.append("(");
        sb.append(st0.i(i));
        sb.append("), value='");
        sb.append(this.c);
        sb.append("', literal='");
        return vdo.a(sb, this.d, "'}");
    }
}
