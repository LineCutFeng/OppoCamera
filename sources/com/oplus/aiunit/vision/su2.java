package com.oplus.aiunit.vision;

import com.adobe.internal.xmp.XMPException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* compiled from: CacheManager.kt */
@SourceDebugExtension({"SMAP\nCacheManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/videoeditorpage/video/cache/CacheManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,189:1\n13309#2,2:190\n*S KotlinDebug\n*F\n+ 1 CacheManager.kt\ncom/oplus/gallery/videoeditorpage/video/cache/CacheManager\n*L\n95#1:190,2\n*E\n"})
/* loaded from: classes11.dex */
public final class su2 {
    public static void a(o6o o6o, String str, String str2) {
        o6o o6o2 = new o6o(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, str2, null);
        o6o o6o3 = new o6o("xml:lang", str, null);
        o6o2.d(o6o3);
        if (!"x-default".equals(o6o3.b)) {
            o6o.b(o6o2);
        } else {
            o6o.a(1, o6o2);
        }
    }

    public static void b(tt7 tt7) {
        tt7[] u = tt7.u();
        if (u != null) {
            for (tt7 tt72 : u) {
                if (tt72.p()) {
                    Intrinsics.checkNotNull(tt72);
                    b(tt72);
                } else {
                    String f = tt72.f();
                    Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
                    if (StringsKt.endsWith(f, ".tmp", true)) {
                        String f2 = tt72.f();
                        kg8.b("CacheManager", 3, "[deleteFilesWithSuffix],deleted=" + pv7.n(f2) + ", " + f2);
                    }
                }
            }
        }
    }

    public static void c(o6o o6o) {
        o6o o6o2 = o6o.c;
        if (o6o.l().c(32)) {
            o6o2.v(o6o);
        } else {
            ((ArrayList) o6o2.i()).remove(o6o);
            if (o6o2.d.isEmpty()) {
                o6o2.d = null;
            }
        }
        if (!o6o2.q() && o6o2.l().c(Integer.MIN_VALUE)) {
            o6o o6o3 = o6o2.c;
            ((ArrayList) o6o3.i()).remove(o6o2);
            if (o6o3.d.isEmpty()) {
                o6o3.d = null;
            }
        }
    }

    public static o6o d(o6o o6o, String str, boolean z) {
        if (!o6o.l().c(Integer.MIN_VALUE) && !o6o.l().c(256)) {
            if (!o6o.g) {
                throw new XMPException("Named children only allowed for schemas and structs", 102);
            } else if (o6o.l().g()) {
                throw new XMPException("Named children not allowed for arrays", 102);
            } else if (z) {
                o6o.l().j(true);
            }
        }
        o6o g = o6o.g(str, o6o.i());
        if (g != null || !z) {
            return g;
        }
        o6o o6o2 = new o6o(str, null, new n7i());
        o6o2.g = true;
        o6o.b(o6o2);
        return o6o2;
    }

    public static o6o e(o6o o6o, q6o q6o, boolean z, n7i n7i) {
        o6o o6o2;
        if (q6o.d() != 0) {
            o6o f = f(o6o, q6o.b(0).f10233a, null, z);
            if (f == null) {
                return null;
            }
            if (f.g) {
                f.g = false;
                o6o2 = f;
            } else {
                o6o2 = null;
            }
            for (int i = 1; i < q6o.d(); i++) {
                try {
                    f = g(f, q6o.b(i), z);
                    if (f == null) {
                        if (z) {
                            c(o6o2);
                        }
                        return null;
                    }
                    if (f.g) {
                        f.g = false;
                        if (i == 1 && q6o.b(i).c && q6o.b(i).d != 0) {
                            f.l().e(q6o.b(i).d, true);
                        } else if (i < q6o.d() - 1 && q6o.b(i).b == 1 && !f.l().i()) {
                            f.l().j(true);
                        }
                        if (o6o2 == null) {
                            o6o2 = f;
                        }
                    }
                } catch (XMPException e) {
                    if (o6o2 != null) {
                        c(o6o2);
                    }
                    throw e;
                }
            }
            if (o6o2 != null) {
                n7i l = f.l();
                if (n7i != null) {
                    int i2 = l.f11278a | n7i.f11278a;
                    l.b(i2);
                    l.f11278a = i2;
                } else {
                    l.getClass();
                }
                f.f = f.l();
            }
            return f;
        }
        throw new XMPException("Empty XMPPath", 102);
    }

    public static o6o f(o6o o6o, String str, String str2, boolean z) {
        o6o g = o6o.g(str, o6o.i());
        if (g == null && z) {
            n7i n7i = new n7i();
            n7i.e(Integer.MIN_VALUE, true);
            g = new o6o(str, null, n7i);
            g.g = true;
            v6o v6o = k6o.f6181a;
            String a2 = v6o.a(str);
            if (a2 == null) {
                if (str2 == null || str2.length() == 0) {
                    throw new XMPException("Unregistered schema namespace URI", 101);
                }
                a2 = v6o.d(str, str2);
            }
            g.b = a2;
            o6o.b(g);
        }
        return g;
    }

