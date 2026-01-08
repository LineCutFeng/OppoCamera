package com.oplus.aiunit.vision;

import android.os.Build;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class w60 extends Lambda implements Function1<d4a, Unit> {
    final /* synthetic */ o60 this$0;

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ d4a $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d4a d4a) {
            super(0);
            this.$it = d4a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onEffectUsageChanged, effectUsage is " + this.$it.c().b();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w60(o60 o60) {
        super(1);
        this.this$0 = o60;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
        invoke(d4a);
        return Unit.INSTANCE;
    }

    public final void invoke(d4a d4a) {
        Intrinsics.checkNotNullParameter(d4a, "it");
        kg8.c("AiLightingPipelineImpl", 3, new a(d4a));
        String b = d4a.c().b();
        AvEffect.h0.f14107a.getClass();
        if (Intrinsics.areEqual(b, AvEffect.h0.b)) {
            o60 o60 = this.this$0;
            o60.getClass();
            if (Build.VERSION.SDK_INT >= 34) {
                o60.c(new u60(o60));
            }
            this.this$0.d();
        }
    }
}
