package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StageSystem.kt */
@SourceDebugExtension({"SMAP\nStageSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StageSystem.kt\ncom/oplus/gallery/cobox/ecs/system/StageSystem\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,70:1\n69#2:71\n*S KotlinDebug\n*F\n+ 1 StageSystem.kt\ncom/oplus/gallery/cobox/ecs/system/StageSystem\n*L\n68#1:71\n*E\n"})
/* loaded from: classes8.dex */
public abstract class e6l extends a16 {
    public final String d;
    public final Function1<z9i, Unit> e;
    public final e54 f;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.z9i, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public e6l(String str, Function1<? super z9i, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "queryScope");
        this.d = str;
        this.e = function1;
        this.f = c(function1);
    }

    @Override // com.oplus.aiunit.vision.a16
    public void e(y06 y06, uol uol) {
        Intrinsics.checkNotNullParameter(y06, "context");
        Intrinsics.checkNotNullParameter(uol, "dependencies");
        super.e(y06, uol);
        this.f.c(n9i.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.a16
    public void f() {
        this.f.d();
    }

    public final void g() {
        f6l f6l = (f6l) a16.b(this).get("staging");
        if (f6l != null) {
            f6l.b.e.a();
        }
    }

    public abstract void h(e54 e54, long j);
}
