package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbstractReloadTask.kt */
/* loaded from: classes8.dex */
public abstract class cq<Data, ViewData> extends AbsLoadTask<Unit> {
    public final com.oplus.gallery.framework.abilities.data.model.a<Data> j;
    public final fu1<Data, ViewData> k;
    public final boolean l;
    public final int m;
    public fu1<Data, ViewData> n;
    public final cq<Data, ViewData>.a o = new a();

    /* compiled from: AbstractReloadTask.kt */
    /* loaded from: classes8.dex */
    public final class a {

        /* renamed from: a  reason: collision with root package name */
        public long f2948a = -1;
        public int b = -1;
        public int c;
        public int d;

        public final String toString() {
            StringBuilder sb = new StringBuilder("reload: [ver=");
            sb.append(this.f2948a);
            sb.append(", start=");
            sb.append(this.b);
            sb.append(", count=");
            sb.append(this.c);
            sb.append(", total=");
            return kj1.a(sb, this.d, ']');
        }
    }

    public cq(com.oplus.gallery.framework.abilities.data.model.a<Data> aVar, fu1<Data, ViewData> fu1, boolean z, int i) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        Intrinsics.checkNotNullParameter(fu1, "reloadInfo");
        this.j = aVar;
        this.k = fu1;
        this.l = z;
        this.m = i;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return this.o.toString();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(Unit unit) {
        super.g(unit);
        o(this.n);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final Unit h() {
        return (Unit) qi8.b("AbstractReloadTask.run", new dq(this));
    }

    public abstract void o(fu1<Data, ViewData> fu1);

    public abstract void p();

    public abstract fu1<Data, ViewData> q();
}
