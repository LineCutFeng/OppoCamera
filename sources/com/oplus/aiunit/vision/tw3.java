package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w24;
import com.oplus.gallery.cobox.components.PlaybackState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class tw3 extends Lambda implements Function1<w24.a, Unit> {
    final /* synthetic */ cx3 this$0;

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cx3 cx3) {
            super(0);
            this.this$0 = cx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.e();
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<PlaybackState, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlaybackState playbackState) {
            invoke(playbackState);
            return Unit.INSTANCE;
        }

        public final void invoke(PlaybackState playbackState) {
            Intrinsics.checkNotNullParameter(playbackState, "state");
            this.this$0.c.j.d(playbackState);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tw3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(w24.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(w24.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$invoke");
        aVar.a(new a(this.this$0));
        aVar.b(new b(this.this$0));
    }
}
