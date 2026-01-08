package com.oplus.aiunit.vision;

import com.oplus.nearx.track.internal.common.UploadType;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: BalanceEvent.kt */
/* loaded from: classes11.dex */
public final class bk1 {

    /* renamed from: a  reason: collision with root package name */
    public int f2399a = UploadType.TIMING.value();
    public List<Long> b = CollectionsKt.emptyList();
    public List<Long> c = CollectionsKt.emptyList();
    public static final b e = new b();
    public static final Lazy d = LazyKt.lazy(a.INSTANCE);

    /* compiled from: BalanceEvent.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<ConcurrentLinkedQueue<bk1>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentLinkedQueue<bk1> invoke() {
            return new ConcurrentLinkedQueue<>();
        }
    }

    /* compiled from: BalanceEvent.kt */
    /* loaded from: classes11.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ KProperty[] f2400a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "pool", "getPool()Ljava/util/concurrent/ConcurrentLinkedQueue;"))};

        public static bk1 a() {
            Lazy lazy = bk1.d;
            KProperty kProperty = f2400a[0];
            bk1 bk1 = (bk1) ((ConcurrentLinkedQueue) lazy.getValue()).poll();
            if (bk1 != null) {
                return bk1;
            }
            return new bk1();
        }
    }
}
