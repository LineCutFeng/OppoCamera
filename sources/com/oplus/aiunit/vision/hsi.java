package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.util.ArrayMap;
import com.oplus.aiunit.vision.p69;
import com.oplus.aiunit.vision.qkd;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* compiled from: Renderer.kt */
/* loaded from: classes12.dex */
public abstract class hsi implements lka, nja {
    public static final a c = new a();
    public static final b d = b.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final String f5212a;
    public p69 b;

    /* compiled from: Renderer.kt */
    /* loaded from: classes12.dex */
    public static final class a extends ThreadLocal<ArrayMap<Class<? extends hsi>, hsi>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArrayMap<Class<? extends hsi>, hsi> initialValue() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: Renderer.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function1<Class<? extends hsi>, hsi> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final hsi invoke(Class<? extends hsi> cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            Constructor<? extends hsi> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return (hsi) declaredConstructor.newInstance(new Object[0]);
        }
    }

    /* compiled from: Renderer.kt */
    @SourceDebugExtension({"SMAP\nRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Renderer.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/renderer/normal/Renderer$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n361#2,7:146\n1855#3,2:153\n*S KotlinDebug\n*F\n+ 1 Renderer.kt\ncom/oplus/tbluniformeditor/common/opengl2/render/renderer/normal/Renderer$Companion\n*L\n131#1:146,7\n139#1:153,2\n*E\n"})
    /* loaded from: classes12.dex */
    public static final class c {
        public static hsi a(Class cls) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            ArrayMap<Class<? extends hsi>, hsi> arrayMap = hsi.c.get();
            Intrinsics.checkNotNull(arrayMap);
            ArrayMap<Class<? extends hsi>, hsi> arrayMap2 = arrayMap;
            hsi hsi = arrayMap2.get(cls);
            if (hsi == null) {
                hsi = hsi.d.invoke((b) cls);
                arrayMap2.put(cls, hsi);
            }
            Intrinsics.checkNotNull(hsi, "null cannot be cast to non-null type T of com.oplus.tbluniformeditor.common.opengl2.render.renderer.normal.Renderer.Companion.get");
            return hsi;
        }
    }

    public hsi(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f5212a = str;
        ArrayMap<String, qkd> arrayMap = qkd.c;
        qkd.b.a(new String[]{str});
    }

    public static void i(hsi hsi, fri fri) {
        hsi.getClass();
        Intrinsics.checkNotNullParameter(fri, "renderArgs");
        hsi.j(fri, hsi.f(null));
    }

    public abstract s4k[] d();

    public abstract b6i e();

    public p69 f(b6i b6i) {
        b6i b6i2;
        boolean z;
        boolean z2;
        byte[] bArr;
        byte[] bArr2;
        int i;
        if (b6i == null) {
            b6i2 = e();
        } else {
            b6i2 = b6i;
        }
        int i2 = 0;
        int i3 = 1;
        if (!b6i2.f2229a.i() || !b6i2.b.i()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        p69.a aVar = p69.e;
        Intrinsics.checkNotNullParameter(b6i2, "programShader");
        ArrayMap<b6i, p69> arrayMap = p69.e.get();
        Intrinsics.checkNotNull(arrayMap);
        ArrayMap<b6i, p69> arrayMap2 = arrayMap;
        p69 p69 = arrayMap2.get(b6i2);
        if (p69 == null) {
            p69 = p69.f.invoke((p69.b) b6i2);
            arrayMap2.put(b6i2, p69);
        }
        Intrinsics.checkNotNullExpressionValue(p69, "cachePool.get()!!.getOrP…eateFunc(programShader) }");
        p69 p692 = p69;
        boolean z3 = p692.c;
        LinkedHashMap linkedHashMap = p692.d;
        if (!z3) {
            p692.c = true;
            int glCreateProgram = GLES20.glCreateProgram();
            p692.b = glCreateProgram;
            b6i b6i3 = p692.f8355a;
            p69.c.a(glCreateProgram, 35633, b6i3.f2229a.h());
            p69.c.a(p692.b, 35632, b6i3.b.h());
            GLES20.glLinkProgram(p692.b);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(p692.b, 35714, iArr, 0);
            if (iArr[0] == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            String str = "Unable to link shader program: " + GLES20.glGetProgramInfoLog(p692.b);
            if (!z2) {
                cj0.f("GlUtil", str, null);
            }
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(p692.b, 35721, iArr2, 0);
            int i4 = iArr2[0];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = p692.b;
                int[] iArr3 = new int[i3];
                GLES20.glGetProgramiv(i6, 35722, iArr3, 0);
                int i7 = iArr3[0];
                byte[] bArr3 = new byte[i7];
                GLES20.glGetActiveAttrib(i6, i5, i7, new int[i3], 0, new int[i3], 0, new int[i3], 0, bArr3, 0);
                int i8 = 0;
                while (true) {
                    if (i8 >= i7) {
                        bArr2 = bArr3;
                        i8 = i7;
                        break;
                    }
                    bArr2 = bArr3;
                    if (bArr2[i8] == 0) {
                        break;
                    }
                    i8++;
                    bArr3 = bArr2;
                }
                u4k u4k = new u4k(0, new String(bArr2, 0, i8, Charsets.UTF_8));
                linkedHashMap.put(u4k, Integer.valueOf(GLES20.glGetAttribLocation(p692.b, u4k.b)));
                i5++;
                i3 = 1;
            }
            int[] iArr4 = new int[i3];
            GLES20.glGetProgramiv(p692.b, 35718, iArr4, 0);
            int i9 = iArr4[0];
            int i10 = 0;
            while (i10 < i9) {
                int i11 = p692.b;
                int[] iArr5 = new int[i3];
                GLES20.glGetProgramiv(i11, 35719, iArr5, i2);
                int i12 = iArr5[i2];
                byte[] bArr4 = new byte[i12];
                GLES20.glGetActiveUniform(i11, i10, i12, new int[i3], 0, new int[i3], 0, new int[i3], 0, bArr4, 0);
                int i13 = 0;
                while (true) {
                    if (i13 >= i12) {
                        bArr = bArr4;
                        i13 = i12;
                        break;
                    }
                    bArr = bArr4;
                    if (bArr[i13] == 0) {
                        break;
                    }
                    i13++;
                    bArr4 = bArr;
                }
                u4k u4k2 = new u4k(1, new String(bArr, 0, i13, Charsets.UTF_8));
                linkedHashMap.put(u4k2, Integer.valueOf(GLES20.glGetUniformLocation(p692.b, u4k2.b)));
                i10++;
                i3 = 1;
                i2 = 0;
            }
        }
        if (!Intrinsics.areEqual(p692, this.b)) {
            s4k[] d2 = d();
            Intrinsics.checkNotNullParameter(d2, "shaderParams");
            int length = d2.length;
            for (int i14 = i2; i14 < length; i14++) {
                s4k s4k = d2[i14];
                Integer num = (Integer) linkedHashMap.get(s4k.a());
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = -1;
                }
                s4k.f9759a = i;
            }
        }
        this.b = p692;
        return p692;
    }

    public abstract void j(fri fri, p69 p69);

    public final String toString() {
        return this.f5212a;
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
    }
}
