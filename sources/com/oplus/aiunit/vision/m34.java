package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.cobox.preview.CoBoxView;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class m34 extends Lambda implements Function0<Unit> {
    final /* synthetic */ j34 this$0;

    /* compiled from: CoBoxPresentationManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[redrawPreviewIfNeeded] redraw preview exception: ", this.$it);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m34(j34 j34) {
        super(0);
        this.this$0 = j34;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Object obj;
        Unit unit;
        tii tii;
        j34 j34 = this.this$0;
        try {
            Result.Companion companion = Result.Companion;
            Function1<? super tii, Unit> function1 = j34.k;
            if (function1 != null) {
                CoBoxView X0 = j34.X0();
                if (X0 == null || (tii = X0.getPreviewArea()) == null) {
                    LinkedList linkedList = tii.d;
                    tii = tii.b.a();
                }
                function1.invoke(tii);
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
            cj.g("CoBoxPresentationManager", null, new a(r0));
        }
        j34 j342 = this.this$0;
        ReentrantLock reentrantLock = j342.p;
        reentrantLock.lock();
        try {
            j342.q.signalAll();
            Unit unit2 = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
