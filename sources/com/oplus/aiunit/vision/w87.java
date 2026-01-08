package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m2d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLabelGraphModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public final class w87 extends hm4 {
    public final String s = "EnglishLabelGraphModelLoadingTemplate";
    public final String t = "EnglishLabelGraphSource";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w87(Context context, u87 u87, m2d.a aVar) {
        super(context, u87, aVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(u87, "modelConfig");
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String c() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final void f() {
        v87.f11134a.m(this.c, k(), new Function3<Context, Integer, Function1<? super String, ? extends Unit>, Unit>(dib.f3287a) { // from class: com.oplus.aiunit.vision.w87.a
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Context context, Integer num, Function1<? super String, ? extends Unit> function1) {
                invoke(context, num.intValue(), (Function1<? super String, Unit>) function1);
                return Unit.INSTANCE;
            }

            public final void invoke(Context context, int i, Function1<? super String, Unit> function1) {
                Intrinsics.checkNotNullParameter(context, "p0");
                Intrinsics.checkNotNullParameter(function1, "p2");
                dib.a(context, i, function1);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b3d
    public final String m() {
        return this.t;
    }
}
