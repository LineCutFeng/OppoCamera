package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wp4;

/* compiled from: EditorNavigateState.java */
/* loaded from: classes10.dex */
public final class xm6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ym6 f12183a;

    public xm6(ym6 ym6) {
        this.f12183a = ym6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = wp4.a.f11802a;
        ym6 ym6 = this.f12183a;
        if (z) {
            d3c.a(new StringBuilder("updateEditStatus, mNewStateId: "), ym6.s, "EditorNavigateState", null);
        }
        int i = ym6.s;
        ym6.s = -1;
        ym6.getClass();
        ym6.V(i);
        ym6.P(true);
        ym6.O(true);
    }
}
