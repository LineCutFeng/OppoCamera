package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.d6l;
import com.oplus.aiunit.vision.fx3;
import com.oplus.aiunit.vision.j34;
import com.oplus.aiunit.vision.w24;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.p1;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import com.oplus.gallery.cobox.systemdependencies.task.a;
import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class cx3 implements ly3 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3030a;
    public final v44 b;
    public final c c;
    public final a d;
    public final g44 e;
    public final fx3 f;
    public final j34 g;
    public final vy3 h;
    public final o24 i;
    public final xx3 j;
    public final ny3 k = new ny3(this);
    public final SpawnSystem l;
    public final n6l m;

    public cx3(Context context, ig4 ig4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ig4, "sharedEgl");
        this.f3030a = context;
        v44 v44 = new v44();
        this.b = v44;
        c cVar = new c(this);
        this.c = cVar;
        a aVar = new a(this, ig4);
        this.d = aVar;
        g44 g44 = new g44(this);
        this.e = g44;
        fx3 fx3 = new fx3(this);
        this.f = fx3;
        a44 a44 = new a44(this);
        j34 j34 = new j34(this);
        this.g = j34;
        vy3 vy3 = new vy3(this);
        this.h = vy3;
        o24 o24 = new o24(this);
        this.i = o24;
        w24 w24 = new w24(this);
        ux3 ux3 = new ux3(this);
        s24 s24 = new s24(this);
        vx3 vx3 = new vx3(this);
        xx3 xx3 = new xx3(this);
        this.j = xx3;
        fy3 fy3 = new fy3(this, xw3.INSTANCE, new yw3(this));
        SpawnSystem spawnSystem = new SpawnSystem();
        this.l = spawnSystem;
        r3k r3k = new r3k();
        olb olb = new olb();
        orm orm = new orm();
        ix0 ix0 = new ix0();
        usi usi = new usi();
        nrh nrh = new nrh();
        bj7 bj7 = new bj7();
        hdh hdh = new hdh();
        gc1 gc1 = new gc1();
        flk flk = new flk();
        com.oplus.gallery.cobox.systems.fallback.a aVar2 = new com.oplus.gallery.cobox.systems.fallback.a();
        n6l n6l = new n6l(v44, new bx3(this), MapsKt.mapOf(TuplesKt.to(d6l.e.f3135a, CollectionsKt.listOf("spawn")), TuplesKt.to(d6l.f.f3136a, CollectionsKt.listOf((Object[]) new String[]{"setup", "layout", "transform", "animating", "playback"})), TuplesKt.to(d6l.c.f3133a, CollectionsKt.listOf((Object[]) new String[]{"audiomix", "rendering"})), TuplesKt.to(d6l.b.f3132a, CollectionsKt.listOf((Object[]) new String[]{"presentation", "export"})), TuplesKt.to(d6l.a.f3131a, CollectionsKt.listOf("fallback")), TuplesKt.to(d6l.d.f3134a, CollectionsKt.listOf("shutdown"))));
        this.m = n6l;
        rw3 rw3 = new rw3(this);
        m44 m44 = g44.c;
        m44.getClass();
        Intrinsics.checkNotNullParameter(rw3, "block");
        rw3.invoke((rw3) m44);
        sw3 sw3 = new sw3(this);
        fx3.e eVar = fx3.g;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(sw3, TrackHelper.KEY_ACTION_NAME);
        sw3.invoke((sw3) eVar);
        tw3 tw3 = new tw3(this);
        w24.b bVar = w24.j;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(tw3, TrackHelper.KEY_ACTION_NAME);
        tw3.invoke((tw3) bVar);
        uw3 uw3 = new uw3(this);
        yx3 yx3 = cVar.d;
        yx3.getClass();
        Intrinsics.checkNotNullParameter(uw3, "scope");
        uw3.invoke((uw3) yx3);
        vw3 vw3 = new vw3(this);
        j34.b bVar2 = j34.n;
        bVar2.getClass();
        Intrinsics.checkNotNullParameter(vw3, TrackHelper.KEY_ACTION_NAME);
        vw3.invoke((vw3) bVar2);
        h54 h54 = v44.b;
        h54.d(spawnSystem);
        h54.d(r3k);
        h54.d(olb);
        h54.d(orm);
        h54.d(ix0);
        h54.d(hdh);
        h54.d(usi);
        h54.d(gc1);
        h54.d(nrh);
        h54.d(bj7);
        h54.d(aVar2);
        h54.d(flk);
        g54 g54 = v44.c;
        g54.b(cVar);
        g54.b(fx3);
        g54.b(a44);
        g54.b(j34);
        g54.b(vy3);
        g54.b(o24);
        g54.b(aVar);
        g54.b(w24);
        g54.b(ux3);
        g54.b(vx3);
        g54.b(s24);
        g54.b(xx3);
        g54.b(fy3);
        v44.d = n6l;
        cj.g("CoEcs", null, new u44(v44));
        v44.d.a();
    }

    @Override // com.oplus.aiunit.vision.ly3
    public final c a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ly3
    public final v44 b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.ly3
    public final a c() {
        return this.d;
    }

    public final void d(Function1<? super u1, Unit> function1) {
        Object obj;
        Intrinsics.checkNotNullParameter(function1, "scope");
        c cVar = this.c;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(function1, "scope");
        ReentrantLock reentrantLock = cVar.q;
        reentrantLock.lock();
        try {
            Result.Companion companion = Result.Companion;
            c.d dVar = cVar.c;
            function1.invoke(dVar);
            obj = Result.m99constructorimpl(dVar);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            cj.d("CoBoxConfigManager", r5, null, 4);
        }
        reentrantLock.unlock();
        cj.a("CoBoxConfigManager", new p1(cVar));
    }

    public final ghm e() {
        n6l n6l = this.m;
        n6l.e.a();
        return n6l.h;
    }

    @Override // com.oplus.aiunit.vision.ly3
    public final Context getContext() {
        return this.f3030a;
    }
}
