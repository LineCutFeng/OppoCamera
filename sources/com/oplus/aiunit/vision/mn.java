package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.taskmanage.p001const.LoadTaskConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: AbsLoadTaskManager.kt */
@SourceDebugExtension({"SMAP\nAbsLoadTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsLoadTaskManager.kt\ncom/oplus/gallery/framework/taskmanage/manager/AbsLoadTaskManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1855#2,2:435\n1855#2:437\n1855#2,2:438\n1856#2:440\n1855#2,2:441\n1855#2,2:443\n1855#2,2:445\n1855#2,2:447\n1855#2:449\n1856#2:451\n1855#2:452\n1855#2,2:453\n1856#2:455\n1855#2,2:456\n1855#2,2:458\n1855#2,2:460\n1#3:450\n*S KotlinDebug\n*F\n+ 1 AbsLoadTaskManager.kt\ncom/oplus/gallery/framework/taskmanage/manager/AbsLoadTaskManager\n*L\n203#1:435,2\n213#1:437\n216#1:438,2\n213#1:440\n227#1:441,2\n251#1:443,2\n285#1:445,2\n318#1:447,2\n360#1:449\n360#1:451\n365#1:452\n367#1:453,2\n365#1:455\n378#1:456,2\n402#1:458,2\n413#1:460,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class mn {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet<yca> f7237a = new CopyOnWriteArraySet<>();

    /* compiled from: AbsLoadTaskManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $newPriority;
        final /* synthetic */ yca $taskOwner;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yca yca, int i) {
            super(0);
            this.$taskOwner = yca;
            this.$newPriority = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "adjustOwnerTasksPriority taskOwner:" + this.$taskOwner.getId() + ", newPriority:" + this.$newPriority;
        }
    }

    public final void a(yca yca, int i) {
        boolean z;
        kg8.c("LOADTASK.AbsLoadTaskManager", 3, new a(yca, i));
        h45 e = e();
        e.getClass();
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        cve e2 = e.e(yca);
        BlockingQueue<Runnable> queue = e2.getQueue();
        if (queue == null || queue.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.b("LOADTASK.AbsLoadTaskDispatcher", 3, "[adjustTaskOwnerPriorityInternal] executor queue isNullOrEmpty  = true . return");
            return;
        }
        BlockingQueue<Runnable> queue2 = e2.getQueue();
        Intrinsics.checkNotNullExpressionValue(queue2, "getQueue(...)");
        List mutableList = CollectionsKt.toMutableList((Collection) queue2);
        Intrinsics.checkNotNull(mutableList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<*>>");
        List<AbsLoadTask> asMutableList = TypeIntrinsics.asMutableList(mutableList);
        e2.getQueue().clear();
        PriorityBlockingQueue<AbsLoadTask<?>> priorityBlockingQueue = e.e;
        Iterator<AbsLoadTask<?>> it = priorityBlockingQueue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().e().getId(), yca.getId())) {
                it.remove();
            }
        }
        for (AbsLoadTask absLoadTask : asMutableList) {
            if (Intrinsics.areEqual(absLoadTask.e(), yca)) {
                absLoadTask.j(i);
            }
        }
        if (asMutableList.size() > 1) {
            CollectionsKt.sortWith(asMutableList, new jn());
        }
        Iterator it2 = asMutableList.iterator();
        while (it2.hasNext()) {
            AbsLoadTask<?> absLoadTask2 = (AbsLoadTask) it2.next();
            kg8.w("LOADTASK.AbsLoadTaskDispatcher", 3, "[reAddTask] task:" + absLoadTask2.l());
            e2.execute(absLoadTask2);
            if (LoadTaskConst.b) {
                priorityBlockingQueue.add(absLoadTask2);
                e.f("reAddTask");
            }
        }
        kg8.E("LOADTASK.AbsLoadTaskDispatcher", "[adjustTaskOwnerPriorityInternal] finished.");
        if (LoadTaskConst.b) {
            e.f("adjustTaskOwnerPriorityInternal");
        }
    }

    public final void b(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        if (f(yca)) {
            kg8.b("LOADTASK.AbsLoadTaskManager", 3, "askForCancel taskOwner:" + yca);
            h45 e = e();
            e.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            ArrayList arrayList = new ArrayList();
            cve e2 = e.e(yca);
            BlockingQueue<Runnable> queue = e2.getQueue();
            Intrinsics.checkNotNullExpressionValue(queue, "getQueue(...)");
            for (Runnable runnable : queue) {
                Intrinsics.checkNotNull(runnable, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<*>");
                if (Intrinsics.areEqual(((AbsLoadTask) runnable).e(), yca)) {
                    arrayList.add(runnable);
                }
            }
            Iterator<AbsLoadTask<?>> it = e.f.iterator();
            while (it.hasNext()) {
                AbsLoadTask<?> next = it.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<*>");
                if (Intrinsics.areEqual(next.e(), yca)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AbsLoadTask absLoadTask = (AbsLoadTask) it2.next();
                AbsLoadTask.RunningState runningState = absLoadTask.d;
                if (runningState == AbsLoadTask.RunningState.RUNNING) {
                    kg8.G(3, "LOADTASK.AbsLoadTaskDispatcher", "[tryToRemoveOrInterruptTask] task:" + absLoadTask.l() + " can't be Interrupted");
                } else if (runningState == AbsLoadTask.RunningState.CREATED) {
                    boolean remove = e2.remove(absLoadTask);
                    kg8.b("LOADTASK.AbsLoadTaskDispatcher", 3, "[tryToRemoveOrInterruptTask] remove task:" + absLoadTask.l() + ", success:" + remove);
                    if (remove) {
                        AbsLoadTask.RunningState runningState2 = AbsLoadTask.RunningState.CANCELED;
                        Intrinsics.checkNotNullParameter(runningState2, "<set-?>");
                        absLoadTask.d = runningState2;
                        absLoadTask.f();
                    } else {
                        kg8.G(3, "LOADTASK.AbsLoadTaskDispatcher", "[tryToRemoveOrInterruptTask] prepared task:" + absLoadTask.l() + " remove failed");
                    }
                }
            }
        }
    }

    public final ArrayList c(yca yca) {
        if (yca.isChild()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<yca> it = this.f7237a.iterator();
        while (it.hasNext()) {
            yca next = it.next();
            if (Intrinsics.areEqual(next.getContainer(), yca.getId())) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator<yca> it = this.f7237a.iterator();
        while (it.hasNext()) {
            yca next = it.next();
            if (Intrinsics.areEqual(next.getId(), str)) {
                Intrinsics.checkNotNull(next);
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public abstract h45 e();

    public final boolean f(yca yca) {
        CopyOnWriteArraySet<yca> copyOnWriteArraySet = this.f7237a;
        if (copyOnWriteArraySet.contains(yca)) {
            return true;
        }
        kg8.G(3, "LOADTASK.AbsLoadTaskManager", "submit task, but it's taskOwner:" + yca.getId() + " has not been registered, current taskOwners:" + copyOnWriteArraySet);
        return false;
    }

    public final boolean g(yca yca, AbsLoadTask<?> absLoadTask) {
        if (!Intrinsics.areEqual(yca.getId(), "Photo") || yca.getLifeCycleEvent() != Lifecycle.Event.ON_PAUSE) {
            if (Intrinsics.areEqual(yca.getId(), "TimelineTab") && yca.getLifeCycleEvent() == Lifecycle.Event.ON_PAUSE) {
                for (yca yca2 : this.f7237a) {
                    if (Intrinsics.areEqual(yca2.getId(), "Setting") && yca2.isInForeground()) {
                        kg8.G(3, "LOADTASK.AbsLoadTaskManager", "isAllowExecuteTaskWhenOnPause TaskOwner:TimelineTab is ON_PAUSE and TaskOwner:Setting is ON_RESUME state");
                        return true;
                    }
                }
                if (absLoadTask != null && Intrinsics.areEqual(absLoadTask.a(), "switchSlidingWindow")) {
                    kg8.G(3, "LOADTASK.AbsLoadTaskManager", "isAllowExecuteTaskWhenOnPause TaskOwner:TimelineTab entrance is switchSlidingWindow");
                    return true;
                }
            }
            if (!Intrinsics.areEqual(yca.getId(), "SidePanelSet") || yca.getLifeCycleEvent() != Lifecycle.Event.ON_PAUSE || absLoadTask == null) {
                return false;
            }
            kg8.G(3, "LOADTASK.AbsLoadTaskManager", "isAllowExecuteTaskWhenOnPause TaskOwner:sidePaneSet is ON_PAUSE state");
            return true;
        }
        kg8.G(3, "LOADTASK.AbsLoadTaskManager", "isAllowExecuteTaskWhenOnPause TaskOwner:Photo is ON_PAUSE state");
        return true;
    }

    public final boolean h(yca yca) {
        boolean z;
        ArrayList c = c(yca);
        if (c == null || c.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
