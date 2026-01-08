package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class y3m extends Lambda implements Function1<lj5, Unit> {
    final /* synthetic */ f this$0;

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "ThumbLineLoadingProxy.diffedPhotoViewDataSet";
        }
    }

    /* compiled from: ThumbLineLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ f this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(f fVar) {
            super(0);
            this.this$0 = fVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            f.e(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y3m(f fVar) {
        super(1);
        this.this$0 = fVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(lj5 lj5) {
        invoke(lj5);
        return Unit.INSTANCE;
    }

    public final void invoke(lj5 lj5) {
        qi8.c(a.INSTANCE, new b(this.this$0));
    }
}
