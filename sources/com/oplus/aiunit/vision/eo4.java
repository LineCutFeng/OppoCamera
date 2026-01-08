package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ComponentVM.kt */
/* loaded from: classes10.dex */
public final class eo4 extends Lambda implements Function1<Function1<? super Boolean, ? extends Unit>, Unit> {
    final /* synthetic */ do4 this$0;

    /* compiled from: ComponentVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ng5, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $faceDetectCallback;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function1<? super Boolean, Unit> function1) {
            super(1);
            this.$faceDetectCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
            invoke(ng5);
            return Unit.INSTANCE;
        }

        public final void invoke(ng5 ng5) {
            Intrinsics.checkNotNullParameter(ng5, "it");
            Function1<Boolean, Unit> function1 = this.$faceDetectCallback;
            FaceState faceState = null;
            ng5.a aVar = ng5 instanceof ng5.a ? (ng5.a) ng5 : null;
            if (aVar != null) {
                faceState = aVar.f7586a;
            }
            function1.invoke(Boolean.valueOf(faceState == FaceState.FACE));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eo4(do4 do4) {
        super(1);
        this.this$0 = do4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super Boolean, ? extends Unit> function1) {
        invoke((Function1<? super Boolean, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "faceDetectCallback");
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "DetectingVM/DetectByStrategy", new lg5(R$id.strategy_beauty, new a(function1), true));
        }
    }
}
