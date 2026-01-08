package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.util.ArrayMap;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlProgram.kt */
@SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgram\n+ 2 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgramKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,531:1\n518#2:532\n518#2:533\n518#2:534\n13579#3,2:535\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgram\n*L\n56#1:532\n62#1:533\n67#1:534\n80#1:535,2\n*E\n"})
/* loaded from: classes12.dex */
public final class p69 implements nja {
    public static final a e = new a();
    public static final b f = b.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final b6i f8355a;
    public int b;
    public boolean c;
    public final LinkedHashMap d = new LinkedHashMap();

    /* compiled from: GlProgram.kt */
    /* loaded from: classes12.dex */
    public static final class a extends ThreadLocal<ArrayMap<b6i, p69>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArrayMap<b6i, p69> initialValue() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: GlProgram.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function1<b6i, p69> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final p69 invoke(b6i b6i) {
            Intrinsics.checkNotNullParameter(b6i, "programShader");
            return new p69(b6i);
        }
    }

    /* compiled from: GlProgram.kt */
    @SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgram$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgramKt\n*L\n1#1,531:1\n361#2,7:532\n215#3,2:539\n518#4:541\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/tbluniformeditor/common/opengl2/program/GlProgram$Companion\n*L\n143#1:532,7\n151#1:539,2\n169#1:541\n*E\n"})
    /* loaded from: classes12.dex */
    public static final class c {
        public static final void a(int i, int i2, String str) {
            a aVar = p69.e;
            int glCreateShader = GLES20.glCreateShader(i2);
            GLES20.glShaderSource(glCreateShader, str);
            GLES20.glCompileShader(glCreateShader);
            boolean z = true;
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            if (iArr[0] != 1) {
                z = false;
            }
            String str2 = GLES20.glGetShaderInfoLog(glCreateShader) + ", source: " + str;
            if (!z) {
                cj0.f("GlUtil", str2, null);
            }
            GLES20.glAttachShader(i, glCreateShader);
            GLES20.glDeleteShader(glCreateShader);
            GlUtil.a();
        }
    }

    static {
        new c();
    }

    public p69(b6i b6i) {
        this.f8355a = b6i;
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
        if (!Intrinsics.areEqual(p69.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.program.GlProgram");
        if (this.b == ((p69) obj).b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.nja
    public final void recycle() {
        if (this.c) {
            this.c = false;
            GLES20.glDeleteProgram(this.b);
            GlUtil.a();
        }
    }
}
