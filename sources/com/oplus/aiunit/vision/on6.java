package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class on6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorOliveUIController f8122a;
    public final /* synthetic */ int b;

    public /* synthetic */ on6(EditorOliveUIController editorOliveUIController, int i) {
        this.f8122a = editorOliveUIController;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorOliveUIController.o.invoke$lambda$0(this.f8122a, this.b);
    }
}
