package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a54;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: System.kt */
/* loaded from: classes8.dex */
public abstract class a16 implements pol {

    /* renamed from: a  reason: collision with root package name */
    public final a54 f1746a;
    public y06 b;
    public uol c;

    public a16() {
        a54 a54 = new a54();
        Intrinsics.checkNotNullParameter(a54, "queries");
        this.f1746a = a54;
    }

    public static final uol b(a16 a16) {
        uol uol = a16.c;
        if (uol != null) {
            return uol;
        }
        throw new IllegalStateException("Should use SystemDependencies after System attached");
    }

    @Override // com.oplus.aiunit.vision.pol
    public void a(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        this.b = y06;
        this.c = uol;
        a54 a54 = this.f1746a;
        a54.getClass();
        Intrinsics.checkNotNullParameter(y06, "context");
        a54.h = y06;
        z44 z44 = y06.a().b;
        z44.f12837a.c(a54.b);
        z44.c.c(a54.c);
        z44.b.c(a54.d);
        w44 w44 = y06.b().b;
        w44.f11551a.c(a54.e);
        w44.c.c(a54.f);
        w44.b.c(a54.g);
        synchronized (a54.f1791a) {
            for (e54 e54 : a54.f1791a) {
                a54.b(e54);
            }
            Unit unit = Unit.INSTANCE;
        }
        e(y06, uol);
    }

    public final e54 c(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "configScope");
        a54 a54 = this.f1746a;
        a54.getClass();
        Intrinsics.checkNotNullParameter(function1, "configScope");
        a54.a aVar = new a54.a();
        function1.invoke(aVar);
        e54 e54 = new e54(a54, aVar);
        synchronized (a54.f1791a) {
            a54.f1791a.add(e54);
            Unit unit = Unit.INSTANCE;
        }
        return e54;
    }

    public final y06 d() {
        y06 y06 = this.b;
        if (y06 != null) {
            return y06;
        }
        throw new IllegalStateException("Should use EcsContext after System attached");
    }

    @Override // com.oplus.aiunit.vision.pol
    public void detach() {
        f();
        a54 a54 = this.f1746a;
        y06 y06 = a54.h;
        if (y06 != null) {
            z44 z44 = y06.a().b;
            z44.f12837a.b(a54.b);
            z44.c.b(a54.c);
            z44.b.b(a54.d);
            w44 w44 = y06.b().b;
            w44.f11551a.b(a54.e);
            w44.c.b(a54.f);
            w44.b.b(a54.g);
        }
    }

    public void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
    }

    public abstract void f();
}
