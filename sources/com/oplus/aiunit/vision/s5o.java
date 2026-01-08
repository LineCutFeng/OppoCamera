package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.k5o;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Work.kt */
@SourceDebugExtension({"SMAP\nWork.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Work.kt\ncom/oplus/support/dmp/aiask/work/Worker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
/* loaded from: classes8.dex */
public final class s5o<R> implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final String f9770a;
    public final dcb<R> b;
    public final icb<R> c;
    public final m5o<R> d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    public s5o(String str, dcb dcb, icb icb, k5o.e eVar) {
        Intrinsics.checkNotNullParameter(dcb, "job");
        Intrinsics.checkNotNullParameter(icb, "jobFinishListener");
        Intrinsics.checkNotNullParameter(eVar, "workStateListener");
        this.f9770a = str;
        this.b = dcb;
        this.c = icb;
        this.d = eVar;
    }

    public final boolean a() {
        AtomicBoolean atomicBoolean = this.e;
        if (atomicBoolean.get()) {
            return true;
        }
        if (!this.b.cancel()) {
            return false;
        }
        atomicBoolean.set(true);
        this.d.a(this);
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e.get()) {
            Logger.d("Worker", new p5o(this), new Object[0]);
            return;
        }
        this.b.a(new q5o(this));
    }

    @Override // java.lang.Object
    public final String toString() {
        dcb<R> dcb = this.b;
        Class<?> cls = dcb.getClass();
        int hashCode = dcb.hashCode();
        StringBuilder sb = new StringBuilder("sessionName={");
        sb.append(this.f9770a);
        sb.append("}, job={");
        sb.append(cls);
        sb.append(",jobId=");
        return cic.a(sb, hashCode, "}");
    }
}
