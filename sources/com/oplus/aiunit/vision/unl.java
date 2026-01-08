package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.oplus.gallery.photoeditor.gl.widget.a;

/* compiled from: SynchronizedHandler.java */
/* loaded from: classes10.dex */
public class unl extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final a f10901a;

    public unl(a aVar) {
        super(Looper.myLooper());
        this.f10901a = aVar;
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        a aVar = this.f10901a;
        aVar.g();
        try {
            super.dispatchMessage(message);
        } finally {
            aVar.e();
        }
    }
}
