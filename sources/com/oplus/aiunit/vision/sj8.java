package com.oplus.aiunit.vision;

import com.oplus.channel.client.data.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: GalleryMonitor.kt */
/* loaded from: classes9.dex */
public final class sj8 {
    public Timer b;
    public boolean c;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f9953a = new ArrayList();
    public final long d = 60000;

    /* compiled from: GalleryMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sj8 f9954a;

        public a(sj8 sj8) {
            this.f9954a = sj8;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            sj8 sj8 = this.f9954a;
            sj8.getClass();
            kg8.e("GalleryMonitor", "runMonitorTask", null);
            Iterator it = sj8.f9953a.iterator();
            while (it.hasNext()) {
                ((sda) it.next()).a();
            }
        }
    }

    public final void a() {
        if (this.c) {
            kg8.e("GalleryMonitor", "start, already start, return!", null);
            return;
        }
        kg8.e("GalleryMonitor", "start", null);
        this.b = new Timer();
        a aVar = new a(this);
        Timer timer = this.b;
        if (timer != null) {
            long j = this.d;
            timer.schedule(aVar, j, j);
        }
        this.c = true;
    }

    public final void b() {
        kg8.e("GalleryMonitor", Action.LIFE_CIRCLE_VALUE_STOP, null);
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
        }
        this.c = false;
        this.f9953a.clear();
    }
}
