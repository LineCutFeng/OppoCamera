package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.GLES30;
import android.util.ArrayMap;
import android.util.Log;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GlProgram.kt */
@SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/BufferDataBinder\n+ 2 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n*L\n1#1,533:1\n520#2:534\n520#2:535\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/BufferDataBinder\n*L\n426#1:534\n427#1:535\n*E\n"})
/* loaded from: classes9.dex */
public final class ig2 extends hg2 {
    public static final a e = new a();
    public static final b f = b.INSTANCE;

    /* renamed from: a  reason: collision with root package name */
    public final Buffer f5478a;
    public int b;
    public int c;
    public boolean d;

    /* compiled from: GlProgram.kt */
    /* loaded from: classes9.dex */
    public static final class a extends ThreadLocal<ArrayMap<FloatBuffer, ig2>> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final ArrayMap<FloatBuffer, ig2> initialValue() {
            return new ArrayMap<>();
        }
    }

    /* compiled from: GlProgram.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<FloatBuffer, ig2> {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        public final ig2 invoke(FloatBuffer floatBuffer) {
            Intrinsics.checkNotNullParameter(floatBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            return new ig2(floatBuffer);
        }
    }

    /* compiled from: GlProgram.kt */
    @SourceDebugExtension({"SMAP\nGlProgram.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/BufferDataBinder$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,533:1\n372#2,7:534\n215#3,2:541\n*S KotlinDebug\n*F\n+ 1 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/BufferDataBinder$Companion\n*L\n496#1:534,7\n504#1:541,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c {
        public static void a() {
            Log.d("BufferDataBinder", "clean: is called.");
            ArrayMap<FloatBuffer, ig2> arrayMap = ig2.e.get();
            Intrinsics.checkNotNull(arrayMap);
            for (Map.Entry<FloatBuffer, ig2> entry : arrayMap.entrySet()) {
                entry.getValue().recycle();
            }
            ig2.e.remove();
        }

        public static ig2 b(FloatBuffer floatBuffer) {
            Intrinsics.checkNotNullParameter(floatBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
            ArrayMap<FloatBuffer, ig2> arrayMap = ig2.e.get();
            Intrinsics.checkNotNull(arrayMap);
            ArrayMap<FloatBuffer, ig2> arrayMap2 = arrayMap;
            ig2 ig2 = arrayMap2.get(floatBuffer);
            if (ig2 == null) {
                ig2 = ig2.f.invoke((b) floatBuffer);
                arrayMap2.put(floatBuffer, ig2);
            }
            Intrinsics.checkNotNullExpressionValue(ig2, "getOrPut(...)");
            return ig2;
        }
    }

    public ig2(Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "vboData");
        this.f5478a = buffer;
    }

    public static void e() {
        GLES30.glBindVertexArray(0);
        GlUtil.a();
    }

    public final void a() {
        GLES30.glBindVertexArray(this.b);
        GlUtil.a();
    }

    public final void b() {
        if (!this.d) {
            this.d = true;
            int[] iArr = new int[1];
            GLES30.glGenVertexArrays(1, iArr, 0);
            this.b = iArr[0];
            int[] iArr2 = new int[1];
            GLES20.glGenBuffers(1, iArr2, 0);
            this.c = iArr2[0];
            GlUtil.a();
            GLES30.glBindVertexArray(this.b);
            GlUtil.a();
            GLES20.glBindBuffer(34962, this.c);
            Buffer buffer = this.f5478a;
            buffer.position(0);
            GLES20.glBufferData(34962, buffer.capacity() * 4, buffer, 35044);
            GlUtil.a();
            d();
        }
    }

    public final void d() {
        GLES20.glBindBuffer(34962, 0);
        GLES30.glBindVertexArray(0);
        GlUtil.a();
    }

    public final void f() {
        GLES30.glBindVertexArray(this.b);
        GlUtil.a();
        GLES20.glBindBuffer(34962, this.c);
        GlUtil.a();
    }

    @Override // com.oplus.aiunit.vision.oja
    public final void recycle() {
        this.d = false;
        GLES30.glDeleteVertexArrays(1, new int[]{this.b}, 0);
        GLES20.glDeleteBuffers(1, new int[]{this.c}, 0);
    }
}
