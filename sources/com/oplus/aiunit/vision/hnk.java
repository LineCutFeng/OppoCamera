package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleAnimaScene.kt */
/* loaded from: classes8.dex */
public abstract class hnk implements dcb<hnk> {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5149a = true;
    public final boolean b = false;
    public final String c;
    public final a d;
    public Animator e;
    public volatile boolean f;
    public volatile boolean g;
    public final String h;

    /* compiled from: SimpleAnimaScene.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();

        void b();
    }

    public hnk(String str, w wVar) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.c = str;
        this.d = wVar;
        this.h = "SimpleAnimaScene-".concat(str);
    }

    @Override // com.oplus.aiunit.vision.dcb
    public final void a(q5o q5o) {
        Intrinsics.checkNotNullParameter(q5o, "onCompleted");
        if (this.f) {
            q5o.invoke((q5o) this);
        } else {
            b(new ink(this, q5o));
        }
    }

    public abstract void b(ink ink);

    public final void c() {
        Logger.d(this.h, lda.b("onAnimaEnd:", this.c), new Object[0]);
        this.f = true;
        a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.oplus.aiunit.vision.dcb
    public synchronized boolean cancel() {
        if (this.f) {
            return false;
        }
        this.f = true;
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        this.e = null;
        return true;
    }

    public final String toString() {
        return "scene:" + this.c + ",isInterrupt:" + this.f5149a + ",isContinue:" + this.b;
    }
}
