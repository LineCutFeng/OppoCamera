package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.tjf;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class lkf extends Lambda implements Function0<pjf> {
    final /* synthetic */ tjf this$0;

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Handler> {
        final /* synthetic */ tjf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tjf tjf) {
            super(0);
            this.this$0 = tjf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return this.this$0.q;
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ tjf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(tjf tjf) {
            super(0);
            this.this$0 = tjf;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(e7j.g(this.this$0.c.H()));
        }
    }

    /* compiled from: PhotoContentLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class c extends Lambda implements Function1<Integer, Boolean> {
        final /* synthetic */ tjf this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(tjf tjf) {
            super(1);
            this.this$0 = tjf;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Boolean invoke(int i) {
            Boolean value;
            boolean z = true;
            if (i == 1 && (value = this.this$0.c.S().A.getValue()) != null && value.booleanValue()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lkf(tjf tjf) {
        super(0);
        this.this$0 = tjf;
    }

    @Override // kotlin.jvm.functions.Function0
    public final pjf invoke() {
        return new pjf(this.this$0.e.b, new tjf.d(new a(this.this$0)), new pjf.b(new b(this.this$0)), new pjf.c(new c(this.this$0)));
    }
}
