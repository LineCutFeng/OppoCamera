package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.tbl.exoplayer2.util.ListenerSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class hi6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5084a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hi6(ii6 ii6, View view, int i) {
        this.c = ii6;
        this.d = view;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5084a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                ((ii6) obj2).a0(i2, (View) obj);
                return;
            default:
                ListenerSet.b((CopyOnWriteArraySet) obj2, i2, (ListenerSet.Event) obj);
                return;
        }
    }

    public /* synthetic */ hi6(CopyOnWriteArraySet copyOnWriteArraySet, int i, ListenerSet.Event event) {
        this.c = copyOnWriteArraySet;
        this.b = i;
        this.d = event;
    }
}
