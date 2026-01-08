package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.scheduler.session.SessionLevel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionContainer.kt */
@SourceDebugExtension({"SMAP\nSessionContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionContainer.kt\ncom/oplus/gallery/standard_lib/scheduler/session/SessionContainer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n2976#2,5:108\n*S KotlinDebug\n*F\n+ 1 SessionContainer.kt\ncom/oplus/gallery/standard_lib/scheduler/session/SessionContainer\n*L\n43#1:108,5\n*E\n"})
/* loaded from: classes10.dex */
public final class qzj extends nzj<t5o> {
    public final HashMap<String, t5o> i = new HashMap<>();
    public final LinkedHashSet<nzj<?>> j = new LinkedHashSet<>();

    /* compiled from: SessionContainer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<nzj<?>, Unit> {
        final /* synthetic */ qzj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qzj qzj) {
            super(1);
            this.this$0 = qzj;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(nzj<?> nzj) {
            invoke(nzj);
            return Unit.INSTANCE;
        }

        public final void invoke(nzj<?> nzj) {
            Intrinsics.checkNotNullParameter(nzj, "it");
            qzj qzj = this.this$0;
            ReentrantReadWriteLock reentrantReadWriteLock = qzj.d;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i = 0;
            int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                if (nzj.b()) {
                    qzj.j.add(nzj);
                    Function1<? super nzj<?>, Unit> function1 = qzj.g;
                    if (function1 != null) {
                        function1.invoke(qzj);
                    }
                } else {
                    qzj.j.remove(nzj);
                }
                Unit unit = Unit.INSTANCE;
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
            } catch (Throwable th) {
                while (i < readHoldCount) {
                    readLock.lock();
                    i++;
                }
                writeLock.unlock();
                throw th;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qzj(SessionLevel sessionLevel, ReentrantReadWriteLock reentrantReadWriteLock, hwh hwh) {
        super("priority_container", Integer.MAX_VALUE, sessionLevel, reentrantReadWriteLock, hwh);
        Intrinsics.checkNotNullParameter(sessionLevel, "level");
        Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
        Intrinsics.checkNotNullParameter(hwh, "scheduler");
    }

    @Override // com.oplus.aiunit.vision.nzj
    public final o5o<?> c() {
        int i;
        o5o<?> o5o;
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            Iterator<nzj<?>> it = this.j.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (!it.hasNext()) {
                    o5o = null;
                    break;
                }
                nzj<?> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                nzj<?> nzj = next;
                o5o = nzj.c();
                if (!nzj.b()) {
                    it.remove();
                    continue;
                }
                if (o5o != null) {
                    break;
                }
            }
            return o5o;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.nzj
    public final int d() {
        ReentrantReadWriteLock.ReadLock readLock = this.d.readLock();
        readLock.lock();
        try {
            Collection<t5o> values = this.i.values();
            Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
            int i = 0;
            for (t5o t5o : values) {
                i += t5o.d();
            }
            return i;
        } finally {
            readLock.unlock();
        }
    }

    public final void e(t5o t5o) {
        int i;
        Intrinsics.checkNotNullParameter(t5o, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.i.put(t5o.f, t5o);
            t5o.g = new a(this);
            if (t5o.b()) {
                this.j.add(t5o);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    public final void f(t5o t5o) {
        int i;
        Intrinsics.checkNotNullParameter(t5o, "session");
        ReentrantReadWriteLock reentrantReadWriteLock = this.d;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        int i2 = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            i = reentrantReadWriteLock.getReadHoldCount();
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            readLock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.i.remove(t5o.f);
            this.j.remove(t5o);
            t5o.g = null;
            Unit unit = Unit.INSTANCE;
        } finally {
            while (i2 < i) {
                readLock.lock();
                i2++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.oplus.aiunit.vision.nzj
    public final String toString() {
        return "SessionContainer(sessionMap=" + this.i + ") " + super.toString();
    }
}
