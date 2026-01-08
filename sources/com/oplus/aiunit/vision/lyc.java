package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vj9;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MeshDesc.kt */
/* loaded from: classes8.dex */
public final class lyc {

    /* renamed from: a  reason: collision with root package name */
    public final c f6967a;
    public final Buffer b;
    public final Buffer c;
    public final List<vj9.e> d;
    public final int e = 0;
    public final int f = 4;
    public final int g = 0;
    public final int h = 6;

    /* compiled from: MeshDesc.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f6968a;

        /* compiled from: MeshDesc.kt */
        /* renamed from: com.oplus.aiunit.vision.lyc$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0319a extends a {
            public static final C0319a b = new C0319a();

            public C0319a() {
                super("aPos");
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0319a)) {
                    return false;
                }
                C0319a aVar = (C0319a) obj;
                return true;
            }

            public final int hashCode() {
                return 592215490;
            }

            public final String toString() {
                return "Pos";
            }
        }

        /* compiled from: MeshDesc.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b b = new b();

            public b() {
                super("aUv");
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return true;
            }

            public final int hashCode() {
                return -812180109;
            }

            public final String toString() {
                return "Uv";
            }
        }

        public a(String str) {
            this.f6968a = str;
        }
    }

    /* compiled from: MeshDesc.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static lyc a() {
            c.a aVar = c.a.b;
            Buffer position = ByteBuffer.allocateDirect(80).order(ByteOrder.nativeOrder()).asFloatBuffer().put(new float[]{-0.5f, -0.5f, 0.0f, 0.0f, 0.0f, 0.5f, -0.5f, 0.0f, 1.0f, 0.0f, 0.5f, 0.5f, 0.0f, 1.0f, 1.0f, -0.5f, 0.5f, 0.0f, 0.0f, 1.0f}).position(0);
            Intrinsics.checkNotNullExpressionValue(position, "position(...)");
            Buffer position2 = ByteBuffer.allocateDirect(24).order(ByteOrder.nativeOrder()).asIntBuffer().put(new int[]{0, 1, 2, 2, 3, 0}).position(0);
            Intrinsics.checkNotNullExpressionValue(position2, "position(...)");
            return new lyc(aVar, position, position2, CollectionsKt.listOf((Object[]) new vj9.e[]{new vj9.e(a.C0319a.b.f6968a, 3, 0), new vj9.e(a.b.b.f6968a, 2, 12)}));
        }
    }

    /* compiled from: MeshDesc.kt */
    /* loaded from: classes8.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f6969a = 4;

        /* compiled from: MeshDesc.kt */
        /* loaded from: classes8.dex */
        public static final class a extends c {
            public static final a b = new a();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return true;
            }

            public final int hashCode() {
                return -1290502268;
            }

            public final String toString() {
                return "Triangles";
            }
        }
    }

    static {
        new b();
    }

    public lyc(c.a aVar, Buffer buffer, Buffer buffer2, List list) {
        Intrinsics.checkNotNullParameter(aVar, "drawMode");
        Intrinsics.checkNotNullParameter(buffer, "vertices");
        Intrinsics.checkNotNullParameter(buffer2, "indices");
        Intrinsics.checkNotNullParameter(list, "vertexDescs");
        this.f6967a = aVar;
        this.b = buffer;
        this.c = buffer2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyc)) {
            return false;
        }
        lyc lyc = (lyc) obj;
        if (Intrinsics.areEqual(this.f6967a, lyc.f6967a) && Intrinsics.areEqual(this.b, lyc.b) && Intrinsics.areEqual(this.c, lyc.c) && Intrinsics.areEqual(this.d, lyc.d) && this.e == lyc.e && this.f == lyc.f && this.g == lyc.g && this.h == lyc.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return Integer.hashCode(this.h) + l65.a(this.g, l65.a(this.f, l65.a(this.e, ra3.a(this.d, (hashCode2 + ((hashCode + (this.f6967a.hashCode() * 31)) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MeshDesc(drawMode=");
        sb.append(this.f6967a);
        sb.append(", vertices=");
        sb.append(this.b);
        sb.append(", indices=");
        sb.append(this.c);
        sb.append(", vertexDescs=");
        sb.append(this.d);
        sb.append(", verticesOffset=");
        sb.append(this.e);
        sb.append(", verticesCount=");
        sb.append(this.f);
        sb.append(", indicesOffset=");
        sb.append(this.g);
        sb.append(", indicesCount=");
        return cic.a(sb, this.h, ")");
    }
}
