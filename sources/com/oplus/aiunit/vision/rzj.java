package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.opengl.EGLContext;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionManager.kt */
/* loaded from: classes9.dex */
public final class rzj implements z8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9704a;
    public final e3a b;
    public final ConcurrentHashMap<Integer, d9a> c = new ConcurrentHashMap<>();
    public final c3b d = new c3b();
    public final Lazy e = LazyKt.lazy(szj.INSTANCE);
    public final Lazy f = LazyKt.lazy(tzj.INSTANCE);

    /* compiled from: SessionManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[closeSession] , close session error, invalid sessionId !";
        }
    }

    public rzj(Context context) {
        c79 c79 = new c79();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(c79, "globalAlgoBootstrapConfig");
        this.f9704a = context;
        this.b = c79;
        if (bi8.f2380a) {
            Log.d("TBLUniformEditor: ", "setLogLevel: 40");
            cj0.f2811a = 40;
        }
    }

    @Override // com.oplus.aiunit.vision.z8a
    public final r96 P4(EGLContext eGLContext, e3a e3a, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
        Intrinsics.checkNotNullParameter(e3a, "algoBootstrapConfig");
        Intrinsics.checkNotNullParameter(function1, "sessionEditingState");
        Intrinsics.checkNotNullParameter(function12, "configScope");
        Context context = this.f9704a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Application");
        r96 r96 = new r96((Application) context, function1, e3a, this.b, function12, this.d.a().intValue(), eGLContext);
        this.c.put(Integer.valueOf(r96.c), r96);
        return r96;
    }

    @Override // com.oplus.aiunit.vision.z8a
    public final void r2(int i) {
        d9a d9a;
        ConcurrentHashMap<Integer, d9a> concurrentHashMap = this.c;
        d9a d9a2 = concurrentHashMap.get(Integer.valueOf(i));
        if (d9a2 != null) {
            d9a2.close();
            d9a = concurrentHashMap.remove(Integer.valueOf(i));
        } else {
            d9a = null;
        }
        if (d9a == null) {
            f96.f(kg8.f6299a, "SessionManager", a.INSTANCE);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
