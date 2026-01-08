package com.oplus.gallery.framework.abilities.taskmanage.task;

import androidx.annotation.IntRange;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.wca;
import com.oplus.aiunit.vision.yca;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* compiled from: AbsLoadTask.kt */
/* loaded from: classes9.dex */
public abstract class AbsLoadTask<TaskResult> implements Runnable, Comparable<AbsLoadTask<TaskResult>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f14240a = "LoadTask";
    @IntRange(from = 0, to = 100)
    public int b = 100;
    public final TaskType c = TaskType.DB;
    public RunningState d = RunningState.CREATED;
    public TaskResult e;
    public Thread f;
    public long g;
    public long h;
    public wca i;

    /* compiled from: AbsLoadTask.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006j\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$PendingTaskState;", "", "", "needRefresh", "Z", "getNeedRefresh", "()Z", "needDiff", "getNeedDiff", "<init>", "(Ljava/lang/String;IZZ)V", "Companion", com.baidu.mapauto.auth.net.a.b, "NONE", "TASK_WITH_DIFF", "TASK_WITHOUT_DIFF", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes9.dex */
    public static final class PendingTaskState extends Enum<PendingTaskState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PendingTaskState[] $VALUES;
        private final boolean needDiff;
        private final boolean needRefresh;
        public static final PendingTaskState NONE = new PendingTaskState("NONE", 0, false, false);
        public static final PendingTaskState TASK_WITH_DIFF = new PendingTaskState("TASK_WITH_DIFF", 1, true, true);
        public static final PendingTaskState TASK_WITHOUT_DIFF = new PendingTaskState("TASK_WITHOUT_DIFF", 2, true, false);
        public static final a Companion = new a();

        /* compiled from: AbsLoadTask.kt */
        /* loaded from: classes9.dex */
        public static final class a {
        }

        private static final /* synthetic */ PendingTaskState[] $values() {
            return new PendingTaskState[]{NONE, TASK_WITH_DIFF, TASK_WITHOUT_DIFF};
        }

        static {
            PendingTaskState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PendingTaskState(String str, int i, boolean z, boolean z2) {
            this.needRefresh = z;
            this.needDiff = z2;
        }

        public static EnumEntries<PendingTaskState> getEntries() {
            return $ENTRIES;
        }

        public static PendingTaskState valueOf(String str) {
            return (PendingTaskState) Enum.valueOf(PendingTaskState.class, str);
        }

        public static PendingTaskState[] values() {
            return (PendingTaskState[]) $VALUES.clone();
        }

        public final boolean getNeedDiff() {
            return this.needDiff;
        }

        public final boolean getNeedRefresh() {
            return this.needRefresh;
        }
    }

    /* compiled from: AbsLoadTask.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/taskmanage/task/AbsLoadTask$RunningState;", "", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.CREATED, DebugCoroutineInfoImplKt.RUNNING, "COMPLETED", "CANCELED", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class RunningState extends Enum<RunningState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RunningState[] $VALUES;
        public static final RunningState CREATED = new RunningState(DebugCoroutineInfoImplKt.CREATED, 0);
        public static final RunningState RUNNING = new RunningState(DebugCoroutineInfoImplKt.RUNNING, 1);
        public static final RunningState COMPLETED = new RunningState("COMPLETED", 2);
        public static final RunningState CANCELED = new RunningState("CANCELED", 3);

        private static final /* synthetic */ RunningState[] $values() {
            return new RunningState[]{CREATED, RUNNING, COMPLETED, CANCELED};
        }

        static {
            RunningState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RunningState(String str, int i) {
        }

        public static EnumEntries<RunningState> getEntries() {
            return $ENTRIES;
        }

        public static RunningState valueOf(String str) {
            return (RunningState) Enum.valueOf(RunningState.class, str);
        }

        public static RunningState[] values() {
            return (RunningState[]) $VALUES.clone();
        }
    }

    public String a() {
        return null;
    }

    public abstract String b();

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        AbsLoadTask absLoadTask = (AbsLoadTask) obj;
        Intrinsics.checkNotNullParameter(absLoadTask, "other");
        if (d() < absLoadTask.d()) {
            return -1;
        }
        if (d() > absLoadTask.d()) {
            return 1;
        }
        return 0;
    }

    public int d() {
        return this.b;
    }

    public abstract yca e();

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<*>");
        AbsLoadTask absLoadTask = (AbsLoadTask) obj;
        if (!Intrinsics.areEqual(getName(), absLoadTask.getName()) || !Intrinsics.areEqual(e().getId(), absLoadTask.e().getId()) || this.c != absLoadTask.c) {
            return false;
        }
        absLoadTask.getClass();
        if (!Intrinsics.areEqual(b(), absLoadTask.b())) {
            return false;
        }
        return true;
    }

    public final void f() {
        this.g = System.currentTimeMillis() - this.h;
        this.d = RunningState.CANCELED;
        wca wca = this.i;
        if (wca != null) {
            wca.b(this);
        }
    }

    public void g(TaskResult taskresult) {
        this.g = System.currentTimeMillis() - this.h;
        this.d = RunningState.COMPLETED;
        wca wca = this.i;
        if (wca != null) {
            wca.a(this);
        }
    }

    public String getName() {
        return this.f14240a;
    }

    public abstract TaskResult h();

    @Override // java.lang.Object
    public final int hashCode() {
        int hashCode = e().getId().hashCode();
        return b().hashCode() + rd5.a(false, (this.c.hashCode() + ((hashCode + (getName().hashCode() * 31)) * 31)) * 31, 31);
    }

    public void i() {
        this.h = System.currentTimeMillis();
        this.f = Thread.currentThread();
        this.d = RunningState.RUNNING;
        wca wca = this.i;
        if (wca != null) {
            wca.c(this);
        }
    }

    public void j(int i) {
        this.b = i;
    }

    public final String l() {
        return "LoadTask(type=" + this.c + ", name='" + getName() + "', owner='" + e().getId() + "', entrance:'" + a() + "', pri:'" + d() + "', extra:" + b() + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        i();
        try {
            if (Thread.currentThread().isInterrupted()) {
                f();
                return;
            }
            TaskResult h = h();
            this.e = h;
            g(h);
        } catch (InterruptedException unused) {
            if (bi8.f2380a) {
                kg8.e("AbsLoadTask", "[run] catch task InterruptedException", null);
            }
            f();
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        Long l;
        StringBuilder sb = new StringBuilder("(p:");
        sb.append(d());
        sb.append(",name:");
        sb.append(getName());
        sb.append(",owner:");
        sb.append(e().getId());
        sb.append(",en:");
        sb.append(a());
        sb.append(",tid:");
        Thread thread = this.f;
        if (thread != null) {
            l = Long.valueOf(thread.getId());
        } else {
            l = null;
        }
        sb.append(l);
        sb.append(",s:");
        sb.append(this.d);
        sb.append(",cost:");
        sb.append(this.g);
        sb.append(",ex:【");
        sb.append(b());
        sb.append("】)");
        return sb.toString();
    }
}
