package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.o69;
import com.oplus.aiunit.vision.pkd;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import java.lang.reflect.Constructor;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;

/* compiled from: Renderer.kt */
@SourceDebugExtension({"SMAP\nRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Renderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/Renderer\n+ 2 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,158:1\n33#2,3:159\n*S KotlinDebug\n*F\n+ 1 Renderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/Renderer\n*L\n47#1:159,3\n*E\n"})
/* loaded from: classes9.dex */
public abstract class gsi implements mka, oja {

    /* renamed from: a  reason: collision with root package name */
    public final String f4728a;
    public pkd b;
    public o69 c;
    public static final /* synthetic */ KProperty<Object>[] e = {it1.a(gsi.class, "parent", "getParent()Lcom/oplus/gallery/foundation/opengl2/render/renderer/normal/RendererGroup;", 0)};
    public static final b d = new b();
    public static final a f = new a();
    public static final c g = c.INSTANCE;

    /* compiled from: Renderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ThreadLocal<ArrayMap<Class<? extends gsi>, gsi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArrayMap<Class<? extends gsi>, gsi> initialValue() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: Renderer.kt */
    @SourceDebugExtension({"SMAP\nRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Renderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/Renderer$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n372#2,7:159\n1855#3,2:166\n*S KotlinDebug\n*F\n+ 1 Renderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/Renderer$Companion\n*L\n144#1:159,7\n152#1:166,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class b {

        /* compiled from: Renderer.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "clean: is called.";
            }
        }

        public static void a() {
            kg8.c("Renderer", 3, a.INSTANCE);
            ArrayMap<Class<? extends gsi>, gsi> arrayMap = gsi.f.get();
            Intrinsics.checkNotNull(arrayMap);
            Collection<gsi> values = arrayMap.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            for (gsi gsi : values) {
                gsi.recycle();
            }
            gsi.f.remove();
        }

        public static gsi b(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            ArrayMap<Class<? extends gsi>, gsi> arrayMap = gsi.f.get();
            Intrinsics.checkNotNull(arrayMap);
            ArrayMap<Class<? extends gsi>, gsi> arrayMap2 = arrayMap;
            gsi gsi = arrayMap2.get(cls);
            if (gsi == null) {
                gsi = gsi.g.invoke((c) cls);
                arrayMap2.put(cls, gsi);
            }
            Intrinsics.checkNotNull(gsi, "null cannot be cast to non-null type T of com.oplus.gallery.foundation.opengl2.render.renderer.normal.Renderer.Companion.get");
            return gsi;
        }
    }

    /* compiled from: Renderer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function1<Class<? extends gsi>, gsi> {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        public final gsi invoke(Class<? extends gsi> cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            Constructor<? extends gsi> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return (gsi) declaredConstructor.newInstance(new Object[0]);
        }
    }

    /* compiled from: Renderer.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<o69> {
        final /* synthetic */ c6i $shader;
        final /* synthetic */ gsi this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(c6i c6i, gsi gsi) {
            super(0);
            this.$shader = c6i;
            this.this$0 = gsi;
        }

        @Override // kotlin.jvm.functions.Function0
        public final o69 invoke() {
            byte[] bArr;
            byte[] bArr2;
            c6i c6i = this.$shader;
            if (c6i == null) {
                c6i = this.this$0.d();
            }
            int i = 1;
            if (c6i.f2660a.k() && c6i.b.k()) {
                return null;
            }
            o69.a aVar = o69.e;
            Intrinsics.checkNotNullParameter(c6i, "programShader");
            ArrayMap<c6i, o69> arrayMap = o69.e.get();
            Intrinsics.checkNotNull(arrayMap);
            ArrayMap<c6i, o69> arrayMap2 = arrayMap;
            o69 o69 = arrayMap2.get(c6i);
            if (o69 == null) {
                o69 = o69.f.invoke((o69.b) c6i);
                arrayMap2.put(c6i, o69);
            }
            Intrinsics.checkNotNullExpressionValue(o69, "getOrPut(...)");
            o69 o692 = o69;
            boolean z = o692.c;
            LinkedHashMap linkedHashMap = o692.d;
            if (!z) {
                o692.c = true;
                int glCreateProgram = GLES20.glCreateProgram();
                o692.b = glCreateProgram;
                c6i c6i2 = o692.f7902a;
                o69.c.a(glCreateProgram, 35633, c6i2.f2660a.h());
                o69.c.a(o692.b, 35632, c6i2.b.h());
                GLES20.glLinkProgram(o692.b);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(o692.b, 35714, iArr, 0);
                GlUtil.b(iArr[0] == 1, "Unable to link shader program: " + GLES20.glGetProgramInfoLog(o692.b));
                int[] iArr2 = new int[1];
                GLES20.glGetProgramiv(o692.b, 35721, iArr2, 0);
                int i2 = iArr2[0];
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = o692.b;
                    int[] iArr3 = new int[i];
                    GLES20.glGetProgramiv(i4, 35722, iArr3, 0);
                    int i5 = iArr3[0];
                    byte[] bArr3 = new byte[i5];
                    GLES20.glGetActiveAttrib(i4, i3, i5, new int[i], 0, new int[i], 0, new int[i], 0, bArr3, 0);
                    int i6 = 0;
                    while (true) {
                        if (i6 >= i5) {
                            bArr2 = bArr3;
                            i6 = i5;
                            break;
                        }
                        bArr2 = bArr3;
                        if (bArr2[i6] == 0) {
                            break;
                        }
                        i6++;
                        bArr3 = bArr2;
                    }
                    v4k v4k = new v4k(0, new String(bArr2, 0, i6, Charsets.UTF_8));
                    linkedHashMap.put(v4k, Integer.valueOf(GLES20.glGetAttribLocation(o692.b, v4k.b)));
                    i3++;
                    i = 1;
                }
                int[] iArr4 = new int[i];
                GLES20.glGetProgramiv(o692.b, 35718, iArr4, 0);
                int i7 = iArr4[0];
                int i8 = 0;
                while (i8 < i7) {
                    int i9 = o692.b;
                    int[] iArr5 = new int[i];
                    GLES20.glGetProgramiv(i9, 35719, iArr5, 0);
                    int i10 = iArr5[0];
                    byte[] bArr4 = new byte[i10];
                    GLES20.glGetActiveUniform(i9, i8, i10, new int[i], 0, new int[i], 0, new int[i], 0, bArr4, 0);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= i10) {
                            bArr = bArr4;
                            i11 = i10;
                            break;
                        }
                        bArr = bArr4;
                        if (bArr[i11] == 0) {
                            break;
                        }
                        i11++;
                        bArr4 = bArr;
                    }
                    v4k v4k2 = new v4k(1, new String(bArr, 0, i11, Charsets.UTF_8));
                    linkedHashMap.put(v4k2, Integer.valueOf(GLES20.glGetUniformLocation(o692.b, v4k2.b)));
                    i8++;
                    i = 1;
                }
            }
            gsi gsi = this.this$0;
            if (!Intrinsics.areEqual(o692, gsi.c)) {
                t4k[] b = gsi.b();
                Intrinsics.checkNotNullParameter(b, "shaderParams");
                for (t4k t4k : b) {
                    Object obj = linkedHashMap.get(t4k.a());
                    String str = "loadHandle " + t4k.a();
                    if (obj == null) {
                        nd8.a("getOrLog: ", str, " is null.", "GlProgram", null);
                        obj = null;
                    }
                    Integer num = (Integer) obj;
                    t4k.f10212a = num != null ? num.intValue() : -1;
                }
            }
            this.this$0.c = o692;
            return o692;
        }
    }

    /* compiled from: Renderer.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ o69 $glProgram;
        final /* synthetic */ eri $renderArgs;
        final /* synthetic */ gsi this$0;

        /* compiled from: Renderer.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ o69 $program;
            final /* synthetic */ eri $renderArgs;
            final /* synthetic */ gsi this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(gsi gsi, eri eri, o69 o69) {
                super(0);
                this.this$0 = gsi;
                this.$renderArgs = eri;
                this.$program = o69;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.this$0.i(this.$renderArgs, this.$program);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(gsi gsi, o69 o69, eri eri) {
            super(0);
            this.this$0 = gsi;
            this.$glProgram = o69;
            this.$renderArgs = eri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            gsi gsi = this.this$0;
            o69 o69 = this.$glProgram;
            qi8.b(vdo.a(new StringBuilder(), this.this$0.f4728a, ".renderer"), new a(this.this$0, this.$renderArgs, gsi.e(o69 != null ? o69.f7902a : null)));
        }
    }

    /* compiled from: Delegates.kt */
    @SourceDebugExtension({"SMAP\nDelegates.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delegates.kt\nkotlin/properties/Delegates$observable$1\n+ 2 Renderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/Renderer\n*L\n1#1,73:1\n48#2,2:74\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class f extends ObservableProperty<ksi> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ gsi f4729a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(gsi gsi) {
            super(null);
            this.f4729a = gsi;
        }

        @Override // kotlin.properties.ObservableProperty
        public final void afterChange(KProperty<?> kProperty, ksi ksi, ksi ksi2) {
            pkd pkd;
            pkd pkd2;
            Intrinsics.checkNotNullParameter(kProperty, "property");
            ksi ksi3 = ksi2;
            gsi gsi = this.f4729a;
            if (ksi3 == null || (pkd2 = ksi3.b) == null) {
                ArrayMap<String, pkd> arrayMap = pkd.c;
                pkd = pkd.a.a(new String[]{gsi.f4728a});
            } else {
                String str = gsi.f4728a;
                Intrinsics.checkNotNullParameter(str, "node");
                ArrayMap<String, pkd> arrayMap2 = pkd.c;
                pkd = pkd.a.a((String[]) ArraysKt___ArraysJvmKt.plus((String[]) ((Comparable[]) pkd2.f8539a), str));
            }
            gsi.b = pkd;
        }
    }

    public gsi(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f4728a = str;
        ArrayMap<String, pkd> arrayMap = pkd.c;
        this.b = pkd.a.a(new String[]{str});
        Delegates delegates = Delegates.INSTANCE;
        new f(this);
    }

    public abstract t4k[] b();

    public abstract c6i d();

    public o69 e(c6i c6i) {
        return (o69) qi8.b(vdo.a(new StringBuilder(), this.f4728a, ".install"), new d(c6i, this));
    }

    public final void f(eri eri, o69 o69) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        qi8.b(vdo.a(new StringBuilder(), this.f4728a, ".performRenderer"), new e(this, o69, eri));
    }

    public abstract void i(eri eri, o69 o69);

    public String toString() {
        return this.f4728a;
    }

    @Override // com.oplus.aiunit.vision.oja
    public void recycle() {
    }
}
