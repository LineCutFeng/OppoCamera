package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: LabelSelector.java */
/* loaded from: classes8.dex */
public final class vjb {

    /* renamed from: a  reason: collision with root package name */
    public a f11293a;

    /* compiled from: LabelSelector.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f11294a;
        public ArrayList b;
        public ArrayList c;
        public ArrayList d;

        public final String toString() {
            return "CountryFestival{mRegion='" + this.f11294a + "', mCountry=" + this.b + ", mRejectLabels=" + this.c + ", mRecommendLabels=" + this.d + '}';
        }
    }

    /* compiled from: LabelSelector.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f11295a;
        public int b;
        public int c;
        public int d;

        public final String toString() {
            StringBuilder sb = new StringBuilder("Label{mName='");
            sb.append(this.f11295a);
            sb.append("', mIsReject=");
            sb.append(this.b);
            sb.append(", mIsRecommend=");
            sb.append(this.c);
            sb.append(", mLabelId=");
            return kj1.a(sb, this.d, '}');
        }
    }

    public static a b() {
        String str;
        qi8.d("LabelSelector.addCountryLabel");
        try {
            ArrayList arrayList = akj.k.j;
            a aVar = null;
            if (arrayList == null) {
                kg8.e("LabelSelector", "addCountryLabel, countryLabels is null!", null);
                return null;
            }
            String d = ps7.d();
            if ("CN,OC".contains(d)) {
                str = d.toLowerCase();
            } else {
                str = "EXP".toLowerCase();
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a aVar2 = (a) it.next();
                String str2 = aVar2.f11294a;
                if (TextUtils.isEmpty(str2)) {
                    kg8.e("LabelSelector", "region is null, label is " + aVar2, null);
                } else if (str2.toLowerCase().contains(str)) {
                    aVar = aVar2;
                    break;
                }
            }
            return aVar;
        } finally {
            qi8.g();
        }
    }

    public final ArrayList a() {
        a aVar = this.f11293a;
        if (aVar == null) {
            kg8.e("LabelSelector", "getRejectLabels, mCurrentLabel is null!", null);
            return null;
        }
        ArrayList arrayList = aVar.c;
        if (arrayList == null || arrayList.isEmpty()) {
            kg8.e("LabelSelector", "getRejectLabels, no label need to be filter", null);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b) it.next()).f11295a);
        }
        return arrayList2;
    }
}
