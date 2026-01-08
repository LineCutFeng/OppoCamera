package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.framework.datatmp.R$array;

/* compiled from: LocationFilter.java */
/* loaded from: classes9.dex */
public final class hyb {
    public static a b;
    public static a c;

    /* renamed from: a  reason: collision with root package name */
    public final a[] f5273a;

    /* compiled from: LocationFilter.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5274a;
        public final String[] b;

        public a(int i, Resources resources) {
            this.f5274a = i;
            this.b = resources.getStringArray(i);
        }

        public final String toString() {
            StringBuilder a2 = wdo.a("LocationInfo = ");
            String[] strArr = this.b;
            if (strArr != null) {
                for (String str : strArr) {
                    a2.append(str);
                    a2.append(",");
                }
                k35.b(a2, -1);
            } else {
                a2.append("[");
                a2.append(this.f5274a);
                a2.append("]");
            }
            return a2.toString();
        }
    }

    public hyb(Context context) {
        Resources resources = context.getResources();
        if (b == null) {
            b = new a(R$array.model_location_mo, resources);
        }
        if (c == null) {
            c = new a(R$array.model_location_hk, resources);
        }
        this.f5273a = new a[]{b, c};
    }
}
