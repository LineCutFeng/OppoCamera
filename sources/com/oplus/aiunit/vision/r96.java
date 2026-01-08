package com.oplus.aiunit.vision;

import android.app.Application;
import android.opengl.EGLContext;
import android.os.Handler;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditingSession.kt */
@WorkerThread
/* loaded from: classes9.dex */
public final class r96 implements d9a, CoroutineScope {
    public static final int q = (fo7.j("debug.longphoto.size", 50) * 1024) * 1024;

    /* renamed from: a  reason: collision with root package name */
    public final Function1<mp6, Unit> f9338a;
    public final Function1<pzj, Unit> b;
    public final int c;
    public final v86 d;
    public final ozj e;
    public final c3b f;
    public final ah1 g;
    public final fic h;
    public final xg1 i;
    public final tg1 j;
    public final ai1 k;
    public final zg1 l;
    public final no9 m;
    public final uh1 n;
    public final Lazy o;
    public final eh1 p;

    public r96(Application application, Function1 function1, e3a e3a, e3a e3a2, Function1 function12, int i, EGLContext eGLContext) {
        v86 v86 = new v86();
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(function1, "sessionEditingState");
        Intrinsics.checkNotNullParameter(e3a, "localAlgoBootstrapConfig");
        Intrinsics.checkNotNullParameter(e3a2, "globalAlgoBootstrapConfig");
        Intrinsics.checkNotNullParameter(function12, "configScope");
        Intrinsics.checkNotNullParameter(v86, "editingCoroutineScope");
        Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
        this.f9338a = function1;
        this.b = function12;
        this.c = i;
        this.d = v86;
        o96 o96 = new o96(new ozj("", false, PipelineEditMode.SDR_DISPLAY_MODE, new dme(wh1.e, 30.0f, b77.a(wh1.d)), new nth(wh1.d, 30.0f, b77.a(wh1.d)), 4.0f, q, 4096, 1.0f));
        function12.invoke(o96);
        String str = o96.g;
        boolean z = o96.h;
        PipelineEditMode pipelineEditMode = o96.i;
        float f = o96.j;
        int i2 = o96.k;
        int i3 = o96.l;
        float f2 = o96.m;
        ozj ozj = new ozj(str, z, pipelineEditMode, new dme(o96.d, o96.e, o96.f), new nth(o96.f7947a, o96.b, o96.c), f, i2, i3, f2);
        String str2 = ozj.f8285a;
        if (!Intrinsics.areEqual(str2, "")) {
            this.e = ozj;
            c3b c3b = new c3b();
            this.f = c3b;
            ah1 ah1 = new ah1(application);
            this.g = ah1;
            fic fic = new fic(new cu2(0), v86, p96.INSTANCE);
            this.h = fic;
            xg1 xg1 = new xg1(new n54(ozj.b, ozj.f, ozj.g, ozj.h));
            this.i = xg1;
            tg1 tg1 = new tg1(ah1, fic, xg1);
            this.j = tg1;
            ai1 ai1 = new ai1(c3b, ozj);
            this.k = ai1;
            this.l = new zg1(ai1);
            this.m = no9.f7682a;
            rg1 rg1 = new rg1(application);
            co0 co0 = new co0(application, e3a, e3a2, rg1);
            this.n = new uh1(ah1, ai1, tg1, rg1, fic, ozj, eGLContext, function1, v86, new q96(this));
            this.o = LazyKt.lazy(new m96(this));
            this.p = new eh1(application, rg1, co0);
            return;
        }
        throw new IllegalArgumentException(lda.b("Invalid session name: ", str2));
    }

    @Override // com.oplus.aiunit.vision.c9a
    public final zg1 X() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.c9a
    public final bh1 a() {
        return (bh1) this.o.getValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        uh1 uh1 = this.n;
        uh1.getClass();
        kg8.b("Editor#AvPipelineScheduler", 3, "[destroy]");
        uh1.r = true;
        uh1.b("Stop");
        n68 n68 = uh1.d;
        n68.j = true;
        Handler handler = n68.a().b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        mn9.a(n68.a(), 2, null, null, 14);
        i88 i88 = uh1.e;
        i88.h = true;
        Handler handler2 = i88.g().b;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
        mn9.a(i88.g(), 3, null, null, 14);
        uh1.f();
        ((bh1) this.o.getValue()).close();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d.f11133a;
    }

    @Override // com.oplus.aiunit.vision.c9a
    public final int m() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.c9a
    public final no9 n() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.c9a
    public final eh1 n0() {
        return this.p;
    }
}
