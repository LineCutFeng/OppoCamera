package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlShader.kt */
@SourceDebugExtension({"SMAP\nGlShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlShader.kt\ncom/oplus/gallery/foundation/opengl2/render/shader/GlShader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1855#2,2:263\n1855#2,2:265\n1855#2,2:267\n1855#2,2:269\n1855#2,2:271\n1855#2,2:273\n1855#2,2:275\n1855#2,2:277\n1855#2,2:279\n1855#2,2:281\n1855#2,2:283\n1855#2,2:285\n1855#2,2:287\n1855#2,2:289\n*S KotlinDebug\n*F\n+ 1 GlShader.kt\ncom/oplus/gallery/foundation/opengl2/render/shader/GlShader\n*L\n181#1:263,2\n182#1:265,2\n183#1:267,2\n184#1:269,2\n185#1:271,2\n186#1:273,2\n187#1:275,2\n219#1:277,2\n220#1:279,2\n221#1:281,2\n222#1:283,2\n225#1:285,2\n226#1:287,2\n227#1:289,2\n*E\n"})
/* loaded from: classes9.dex */
public final class r69 {

    /* renamed from: a  reason: collision with root package name */
    public q4k f9298a = q4k.d;
    public final LinkedHashMap<Integer, q4k> b = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, q4k> c = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, q4k> d = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, q4k> e = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, q4k> f = new LinkedHashMap<>();
    public final LinkedList<q4k> g = new LinkedList<>();
    public final LinkedHashMap<Integer, q4k> h = new LinkedHashMap<>();

    public r69() {
        q4k q4k = q4k.d;
    }

    public final void a(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "const");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.c;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final void b(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "exec");
        this.g.add(q4k);
    }

    public final void c(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "exec");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.h;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final void d(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "exec");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.f;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final void e(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "field");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.d;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(r69.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.render.shader.GlShader");
        r69 r69 = (r69) obj;
        if (Intrinsics.areEqual(this.b, r69.b) && Intrinsics.areEqual(this.c, r69.c) && Intrinsics.areEqual(this.d, r69.d) && Intrinsics.areEqual(this.e, r69.e) && Intrinsics.areEqual(this.f, r69.f) && Intrinsics.areEqual(this.g, r69.g) && Intrinsics.areEqual(this.h, r69.h)) {
            return true;
        }
        return false;
    }

    public final void f(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "method");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.e;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final void g(q4k q4k) {
        Intrinsics.checkNotNullParameter(q4k, "struct");
        LinkedHashMap<Integer, q4k> linkedHashMap = this.b;
        q4k q4k2 = linkedHashMap.get(Integer.valueOf(q4k.a()));
        if (q4k2 == null || q4k.b > q4k2.b) {
            linkedHashMap.put(Integer.valueOf(q4k.a()), q4k);
        }
    }

    public final String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9298a);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        Collection<q4k> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (Object obj : values) {
            sb.append(obj);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        Collection<q4k> values2 = this.c.values();
        Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
        for (Object obj2 : values2) {
            sb.append(obj2);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        Collection<q4k> values3 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(values3, "<get-values>(...)");
        for (Object obj3 : values3) {
            sb.append(obj3);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        Collection<q4k> values4 = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values4, "<get-values>(...)");
        for (Object obj4 : values4) {
            sb.append(obj4);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        q4k q4k = q4k.d;
        sb.append(q4k.H0);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        Collection<q4k> values5 = this.f.values();
        Intrinsics.checkNotNullExpressionValue(values5, "<get-values>(...)");
        for (Object obj5 : values5) {
            sb.append(obj5);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        for (Object obj6 : this.g) {
            sb.append(obj6);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        Collection<q4k> values6 = this.h.values();
        Intrinsics.checkNotNullExpressionValue(values6, "<get-values>(...)");
        for (Object obj7 : values6) {
            sb.append(obj7);
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        }
        q4k q4k2 = q4k.d;
        sb.append(q4k.I0);
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public final int hashCode() {
        int hashCode = this.c.hashCode();
        int hashCode2 = this.d.hashCode();
        int hashCode3 = this.e.hashCode();
        int hashCode4 = this.f.hashCode();
        int hashCode5 = this.g.hashCode();
        return this.h.hashCode() + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.b.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final void i() {
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
    }

    public final void j(r69 r69) {
        Intrinsics.checkNotNullParameter(r69, "other");
        q4k q4k = r69.f9298a;
        Intrinsics.checkNotNullParameter(q4k, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
        if (q4k.b > this.f9298a.b) {
            this.f9298a = q4k;
        }
        Collection<q4k> values = r69.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (q4k q4k2 : values) {
            g(q4k2);
        }
        Collection<q4k> values2 = r69.c.values();
        Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
        for (q4k q4k3 : values2) {
            a(q4k3);
        }
        Collection<q4k> values3 = r69.d.values();
        Intrinsics.checkNotNullExpressionValue(values3, "<get-values>(...)");
        for (q4k q4k4 : values3) {
            e(q4k4);
        }
        Collection<q4k> values4 = r69.e.values();
        Intrinsics.checkNotNullExpressionValue(values4, "<get-values>(...)");
        for (q4k q4k5 : values4) {
            f(q4k5);
        }
        Collection<q4k> values5 = r69.f.values();
        Intrinsics.checkNotNullExpressionValue(values5, "<get-values>(...)");
        for (q4k q4k6 : values5) {
            d(q4k6);
        }
        for (q4k q4k7 : r69.g) {
            b(q4k7);
        }
        Collection<q4k> values6 = r69.h.values();
        Intrinsics.checkNotNullExpressionValue(values6, "<get-values>(...)");
        for (q4k q4k8 : values6) {
            c(q4k8);
        }
    }

    public final boolean k() {
        if (!this.b.isEmpty() || !this.c.isEmpty() || !this.d.isEmpty() || !this.e.isEmpty() || !this.f.isEmpty() || !this.g.isEmpty() || !this.h.isEmpty()) {
            return false;
        }
        return true;
    }
}
