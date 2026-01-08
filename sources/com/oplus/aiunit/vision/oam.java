package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.business_lib.timeline.viewmodel.e;
import java.util.Iterator;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimeNodeThumbDispatcher.kt */
@SourceDebugExtension({"SMAP\nTimeNodeThumbDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeNodeThumbDispatcher.kt\ncom/oplus/gallery/business_lib/timeline/thumbnailload/TimeNodeThumbDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
/* loaded from: classes8.dex */
public final class oam extends v4m<a.e> {
    public final e m;
    public final x4m n;
    public boolean o;

    /* compiled from: TimeNodeThumbDispatcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "start taskManager is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oam(e eVar, x4m x4m, t5o t5o) {
        super("TIMELINE.TimeNodeThumbDispatcher", eVar.e.s, t5o);
        Intrinsics.checkNotNullParameter(eVar, "swManager");
        Intrinsics.checkNotNullParameter(x4m, "taskStrategy");
        Intrinsics.checkNotNullParameter(t5o, "session");
        this.m = eVar;
        this.n = x4m;
    }

    @Override // com.oplus.aiunit.vision.v4m, com.oplus.aiunit.vision.itl
    public final boolean b() {
        if (!this.j || this.f) {
            return false;
        }
        if (j() || this.i.d() < 3) {
            return super.b();
        }
        e(1000);
        return false;
    }

    @Override // com.oplus.aiunit.vision.itl
    public final void c(long j) {
        if (this.f || !j()) {
            ttl<a.e> ttl = this.m.e.s;
            Intrinsics.checkNotNullParameter(ttl, "taskManager");
            if (!Intrinsics.areEqual(this.b, ttl)) {
                ttl.b = this;
                Intrinsics.checkNotNullParameter(ttl, "<set-?>");
                this.b = ttl;
            }
        } else {
            k();
        }
        e(0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public final void g(coa coa) {
        a.e eVar = (a.e) coa;
        Intrinsics.checkNotNullParameter(eVar, "task");
        eVar.m(new wd8() { // from class: com.oplus.aiunit.vision.nam
            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future) {
                oam oam = oam.this;
                Intrinsics.checkNotNullParameter(oam, "this$0");
                Intrinsics.checkNotNullParameter(future, "it");
                if (!oam.f) {
                    if (oam.j() && oam.b.isEmpty()) {
                        oam.b.e();
                        oam.k();
                    }
                    oam.e(0);
                }
            }
        });
    }

    public final boolean j() {
        Object obj;
        boolean z = false;
        try {
            Result.Companion companion = Result.Companion;
            z = this.m.e.q;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.l(this.f5633a, 3, "isTimelineForeground", r1);
        }
        return z;
    }

    public final void k() {
        boolean z;
        e eVar;
        Object obj;
        Unit unit;
        ttl<a.e> ttl;
        boolean z2;
        ttl<a.e> ttl2;
        Iterator<T> it = this.n.a().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            z = false;
            eVar = this.m;
            if (!hasNext) {
                obj = null;
                break;
            }
            obj = it.next();
            String str = (String) obj;
            Intrinsics.checkNotNullParameter(str, "type");
            com.oplus.gallery.business_lib.timeline.viewmodel.a d = eVar.d(str);
            if (d == null || (ttl2 = d.s) == null || ttl2.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!(!z2)) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 != null) {
            if (!this.o || Intrinsics.areEqual(str2, eVar.e.f13679a.f12011a)) {
                z = true;
            }
            if (!z) {
                str2 = null;
            }
            if (str2 != null) {
                com.oplus.gallery.business_lib.timeline.viewmodel.a d2 = eVar.d(str2);
                if (d2 == null || (ttl = d2.s) == null) {
                    unit = null;
                } else {
                    Intrinsics.checkNotNullParameter(ttl, "taskManager");
                    if (!Intrinsics.areEqual(this.b, ttl)) {
                        ttl.b = this;
                        Intrinsics.checkNotNullParameter(ttl, "<set-?>");
                        this.b = ttl;
                    }
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    kg8.s(this.f5633a, 3, null, a.INSTANCE, 4);
                }
            }
        }
    }
}
