package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlShader.kt */
@SourceDebugExtension({"SMAP\nGlShader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlShader.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/shader/GlShader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1855#2,2:263\n1855#2,2:265\n1855#2,2:267\n1855#2,2:269\n1855#2,2:271\n1855#2,2:273\n1855#2,2:275\n1855#2,2:277\n1855#2,2:279\n1855#2,2:281\n1855#2,2:283\n1855#2,2:285\n1855#2,2:287\n1855#2,2:289\n*S KotlinDebug\n*F\n+ 1 GlShader.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/shader/GlShader\n*L\n181#1:263,2\n182#1:265,2\n183#1:267,2\n184#1:269,2\n185#1:271,2\n186#1:273,2\n187#1:275,2\n219#1:277,2\n220#1:279,2\n221#1:281,2\n222#1:283,2\n225#1:285,2\n226#1:287,2\n227#1:289,2\n*E\n"})
/* loaded from: classes12.dex */
public final class q69 {

    /* renamed from: a  reason: collision with root package name */
    public final p4k f8822a = p4k.d;
    public final LinkedHashMap<Integer, p4k> b = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, p4k> c = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, p4k> d = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, p4k> e = new LinkedHashMap<>();
    public final LinkedHashMap<Integer, p4k> f = new LinkedHashMap<>();
    public final LinkedList<p4k> g = new LinkedList<>();
    public final LinkedHashMap<Integer, p4k> h = new LinkedHashMap<>();

    public q69() {
        p4k p4k = p4k.d;
    }

    public final void a(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "const");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.c;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
        }
    }

    public final void b(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "exec");
        this.g.add(p4k);
    }

    public final void c(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "exec");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.h;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
        }
    }

    public final void d(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "exec");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.f;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
        }
    }

    public final void e(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "field");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.d;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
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
        if (!Intrinsics.areEqual(q69.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.render.shader.GlShader");
        q69 q69 = (q69) obj;
        if (Intrinsics.areEqual(this.b, q69.b) && Intrinsics.areEqual(this.c, q69.c) && Intrinsics.areEqual(this.d, q69.d) && Intrinsics.areEqual(this.e, q69.e) && Intrinsics.areEqual(this.f, q69.f) && Intrinsics.areEqual(this.g, q69.g) && Intrinsics.areEqual(this.h, q69.h)) {
            return true;
        }
        return false;
    }

    public final void f(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "method");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.e;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
        }
    }

    public final void g(p4k p4k) {
        Intrinsics.checkNotNullParameter(p4k, "struct");
        LinkedHashMap<Integer, p4k> linkedHashMap = this.b;
        p4k p4k2 = linkedHashMap.get(Integer.valueOf(p4k.a()));
        if (p4k2 == null || p4k.b > p4k2.b) {
            linkedHashMap.put(Integer.valueOf(p4k.a()), p4k);
        }
    }

    public final String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f8822a);
        Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        Collection<p4k> values = this.b.values();
        Intrinsics.checkNotNullExpressionValue(values, "structs.values");
        for (Object obj : values) {
            sb.append(obj);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        Collection<p4k> values2 = this.c.values();
        Intrinsics.checkNotNullExpressionValue(values2, "consts.values");
        for (Object obj2 : values2) {
            sb.append(obj2);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        Collection<p4k> values3 = this.d.values();
        Intrinsics.checkNotNullExpressionValue(values3, "fields.values");
        for (Object obj3 : values3) {
            sb.append(obj3);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        Collection<p4k> values4 = this.e.values();
        Intrinsics.checkNotNullExpressionValue(values4, "methods.values");
        for (Object obj4 : values4) {
            sb.append(obj4);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        p4k p4k = p4k.d;
        sb.append(p4k.L);
        Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        Collection<p4k> values5 = this.f.values();
        Intrinsics.checkNotNullExpressionValue(values5, "execStarts.values");
        for (Object obj5 : values5) {
            sb.append(obj5);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        for (Object obj6 : this.g) {
            sb.append(obj6);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        Collection<p4k> values6 = this.h.values();
        Intrinsics.checkNotNullExpressionValue(values6, "execEnds.values");
        for (Object obj7 : values6) {
            sb.append(obj7);
            Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        }
        p4k p4k2 = p4k.d;
        sb.append(p4k.M);
        Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
        sb.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb, "append('\\n')");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "sb.toString()");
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

    public final boolean i() {
        if (!this.b.isEmpty() || !this.c.isEmpty() || !this.d.isEmpty() || !this.e.isEmpty() || !this.f.isEmpty() || !this.g.isEmpty() || !this.h.isEmpty()) {
            return false;
        }
        return true;
    }
}
