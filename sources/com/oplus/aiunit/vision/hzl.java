package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TexturePool.kt */
/* loaded from: classes9.dex */
public final class hzl {
    public static final ThreadLocal<hzl> c = new ThreadLocal<>();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, Integer> f5301a = new HashMap<>();
    public final HashMap<String, Integer> b = new HashMap<>();

    /* compiled from: TexturePool.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        @JvmStatic
        public static hzl a() {
            ThreadLocal<hzl> threadLocal = hzl.c;
            hzl hzl = threadLocal.get();
            if (hzl != null) {
                return hzl;
            }
            hzl hzl2 = new hzl();
            threadLocal.set(hzl2);
            return hzl2;
        }
    }

    public final void a(GLCanvas gLCanvas) {
        HashMap<String, Integer> hashMap = this.f5301a;
        Set<Map.Entry<String, Integer>> entrySet = hashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
        HashMap<String, Integer> hashMap2 = this.b;
        Set<Map.Entry<String, Integer>> entrySet2 = hashMap2.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet2, "<get-entries>(...)");
        for (Map.Entry<String, Integer> entry : entrySet) {
            if (gLCanvas != null) {
                Integer value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                gLCanvas.f(value.intValue());
            }
        }
        for (Map.Entry<String, Integer> entry2 : entrySet2) {
            if (gLCanvas != null) {
                Integer value2 = entry2.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
                gLCanvas.f(value2.intValue());
            }
        }
        hashMap.clear();
        hashMap2.clear();
    }
}
