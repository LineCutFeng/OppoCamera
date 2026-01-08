package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.mediadbsync.sync.SyncOperation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: TaskDispatcher.java */
/* loaded from: classes9.dex */
public final class ktl implements Runnable {
    public static volatile ktl r;
    public final Context c;
    public final hc5 g;
    public tw1 m;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<tw1> f6468a = new ArrayList<>();
    public final ThreadPoolExecutor b = new ThreadPoolExecutor(0, 1, 120, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zsl());
    public final ArrayList d = new ArrayList();
    public final dmb e = new dmb();
    public final Object h = new Object();
    public final Object i = new Object();
    public final Handler j = new Handler(Looper.getMainLooper());
    public final ac3 k = new ac3();
    public boolean l = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = true;
    public boolean q = false;
    public final ir2 f = new ir2();

    /* compiled from: TaskDispatcher.java */
    /* loaded from: classes9.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f6469a;
        public final int b;

        public a(String str, int i) {
            this.f6469a = "";
            this.b = 0;
            this.f6469a = str;
            this.b = i;
        }
    }

    public ktl(Context context) {
        hc5 hc5;
        this.c = context;
        Lazy<hc5> lazy = hc5.b;
        if (bq4.d("feature_is_support_quick_photo_delete", false, false)) {
            hc5 = hc5.b.getValue();
        } else {
            hc5 = null;
        }
        this.g = hc5;
    }

    public static String d() {
        StringBuilder sb = new StringBuilder("((invalid = 4) AND ");
        sb.append(m65.q("local_media"));
        sb.append(" AND (");
        String str = (System.currentTimeMillis() / 1000) + "-date_added";
        Intrinsics.checkNotNullParameter(str, "content");
        sb.append(" ABS(" + str + ')');
        sb.append(" > 60))");
        return sb.toString();
    }

    public final void a(sae sae) {
        if (sae == null) {
            kg8.K("TaskDispatcher", "addMediaSyncListener listener is null!", null);
            return;
        }
        synchronized (this.d) {
            if (!this.d.contains(sae)) {
                this.d.add(sae);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e5, code lost:
        r9.close();
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x022d A[LOOP:3: B:79:0x0227->B:81:0x022d, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
        // Method dump skipped, instructions count: 662
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ktl.b():void");
    }

    public final void c(tnl tnl) {
        if (tnl == null) {
            kg8.e("TaskDispatcher", "enqueue, return by task is null.", null);
            return;
        }
        synchronized (this.h) {
            try {
                if (this.l) {
                    kg8.e("TaskDispatcher", "enqueue, return by paused.", null);
                    return;
                }
                kg8.e("TaskDispatcher", "enqueue, task.type: " + tnl.b(), null);
                int b = tnl.b();
                synchronized (this.f6468a) {
                    boolean isEmpty = this.f6468a.isEmpty();
                    if (b != 3) {
                        Iterator<tw1> it = this.f6468a.iterator();
                        while (it.hasNext()) {
                            tw1 next = it.next();
                            if (next.b() != 3) {
                                if (b == next.b()) {
                                    if (next.b() == 0) {
                                        ((m3l) next).j.addAll(((m3l) tnl).j);
                                    }
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        this.f6468a.clear();
                    }
                    this.f6468a.add(tnl);
                    this.o = true;
                    if (isEmpty) {
                        this.b.execute(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i) {
        ArrayList arrayList;
        if (i != 0) {
            try {
                kg8.e("TaskDispatcher", "postCheckTask.", null);
                Handler handler = this.j;
                ac3 ac3 = this.k;
                handler.removeCallbacks(ac3);
                handler.postDelayed(ac3, 60000);
                h();
                kg8.e("TaskDispatcher", "postCshotScanTask", null);
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new ctl(this, 0));
            } catch (Exception e) {
                kg8.o("TaskDispatcher", "onMediaSyncEnd, error: ", e);
            }
        }
        g();
        if (!this.q) {
            b();
            this.q = true;
        }
        if (!this.d.isEmpty()) {
            synchronized (this.d) {
                arrayList = new ArrayList(this.d);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2((sae) it.next()) { // from class: com.oplus.aiunit.vision.btl
                    public final /* synthetic */ sae b;

