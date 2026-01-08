package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aja;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PriorityTaskManager.kt */
/* loaded from: classes8.dex */
public final class jwh<Task extends aja> extends qtl<Task> {
    public final LinkedList<Task> c = new LinkedList<>();

    @Override // com.oplus.aiunit.vision.foa
    public final void a(int i, coa coa) {
        aja aja = (aja) coa;
        Intrinsics.checkNotNullParameter(aja, "task");
        synchronized (this.c) {
            ListIterator<Task> listIterator = this.c.listIterator(0);
            Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
            while (true) {
                if (listIterator.hasNext()) {
                    if (aja.getPriority() <= listIterator.next().getPriority()) {
                        listIterator.previous();
                        break;
                    }
                } else {
                    break;
                }
            }
            listIterator.add(aja);
            Unit unit = Unit.INSTANCE;
        }
        d();
    }

    @Override // com.oplus.aiunit.vision.foa
    public final void b(int i, coa coa) {
        aja aja = (aja) coa;
        if (aja == null) {
            kg8.K("PriorityTaskManager", "removeTask task is null", null);
            return;
        }
        synchronized (this.c) {
            this.c.remove(aja);
        }
    }

    @Override // com.oplus.aiunit.vision.foa
    public final coa c() {
        Task removeLast;
        if (isEmpty()) {
            this.f9164a.set(false);
            return null;
        }
        synchronized (this.c) {
            removeLast = this.c.removeLast();
        }
        return removeLast;
    }

    @Override // com.oplus.aiunit.vision.foa
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.foa
    public final int size() {
        return this.c.size();
    }

    @Override // com.oplus.aiunit.vision.qtl
    public final void e() {
    }
}
