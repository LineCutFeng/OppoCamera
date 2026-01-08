package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: KeyName.kt */
/* loaded from: classes12.dex */
public final class teb {
    public static final m d = new m();
    public static final ArrayMap<String, teb> e = new ArrayMap<>();
    public static final Lazy<teb> f = LazyKt.lazy(g.INSTANCE);
    public static final Lazy<teb> g = LazyKt.lazy(j.INSTANCE);
    public static final Lazy<teb> h = LazyKt.lazy(l.INSTANCE);
    public static final Lazy<teb> i = LazyKt.lazy(i.INSTANCE);
    public static final Lazy<teb> j = LazyKt.lazy(f.INSTANCE);
    public static final Lazy<teb> k = LazyKt.lazy(h.INSTANCE);
    public static final Lazy<teb> l = LazyKt.lazy(e.INSTANCE);
    public static final Lazy<teb> m = LazyKt.lazy(k.INSTANCE);
    public static final Lazy<teb> n = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<teb> o = LazyKt.lazy(c.INSTANCE);
    public static final Lazy<teb> p = LazyKt.lazy(b.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final qkd f10314a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ teb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(teb teb) {
            super(0);
            this.this$0 = teb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            m mVar = teb.d;
            teb teb = this.this$0;
            qkd qkd = teb.f10314a;
            return qkd + '{' + teb.b + '}';
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function0<teb> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.e, "colorspace");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class c extends Lambda implements Function0<teb> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.e, "outputTexture");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class d extends Lambda implements Function0<teb> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.e, "imageTexture");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class e extends Lambda implements Function0<teb> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "clipRect");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class f extends Lambda implements Function0<teb> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "configRotation");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class g extends Lambda implements Function0<teb> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "imageTexture");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class h extends Lambda implements Function0<teb> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "isMirror");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class i extends Lambda implements Function0<teb> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "photoRotation");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class j extends Lambda implements Function0<teb> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "texturePool");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class k extends Lambda implements Function0<teb> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "trianglesCount");
        }
    }

    /* compiled from: KeyName.kt */
    /* loaded from: classes12.dex */
    public static final class l extends Lambda implements Function0<teb> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final teb invoke() {
            m mVar = teb.d;
            ArrayMap<String, qkd> arrayMap = qkd.c;
            return mVar.c(qkd.d, "verticesFloatArray");
        }
    }

    /* compiled from: KeyName.kt */
    @SourceDebugExtension({"SMAP\nKeyName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyName.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/KeyName$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,150:1\n361#2,7:151\n*S KotlinDebug\n*F\n+ 1 KeyName.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/param/KeyName$Companion\n*L\n143#1:151,7\n*E\n"})
    /* loaded from: classes12.dex */
    public static final class m {
        public static teb a() {
            return teb.o.getValue();
        }

        public static teb b() {
            return teb.n.getValue();
        }

        public final synchronized teb c(qkd qkd, String str) {
            teb teb;
            Intrinsics.checkNotNullParameter(qkd, "<this>");
            Intrinsics.checkNotNullParameter(str, "keyName");
            ArrayMap<String, teb> arrayMap = teb.e;
            String str2 = qkd + '{' + str + '}';
            teb = arrayMap.get(str2);
            if (teb == null) {
                teb = new teb(qkd, str);
                arrayMap.put(str2, teb);
            }
            return teb;
        }
    }

    public teb(qkd qkd, String str) {
        this.f10314a = qkd;
        this.b = str;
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
        if (!Intrinsics.areEqual(teb.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.render.param.KeyName");
        return Intrinsics.areEqual((String) this.c.getValue(), (String) ((teb) obj).c.getValue());
    }

    public final int hashCode() {
        return ((String) this.c.getValue()).hashCode();
    }

    public final String toString() {
        return (String) this.c.getValue();
    }
}
