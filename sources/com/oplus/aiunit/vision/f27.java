package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.y27;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateScopeRequester.kt */
/* loaded from: classes10.dex */
public abstract class f27 implements n9a, CoroutineScope, g9a {

    /* renamed from: a  reason: collision with root package name */
    public final d27 f3933a;
    public final g17 b;
    public final /* synthetic */ lb c;

    public f27(g9a g9a, d27 d27, y27.c cVar) {
        Intrinsics.checkNotNullParameter(g9a, "glScope");
        Intrinsics.checkNotNullParameter(d27, "eliminateParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
        this.f3933a = d27;
        this.b = cVar;
        this.c = new lb(g9a);
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final d27 a() {
        return this.f3933a;
    }

    public final sqj b() {
        qre qre = this.f3933a.d;
        if (qre != null) {
            return qre.f9136a;
        }
        return null;
    }

    public abstract String d();

    @Override // com.oplus.aiunit.vision.g9a
    public <T> na1.a<T> g(re8.a<T> aVar, na1.c<T> cVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        return this.c.g(aVar, cVar);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c.b;
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final void resume() {
    }
}
