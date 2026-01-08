package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.coa;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TaskManager.kt */
/* loaded from: classes8.dex */
public abstract class qtl<Task extends coa> implements foa<Task> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f9164a = new AtomicBoolean(false);
    public a b;

    /* compiled from: TaskManager.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();
    }

    public final void d() {
        a aVar;
        if (this.f9164a.compareAndSet(false, true) && (aVar = this.b) != null) {
            aVar.a();
        }
    }

    public abstract void e();
}