    public static o6o g(o6o o6o, t6o t6o, boolean z) {
        int i;
        int i2 = t6o.b;
        if (i2 == 1) {
            return d(o6o, t6o.f10233a, z);
        }
        if (i2 == 2) {
            String substring = t6o.f10233a.substring(1);
            o6o g = o6o.g(substring, o6o.e);
            if (g != null || !z) {
                return g;
            }
            o6o o6o2 = new o6o(substring, null, null);
            o6o2.g = true;
            o6o.d(o6o2);
            return o6o2;
        } else if (o6o.l().g()) {
            if (i2 == 3) {
                String str = t6o.f10233a;
                try {
                    i = Integer.parseInt(str.substring(1, str.length() - 1));
                    if (i < 1) {
                        throw new XMPException("Array index must be larger than zero", 102);
                    } else if (z && i == o6o.j() + 1) {
                        o6o o6o3 = new o6o(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
                        o6o3.g = true;
                        o6o.b(o6o3);
                    }
                } catch (NumberFormatException unused) {
                    throw new XMPException("Array index not digits.", 102);
                }
            } else if (i2 == 4) {
                i = o6o.j();
            } else {
                int i3 = -1;
                if (i2 == 6) {
                    String[] f = p9n.f(t6o.f10233a);
                    String str2 = f[0];
                    String str3 = f[1];
                    for (int i4 = 1; i4 <= o6o.j() && i3 < 0; i4++) {
                        o6o h = o6o.h(i4);
                        if (h.l().c(256)) {
                            int i5 = 1;
                            while (true) {
                                if (i5 <= h.j()) {
                                    o6o h2 = h.h(i5);
                                    if (str2.equals(h2.f7913a) && str3.equals(h2.b)) {
                                        i3 = i4;
                                        break;
                                    }
                                    i5++;
                                }
                            }
                        } else {
                            throw new XMPException("Field selector must be used on array of struct", 102);
                        }
                    }
                } else if (i2 == 5) {
                    String[] f2 = p9n.f(t6o.f10233a);
                    String str4 = f2[0];
                    String str5 = f2[1];
                    int i6 = t6o.d;
                    if ("xml:lang".equals(str4)) {
                        int h3 = h(o6o, p9n.e(str5));
                        if (h3 >= 0 || (i6 & 4096) <= 0) {
                            i = h3;
                        } else {
                            o6o o6o4 = new o6o(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, null, null);
                            o6o4.d(new o6o("xml:lang", "x-default", null));
                            o6o.a(1, o6o4);
                            i = 1;
                        }
                    } else {
                        i = 1;
                        loop2: while (i < o6o.j()) {
                            Iterator u = o6o.h(i).u();
                            while (u.hasNext()) {
                                o6o o6o5 = (o6o) u.next();
                                if (str4.equals(o6o5.f7913a) && str5.equals(o6o5.b)) {
                                    break loop2;
                                }
                            }
                            i++;
                        }
                    }
                } else {
                    throw new XMPException("Unknown array indexing step in FollowXPathStep", 9);
                }
                i = i3;
            }
            if (1 > i || i > o6o.j()) {
                return null;
            }
            return o6o.h(i);
        } else {
            throw new XMPException("Indexing applied to non-array", 102);
        }
    }

    public static int h(o6o o6o, String str) {
        if (o6o.l().g()) {
            for (int i = 1; i <= o6o.j(); i++) {
                o6o h = o6o.h(i);
                if (h.r() && "xml:lang".equals(h.n(1).f7913a) && str.equals(h.n(1).b)) {
                    return i;
                }
            }
            return -1;
        }
        throw new XMPException("Language item must be used on array", 102);
    }

    public static void i(o6o o6o) {
        if (o6o.l().h()) {
            for (int i = 2; i <= o6o.j(); i++) {
                o6o h = o6o.h(i);
                if (h.r() && "x-default".equals(h.n(1).b)) {
                    try {
                        ((ArrayList) o6o.i()).remove(i - 1);
                        if (o6o.d.isEmpty()) {
                            o6o.d = null;
                        }
                        o6o.a(1, h);
                    } catch (XMPException unused) {
                    }
                    if (i == 2) {
                        o6o.h(2).b = h.b;
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static n7i j(n7i n7i, Object obj) {
        if (n7i == null) {
            n7i = new n7i();
        }
        if (n7i.h()) {
            n7i.e(2048, true);
        }
        if (n7i.c(2048)) {
            n7i.e(1024, true);
        }
        if (n7i.c(1024)) {
            n7i.e(512, true);
        }
        if (!n7i.i() || obj == null || obj.toString().length() <= 0) {
            n7i.a(n7i.f11278a);
            return n7i;
        }
        throw new XMPException("Structs and arrays can't have values", 103);
    }
}
