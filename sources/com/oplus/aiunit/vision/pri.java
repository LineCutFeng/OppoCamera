package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.xtl;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableMap;

/* compiled from: RenderPass.kt */
@SourceDebugExtension({"SMAP\nRenderPass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass\n+ 2 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass$UniformDesc$Companion\n+ 3 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,973:1\n955#2:974\n955#2:975\n955#2:976\n955#2:977\n955#2:978\n955#2:979\n955#2:980\n955#2:981\n955#2:982\n955#2:983\n955#2:984\n955#2:985\n955#2:986\n955#2:987\n955#2:988\n955#2:989\n41#3,5:990\n41#3,5:995\n41#3,5:1000\n41#3,5:1005\n41#3,5:1010\n372#4,7:1015\n*S KotlinDebug\n*F\n+ 1 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass\n*L\n257#1:974\n261#1:975\n271#1:976\n281#1:977\n291#1:978\n301#1:979\n311#1:980\n321#1:981\n331#1:982\n341#1:983\n351#1:984\n361#1:985\n371#1:986\n381#1:987\n391#1:988\n401#1:989\n416#1:990,5\n423#1:995,5\n430#1:1000,5\n437#1:1005,5\n444#1:1010,5\n529#1:1015,7\n*E\n"})
/* loaded from: classes8.dex */
public abstract class pri {

    /* renamed from: a  reason: collision with root package name */
    public final xj9 f8638a;
    public l b = l.b.f8658a;
    public c c = c.b.f8643a;
    public b d = b.a.f8640a;
    public d e = d.b.c;
    public e f = e.b.b;
    public j g = j.d.d;
    public a h = a.c.d;
    public h i = h.a.b;
    public final LinkedHashMap j = new LinkedHashMap();
    public final LinkedHashMap k = new LinkedHashMap();
    public final LinkedHashMap l = new LinkedHashMap();
    public final Lazy m = LazyKt.lazy(new n(this));
    public final Lazy n = LazyKt.lazy(new m(this));
    public final Lazy o = LazyKt.lazy(new p(this));

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f8639a;
        public final boolean b;
        public final boolean c;

