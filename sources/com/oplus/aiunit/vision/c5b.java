package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.IntelliFuncTrackDataHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: IntelliFuncProductTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.IntelliFuncProductTracker$trackIntelliFuncRecommendEvent$1", f = "IntelliFuncProductTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class c5b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ d5b this$0;

    /* compiled from: IntelliFuncProductTracker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isDataValid;
        final /* synthetic */ boolean $isLessOneDay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, boolean z2) {
            super(0);
            this.$isLessOneDay = z;
            this.$isDataValid = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "do not need track, reason:is less one day " + this.$isLessOneDay + ", data is valid " + this.$isDataValid;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5b(d5b d5b, Continuation<? super c5b> continuation) {
        super(2, continuation);
        this.this$0 = d5b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c5b(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        t5b t5b;
        boolean z3;
        long j;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.getClass();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            long j2 = 0;
            if (System.currentTimeMillis() - r8j.e(context, null, "pref_last_intelli_func_key", 0) <= TextUtil.ONE_DAY) {
                z = true;
            } else {
                z = false;
            }
            t5b t5b2 = IntelliFuncTrackDataHelper.b;
            if (t5b2 == null || !t5b2.q()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                String g = r8j.g(context2, null, "pref_intelli_func_data_key", "");
                if (g == null || g.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3 && z2) {
                    t5b t5b3 = IntelliFuncTrackDataHelper.b;
                    if (t5b3 != null) {
                        this.this$0.getClass();
                        SingleTrack c = ynm.c(kom.b, "2006007081", "2006007", null, false, null, 12);
                        c.putProperty("rec_cnt", IntelliFuncTrackDataHelper.a(t5b3, true));
                        c.putProperty("rec_clk", IntelliFuncTrackDataHelper.a(t5b3, false));
                        c.putProperty("flaw_cnt", Boxing.boxInt(t5b3.g()));
                        if (t5b3.g() == 0) {
                            j = 0;
                        } else {
                            j = t5b3.h() / ((long) t5b3.g());
                        }
                        c.putProperty("flaw_time", Boxing.boxLong(j));
                        c.putProperty("text_cnt", Boxing.boxInt(t5b3.n()));
                        if (t5b3.n() != 0) {
                            j2 = t5b3.p() / ((long) t5b3.n());
                        }
                        c.putProperty("text_time", Boxing.boxLong(j2));
                        c.save();
                    }
                    this.this$0.getClass();
                    Context context3 = zt4.f13129a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    r8j.k(context3, null, "pref_last_intelli_func_key", System.currentTimeMillis());
                    IntelliFuncTrackDataHelper.b = null;
                    Context context4 = zt4.f13129a;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context4 = null;
                    }
                    r8j.l(context4, null, "pref_intelli_func_data_key", "");
                    return Unit.INSTANCE;
                }
            }
            if (IntelliFuncTrackDataHelper.b == null) {
                Context context5 = zt4.f13129a;
                if (context5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context5 = null;
                }
                t5b t5b4 = (t5b) ydb.c(r8j.g(context5, null, "pref_intelli_func_data_key", ""), t5b.class);
                if (t5b4 == null) {
                    t5b4 = new t5b(0);
                }
                IntelliFuncTrackDataHelper.b = t5b4;
            }
            t5b t5b5 = IntelliFuncTrackDataHelper.b;
            if (t5b5 != null) {
                t5b t5b6 = IntelliFuncTrackDataHelper.f14649a;
                t5b = new t5b(0);
                t5b.F(t5b6.o() + t5b5.o());
                t5b.u(t5b6.d() + t5b5.d());
                t5b.w(t5b6.f() + t5b5.f());
                t5b.C(t5b6.l() + t5b5.l());
                t5b.A(t5b6.j() + t5b5.j());
                t5b.s(t5b6.b() + t5b5.b());
                t5b.D(t5b6.m() + t5b5.m());
                t5b.t(t5b6.c() + t5b5.c());
                t5b.v(t5b6.e() + t5b5.e());
                t5b.B(t5b6.k() + t5b5.k());
                t5b.z(t5b6.i() + t5b5.i());
                t5b.r(t5b6.a() + t5b5.a());
                t5b.x(t5b6.g() + t5b5.g());
                t5b.y(t5b6.h() + t5b5.h());
                t5b.E(t5b6.n() + t5b5.n());
                t5b.G(t5b6.p() + t5b5.p());
            } else {
                t5b = null;
            }
            IntelliFuncTrackDataHelper.b = t5b;
            Context context6 = zt4.f13129a;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            r8j.l(context6, null, "pref_intelli_func_data_key", ydb.h(IntelliFuncTrackDataHelper.b));
            IntelliFuncTrackDataHelper.f14649a = new t5b(0);
            kg8.c("IntelliFuncProductTracker", 3, new a(z, z2));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((c5b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
