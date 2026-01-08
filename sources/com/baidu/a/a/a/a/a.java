package com.baidu.a.a.a.a;

import android.content.Context;
import com.baidu.bbalbscesium.d;
import com.baidu.bbalbscesium.f;
import com.baidu.bbalbscesium.g;
import com.baidu.bbalbscesium.h;
import com.videoeditor.requestconverter.utils.TextUtil;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f483a;
    private final Context b;
    private h c;
    private g d;
    private d e = new d();
    private h.a f;
    private h.a g;
    private long h;

    private a(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = new h(applicationContext, new com.baidu.bbalbscesium.n.a(applicationContext), this.e);
        this.d = new g(applicationContext, this.e);
    }

    private h.a a() {
        h.a aVar = this.g;
        if (aVar != null) {
            return aVar;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - this.h) > TextUtil.ONE_HOUR) {
            this.g = b();
            this.h = currentTimeMillis;
        }
        h.a aVar2 = this.g;
        if (aVar2 != null) {
            return aVar2;
        }
        if (this.f == null) {
            this.g = d(null);
        }
        return this.g;
    }

    public static a b(Context context) {
        a aVar;
        synchronized (f.class) {
            if (f483a == null) {
                f483a = new a(context);
            }
            aVar = f483a;
        }
        return aVar;
    }

    private h.a c(String str) {
        f b = this.d.b(str);
        if (b != null) {
            return this.c.a(b);
        }
        return null;
    }

    private h.a d(String str) {
        return this.c.c(str);
    }

    public static String a(Context context) {
        String d;
        synchronized (a.class) {
            d = b(context).a().d();
        }
        return d;
    }

    private h.a b() {
        return b((String) null);
    }

    public static void a(String str) {
        h.d(str);
    }

    private h.a b(String str) {
        h.a d = this.c.d();
        return d == null ? c(str) : d;
    }
}
