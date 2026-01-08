package com.oplus.aiunit.vision;

import android.view.Choreographer;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: AnimatorHandler.kt */
/* loaded from: classes4.dex */
public final class yy0 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f12761a;
    public long b;
    public final ArrayList<k68> c = new ArrayList<>();
    public final a d = new a(this);

    /* compiled from: AnimatorHandler.kt */
    /* loaded from: classes4.dex */
    public static final class a implements Choreographer.FrameCallback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ yy0 f12762a;

        public a(yy0 yy0) {
            this.f12762a = yy0;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            long currentTimeMillis = System.currentTimeMillis();
            yy0 yy0 = this.f12762a;
            long j2 = currentTimeMillis - yy0.b;
            Iterator<k68> it = yy0.c.iterator();
            while (it.hasNext()) {
                it.next().doFrame(j2);
            }
            if (yy0.f12761a) {
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }
}
