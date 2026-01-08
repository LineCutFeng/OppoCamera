package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.aiunit.vision.ng5;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class qe1 extends Lambda implements Function1<ng5, Unit> {
    final /* synthetic */ Function1<List<Rect>, Unit> $resultListener;
    final /* synthetic */ le1 this$0;

    /* compiled from: AutoAdjustmentProxyImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ng5 $detectingResult;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ng5 ng5) {
            super(0);
            this.$detectingResult = ng5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFaceDetectData, async ret result = " + this.$detectingResult;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.util.List<android.graphics.Rect>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qe1(le1 le1, Function1<? super List<Rect>, Unit> function1) {
        super(1);
        this.this$0 = le1;
        this.$resultListener = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ng5 ng5) {
        invoke(ng5);
        return Unit.INSTANCE;
    }

    public final void invoke(ng5 ng5) {
        Function1<List<Rect>, Unit> function1;
        Intrinsics.checkNotNullParameter(ng5, "detectingResult");
        kg8.c("AiCompositionProxy.Adjustment", 3, new a(ng5));
        this.this$0.d();
        FaceState faceState = null;
        ng5.a aVar = ng5 instanceof ng5.a ? (ng5.a) ng5 : null;
        if (aVar != null) {
            faceState = aVar.f7586a;
        }
        if (faceState == FaceState.FACE) {
            this.this$0.d();
            le1 le1 = this.this$0;
            List<Rect> list = ((ng5.a) ng5).b;
            le1.e = list;
            if (list != null && (function1 = this.$resultListener) != null) {
                function1.invoke(list);
            }
        }
    }
}