                    {
                        this.b = r2;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        CoroutineScope coroutineScope = (CoroutineScope) obj;
                        Continuation continuation = (Continuation) obj2;
                        ktl ktl = ktl.this;
                        ktl.getClass();
                        Object obj3 = LongBgTaskQuotaManager.f13303a;
                        Context context = ktl.c;
                        LongBgTaskQuotaManager.a(context, "TaskDispatcher.onMediaSyncEnd");
                        this.b.a();
                        LongBgTaskQuotaManager.d(context, "TaskDispatcher.onMediaSyncEnd");
                        return null;
                    }
                });
            }
        }
    }

    public final void f() {
        this.j.removeCallbacks(this.k);
        if (!this.d.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            synchronized (this.d) {
                arrayList.addAll(this.d);
            }
            BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(arrayList) { // from class: com.oplus.aiunit.vision.atl

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ List f2079a;

                {
                    this.f2079a = r1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    CoroutineScope coroutineScope = (CoroutineScope) obj;
                    Continuation continuation = (Continuation) obj2;
                    for (sae sae : this.f2079a) {
                        sae.b();
                    }
                    return null;
                }
            });
        }
    }

    public final void g() {
        hc5 hc5 = this.g;
        if (hc5 == null) {
            kg8.e("TaskDispatcher", "postDelayRecycleScanTask skip scan, delayRecycleScanner is null", null);
            return;
        }
        boolean z = !hc5.f5014a;
        boolean contains = this.e.b.contains(SyncOperation.UPDATE);
        if (z || contains) {
            kg8.e("TaskDispatcher", "postDelayRecycleScanTask notifyScan", null);
            if (!hc5.f5014a) {
                hc5.f5014a = true;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new ic5(hc5, null), 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v73, types: [java.util.List] */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x035e  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x037e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x033a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
        // Method dump skipped, instructions count: 1004
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ktl.h():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        tw1 tw1;
        try {
            Object obj = LongBgTaskQuotaManager.f13303a;
            LongBgTaskQuotaManager.a(this.c, "TaskDispatcher.run");
            qi8.d("taskDispatcher.run");
            kg8.e("TaskDispatcher", "run start >>>>>", null);
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = true;
            int i = 0;
            while (true) {
                synchronized (this.f6468a) {
                    if (!this.f6468a.isEmpty()) {
                        if (this.o) {
                            this.o = false;
                            Collections.sort(this.f6468a);
                        }
                        tw1 = this.f6468a.remove(0);
                    } else {
                        tw1 = null;
                    }
                }
                if (tw1 == null) {
                    kg8.e("TaskDispatcher", "run end   <<<<< cost time: " + (System.currentTimeMillis() - currentTimeMillis), null);
                    e(i);
                    return;
                }
                i = tw1.b();
                if (z) {
                    f();
                    z = false;
                }
                dmb dmb = this.e;
                HashSet hashSet = dmb.f3333a;
                if (!hashSet.isEmpty()) {
                    hashSet.clear();
                }
                HashSet hashSet2 = dmb.b;
                if (!hashSet2.isEmpty()) {
                    hashSet2.clear();
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                synchronized (this.i) {
                    this.m = tw1;
                }
                qi8.d("task.type." + i);
                tw1.g(this.c, this.e);
                qi8.g();
                synchronized (this.i) {
                    this.m = null;
                    if (this.n) {
                        this.n = false;
                        kg8.e("TaskDispatcher", "run notify", null);
                        this.i.notify();
                    }
                }
                if (bi8.f2380a) {
                    kg8.e("TaskDispatcher", "run task type: " + i + " cost:" + (System.currentTimeMillis() - currentTimeMillis2), null);
                }
                synchronized (this.h) {
                    while (this.l) {
                        try {
                            kg8.e("TaskDispatcher", "checkPause wait...", null);
                            this.h.wait();
                        } catch (Exception e) {
                            kg8.K("TaskDispatcher", "checkPause error:", e);
                        }
                    }
                }
            }
        } finally {
            qi8.g();
            Object obj2 = LongBgTaskQuotaManager.f13303a;
            LongBgTaskQuotaManager.d(this.c, "TaskDispatcher.run");
        }
    }
}
