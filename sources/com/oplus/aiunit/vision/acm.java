package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.bcm;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import java.util.HashMap;

/* compiled from: TimelineMapDecoder.java */
/* loaded from: classes8.dex */
public final class acm {

    /* renamed from: a  reason: collision with root package name */
    public a f1867a;
    public final TimeNodeType b;
    public final b c = new b();

    /* compiled from: TimelineMapDecoder.java */
    /* loaded from: classes8.dex */
    public class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        public volatile boolean f1868a;

        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            bcm.b bVar;
            while (!this.f1868a) {
                synchronized (acm.this) {
                    b bVar2 = acm.this.c;
                    synchronized (bVar2) {
                        bVar = bVar2.f1869a;
                        if (bVar != null) {
                            bVar2.f1869a = bVar.h;
                            bVar2.b.remove(bVar);
                        }
                    }
                    if (bVar == null && !this.f1868a) {
                        fke.c(acm.this);
                    }
                }
                if (bVar != null) {
                    bVar.run();
                }
            }
        }
    }

    /* compiled from: TimelineMapDecoder.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public bcm.b f1869a;
        public final HashMap<bcm.b, bcm.b> b = new HashMap<>();
    }

    public acm(TimeNodeType timeNodeType) {
        this.b = timeNodeType;
    }
}
