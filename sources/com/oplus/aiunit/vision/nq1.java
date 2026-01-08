package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

/* compiled from: BaseKeyPool.java */
/* loaded from: classes5.dex */
public abstract class nq1 {

    /* renamed from: a  reason: collision with root package name */
    public Object f7713a;

    public nq1(int i) {
        if (i == 1) {
            return;
        }
        if (i != 2) {
            char[] cArr = l9n.f6675a;
            this.f7713a = new ArrayDeque(20);
            return;
        }
        this.f7713a = null;
    }

    public abstract void a();

    public abstract nhh b();

    public abstract int c(int i);

    public final nhh d() {
        nhh nhh = (nhh) ((Queue) this.f7713a).poll();
        if (nhh == null) {
            return b();
        }
        return nhh;
    }

    public abstract int e();

    public abstract int f();

    public abstract int g(int i);

    public abstract List h(int i);

    public abstract List i();

    public final List j(List list) {
        try {
            return ((aqk) this.f7713a).o(list);
        } catch (Exception e) {
            mq1.b("insertAll e:", e, "AbsTableHelper", null);
            return null;
        }
    }

    public final void k(nhh nhh) {
        if (((Queue) this.f7713a).size() < 20) {
            ((Queue) this.f7713a).offer(nhh);
        }
    }

    public final int l(Item item) {
        try {
            return ((aqk) this.f7713a).s(item);
        } catch (Exception e) {
            mq1.b("update e:", e, "AbsTableHelper", null);
            return -1;
        }
    }
}
