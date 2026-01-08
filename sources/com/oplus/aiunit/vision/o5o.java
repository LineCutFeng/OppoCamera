package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.aiunit.vision.ahm;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Worker.kt */
/* loaded from: classes10.dex */
public final class o5o<R> extends xd8<R> {
    public final String g;
    public final ecb<R> h;
    public final wd8<R> i;
    public final hcb j;

    /* compiled from: Worker.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ o5o<R> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o5o<R> o5o) {
            super(0);
            this.this$0 = o5o;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            o5o.super.run();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o5o(String str, ecb<R> ecb, wd8<R> wd8, hcb hcb) {
        super(ecb);
        Intrinsics.checkNotNullParameter(ecb, "job");
        Intrinsics.checkNotNullParameter(hcb, "jobFinishCallback");
        this.g = str;
        this.h = ecb;
        this.i = wd8;
        this.j = hcb;
    }

    @Override // com.oplus.aiunit.vision.xd8, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        Object obj;
        Unit unit;
        ThreadLocal<ahm.a> threadLocal = ahm.f1934a;
        String o5o = toString();
        a aVar = new a(this);
        Intrinsics.checkNotNullParameter(o5o, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(aVar, "func");
        String thread = Thread.currentThread().toString();
        Intrinsics.checkNotNullExpressionValue(thread, "toString(...)");
        ThreadLocal<ahm.a> threadLocal2 = ahm.f1934a;
        ahm.a aVar2 = threadLocal2.get();
        if (aVar2 == null) {
            aVar2 = new bhm(thread, o5o);
            threadLocal2.set(aVar2);
        } else {
            Intrinsics.checkNotNullParameter(thread, "<set-?>");
            Intrinsics.checkNotNullParameter(o5o, "<set-?>");
            aVar2.f1935a = o5o;
        }
        Handler handler = ahm.b;
        Intrinsics.checkNotNullParameter(aVar, "timedFunc");
        Intrinsics.checkNotNullParameter(aVar2, "timeoutCallback");
        try {
            handler.postDelayed(aVar2, 2000);
            aVar.invoke();
            try {
                Result.Companion companion = Result.Companion;
                wd8<R> wd8 = this.i;
                if (wd8 != null) {
                    wd8.a(this);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.o("Worker", "run: ", r0);
            }
            this.j.a(this);
        } finally {
            handler.removeCallbacks(aVar2);
        }
    }

    @Override // java.lang.Object
    public final String toString() {
        return "sessionName={" + this.g + "}, job={" + this.h.getClass() + '}';
    }
}
