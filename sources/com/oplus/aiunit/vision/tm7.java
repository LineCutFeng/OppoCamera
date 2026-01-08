package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.concurrent.Future;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FIFOThumbDispatcher.kt */
/* loaded from: classes8.dex */
public final class tm7 extends v4m<ax1> {
    public final Context m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tm7(Context context, iwh iwh, rm7 rm7) {
        super("FIFOThumbDispatcher", rm7, iwh);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iwh, "session");
        Intrinsics.checkNotNullParameter(rm7, "taskManager");
        this.m = context;
    }

    @Override // com.oplus.aiunit.vision.itl
    public final void g(coa coa) {
        ax1 ax1 = (ax1) coa;
        Intrinsics.checkNotNullParameter(ax1, "task");
        this.i.i(ax1.d, new wd8(ax1) { // from class: com.oplus.aiunit.vision.sm7
            public final /* synthetic */ ax1 b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.wd8
            public final void a(Future future) {
                Object obj;
                tm7 tm7 = tm7.this;
                Intrinsics.checkNotNullParameter(tm7, "this$0");
                ax1 ax12 = this.b;
                Intrinsics.checkNotNullParameter(ax12, "$task");
                Intrinsics.checkNotNullParameter(future, "future");
                tm7.e(0);
                try {
                    Result.Companion companion = Result.Companion;
                    ax12.h((Drawable) future.get());
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    kg8.o(tm7.f5633a, "submitTask, onFutureDone error thumbnail=" + ax12 + " reason:", r4);
                }
            }
        });
    }
}
