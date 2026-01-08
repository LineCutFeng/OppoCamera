package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.q91;
import com.oplus.channel.client.utils.Constants;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class x91 extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
    final /* synthetic */ q91.e $loaderRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x91(q91.e eVar) {
        super(1);
        this.$loaderRecord = eVar;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(Function0 function0, Drawable drawable) {
        Intrinsics.checkNotNullParameter(function0, "$callback");
        function0.invoke();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
        invoke((Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    public final void invoke(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, Constants.METHOD_CALLBACK);
        this.$loaderRecord.g.add(new tv5() { // from class: com.oplus.aiunit.vision.w91
            @Override // com.oplus.aiunit.vision.tv5
            public final void a(Drawable drawable) {
                x91.invoke$lambda$0(Function0.this, drawable);
            }
        });
        ts4<?> ts4 = this.$loaderRecord.e;
        synchronized (ts4) {
            if (ts4.e == 0) {
                ecb<?> c = ts4.c();
                if (c == null) {
                    synchronized (ts4) {
                        ts4.e = 2;
                        Unit unit = Unit.INSTANCE;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(ts4.c, Dispatchers.getMain().getImmediate(), null, new ss4(ts4, null, null), 2, null);
                        kg8.b("ContentLoader", 3, "[startLoad] can't create load job");
                    }
                    return;
                }
                synchronized (ts4) {
                    ts4.e = 1;
                    Unit unit2 = Unit.INSTANCE;
                    ts4.f = ts4.b.i(c, new wd8() { // from class: com.oplus.aiunit.vision.rs4
                        @Override // com.oplus.aiunit.vision.wd8
                        public final void a(Future future) {
                            Object obj;
                            ts4 ts42 = ts4.this;
                            Intrinsics.checkNotNullParameter(ts42, "this$0");
                            Intrinsics.checkNotNullParameter(future, "future");
                            if (future.isCancelled()) {
                                obj = null;
                            } else {
                                obj = d65.b(future);
                            }
                            Job unused2 = BuildersKt__Builders_commonKt.launch$default(ts42.c, Dispatchers.getMain().getImmediate(), null, new ss4(ts42, obj, null), 2, null);
                        }
                    });
                }
                return;
            }
            throw new IllegalStateException("[startLoad] current is not STATE_INIT");
        }
    }
}
