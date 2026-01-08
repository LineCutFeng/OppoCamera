package com.oplus.aiunit.vision;

import androidx.media3.session.MediaController;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class vic implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaController f11276a;

    public /* synthetic */ vic(MediaController mediaController) {
        this.f11276a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11276a.release();
    }
}
