package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.core.graphics.Insets;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.tjf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class wjf extends Lambda implements Function0<q91> {
    final /* synthetic */ tjf this$0;

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ q91.g $tileLoaderConfig;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q91.g gVar) {
            super(0);
            this.$tileLoaderConfig = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[<AsyncContentFactory>] tileLoaderConfig=" + this.$tileLoaderConfig;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wjf(tjf tjf) {
        super(0);
        this.this$0 = tjf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final q91 invoke() {
        ColorDrawable colorDrawable = tjf.u;
        Insets of = Insets.of(tjf.b.a(), tjf.b.a(), tjf.b.a(), tjf.b.a());
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        tjf tjf = this.this$0;
        q91.g gVar = new q91.g(tjf.h, of, tjf.i, tjf.o());
        kg8.c("PhotoContentLoadingViewModel", 3, new a(gVar));
        Context context = this.this$0.c.getContext();
        tjf tjf2 = this.this$0;
        return new q91(context, tjf2.c.b, tjf2.d, tjf2.e, tjf2.f, new Function2<Integer, Integer, Integer>(this.this$0) { // from class: com.oplus.aiunit.vision.wjf.b
            public final Integer invoke(int i, int i2) {
                tjf tjf3 = (tjf) this.receiver;
                ColorDrawable colorDrawable2 = tjf.u;
                tjf3.getClass();
                int i3 = ((i == 1 || i == 2 || i == 3 || i == 4 || i == 5) && e7j.g(tjf3.c.H()) == i2) ? -2 : null;
                if (bi8.N()) {
                    kg8.c("PhotoContentLoadingViewModel", 3, new vjf(i, i2));
                }
                return i3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
                return invoke(num.intValue(), num2.intValue());
            }
        }, gVar, new tjf.f());
    }
}
