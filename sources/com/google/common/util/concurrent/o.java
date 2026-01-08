package com.google.common.util.concurrent;

import com.google.common.util.concurrent.JdkFutureAdapters;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ JdkFutureAdapters.ListenableFutureAdapter f1477a;

    public /* synthetic */ o(JdkFutureAdapters.ListenableFutureAdapter listenableFutureAdapter) {
        this.f1477a = listenableFutureAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JdkFutureAdapters.ListenableFutureAdapter.O3(this.f1477a);
    }
}
