package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import com.oplus.gallery.framework.taskmanage.p001const.LoadTaskConst;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: LogcatMonitorStyle.kt */
@SourceDebugExtension({"SMAP\nLogcatMonitorStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogcatMonitorStyle.kt\ncom/oplus/gallery/framework/taskmanage/monitor/LogcatMonitorStyle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1045#2:129\n*S KotlinDebug\n*F\n+ 1 LogcatMonitorStyle.kt\ncom/oplus/gallery/framework/taskmanage/monitor/LogcatMonitorStyle\n*L\n89#1:129\n*E\n"})
/* loaded from: classes9.dex */
public final class h0c implements tda {

    /* renamed from: a  reason: collision with root package name */
    public final String f4878a;

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LogcatMonitorStyle.kt\ncom/oplus/gallery/framework/taskmanage/monitor/LogcatMonitorStyle\n*L\n1#1,328:1\n89#2:329\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((AbsLoadTask) t).d()), Integer.valueOf(((AbsLoadTask) t2).d()));
        }
    }

    public h0c(String str) {
        Intrinsics.checkNotNullParameter(str, "monitorTitle");
        this.f4878a = str;
    }

    public static void b(String str, PriorityBlockingQueue priorityBlockingQueue) {
        List list;
        if (!priorityBlockingQueue.isEmpty()) {
            List sortedWith = CollectionsKt.sortedWith(CollectionsKt.toList(priorityBlockingQueue), new a());
            Intrinsics.checkNotNull(sortedWith, "null cannot be cast to non-null type kotlin.collections.MutableList<com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<*>>");
            list = TypeIntrinsics.asMutableList(sortedWith);
        } else {
            list = new ArrayList();
        }
        c(str, list);
    }

    public static void c(String str, List list) {
        Object obj;
        kg8.K("LOADTASK.LogcatMonitorStyle", "|********************************************************** " + str + " Tasks*******************************************************************************************|", null);
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = false;
        if (list.size() > 0) {
            try {
                Result.Companion companion = Result.Companion;
                int size = list.size();
                int i = 0;
                while (i < size) {
                    StringBuilder sb = new StringBuilder();
                    i++;
                    sb.append(i);
                    sb.append((AbsLoadTask) list.get(i));
                    sb.append("--->");
                    String sb2 = sb.toString();
                    stringBuffer.append("|");
                    stringBuffer.append(sb2);
                    stringBuffer.append("\n");
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r9 = Result.m102exceptionOrNullimpl(obj);
            if (r9 != null) {
                kg8.o("LOADTASK.LogcatMonitorStyle", "foreach tasks exception", r9);
            }
        }
        if (stringBuffer.length() > 0) {
            z = true;
        }
        if (z) {
            kg8.e("LOADTASK.LogcatMonitorStyle", stringBuffer.toString(), null);
        }
        nd8.a("|*********************************************************** ", str, " Tasks End******************************************************************************************|", "LOADTASK.LogcatMonitorStyle", null);
    }

    @Override // com.oplus.aiunit.vision.tda
    public final StringBuffer a(CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2, CopyOnWriteArrayList copyOnWriteArrayList3, PriorityBlockingQueue priorityBlockingQueue) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "completedTasks");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList2, "runningTasks");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList3, "canceledTasks");
        Intrinsics.checkNotNullParameter(priorityBlockingQueue, "preparedTasks");
        kg8.o("LOADTASK.LogcatMonitorStyle", "|=========================================================" + this.f4878a + " Monitor Start===================================================================================|", null);
        kg8.o("LOADTASK.LogcatMonitorStyle", "|==============================================================================================================================================================================|", null);
        int i = LoadTaskConst.d;
        if (i == LoadTaskConst.MonitorMode.PREPARED.ordinal()) {
            b(LoadTaskConst.MonitorTag.PREPARED.getTag(), priorityBlockingQueue);
        } else if (i == LoadTaskConst.MonitorMode.RUNNING.ordinal()) {
            c(LoadTaskConst.MonitorTag.RUNNING.getTag(), copyOnWriteArrayList2);
        } else if (i == LoadTaskConst.MonitorMode.CANCELED.ordinal()) {
            c(LoadTaskConst.MonitorTag.CANCEL.getTag(), copyOnWriteArrayList3);
        } else if (i == LoadTaskConst.MonitorMode.COMPLETED.ordinal()) {
            c(LoadTaskConst.MonitorTag.COMPLETE.getTag(), copyOnWriteArrayList);
        } else if (i == LoadTaskConst.MonitorMode.PRE_COMPLETE.ordinal()) {
            b(LoadTaskConst.MonitorTag.PREPARED.getTag(), priorityBlockingQueue);
            c(LoadTaskConst.MonitorTag.COMPLETE.getTag(), copyOnWriteArrayList);
        } else if (i == LoadTaskConst.MonitorMode.PRE_RUN.ordinal()) {
            b(LoadTaskConst.MonitorTag.PREPARED.getTag(), priorityBlockingQueue);
            c(LoadTaskConst.MonitorTag.RUNNING.getTag(), copyOnWriteArrayList2);
        } else if (i == LoadTaskConst.MonitorMode.PRE_RUN_COMPLETE.ordinal()) {
            b(LoadTaskConst.MonitorTag.PREPARED.getTag(), priorityBlockingQueue);
            c(LoadTaskConst.MonitorTag.RUNNING.getTag(), copyOnWriteArrayList2);
            c(LoadTaskConst.MonitorTag.COMPLETE.getTag(), copyOnWriteArrayList);
        } else if (i == LoadTaskConst.MonitorMode.ALL.ordinal()) {
            b(LoadTaskConst.MonitorTag.PREPARED.getTag(), priorityBlockingQueue);
            c(LoadTaskConst.MonitorTag.RUNNING.getTag(), copyOnWriteArrayList2);
            c(LoadTaskConst.MonitorTag.COMPLETE.getTag(), copyOnWriteArrayList);
            c(LoadTaskConst.MonitorTag.CANCEL.getTag(), copyOnWriteArrayList3);
        } else if (i == LoadTaskConst.MonitorMode.COMPLETE_CANCELED.ordinal()) {
            c(LoadTaskConst.MonitorTag.COMPLETE.getTag(), copyOnWriteArrayList);
            c(LoadTaskConst.MonitorTag.CANCEL.getTag(), copyOnWriteArrayList3);
        }
        kg8.e("LOADTASK.LogcatMonitorStyle", "                                                                                                                                                                        ", null);
        return new StringBuffer();
    }
}
