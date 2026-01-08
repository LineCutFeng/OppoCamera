package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.oplus.aiunit.vision.na1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AddWatermarkDecoratorCallback.kt */
/* loaded from: classes10.dex */
public final class nu extends Lambda implements Function1<pqn, Unit> {
    final /* synthetic */ isn $imagePack;
    final /* synthetic */ Function2<yyl, Bitmap, Unit> $onDone;
    final /* synthetic */ pu this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.yyl, ? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nu(pu puVar, Function2<? super yyl, ? super Bitmap, Unit> function2, isn isn) {
        super(1);
        this.this$0 = puVar;
        this.$onDone = function2;
        this.$imagePack = isn;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1(Function2 function2, pqn pqn, yyl yyl) {
        Intrinsics.checkNotNullParameter(function2, "$onDone");
        Intrinsics.checkNotNullParameter(pqn, "$result");
        function2.invoke(yyl, pqn.e);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
        invoke(pqn);
        return Unit.INSTANCE;
    }

    public final void invoke(pqn pqn) {
        Intrinsics.checkNotNullParameter(pqn, "result");
        RectF rectF = pqn.d;
        if (rectF != null) {
            this.$imagePack.l(rectF);
        }
        if (pqn.f8620a) {
            this.this$0.f8687a.h.b(new v6n(new yyl(pqn.e)), new na1.c(pqn) { // from class: com.oplus.aiunit.vision.mu
                public final /* synthetic */ pqn b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.na1.c
                public final void a(Object obj) {
                    nu.a(Function2.this, this.b, (yyl) obj);
                }
            });
            return;
        }
        kg8.o("AddWatermarkDecoratorCallback", "[addWatermark] error, error message:" + pqn.c, null);
        this.$onDone.invoke(null, null);
    }
}
