package com.oplus.aiunit.vision;

import androidx.annotation.UiThread;
import com.oplus.aiunit.vision.q91;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ContentLoader.kt */
/* loaded from: classes8.dex */
public abstract class ts4<Result> {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f10488a;
    public final iwh b;
    public final CoroutineScope c;
    public final Function1<Result, Unit> d;
    public volatile int e;
    public o5o f;

    public ts4(qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.f10488a = qlc;
        this.b = iwh;
        this.c = coroutineScope;
        this.d = dVar;
    }

    @UiThread
    public final void b() {
        boolean z;
        synchronized (this) {
            int i = this.e;
            if (i == 0) {
                synchronized (this) {
                    this.e = 3;
                    Unit unit = Unit.INSTANCE;
                }
            } else if (i != 1) {
                if (!(i == 2 || i == 3 || i == 4)) {
                    throw new IllegalStateException("[cancelLoad] Unknown loadState " + this.e);
                }
            } else {
                o5o o5o = this.f;
                if (o5o != null) {
                    z = o5o.cancel(true);
                } else {
                    z = false;
                }
                if (z) {
                    d();
                }
            }
        }
    }

    public abstract ecb<Result> c();

    public void d() {
    }
}
