package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.b8i;

/* compiled from: OplusTrack.java */
/* loaded from: classes11.dex */
public final class xhe implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f12122a;
    public final /* synthetic */ boolean b;

    public xhe(Context context, boolean z) {
        this.f12122a = context;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f12122a;
        b8i.a.f2259a.a(context, new h85(context, this.b));
    }
}
