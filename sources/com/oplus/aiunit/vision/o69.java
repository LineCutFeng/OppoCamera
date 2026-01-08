package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlProgram.kt */
@SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgram\n+ 2 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,533:1\n520#2:534\n520#2:535\n520#2:536\n13309#3:537\n13310#3:541\n46#4,3:538\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgram\n*L\n57#1:534\n63#1:535\n68#1:536\n81#1:537\n81#1:541\n82#1:538,3\n*E\n"})
/* loaded from: classes9.dex */
public final class o69 implements oja {
    public static final a e = new a();
    public static final b f = b.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final c6i f7902a;
    public int b;
    public boolean c;
    public final LinkedHashMap d = new LinkedHashMap();

    /* compiled from: GlProgram.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ThreadLocal<ArrayMap<c6i, o69>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArrayMap<c6i, o69> initialValue() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: GlProgram.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<c6i, o69> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final o69 invoke(c6i c6i) {
            Intrinsics.checkNotNullParameter(c6i, "programShader");
            return new o69(c6i);
        }
    }

    /* compiled from: GlProgram.kt */
    @SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgram$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n*L\n1#1,533:1\n372#2,7:534\n215#3,2:541\n520#4:543\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgram$Companion\n*L\n144#1:534,7\n152#1:541,2\n170#1:543\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c {
        public static final void a(int i, int i2, String str) {
            a aVar = o69.e;
            int glCreateShader = GLES20.glCreateShader(i2);
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            boolean z = true;
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            if (iArr[0] != 1) {
                z = false;
            }
            GlUtil.b(z, GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str);
            GLES20.glAttachShader(i, glCreateShader);
            GLES20.glDeleteShader(glCreateShader);
            GlUtil.a();
        }

        public static void b() {
            Log.d("GlProgram", "clean: is called.");
            ArrayMap<c6i, o69> arrayMap = o69.e.get();
            Intrinsics.checkNotNull(arrayMap);
            for (Map.Entry<c6i, o69> entry : arrayMap.entrySet()) {
                entry.getValue().recycle();
            }
            o69.e.remove();
        }
    }

    static {
        new c();
    }

    public o69(c6i c6i) {
        this.f7902a = c6i;
    }

    public final void a() {
        GLES20.glUseProgram(0);
        GlUtil.a();
    }

    public final void b() {
        GLES20.glUseProgram(this.b);
        GlUtil.a();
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
        if (!Intrinsics.areEqual(o69.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.program.GlProgram");
        if (this.b == ((o69) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
        if (this.c) {
            this.c = false;
            GLES20.glDeleteProgram(this.b);
            GlUtil.a();
        }
    }
}
