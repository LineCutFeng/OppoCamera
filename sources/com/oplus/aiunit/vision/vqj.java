package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SegmentSelectedItemController.kt */
@SourceDebugExtension({"SMAP\nSegmentSelectedItemController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentSelectedItemController.kt\ncom/oplus/gallery/business_lib/model/selection/SegmentSelectedItemController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1855#2,2:120\n1855#2,2:122\n*S KotlinDebug\n*F\n+ 1 SegmentSelectedItemController.kt\ncom/oplus/gallery/business_lib/model/selection/SegmentSelectedItemController\n*L\n67#1:120,2\n74#1:122,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vqj<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11376a = LazyKt.lazy(a.INSTANCE);
    public tqj<T> b = new tqj<>(null);
    public volatile AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: SegmentSelectedItemController.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<tqj<T>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tqj<T> invoke() {
            return new tqj<>(null);
        }
    }

    public final tqj<T> a() {
        return (tqj) this.f11376a.getValue();
    }

    public final tqj<T> b() {
        mrj mrj;
        mrj mrj2;
        if (!this.c.get()) {
            return this.b;
        }
        tqj<T> tqj = this.b;
        tqj<T> tqj2 = new tqj<>(null);
        a().b(new uqj(tqj2, tqj));
        for (Number number : CollectionsKt.minus((Iterable) a().d(), (Iterable) CollectionsKt.toSet(tqj.d()))) {
            long longValue = number.longValue();
            Iterator<T> it = a().b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    mrj2 = null;
                    break;
                }
                mrj2 = (mrj) it.next();
                if (mrj2.c == longValue) {
                    break;
                }
            }
            if (mrj2 != null) {
                mrj<T> mrj3 = new mrj<>(new LinkedHashSet(mrj2.f7304a), mrj2.b, mrj2.c);
                Intrinsics.checkNotNullParameter(mrj3, "triple");
                tqj2.b.add(mrj3);
            }
        }
        for (Number number2 : CollectionsKt.minus((Iterable) tqj.d(), (Iterable) CollectionsKt.toSet(a().d()))) {
            long longValue2 = number2.longValue();
            Iterator<T> it2 = tqj.b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    mrj = null;
                    break;
                }
                mrj = (mrj) it2.next();
                if (mrj.c == longValue2) {
                    break;
                }
            }
            if (mrj != null) {
                Intrinsics.checkNotNullParameter(mrj, "triple");
                tqj.b.remove(mrj);
            }
        }
        this.b = tqj2;
        this.c.set(false);
        return tqj2;
    }

    public final void c(Set set) {
        boolean z;
        Intrinsics.checkNotNullParameter(set, "realItems");
        tqj<T> a2 = a();
        a2.getClass();
        Intrinsics.checkNotNullParameter(set, "realItems");
        Iterator<T> it = set.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                if (a2.e(it.next()) || z) {
                    z = true;
                }
            }
        }
        if (z) {
            this.c.set(true);
        }
    }
}
