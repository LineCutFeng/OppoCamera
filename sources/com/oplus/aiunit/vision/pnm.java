package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bk1;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.remoteconfig.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TrackRecordManager.kt */
/* loaded from: classes11.dex */
public final class pnm {

    /* renamed from: a  reason: collision with root package name */
    public final ExecutorService f8582a = Executors.newSingleThreadExecutor(new lnm(this));
    public final ExecutorService b = Executors.newSingleThreadExecutor(new mnm(this));
    public c c;
    public final long d;
    public final lmm e;
    public final rja f;

    public pnm(long j, lmm lmm, a aVar) {
        Intrinsics.checkParameterIsNotNull(lmm, "trackEventDao");
        Intrinsics.checkParameterIsNotNull(aVar, "remoteConfigManager");
        this.d = j;
        this.e = lmm;
        this.f = aVar;
    }

    public final void a(int i, List list) {
        if (this.f.a()) {
            bk1.e.getClass();
            bk1 a2 = bk1.b.a();
            a2.f2399a = i;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((qoa) it.next()).getEventTime()));
            }
            a2.b = arrayList;
            glm.v.getClass();
            tlm f = glm.b.a(this.d).f();
            f.getClass();
            Intrinsics.checkParameterIsNotNull(a2, NotificationCompat.CATEGORY_EVENT);
            f.f10409a.execute(new slm(f, a2));
        }
    }
}
