package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.oplus.channel.client.utils.Constants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Chronoscope.kt */
/* loaded from: classes8.dex */
public final class lb3 {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<? super Long, Boolean> f6690a;
    public long f;
    public boolean b = true;
    public long c = 60;
    public final Choreographer d = Choreographer.getInstance();
    public final Handler e = new Handler(Looper.getMainLooper());
    public final jb3 g = new jb3(this);
    public final kb3 h = new kb3(this);

    public lb3(o6l o6l) {
        Intrinsics.checkNotNullParameter(o6l, Constants.METHOD_CALLBACK);
        this.f6690a = o6l;
    }

    public final void a() {
        if (this.b) {
            Choreographer choreographer = this.d;
            jb3 jb3 = this.g;
            choreographer.removeFrameCallback(jb3);
            choreographer.postFrameCallback(jb3);
            return;
        }
        Handler handler = this.e;
        kb3 kb3 = this.h;
        handler.removeCallbacks(kb3);
        handler.post(kb3);
    }
}
