package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.taskmanage.p001const.LoadTaskConst;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AbsLoadTaskDispatcher.kt */
@SourceDebugExtension({"SMAP\nAbsLoadTaskDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsLoadTaskDispatcher.kt\ncom/oplus/gallery/framework/taskmanage/dispatcher/AbsLoadTaskDispatcher\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,324:1\n215#2,2:325\n215#2,2:327\n1#3:329\n1855#4,2:330\n1002#4,2:332\n1855#4,2:334\n1855#4,2:336\n1855#4,2:338\n1855#4,2:340\n*S KotlinDebug\n*F\n+ 1 AbsLoadTaskDispatcher.kt\ncom/oplus/gallery/framework/taskmanage/dispatcher/AbsLoadTaskDispatcher\n*L\n87#1:325,2\n96#1:327,2\n198#1:330,2\n203#1:332,2\n204#1:334,2\n259#1:336,2\n266#1:338,2\n249#1:340,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ln implements wca {

    /* renamed from: a  reason: collision with root package name */
    public final xca f6838a;
    public HandlerThread c;
    public Handler d;
    public final ConcurrentHashMap<String, cve> b = new ConcurrentHashMap<>();
    public final PriorityBlockingQueue<AbsLoadTask<?>> e = new PriorityBlockingQueue<>();
    public final CopyOnWriteArrayList<AbsLoadTask<?>> f = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbsLoadTask<?>> g = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbsLoadTask<?>> h = new CopyOnWriteArrayList<>();

    public ln(btb btb) {
        Intrinsics.checkNotNullParameter(btb, "taskMonitor");
        this.f6838a = btb;
    }

    @Override // com.oplus.aiunit.vision.wca
    public final void a(AbsLoadTask<?> absLoadTask) {
        Intrinsics.checkNotNullParameter(absLoadTask, "task");
        if (bi8.b()) {
            kg8.w("LOADTASK.AbsLoadTaskDispatcher", 3, "[onComplete] task:" + absLoadTask.l());
        }
        this.f.remove(absLoadTask);
        boolean z = LoadTaskConst.f14258a;
        if (LoadTaskConst.b) {
            this.g.add(absLoadTask);
            f("onComplete");
        }
    }

    @Override // com.oplus.aiunit.vision.wca
    public final void b(AbsLoadTask<?> absLoadTask) {
        Intrinsics.checkNotNullParameter(absLoadTask, "task");
        kg8.w("LOADTASK.AbsLoadTaskDispatcher", 3, "[onCancel] task:" + absLoadTask.l());
        boolean z = LoadTaskConst.f14258a;
        if (LoadTaskConst.b) {
            this.e.remove(absLoadTask);
            this.f.remove(absLoadTask);
            this.h.add(absLoadTask);
            f("onCancel");
        }
    }

    @Override // com.oplus.aiunit.vision.wca
    public final void c(AbsLoadTask<?> absLoadTask) {
        Intrinsics.checkNotNullParameter(absLoadTask, "task");
        if (bi8.b()) {
            kg8.w("LOADTASK.AbsLoadTaskDispatcher", 3, "[onStart] task:" + absLoadTask.l());
        }
        this.f.add(absLoadTask);
        boolean z = LoadTaskConst.f14258a;
        if (LoadTaskConst.b) {
            this.e.remove(absLoadTask);
            f("onStart");
        }
    }

    public final void d(AbsLoadTask<?> absLoadTask) {
        Intrinsics.checkNotNullParameter(absLoadTask, "task");
        if (bi8.b()) {
            kg8.w("LOADTASK.AbsLoadTaskDispatcher", 3, "[addTask] task:" + absLoadTask.l());
        }
        absLoadTask.i = this;
        e(absLoadTask.e()).execute(absLoadTask);
        if (LoadTaskConst.b) {
            this.e.add(absLoadTask);
            f("addTask");
        }
    }

    public abstract cve e(yca yca);

    public final void f(String str) {
        Handler handler;
        Looper looper;
        if (LoadTaskConst.b) {
            kg8.b("LOADTASK.AbsLoadTaskDispatcher", 3, "[startHandlerThread]");
            if (this.c == null) {
                HandlerThread handlerThread = new HandlerThread("TaskMonitor");
                this.c = handlerThread;
                handlerThread.start();
            }
            if (this.d == null) {
                HandlerThread handlerThread2 = this.c;
                if (handlerThread2 == null || (looper = handlerThread2.getLooper()) == null) {
                    handler = null;
                } else {
                    handler = new Handler(looper);
                }
                this.d = handler;
            }
            Handler handler2 = this.d;
            if (handler2 != null) {
                handler2.post(new yok(1, str, this));
            }
        }
    }
}
