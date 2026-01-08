package com.oplus.aiunit.vision;

import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifContentLoader.kt */
/* loaded from: classes10.dex */
public abstract class b19<Result> {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f2179a;
    public final iwh b;
    public final CoroutineScope c;
    public final Function1<Result, Unit> d;
    public volatile int e;
    public o5o f;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super Result, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public b19(qlc qlc, iwh iwh, CoroutineScope coroutineScope, Function1<? super Result, Unit> function1) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(function1, "futureListener");
        this.f2179a = qlc;
        this.b = iwh;
        this.c = coroutineScope;
        this.d = function1;
    }

    public abstract ecb<Result> a();

    public abstract void b();

    public final void c() {
        synchronized (this) {
            if (this.e == 0) {
                ecb<Result> a2 = a();
                if (a2 == null) {
                    synchronized (this) {
                        this.e = 2;
                        Unit unit = Unit.INSTANCE;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(this.c, Dispatchers.getMain(), null, new a19(this, null, null), 2, null);
                        kg8.o("GifContentLoader", "[startLoad] can't create load job", null);
                    }
                    return;
                }
                synchronized (this) {
                    this.e = 1;
                    Unit unit2 = Unit.INSTANCE;
                    this.f = this.b.i(a2, new wd8() { // from class: com.oplus.aiunit.vision.z09
                        @Override // com.oplus.aiunit.vision.wd8
                        public final void a(Future future) {
                            b19 b19 = b19.this;
                            Intrinsics.checkNotNullParameter(b19, "this$0");
                            Intrinsics.checkNotNullParameter(future, "future");
                            Job unused2 = BuildersKt__Builders_commonKt.launch$default(b19.c, Dispatchers.getMain(), null, new a19(b19, d65.b(future), null), 2, null);
                        }
                    });
                }
                return;
            }
            throw new IllegalStateException("[startLoad] current is not STATE_INIT");
        }
    }
}
