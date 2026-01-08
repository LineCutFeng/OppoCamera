package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.TaskType;
import com.oplus.gallery.framework.taskmanage.p001const.LoadTaskConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TaskManageAbilityImpl.kt */
@SourceDebugExtension({"SMAP\nTaskManageAbilityImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskManageAbilityImpl.kt\ncom/oplus/gallery/framework/taskmanage/TaskManageAbilityImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,126:1\n215#2,2:127\n215#2,2:129\n215#2,2:131\n215#2,2:133\n215#2,2:135\n215#2,2:137\n215#2,2:139\n1855#3,2:141\n*S KotlinDebug\n*F\n+ 1 TaskManageAbilityImpl.kt\ncom/oplus/gallery/framework/taskmanage/TaskManageAbilityImpl\n*L\n45#1:127,2\n51#1:129,2\n78#1:131,2\n84#1:133,2\n90#1:135,2\n96#1:137,2\n102#1:139,2\n109#1:141,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ptl extends fl implements eoa {
    public final ptl b = this;
    public final ConcurrentHashMap<TaskType, mn> c;

    public ptl() {
        ConcurrentHashMap<TaskType, mn> concurrentHashMap = new ConcurrentHashMap<>();
        this.c = concurrentHashMap;
        concurrentHashMap.put(TaskType.DB, i45.b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ac, code lost:
        if (r3 != false) goto L_0x0140;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0193, code lost:
        if (r0 != false) goto L_0x0195;
     */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0198  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01a7  */
    @Override // com.oplus.aiunit.vision.eoa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Boolean D2(com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask<?> r15) {
        /*
        // Method dump skipped, instructions count: 445
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ptl.D2(com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask):java.lang.Boolean");
    }

    @Override // com.oplus.aiunit.vision.eoa
    public final void L6(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "iLoadTaskOwner");
        for (Map.Entry<TaskType, mn> entry : this.c.entrySet()) {
            mn value = entry.getValue();
            value.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            if (value.f(yca)) {
                kg8.c("LOADTASK.AbsLoadTaskManager", 3, new qn(yca, value));
                if (value.h(yca)) {
                    if (LoadTaskConst.f14258a) {
                        kg8.b("LOADTASK.AbsLoadTaskManager", 3, "switchToForeground container:" + yca.getId());
                    }
                } else if (yca.isChild()) {
                    value.a(yca, 0);
                    ArrayList arrayList = new ArrayList();
                    String container = yca.getContainer();
                    if (container != null) {
                        Iterator it = value.d(container).iterator();
                        while (it.hasNext()) {
                            ArrayList c = value.c((yca) it.next());
                            if (c != null) {
                                arrayList.addAll(c);
                            }
                        }
                    }
                    Set<String> affinities = yca.getAffinities();
                    if (affinities != null) {
                        for (String str : affinities) {
                            Iterator it2 = value.d(str).iterator();
                            while (it2.hasNext()) {
                                yca yca2 = (yca) it2.next();
                                if (!yca2.isInBackground()) {
                                    value.a(yca2, 11);
                                }
                                arrayList.remove(yca2);
                            }
                        }
                    }
                    arrayList.remove(yca);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        yca yca3 = (yca) it3.next();
                        if (!yca3.isInBackground()) {
                            value.b(yca3);
                        }
                    }
                } else {
                    value.a(yca, 0);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.eoa
    public final void O6(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "iLoadTaskOwner");
        for (Map.Entry<TaskType, mn> entry : this.c.entrySet()) {
            mn value = entry.getValue();
            value.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            if (value.f(yca)) {
                kg8.b("LOADTASK.AbsLoadTaskManager", 3, "switchToBackground taskOwner:" + yca.getId() + ", isChild:" + yca.isChild() + ", isContainer:" + value.h(yca));
                if (value.h(yca)) {
                    value.b(yca);
                    ArrayList c = value.c(yca);
                    if (c != null) {
                        Iterator it = c.iterator();
                        while (it.hasNext()) {
                            value.b((yca) it.next());
                        }
                    }
                } else if (!value.g(yca, null)) {
                    value.b(yca);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.eoa
    public final void S4(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "iLoadTaskOwner");
        for (Map.Entry<TaskType, mn> entry : this.c.entrySet()) {
            mn value = entry.getValue();
            value.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            CopyOnWriteArraySet<yca> copyOnWriteArraySet = value.f7237a;
            if (copyOnWriteArraySet.contains(yca)) {
                kg8.G(3, "LOADTASK.AbsLoadTaskManager", "taskOwner:" + yca + " already registered");
            } else {
                copyOnWriteArraySet.add(yca);
                kg8.b("LOADTASK.AbsLoadTaskManager", 3, "register taskOwner:" + yca.getId() + ", after taskOwners:" + copyOnWriteArraySet);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.eoa
    public final void W3(yca yca) {
        boolean z;
        cve remove;
        Intrinsics.checkNotNullParameter(yca, "iLoadTaskOwner");
        for (Map.Entry<TaskType, mn> entry : this.c.entrySet()) {
            mn value = entry.getValue();
            value.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            CopyOnWriteArraySet<yca> copyOnWriteArraySet = value.f7237a;
            copyOnWriteArraySet.remove(yca);
            h45 e = value.e();
            e.getClass();
            Intrinsics.checkNotNullParameter(yca, "taskOwner");
            String e2 = hma.e(yca);
            kg8.c("LOADTASK.AbsLoadTaskDispatcher", 3, new kn(e2));
            String id = yca.getId();
            if (Intrinsics.areEqual(id, "TimelineTab") || Intrinsics.areEqual(id, "AlbumSetTab") || Intrinsics.areEqual(id, "ExploreTab") || Intrinsics.areEqual(id, "SidePanelSet")) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (remove = e.b.remove(e2)) != null) {
                remove.shutdown();
            }
            kg8.b("LOADTASK.AbsLoadTaskManager", 3, "unregister taskOwner:" + yca.getId() + ", after taskOwners:" + copyOnWriteArraySet);
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
