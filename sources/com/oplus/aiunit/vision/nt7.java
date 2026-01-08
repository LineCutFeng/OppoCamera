package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Pair;
import com.oplus.aiunit.vision.vu8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: FestivalSelector.java */
/* loaded from: classes8.dex */
public final class nt7 {

    /* renamed from: a  reason: collision with root package name */
    public final vu8 f7758a = new vu8();

    /* compiled from: FestivalSelector.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f7759a = new ArrayList();
        public final HashMap b = new HashMap();
        public String c;

        public final void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f7759a.add(str);
            }
        }

        public final String toString() {
            return "CountryFestival{mRegion='" + this.c + "', mCountry=" + this.f7759a + ", mFestivals=" + this.b + '}';
        }
    }

    /* compiled from: FestivalSelector.java */
    /* loaded from: classes8.dex */
    public static class b implements Comparable<b> {
        public static final List<String> j = Arrays.asList(MeicamVideoClipEffect.JSON_TYPE_NAME, "pickedDay");

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<String, Integer> f7760a = new HashMap<>();
        public int b;
        public int c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public HashSet<String> i;

        public static int f(String str) {
            int indexOf;
            if (!TextUtils.isEmpty(str) && (indexOf = j.indexOf(str.trim())) >= 0) {
                return 1 << indexOf;
            }
            return 0;
        }

        public final void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                HashSet<String> hashSet = this.i;
                if (hashSet == null) {
                    HashSet<String> hashSet2 = new HashSet<>();
                    this.i = hashSet2;
                    hashSet2.add(str);
                    this.d = str;
                    return;
                }
                this.e = str;
                hashSet.add(str);
            }
        }

        public final void b(int i, String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f7760a.put(str, Integer.valueOf(i));
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            return (int) Math.signum((float) (bVar.c - this.c));
        }

        public final void d(ArrayList arrayList) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    b(0, (String) it.next());
                }
            }
        }

        public final boolean e(String str) {
            return this.f7760a.containsKey(str);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            return super.equals(obj);
        }

        @Override // java.lang.Object
        public final int hashCode() {
            return super.hashCode();
        }

        @Override // java.lang.Object
        public final String toString() {
            return "FestivalInfo{mType=" + this.b + ", mLevel=" + this.c + ", mNames=" + this.i + ", mValues=" + this.f7760a + '}';
        }
    }

    public final void a() {
        if (jjj.k == null) {
            synchronized (jjj.class) {
                if (jjj.k == null) {
                    jjj.k = new jjj();
                }
            }
        }
        ArrayList arrayList = jjj.k.j;
        if (arrayList == null) {
            kg8.e("FestivalSelector", "addCountryFestivals, countryFestivals is null!", null);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            String str = aVar.c;
            if (TextUtils.isEmpty(str)) {
                kg8.e("FestivalSelector", "addCountryFestivals, region is null, festival is " + aVar, null);
            } else {
                String lowerCase = str.toLowerCase();
                String str2 = xij.f;
                Pattern pattern = jyl.f6094a;
                if (str2 == null) {
                    str2 = "";
                }
                if (lowerCase.contains(str2.toLowerCase())) {
                    this.f7758a.b(new ArrayList(aVar.b.values()));
                    return;
                }
            }
        }
    }

    public final ArrayList b(String str) {
        String str2;
        vu8 vu8 = this.f7758a;
        vu8.getClass();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (vu8.f11423a) {
            Iterator it = vu8.f11423a.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                Iterator<String> it2 = bVar.i.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str2 = null;
                        break;
                    }
                    str2 = it2.next();
                    if (str2.toLowerCase().contains(str.toLowerCase())) {
                        break;
                    }
                }
                if (str2 != null) {
                    arrayList.add(new Pair(bVar.d, str2));
                }
            }
        }
        return arrayList;
    }

    public final void c() {
        vu8 vu8 = this.f7758a;
        synchronized (vu8.f11423a) {
            vu8.f11423a.clear();
        }
        synchronized (vu8.b) {
            vu8.b.clear();
        }
        synchronized (vu8.c) {
            vu8.c.clear();
        }
        synchronized (vu8.d) {
            vu8.d.clear();
        }
    }

    public final ArrayList d() {
        vu8 vu8 = this.f7758a;
        vu8.getClass();
        ArrayList arrayList = new ArrayList();
        synchronized (vu8.f11423a) {
            Iterator it = vu8.f11423a.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                if (bVar.c > 0) {
                    arrayList.add(bVar);
                }
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final HashMap e(ArrayList arrayList) {
        String a2;
        vu8 vu8 = this.f7758a;
        vu8.getClass();
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            q65 q65 = (q65) it.next();
            String str = q65.b;
            long j = q65.f8821a;
            if (str != null) {
                synchronized (vu8.c) {
                    if (!vu8.c.isEmpty()) {
                        Iterator it2 = vu8.c.iterator();
                        while (it2.hasNext()) {
                            b bVar = (b) it2.next();
                            if (bVar.c >= 0 && bVar.e(str)) {
                                vu8.a(hashMap, bVar.d, bVar.c, q65);
                            }
                        }
                    }
                }
                synchronized (vu8.b) {
                    if (!vu8.b.isEmpty()) {
                        Iterator it3 = vu8.b.iterator();
                        while (it3.hasNext()) {
                            b bVar2 = (b) it3.next();
                            if (bVar2.c >= 0 && bVar2.e(str)) {
                                vu8.a(hashMap, bVar2.d, bVar2.c, q65);
                            }
                        }
                    }
                }
                synchronized (vu8.d) {
                    if (!vu8.d.isEmpty() && (a2 = vu8.a.a(j, Locale.ENGLISH)) != null) {
                        String substring = a2.substring(a2.indexOf(45) + 1);
                        Iterator it4 = vu8.d.iterator();
                        while (it4.hasNext()) {
                            b bVar3 = (b) it4.next();
                            if (bVar3.c >= 0 && bVar3.e(substring)) {
                                vu8.a(hashMap, bVar3.d, bVar3.c, q65);
                            }
                        }
                    }
                }
            }
        }
        return hashMap;
    }
}
