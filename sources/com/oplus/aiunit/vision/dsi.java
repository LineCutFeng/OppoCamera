package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.vfxsdk.common.Animator;

/* compiled from: RenderUpdateListener.kt */
/* loaded from: classes4.dex */
public final class dsi implements iv0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fsi f3400a;
    public final /* synthetic */ Animator b;

    public dsi(fsi fsi, Animator animator) {
        this.f3400a = fsi;
        this.b = animator;
    }

    @Override // com.oplus.aiunit.vision.iv0
    public final void a() {
        fsi fsi = this.f3400a;
        String str = fsi.b;
        Animator animator = this.b;
        String name = animator.getData().getName();
        Log.d(str, "AnimEndListener onEnd: " + name + " end");
        fsi.d.remove(animator);
        fsi.e.remove(animator.getData().getName());
        animator.removeAnimEndListener(this);
    }
}
