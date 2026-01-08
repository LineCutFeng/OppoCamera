package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.coa;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* compiled from: TaskMapManager.kt */
@SourceDebugExtension({"SMAP\nTaskMapManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskMapManager.kt\ncom/oplus/gallery/basebiz/task/TaskMapManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,85:1\n215#2,2:86\n*S KotlinDebug\n*F\n+ 1 TaskMapManager.kt\ncom/oplus/gallery/basebiz/task/TaskMapManager\n*L\n76#1:86,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class ttl<Task extends coa> extends qtl<Task> {
    public final String c;
    public final ConcurrentHashMap<Integer, Task> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, Task> e = new ConcurrentHashMap<>();
    public IntRange f;
    public IntRange g;

    public ttl(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.c = str;
        IntRange.Companion companion = IntRange.Companion;
        this.f = companion.getEMPTY();
        this.g = companion.getEMPTY();
    }

    @Override // com.oplus.aiunit.vision.foa
    public void a(int i, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.d.put(Integer.valueOf(i), task);
        d();
    }

    @Override // com.oplus.aiunit.vision.foa
    public final void b(int i, Task task) {
        if (i >= 0) {
            this.d.remove(Integer.valueOf(i));
            this.e.remove(Integer.valueOf(i));
        }
    }

    public final void f(IntRange intRange, IntRange intRange2) {
        Intrinsics.checkNotNullParameter(intRange, "core");
        Intrinsics.checkNotNullParameter(intRange2, TtmlNode.COMBINE_ALL);
        boolean j = w65.j(intRange);
        ConcurrentHashMap<Integer, Task> concurrentHashMap = this.d;
        if (j || w65.j(intRange2)) {
            IntRange.Companion companion = IntRange.Companion;
            this.f = companion.getEMPTY();
            this.g = companion.getEMPTY();
            concurrentHashMap.clear();
            return;
        }
        this.f = intRange;
        this.g = intRange2;
        ConcurrentHashMap<Integer, Task> concurrentHashMap2 = this.e;
        for (Map.Entry<Integer, Task> entry : concurrentHashMap2.entrySet()) {
            int intValue = entry.getKey().intValue();
            Task remove = concurrentHashMap2.remove(Integer.valueOf(intValue));
            if (remove != null && !concurrentHashMap.containsKey(Integer.valueOf(intValue))) {
                Integer valueOf = Integer.valueOf(intValue);
                Intrinsics.checkNotNull(remove);
                concurrentHashMap.put(valueOf, remove);
                kg8.e(this.c, "filterCacheTask back to taskMap: " + intValue + "  size " + concurrentHashMap.size(), null);
            }
        }
        d();
    }

    @Override // com.oplus.aiunit.vision.foa
    public boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.foa
    public int size() {
        return this.d.size();
    }
}
