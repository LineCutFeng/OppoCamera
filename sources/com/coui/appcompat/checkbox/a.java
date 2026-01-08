package com.coui.appcompat.checkbox;

import android.graphics.drawable.Drawable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUICheckBox f1304a;
    public final /* synthetic */ Drawable b;

    public /* synthetic */ a(COUICheckBox cOUICheckBox, Drawable drawable) {
        this.f1304a = cOUICheckBox;
        this.b = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUICheckBox.access$200(this.f1304a, this.b);
    }
}
