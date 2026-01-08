package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: Executors.java */
/* loaded from: classes5.dex */
public final class nd7 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f7559a = new a();
    public static final b b = new b();

    /* compiled from: Executors.java */
    /* loaded from: classes5.dex */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            l9n.e().post(runnable);
        }
    }

    /* compiled from: Executors.java */
    /* loaded from: classes5.dex */
    public class b implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            runnable.run();
        }
    }
}
