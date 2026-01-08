package com.coui.appcompat.poplist;

import android.view.View;
import com.coui.appcompat.poplist.COUIClickSelectMenu;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIClickSelectMenu.AnonymousClass1 f1312a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ a(COUIClickSelectMenu.AnonymousClass1 r1, View view, int i, int i2) {
        this.f1312a = r1;
        this.b = view;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        COUIClickSelectMenu.AnonymousClass1.a(this.f1312a, this.b, this.c, this.d);
    }
}
