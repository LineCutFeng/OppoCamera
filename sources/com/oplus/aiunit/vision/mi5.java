package com.oplus.aiunit.vision;

import java.util.ArrayList;

/* compiled from: DiffResult.kt */
/* loaded from: classes8.dex */
public final class mi5 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f7193a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public final void a() {
        this.f7193a = false;
        this.b.clear();
        this.c.clear();
        this.d.clear();
    }

    public final boolean b() {
        if (!this.b.isEmpty() || !this.c.isEmpty() || !this.d.isEmpty()) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiffResult: refreshAll[");
        sb.append(this.f7193a);
        sb.append("], insert[");
        u4c.b(this.b, sb, "], remove[");
        u4c.b(this.c, sb, "], move[");
        sb.append(this.d.size());
        sb.append(']');
        return sb.toString();
    }
}
