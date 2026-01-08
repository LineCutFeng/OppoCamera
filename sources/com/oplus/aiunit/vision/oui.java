package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* compiled from: RequestBodyImpl.java */
/* loaded from: classes9.dex */
public final class oui extends ForwardingSink {

    /* renamed from: a  reason: collision with root package name */
    public long f8231a = 0;
    public long b = 0;
    public final /* synthetic */ pui c;

    /* compiled from: RequestBodyImpl.java */
    /* loaded from: classes9.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ long f8232a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(long j) {
            this.f8232a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            oui oui = oui.this;
            s6i s6i = oui.c.b;
            long j = this.f8232a;
            long j2 = oui.b;
            if (j == j2) {
                z = true;
            } else {
                z = false;
            }
            s6i.a(j, j2, z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oui(pui pui, Sink sink) {
        super(sink);
        this.c = pui;
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(@NonNull Buffer buffer, long j) {
        super.write(buffer, j);
        int i = (this.b > 0 ? 1 : (this.b == 0 ? 0 : -1));
        pui pui = this.c;
        if (i == 0) {
            this.b = pui.contentLength();
        }
        long j2 = this.f8231a + j;
        this.f8231a = j2;
        if (pui.b != null) {
            t3c.a().post(new a(j2));
        }
    }
}
