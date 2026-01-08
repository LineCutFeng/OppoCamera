package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5.e;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DynamicDistinctPriorityRateLimiter.kt */
@SourceDebugExtension({"SMAP\nDynamicDistinctPriorityRateLimiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicDistinctPriorityRateLimiter.kt\ncom/oplus/gallery/business/ratelimiter/DynamicDistinctPriorityRateLimiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n"})
/* loaded from: classes8.dex */
public class xy5<TD extends e<TD>> {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f12320a = new HashMap();
    public final vz5<TD> b;

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a();
    }

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(Runnable runnable);

        void b(vz5.f fVar);
    }

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static class c<TD extends e<TD>> {

        /* renamed from: a  reason: collision with root package name */
        public Function3<? super TD, ? super Boolean, ? super a, Unit> f12321a;
        public TD b;
        public Function1<? super TD, Unit> c;

        public c(Object obj) {
            yy5 yy5 = yy5.INSTANCE;
            Intrinsics.checkNotNullParameter(yy5, "onExecuteCallback");
            this.f12321a = yy5;
        }

        public final String toString() {
            return "PositionTask(taskData = " + this.b + ')';
        }
    }

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static final class d implements vz5.c {

        /* renamed from: a  reason: collision with root package name */
        public final b f12322a;

        public d(tjf.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "scheduler");
            this.f12322a = dVar;
        }

        @Override // com.oplus.aiunit.vision.vz5.c
        public final void a(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            this.f12322a.a(runnable);
        }

        @Override // com.oplus.aiunit.vision.vz5.c
        public final void b(vz5.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "runnable");
            this.f12322a.b(fVar);
        }
    }

    /* compiled from: DynamicDistinctPriorityRateLimiter.kt */
    /* loaded from: classes8.dex */
    public static abstract class e<Data> implements Comparable<Data> {

        /* renamed from: a  reason: collision with root package name */
        public final String f12323a;

        public e(String str) {
            Intrinsics.checkNotNullParameter(str, "key");
            this.f12323a = str;
        }
    }

    public xy5(int i, tjf.d dVar, pjf.a aVar, ojf ojf) {
        Intrinsics.checkNotNullParameter(dVar, "workScheduler");
        Intrinsics.checkNotNullParameter(aVar, "comparatorLocker");
        Intrinsics.checkNotNullParameter(ojf, "canExecute");
        this.b = new vz5<>(i, new d(dVar), aVar, ojf);
    }
}
