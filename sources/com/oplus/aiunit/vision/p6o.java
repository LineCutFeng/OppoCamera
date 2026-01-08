package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* compiled from: XMPNormalizer.java */
/* loaded from: classes.dex */
public final class p6o {

    /* renamed from: a  reason: collision with root package name */
    public static HashMap f8363a = new HashMap();

    static {
        n7i n7i = new n7i();
        n7i.e(512, true);
        f8363a.put("dc:contributor", n7i);
        f8363a.put("dc:language", n7i);
        f8363a.put("dc:publisher", n7i);
        f8363a.put("dc:relation", n7i);
        f8363a.put("dc:subject", n7i);
        f8363a.put("dc:type", n7i);
        n7i n7i2 = new n7i();
        n7i2.e(512, true);
        n7i2.e(1024, true);
        f8363a.put("dc:creator", n7i2);
        f8363a.put("dc:date", n7i2);
        n7i n7i3 = new n7i();
        n7i3.e(512, true);
        n7i3.e(1024, true);
        n7i3.e(2048, true);
        n7i3.e(4096, true);
        f8363a.put("dc:description", n7i3);
        f8363a.put("dc:rights", n7i3);
        f8363a.put("dc:title", n7i3);
    }

    public static void a(o6o o6o, o6o o6o2, boolean z) {
        if (!o6o.b.equals(o6o2.b) || o6o.j() != o6o2.j()) {
            throw new XMPException("Mismatch between alias and base nodes", EventType.SCENE_MODE_AUDIO_IN);
        } else if (z || (o6o.f7913a.equals(o6o2.f7913a) && o6o.l().equals(o6o2.l()) && o6o.p() == o6o2.p())) {
            Iterator t = o6o.t();
            Iterator t2 = o6o2.t();
            while (t.hasNext() && t2.hasNext()) {
                a((o6o) t.next(), (o6o) t2.next(), false);
            }
            Iterator u = o6o.u();
            Iterator u2 = o6o2.u();
            while (u.hasNext() && u2.hasNext()) {
                a((o6o) u.next(), (o6o) u2.next(), false);
            }
        } else {
            throw new XMPException("Mismatch between alias and base nodes", EventType.SCENE_MODE_AUDIO_IN);
        }
    }

    public static void b(o6o o6o) {
        if (o6o.l().g()) {
            n7i l = o6o.l();
            l.e(1024, true);
            l.e(2048, true);
            l.e(4096, true);
            Iterator t = o6o.t();
            while (t.hasNext()) {
                o6o o6o2 = (o6o) t.next();
                if (o6o2.l().i()) {
                    t.remove();
                } else if (!o6o2.l().f()) {
                    String str = o6o2.b;
                    if (str == null || str.length() == 0) {
                        t.remove();
                    } else {
                        o6o2.d(new o6o("xml:lang", "x-repair", null));
                    }
                }
            }
        }
    }

    public static void c(Iterator it, o6o o6o, o6o o6o2) {
        if (o6o2.l().h()) {
            if (!o6o.l().f()) {
                o6o.d(new o6o("xml:lang", "x-default", null));
            } else {
                throw new XMPException("Alias to x-default already has a language qualifier", EventType.SCENE_MODE_AUDIO_IN);
            }
        }
        it.remove();
        o6o.f7913a = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        o6o2.b(o6o);
    }
}
