package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* compiled from: ProgramPool.kt */
/* loaded from: classes9.dex */
public final class a6i {
    public static final a c = new a();
    public static final ThreadLocal<a6i> d = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, Integer> f1804a = new HashMap<>();
    public final HashMap<String, Integer> b = new HashMap<>();

    /* compiled from: ProgramPool.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public final synchronized a6i a() {
            a6i a6i;
            ThreadLocal<a6i> threadLocal = a6i.d;
            a6i = threadLocal.get();
            if (a6i == null) {
                a6i = new a6i();
                threadLocal.set(a6i);
            }
            return a6i;
        }
    }

    public final void a() {
        HashMap<String, Integer> hashMap = this.f1804a;
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            GLES20.glDeleteProgram(entry.getValue().intValue());
        }
        HashMap<String, Integer> hashMap2 = this.b;
        for (Map.Entry<String, Integer> entry2 : hashMap2.entrySet()) {
            GLES20.glDeleteProgram(entry2.getValue().intValue());
        }
        hashMap.clear();
        hashMap2.clear();
    }

    public final int b(String str, String str2) {
        cx7.a(str, "programKey", "attribute vec2 vPosition;\n        attribute vec2 inputTextureCoordinate;\n        varying vec2 textureCoordinate;\n        void main()\n           {\n             gl_Position = vec4(vPosition, 0.0, 1.0);\n             textureCoordinate = inputTextureCoordinate;\n           }", "vertexShader", str2, "fragmentShader");
        HashMap<String, Integer> hashMap = this.f1804a;
        Integer num = hashMap.get(str);
        if (num == null || num.intValue() == 0) {
            num = Integer.valueOf(le8.b(ke8.f6277a, "attribute vec2 vPosition;\n        attribute vec2 inputTextureCoordinate;\n        varying vec2 textureCoordinate;\n        void main()\n           {\n             gl_Position = vec4(vPosition, 0.0, 1.0);\n             textureCoordinate = inputTextureCoordinate;\n           }", str2));
            hashMap.put(str, num);
        }
        return num.intValue();
    }
}
