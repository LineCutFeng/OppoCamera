package com.coui.appcompat.poplist;

import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIPopupListWindow.AnonymousClass2 f1313a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public /* synthetic */ b(COUIPopupListWindow.AnonymousClass2 r1, View view, int i) {
        this.f1313a = r1;
        this.b = view;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1313a.lambda$onItemClick$0(this.b, this.c);
    }
}
