package com.baidu.bbalbscesium.j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class b {
    public static final String c = "upc";
    public static final long d = 9000000;
    public static final String e = "isc";
    public static final long f = 8000000;

    /* renamed from: a  reason: collision with root package name */
    private a f511a;
    private Map b = new HashMap();

    /* loaded from: classes.dex */
    public interface a {
        List a();
    }

    public b(a aVar) {
        this.f511a = aVar;
        for (a aVar2 : aVar.a()) {
            this.b.put(aVar2.a(), aVar2);
        }
    }

    public a a(String str) {
        return (a) this.b.get(str);
    }

    public List a() {
        return new ArrayList(this.b.values());
    }
}
