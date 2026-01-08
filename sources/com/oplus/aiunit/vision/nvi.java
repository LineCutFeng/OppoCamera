package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: RequestTracker.java */
/* loaded from: classes5.dex */
public final class nvi {

    /* renamed from: a  reason: collision with root package name */
    public final Set<mui> f7794a = Collections.newSetFromMap(new WeakHashMap());
    public final HashSet b = new HashSet();
    public boolean c;

    public final boolean a(@Nullable mui mui) {
        boolean z = true;
        if (mui == null) {
            return true;
        }
        boolean remove = this.f7794a.remove(mui);
        if (!this.b.remove(mui) && !remove) {
            z = false;
        }
        if (z) {
            mui.clear();
        }
        return z;
    }

    public final void b() {
        Iterator it = l9n.d(this.f7794a).iterator();
        while (it.hasNext()) {
            mui mui = (mui) it.next();
            if (!mui.isComplete() && !mui.d()) {
                mui.clear();
                if (!this.c) {
                    mui.i();
                } else {
                    this.b.add(mui);
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{numRequests=");
        sb.append(this.f7794a.size());
        sb.append(", isPaused=");
        return c21.b(sb, this.c, "}");
    }
}
