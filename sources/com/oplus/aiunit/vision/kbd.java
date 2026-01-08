package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: MultiGetDownloadTask.java */
/* loaded from: classes9.dex */
public abstract class kbd extends hhd<pyi<tt7>> {
    public final s6i e;
    public final ArrayList f = new ArrayList();
    public final Map<String, String> d = null;

    /* compiled from: MultiGetDownloadTask.java */
    /* loaded from: classes9.dex */
    public interface a {
    }

    public kbd(s6i s6i) {
        this.e = s6i;
    }

    @Override // com.oplus.aiunit.vision.hhd
    public final void a(boolean z) {
        super.a(z);
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((FutureTask) it.next()).cancel(false);
        }
    }

    public final boolean c(long j, List list, @NonNull ut5 ut5) {
        ArrayList arrayList;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (list == null) {
            atomicBoolean.set(true);
            return atomicBoolean.get();
        }
        Iterator it = list.iterator();
        long j2 = 0;
        while (it.hasNext()) {
            j2 += ((ct5) it.next()).f;
        }
        y6i y6i = new y6i(j2, j, this.e);
        Iterator it2 = list.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            arrayList = this.f;
            if (!hasNext) {
                break;
            }
            ct5 ct5 = (ct5) it2.next();
            if (!ct5.g) {
                arrayList.add((FutureTask) jhd.a().b.submit(new jbd(this, ct5, ut5, y6i, atomicBoolean)));
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            try {
                ((FutureTask) it3.next()).get();
            } catch (Exception e) {
                kg8.o("MultiGetDownloadTask", "runDownloadTask", e);
                atomicBoolean.set(true);
            }
        }
        return atomicBoolean.get();
    }
}
