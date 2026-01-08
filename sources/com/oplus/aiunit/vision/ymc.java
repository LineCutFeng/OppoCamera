package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.collection.ArrayMap;
import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: MediaSource.java */
/* loaded from: classes8.dex */
public abstract class ymc implements mda {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12615a = zt4.f13129a;
    public final ArrayMap<fue, Integer> b = new ArrayMap<>();
    public final ArrayMap<fue, Integer> c = new ArrayMap<>();
    public final rue d = new rue();
    public final String e;
    public final ArrayList f;

    public ymc(String str) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.e = str;
        arrayList.add("FilterLocal");
        arrayList.add("PersonalFilter");
    }

    public fue b(Uri uri, String str) {
        return null;
    }

    public fue c(fue fue) {
        return null;
    }

    public boolean d(fue fue) {
        return false;
    }

    public final void g() {
        ArrayList arrayList;
        rue rue;
        Iterator<Map.Entry<fue, Integer>> it = this.b.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f;
            rue = this.d;
            if (!hasNext) {
                break;
            }
            Map.Entry<fue, Integer> next = it.next();
            fue key = next.getKey();
            Integer value = next.getValue();
            rue.a(value.intValue(), key);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                rue.a(value.intValue(), b2l.a(key, (String) it2.next()));
            }
        }
        for (Map.Entry<fue, Integer> entry : this.c.entrySet()) {
            fue key2 = entry.getKey();
            Integer value2 = entry.getValue();
            rue.a(value2.intValue(), key2.e(ProxyConfig.MATCH_ALL_SCHEMES));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                rue.a(value2.intValue(), b2l.a(key2, (String) it3.next()).e(ProxyConfig.MATCH_ALL_SCHEMES));
            }
        }
    }

    public void e() {
    }

    public void f() {
    }
}
