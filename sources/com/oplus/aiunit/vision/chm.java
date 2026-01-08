package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeoutWatcher.kt */
/* loaded from: classes10.dex */
public final class chm<T> {

    /* renamed from: a  reason: collision with root package name */
    public final a<T> f2802a;
    public final Handler b;

    /* compiled from: TimeoutWatcher.kt */
    /* loaded from: classes10.dex */
    public interface a<T> {
        void a(T t);
    }

    public chm() {
        e5o e5o = e5o.f3554a;
        Intrinsics.checkNotNullParameter(e5o, "timeoutCallback");
        this.f2802a = e5o;
        Handler createAsync = Handler.createAsync(Looper.getMainLooper());
        Intrinsics.checkNotNullExpressionValue(createAsync, "createAsync(Looper.getMainLooper())");
        this.b = createAsync;
    }
}