        /* compiled from: RenderPass.kt */
        /* renamed from: com.oplus.aiunit.vision.pri$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0396a extends a {
            public static final C0396a d = new C0396a();

            public C0396a() {
                super(true, true, true);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0396a)) {
                    return false;
                }
                C0396a aVar = (C0396a) obj;
                return true;
            }

            public final int hashCode() {
                return -643193738;
            }

            public final String toString() {
                return "All";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {
            public static final b d = new b();

            public b() {
                super(true, true, false);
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
                return -874574707;
            }

            public final String toString() {
                return "ExcludeStencil";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {
            public static final c d = new c();

            public c() {
                super(true, true, true);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return 1536220931;
            }

            public final String toString() {
                return "None";
            }
        }

        public a(boolean z, boolean z2, boolean z3) {
            this.f8639a = z;
            this.b = z2;
            this.c = z3;
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public interface b {

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a implements b {

            /* renamed from: a  reason: collision with root package name */
            public static final a f8640a = new a();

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
                return -1118837104;
            }

            public final String toString() {
                return "None";
            }
        }

        /* compiled from: RenderPass.kt */
        /* renamed from: com.oplus.aiunit.vision.pri$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0397b implements b {

            /* renamed from: a  reason: collision with root package name */
            public final wj4 f8641a = null;
            public final Float b = null;
            public final Integer c = null;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0397b)) {
                    return false;
                }
                C0397b bVar = (C0397b) obj;
                if (Intrinsics.areEqual(this.f8641a, bVar.f8641a) && Intrinsics.areEqual((Object) this.b, (Object) bVar.b) && Intrinsics.areEqual(this.c, bVar.c)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                int i;
                int i2;
                int i3 = 0;
                wj4 wj4 = this.f8641a;
                if (wj4 == null) {
                    i = 0;
                } else {
                    i = wj4.hashCode();
                }
                int i4 = i * 31;
                Float f = this.b;
                if (f == null) {
                    i2 = 0;
                } else {
                    i2 = f.hashCode();
                }
                int i5 = (i4 + i2) * 31;
                Integer num = this.c;
                if (num != null) {
                    i3 = num.hashCode();
                }
                return i5 + i3;
            }

            public final String toString() {
                return "Specified(clearColor=" + this.f8641a + ", clearDepth=" + this.b + ", clearStencil=" + this.c + ")";
            }
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public interface c {

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a implements c {

            /* renamed from: a  reason: collision with root package name */
            public static final a f8642a = new a();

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
                return 1064724721;
            }

            public final String toString() {
                return "Disable";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b implements c {

            /* renamed from: a  reason: collision with root package name */
            public static final b f8643a = new b();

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
                return -334279217;
            }

            public final String toString() {
                return "None";
            }
        }

        /* compiled from: RenderPass.kt */
        /* renamed from: com.oplus.aiunit.vision.pri$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0398c implements c {

            /* renamed from: a  reason: collision with root package name */
            public final tii f8644a;

            public C0398c(tii tii) {
                Intrinsics.checkNotNullParameter(tii, "bound");
                this.f8644a = tii;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0398c) && Intrinsics.areEqual(this.f8644a, ((C0398c) obj).f8644a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f8644a.hashCode();
            }

            public final String toString() {
                return "Specified(bound=" + this.f8644a + ")";
            }
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f8645a;
        public final int b;

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a extends d {
            public static final a c = new a();

            public a() {
                super(0, 0);
            }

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
                return 101519519;
            }

            public final String toString() {
                return "Disable";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends d {
            public static final b c = new b();

            public b() {
                super(0, 0);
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
                return -2017495839;
            }

            public final String toString() {
                return "None";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class c extends d {
            public static final c c = new c();

            public c() {
                super(1, 771);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return 1739232717;
            }

            public final String toString() {
                return "OneMinusSrcAlpha";
            }
        }

        public d(int i, int i2) {
            this.f8645a = i;
            this.b = i2;
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f8646a = 0;

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a extends e {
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
                return -1262763048;
            }

            public final String toString() {
                return "Disable";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends e {
            public static final b b = new b();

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
                return 389231688;
            }

            public final String toString() {
                return "None";
            }
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public interface f extends Map<String, Object>, KMutableMap {
        asi a1();
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f8647a;
        public final int b = 5125;
        public final int c;
        public final int d;

        public g(lyc lyc) {
            Intrinsics.checkNotNullParameter(lyc, "meshDesc");
            this.f8647a = lyc.f6967a.f6969a;
            this.c = lyc.g;
            this.d = lyc.h;
        }

        public final boolean equals(Object obj) {
            g gVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && this.f8647a == (gVar = (g) obj).f8647a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f8647a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DrawDesc(drawMode=");
            sb.append(this.f8647a);
            sb.append(", indicesType=");
            sb.append(this.b);
            sb.append(", indicesOffset=");
            sb.append(this.c);
            sb.append(", indicesCount=");
            return cic.a(sb, this.d, ")");
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        public final int[] f8648a;

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a extends h {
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
                return 2126799503;
            }

            public final String toString() {
                return "None";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends h {
            public static final b b = new b();

            public b() {
                super(new int[]{36064});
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
                return 904982032;
            }

            public final String toString() {
                return "OnlyColor0";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class c extends h {
            public static final c b = new c();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return -391140568;
            }

            public final String toString() {
                return "Target";
            }
        }

        public /* synthetic */ h() {
            this(new int[0]);
        }

        public h(int[] iArr) {
            this.f8648a = iArr;
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class i {

        /* compiled from: RenderPass.kt */
        @SourceDebugExtension({"SMAP\nRenderPass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass$Error$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,973:1\n1747#2,3:974\n*S KotlinDebug\n*F\n+ 1 RenderPass.kt\ncom/oplus/gallery/cobox/gfx/technology/RenderPass$Error$Companion\n*L\n660#1:974,3\n*E\n"})
        /* loaded from: classes8.dex */
        public static final class a {
            public static boolean a(i iVar) {
                Intrinsics.checkNotNullParameter(iVar, "<this>");
                if (Intrinsics.areEqual(iVar, e.f8652a)) {
                    return false;
                }
                if (!(iVar instanceof b)) {
                    return true;
                }
                Collection<i> values = ((b) iVar).values();
                if ((values instanceof Collection) && values.isEmpty()) {
                    return false;
                }
                for (i iVar2 : values) {
                    if (a(iVar2)) {
                        return true;
                    }
                }
                return false;
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends i implements Map<String, i>, KMappedMarker {

            /* renamed from: a  reason: collision with root package name */
            public final Map<String, i> f8649a;

            public b(LinkedHashMap linkedHashMap) {
                Intrinsics.checkNotNullParameter(linkedHashMap, "errors");
                this.f8649a = linkedHashMap;
            }

            @Override // java.util.Map
            public final void clear() {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.BiFunction] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i compute(String str, BiFunction<? super String, ? super i, ? extends i> biFunction) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.Function] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i computeIfAbsent(String str, Function<? super String, ? extends i> function) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.util.function.BiFunction] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i computeIfPresent(String str, BiFunction<? super String, ? super i, ? extends i> biFunction) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Map
            public final boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(str, "key");
                return this.f8649a.containsKey(str);
            }

            @Override // java.util.Map
            public final boolean containsValue(Object obj) {
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                Intrinsics.checkNotNullParameter(iVar, "value");
                return this.f8649a.containsValue(iVar);
            }

            @Override // java.util.Map
            public final Set<Map.Entry<String, i>> entrySet() {
                return this.f8649a.entrySet();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // java.util.Map
            public final i get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                String str = (String) obj;
                Intrinsics.checkNotNullParameter(str, "key");
                return this.f8649a.get(str);
            }

            @Override // java.util.Map
            public final boolean isEmpty() {
                return this.f8649a.isEmpty();
            }

            @Override // java.util.Map
            public final Set<String> keySet() {
                return this.f8649a.keySet();
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.util.function.BiFunction] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i merge(String str, i iVar, BiFunction<? super i, ? super i, ? extends i> biFunction) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i put(String str, i iVar) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Map
            public final void putAll(Map<? extends String, ? extends i> map) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i putIfAbsent(String str, i iVar) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // java.util.Map
            public final i remove(Object obj) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ i replace(String str, i iVar) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Map
            public final void replaceAll(BiFunction<? super String, ? super i, ? extends i> biFunction) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            @Override // java.util.Map
            public final int size() {
                return this.f8649a.size();
            }

            @Override // java.lang.Object
            public final String toString() {
                return "Errors" + this.f8649a;
            }

            @Override // java.util.Map
            public final Collection<i> values() {
                return this.f8649a.values();
            }

            @Override // java.util.Map
            public final boolean remove(Object obj, Object obj2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // java.util.Map
            public final /* bridge */ /* synthetic */ boolean replace(String str, i iVar, i iVar2) {
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class c extends i {

            /* renamed from: a  reason: collision with root package name */
            public static final c f8650a = new c();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return true;
            }

            public final int hashCode() {
                return -969842157;
            }

            public final String toString() {
                return "InvalidEnv";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class d extends i {

            /* renamed from: a  reason: collision with root package name */
            public static final d f8651a = new d();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            public final int hashCode() {
                return 101178148;
            }

            public final String toString() {
                return "InvalidThread";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class e extends i {

            /* renamed from: a  reason: collision with root package name */
            public static final e f8652a = new e();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return true;
            }

            public final int hashCode() {
                return -653212779;
            }

            public final String toString() {
                return "None";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class f extends i {

            /* renamed from: a  reason: collision with root package name */
            public static final f f8653a = new f();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return true;
            }

            public final int hashCode() {
                return 1492385764;
            }

            public final String toString() {
                return "Timeout";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class g extends i {

            /* renamed from: a  reason: collision with root package name */
            public final int f8654a;
            public final String b;

            public g(int i, String str) {
                Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
                this.f8654a = i;
                this.b = str;
            }

            public final boolean equals(Object obj) {
                g gVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof g) && this.f8654a == (gVar = (g) obj).f8654a && Intrinsics.areEqual(this.b, gVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (Integer.hashCode(this.f8654a) * 31);
            }

            public final String toString() {
                return "Unknown(handle=" + this.f8654a + ", msg=" + this.b + ")";
            }
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static abstract class j {

        /* renamed from: a  reason: collision with root package name */
        public final int f8655a;
        public final int b;
        public final int c;

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a extends j {
            public final int d;

            public a() {
                this(255);
            }

            @Override // com.oplus.aiunit.vision.pri.j
            public final int a() {
                return this.d;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && this.d == ((a) obj).d) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.d);
            }

            public final String toString() {
                return cic.a(new StringBuilder("Always(stencilRef="), this.d, ")");
            }

            public a(int i) {
                super(519, i, 255);
                this.d = i;
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b extends j {
            public static final b d = new b();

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
                return -179963119;
            }

            public final String toString() {
                return "Disable";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class c extends j {
            public final int d;

            public c() {
                this(255);
            }

            @Override // com.oplus.aiunit.vision.pri.j
            public final int a() {
                return this.d;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && this.d == ((c) obj).d) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.d);
            }

            public final String toString() {
                return cic.a(new StringBuilder("Equal(stencilRef="), this.d, ")");
            }

            public c(int i) {
                super(514, i, 255);
                this.d = i;
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class d extends j {
            public static final d d = new d();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            public final int hashCode() {
                return 2048520111;
            }

            public final String toString() {
                return "None";
            }
        }

        public /* synthetic */ j() {
            this(0, 0, 255);
        }

        public int a() {
            return this.b;
        }

        public j(int i, int i2, int i3) {
            this.f8655a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class k<T> {

        /* renamed from: a  reason: collision with root package name */
        public final String f8656a;
        public final T b;
        public final Class<? extends T> c;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Class cls, Object obj, String str) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(cls, "clazz");
            this.f8656a = str;
            this.b = obj;
            this.c = cls;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            if (Intrinsics.areEqual(this.f8656a, kVar.f8656a) && Intrinsics.areEqual(this.b, kVar.b) && Intrinsics.areEqual(this.c, kVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f8656a.hashCode() * 31;
            T t = this.b;
            if (t == null) {
                i = 0;
            } else {
                i = t.hashCode();
            }
            return this.c.hashCode() + ((hashCode + i) * 31);
        }

        public final String toString() {
            return "UniformDesc(name=" + this.f8656a + ", value=" + this.b + ", clazz=" + this.c + ")";
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public interface l {

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class a implements l {

            /* renamed from: a  reason: collision with root package name */
            public final tii f8657a;

            public a(tii tii) {
                Intrinsics.checkNotNullParameter(tii, "bound");
                this.f8657a = tii;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && Intrinsics.areEqual(this.f8657a, ((a) obj).f8657a)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.f8657a.hashCode();
            }

            public final String toString() {
                return "Specified(bound=" + this.f8657a + ")";
            }
        }

        /* compiled from: RenderPass.kt */
        /* loaded from: classes8.dex */
        public static final class b implements l {

            /* renamed from: a  reason: collision with root package name */
            public static final b f8658a = new b();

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
                return -1531189694;
            }

            public final String toString() {
                return "Target";
            }
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<g> {
        final /* synthetic */ pri this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(pri pri) {
            super(0);
            this.this$0 = pri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g invoke() {
            return new g((lyc) this.this$0.m.getValue());
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<lyc> {
        final /* synthetic */ pri this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(pri pri) {
            super(0);
            this.this$0 = pri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lyc invoke() {
            return this.this$0.g();
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ vyl $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(vyl vyl) {
            super(0);
            this.$value = vyl;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            vyl vyl = this.$value;
            return "[setArgument] Invalid texture(" + vyl + ") can't be set to argument";
        }
    }

    /* compiled from: RenderPass.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<y4k> {
        final /* synthetic */ pri this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(pri pri) {
            super(0);
            this.this$0 = pri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final y4k invoke() {
            return this.this$0.h();
        }
    }

    public pri(xj9 xj9) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        this.f8638a = xj9;
    }

    public abstract String a();

    public final int b(k kVar, z5i z5i) {
        Intrinsics.checkNotNullParameter(z5i, "program");
        Intrinsics.checkNotNullParameter(kVar, "uniform");
        LinkedHashMap linkedHashMap = this.l;
        String str = kVar.f8656a;
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            obj = Integer.valueOf(GLES20.glGetUniformLocation(z5i.u(), kVar.f8656a));
            linkedHashMap.put(str, obj);
        }
        return ((Number) obj).intValue();
    }

    public final void c(xtl.a aVar, int i2, int i3) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        gj.a("notifyTargetResized(" + i2 + " x " + i3 + ")");
        try {
            i(aVar, i2, i3);
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public void d(xtl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
    }

    public boolean e(xtl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
        return true;
    }

    public void f(xtl.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
    }

    public abstract lyc g();

    public abstract y4k h();

    public void i(xtl.a aVar, int i2, int i3) {
        Intrinsics.checkNotNullParameter(aVar, "drawContext");
    }

    public final void j(float f2, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.j.put(str, new k(Float.class, Float.valueOf(f2), str));
    }

    public final void k(int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.j.put(str, new k(Integer.class, Integer.valueOf(i2), str));
    }

    public final void l(String str, f38 f38) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(f38, "value");
        this.j.put(str, new k(f38.class, f38, str));
    }

    public final void m(String str, g38 g38) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(g38, "value");
        this.j.put(str, new k(g38.class, g38, str));
    }

    public final void n(String str, q38 q38) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.j.put(str, new k(q38.class, q38, str));
    }

    public final void o(String str, vyl vyl) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "name");
        if (vyl == null || vyl.isValid()) {
            z = false;
        } else {
            z = true;
        }
        LinkedHashMap linkedHashMap = this.j;
        if (z) {
            cj.d("RenderPass", null, new o(vyl), 2);
            linkedHashMap.put(str, new k(vyl.class, null, str));
            return;
        }
        linkedHashMap.put(str, new k(vyl.class, vyl, str));
    }

    public final void p(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.j.put(str, new k(Boolean.class, Boolean.valueOf(z), str));
    }
}
