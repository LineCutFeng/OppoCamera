package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.timelinepage.childview.TimelineEmptyView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TimelineEmptyView.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.childview.TimelineEmptyView$queryUpgradeStatus$2", f = "TimelineEmptyView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kbm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    int label;
    final /* synthetic */ TimelineEmptyView this$0;

    /* compiled from: TimelineEmptyView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "queryUpgradeStatus, need CTA permission";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kbm(TimelineEmptyView timelineEmptyView, Continuation<? super kbm> continuation) {
        super(2, continuation);
        this.this$0 = timelineEmptyView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kbm(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Integer num;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int i = -1;
            if (owe.c()) {
                kg8.c("TimelineEmptyView", 5, a.INSTANCE);
                return Boxing.boxInt(-1);
            }
            TimelineEmptyView timelineEmptyView = this.this$0;
            Integer num2 = null;
            try {
                Result.Companion companion = Result.Companion;
                Cursor query = timelineEmptyView.getContext().getContentResolver().query(TimelineEmptyView.t, new String[]{"upgrade_status"}, null, null, null);
                if (query != null) {
                    Cursor cursor = query;
                    Cursor cursor2 = cursor;
                    if (!cursor2.moveToFirst()) {
                        num = null;
                    } else {
                        num = Boxing.boxInt(cursor2.getInt(cursor2.getColumnIndexOrThrow("upgrade_status")));
                    }
                    CloseableKt.closeFinally(cursor, null);
                } else {
                    num = null;
                }
                obj2 = Result.m99constructorimpl(num);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m105isFailureimpl(obj2)) {
                num2 = obj2;
            }
            Integer num3 = num2;
            if (num3 != null) {
                i = num3.intValue();
            }
            return Boxing.boxInt(i);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((kbm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
