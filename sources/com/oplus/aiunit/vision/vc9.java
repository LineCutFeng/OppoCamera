package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;

/* compiled from: GroupPhotoPreHandler.kt */
/* loaded from: classes9.dex */
public final class vc9 implements nba, CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final int f11188a;
    public final ThreadPoolExecutor c;
    public final /* synthetic */ yd9 b = new yd9();
    public final ArrayList d = new ArrayList();
    public final CountDownLatch e = new CountDownLatch(1);

    /* compiled from: GroupPhotoPreHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release]";
        }
    }

    public vc9(int i, int i2) {
        this.f11188a = i2;
        this.c = new ThreadPoolExecutor(i, i, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new lwh("gp_prehandle_worker", 0));
    }

    public static final void b(vc9 vc9, String str, Function1 function1) {
        vc9.getClass();
        kg8.P("GroupPhotoPreHandler", null, new uc9(str), 2);
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    @Override // com.oplus.aiunit.vision.nba
    public final void a(boolean z, Function1<? super Continuation<? super ykh>, ? extends Object> function1, Function1<? super ykh, Unit> function12) {
        Intrinsics.checkNotNullParameter(function1, "task");
        ThreadPoolExecutor threadPoolExecutor = this.c;
        if (z) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, ExecutorsKt.from((ExecutorService) threadPoolExecutor), null, new pc9(function1, this, function12, null), 2, null);
            return;
        }
        Deferred deferred = BuildersKt__Builders_commonKt.async$default(this, ExecutorsKt.from((ExecutorService) threadPoolExecutor), null, new tc9(function1, null), 2, null);
        ArrayList arrayList = this.d;
        arrayList.add(deferred);
        kg8.u("GroupPhotoPreHandler", null, new qc9(this), 2);
        if (arrayList.size() >= this.f11188a - 1) {
            kg8.i("GroupPhotoPreHandler", rc9.INSTANCE, 2);
            this.e.countDown();
            return;
        }
        kg8.i("GroupPhotoPreHandler", sc9.INSTANCE, 2);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b.f12509a;
    }

    @Override // com.oplus.aiunit.vision.nba
    public final void release() {
        kg8.i("GroupPhotoPreHandler", a.INSTANCE, 2);
        this.d.clear();
        this.c.shutdownNow();
    }
}
