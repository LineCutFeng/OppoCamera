package com.oplus.aiunit.vision;

/* compiled from: EditorThemeState.java */
/* loaded from: classes11.dex */
public final class tt6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zt6 f10515a;

    public tt6(zt6 zt6) {
        this.f10515a = zt6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zt6 zt6 = this.f10515a;
        zt6.D();
        zt6.f.notifyDataSetChanged();
    }
}
