package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class kh9 implements jh9 {
    public static final List<b> b = CollectionsKt.listOf((Object[]) new b[]{b.C0291b.h, b.a.h});

    /* renamed from: a  reason: collision with root package name */
    public a f6313a;

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public EGLDisplay f6314a;
        public EGLSurface b;
        public EGLContext c;
        public int[] e;
        public int[] f;
        public final int[] g;
        public Set<String> h;
        public EGLConfig d = null;
        public b i = null;
        public Thread j = null;

        public a(EGLDisplay eGLDisplay) {
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext2, "EGL_NO_CONTEXT");
            int[] iArr = new int[0];
            int[] iArr2 = new int[0];
            int[] iArr3 = new int[2];
            Set<String> emptySet = SetsKt.emptySet();
            Intrinsics.checkNotNullParameter(eGLDisplay, IndexProtocol.CONFIG_DISPLAY);
            Intrinsics.checkNotNullParameter(eGLSurface, "surface");
            Intrinsics.checkNotNullParameter(eGLContext, "context");
            Intrinsics.checkNotNullParameter(eGLContext2, "sharedContext");
            Intrinsics.checkNotNullParameter(iArr, "configAttributes");
            Intrinsics.checkNotNullParameter(new int[0], "surfaceAttributes");
            Intrinsics.checkNotNullParameter(iArr2, "contextAttributes");
            Intrinsics.checkNotNullParameter(iArr3, "eglVersion");
            Intrinsics.checkNotNullParameter(emptySet, "extensions");
            this.f6314a = eGLDisplay;
            this.b = eGLSurface;
            this.c = eGLContext;
            this.e = iArr;
            this.f = iArr2;
            this.g = iArr3;
            this.h = emptySet;
        }
    }

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static abstract class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f6315a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f = 0;
        public final int g = 0;

        /* compiled from: GxEnvironmentImpl.kt */
        /* loaded from: classes8.dex */
        public static final class a extends b {
            public static final a h = new a();

            public a() {
                super("RGBA_8888", 8, 8, 8, 8);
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
                return 1311583518;
            }

            public final String toString() {
                return "RGBA_8888";
            }
        }

        /* compiled from: GxEnvironmentImpl.kt */
        /* renamed from: com.oplus.aiunit.vision.kh9$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0291b extends b {
            public static final C0291b h = new C0291b();

            public C0291b() {
                super("RGBA_F16", 16, 16, 16, 16);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0291b)) {
                    return false;
                }
                C0291b bVar = (C0291b) obj;
                return true;
            }

            public final int hashCode() {
                return -2035887603;
            }

            public final String toString() {
                return "RGBA_F16";
            }
        }

        public b(String str, int i, int i2, int i3, int i4) {
            this.f6315a = str;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[installEnvironment] uninstall previous environment if necessary";
        }
    }

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(0);
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            b bVar = this.$it.i;
            return "[installEnvironment] success to create EGL env with " + bVar;
        }
    }

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            List<b> list = kh9.b;
            return "[installEnvironment] failed to create EGL env with " + list + "!";
        }
    }

    /* compiled from: GxEnvironmentImpl.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[uninstallEnvironment]";
        }
    }

    public static void h(a aVar) {
        boolean z;
        Thread thread = aVar.j;
        if (thread == null || Thread.currentThread().getId() != thread.getId()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            cj.g("GlEnvironmentImpl", null, gi9.INSTANCE);
        }
        EGLDisplay eGLDisplay = aVar.f6314a;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT)) {
            cj.e("GlEnvironmentImpl", hi9.INSTANCE);
        } else {
            cj.d("GlEnvironmentImpl", null, ii9.INSTANCE, 2);
        }
    }

    @Override // com.oplus.aiunit.vision.jh9
    public final Set<String> a() {
        Set<String> set;
        a aVar = this.f6313a;
        if (aVar == null || (set = aVar.h) == null) {
            return SetsKt.emptySet();
        }
        return set;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b() {
        /*
            r10 = this;
            com.oplus.aiunit.vision.kh9$a r10 = r10.f6313a
            r0 = 0
            if (r10 == 0) goto L_0x0077
            android.opengl.EGLDisplay r1 = r10.f6314a
            android.opengl.EGLDisplay r2 = android.opengl.EGL14.EGL_NO_DISPLAY
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 0
            r3 = 2
            java.lang.String r4 = "GlEnvironmentImpl"
            if (r1 == 0) goto L_0x0019
            com.oplus.aiunit.vision.lh9 r10 = com.oplus.aiunit.vision.lh9.INSTANCE
            com.oplus.aiunit.vision.cj.d(r4, r2, r10, r3)
            goto L_0x0038
        L_0x0019:
            android.opengl.EGLSurface r1 = r10.b
            android.opengl.EGLSurface r5 = android.opengl.EGL14.EGL_NO_SURFACE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r1 == 0) goto L_0x0029
            com.oplus.aiunit.vision.mh9 r10 = com.oplus.aiunit.vision.mh9.INSTANCE
            com.oplus.aiunit.vision.cj.d(r4, r2, r10, r3)
            goto L_0x0038
        L_0x0029:
            android.opengl.EGLContext r1 = r10.c
            android.opengl.EGLContext r5 = android.opengl.EGL14.EGL_NO_CONTEXT
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r1 == 0) goto L_0x003a
            com.oplus.aiunit.vision.nh9 r10 = com.oplus.aiunit.vision.nh9.INSTANCE
            com.oplus.aiunit.vision.cj.d(r4, r2, r10, r3)
        L_0x0038:
            r5 = r0
            goto L_0x0073
        L_0x003a:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread r5 = r10.j
            if (r5 == 0) goto L_0x0056
            long r6 = r5.getId()
            long r8 = r1.getId()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L_0x0056
            com.oplus.aiunit.vision.oh9 r6 = new com.oplus.aiunit.vision.oh9
            r6.<init>(r5, r1)
            com.oplus.aiunit.vision.cj.g(r4, r2, r6)
        L_0x0056:
            android.opengl.EGLDisplay r5 = r10.f6314a
            android.opengl.EGLSurface r6 = r10.b
            android.opengl.EGLContext r7 = r10.c
            boolean r5 = android.opengl.EGL14.eglMakeCurrent(r5, r6, r6, r7)
            if (r5 == 0) goto L_0x0063
            goto L_0x0064
        L_0x0063:
            r1 = r2
        L_0x0064:
            r10.j = r1
            if (r5 == 0) goto L_0x006e
            com.oplus.aiunit.vision.ph9 r10 = com.oplus.aiunit.vision.ph9.INSTANCE
            com.oplus.aiunit.vision.cj.e(r4, r10)
            goto L_0x0073
        L_0x006e:
            com.oplus.aiunit.vision.qh9 r10 = com.oplus.aiunit.vision.qh9.INSTANCE
            com.oplus.aiunit.vision.cj.d(r4, r2, r10, r3)
        L_0x0073:
            r10 = 1
            if (r5 != r10) goto L_0x0077
            r0 = r10
        L_0x0077:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kh9.b():boolean");
    }

    public final EGLContext c() {
        EGLContext eGLContext;
        a aVar = this.f6313a;
        if (aVar != null && (eGLContext = aVar.c) != null) {
            return eGLContext;
        }
        EGLContext eGLContext2 = EGL14.EGL_NO_CONTEXT;
        Intrinsics.checkNotNullExpressionValue(eGLContext2, "EGL_NO_CONTEXT");
        return eGLContext2;
    }

    public final EGLDisplay d() {
        EGLDisplay eGLDisplay;
        a aVar = this.f6313a;
        if (aVar != null && (eGLDisplay = aVar.f6314a) != null) {
            return eGLDisplay;
        }
        EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
        Intrinsics.checkNotNullExpressionValue(eGLDisplay2, "EGL_NO_DISPLAY");
        return eGLDisplay2;
    }

    public final EGLSurface e() {
        EGLSurface eGLSurface;
        a aVar = this.f6313a;
        if (aVar != null && (eGLSurface = aVar.b) != null) {
            return eGLSurface;
        }
        EGLSurface eGLSurface2 = EGL14.EGL_NO_SURFACE;
        Intrinsics.checkNotNullExpressionValue(eGLSurface2, "EGL_NO_SURFACE");
        return eGLSurface2;
    }

    public final boolean f() {
        Thread thread;
        a aVar = this.f6313a;
        if (aVar != null) {
            thread = aVar.j;
        } else {
            thread = null;
        }
        return Intrinsics.areEqual(thread, Thread.currentThread());
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x024f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x024b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(com.oplus.aiunit.vision.d07.a r25) {
        /*
        // Method dump skipped, instructions count: 623
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kh9.g(com.oplus.aiunit.vision.d07$a):boolean");
    }

    public final void i() {
        a aVar = this.f6313a;
        if (aVar != null) {
            if (!Intrinsics.areEqual(aVar.f6314a, EGL14.EGL_NO_DISPLAY)) {
                h(aVar);
                cj.e("GlEnvironmentImpl", bi9.INSTANCE);
                if (!Intrinsics.areEqual(aVar.b, EGL14.EGL_NO_SURFACE)) {
                    EGL14.eglDestroySurface(aVar.f6314a, aVar.b);
                    cj.e("GlEnvironmentImpl", ci9.INSTANCE);
                }
                if (!Intrinsics.areEqual(aVar.c, EGL14.EGL_NO_CONTEXT)) {
                    EGL14.eglDestroyContext(aVar.f6314a, aVar.c);
                    cj.e("GlEnvironmentImpl", di9.INSTANCE);
                }
                EGL14.eglTerminate(aVar.f6314a);
                cj.e("GlEnvironmentImpl", ei9.INSTANCE);
            }
            EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
            Intrinsics.checkNotNullExpressionValue(eGLDisplay, "EGL_NO_DISPLAY");
            Intrinsics.checkNotNullParameter(eGLDisplay, "<set-?>");
            aVar.f6314a = eGLDisplay;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(eGLSurface, "EGL_NO_SURFACE");
            Intrinsics.checkNotNullParameter(eGLSurface, "<set-?>");
            aVar.b = eGLSurface;
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(eGLContext, "EGL_NO_CONTEXT");
            Intrinsics.checkNotNullParameter(eGLContext, "<set-?>");
            aVar.c = eGLContext;
            cj.e("GlEnvironmentImpl", fi9.INSTANCE);
            cj.f("GlEnvironmentImpl", f.INSTANCE);
        }
    }
}
