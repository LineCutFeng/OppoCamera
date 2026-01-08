package com.oplus.aiunit.vision;

import androidx.window.area.WindowAreaControllerImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class u3o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10637a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WindowAreaControllerImpl.RearDisplayPresentationSessionConsumer c;

    public /* synthetic */ u3o(int i, int i2, WindowAreaControllerImpl.RearDisplayPresentationSessionConsumer rearDisplayPresentationSessionConsumer) {
        this.f10637a = i;
        this.b = i2;
        this.c = rearDisplayPresentationSessionConsumer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowAreaControllerImpl.RearDisplayPresentationSessionConsumer.accept$lambda$0(this.f10637a, this.b, this.c);
    }
}
