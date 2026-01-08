package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiIDPhotoSheet.kt */
/* loaded from: classes10.dex */
public final class o50 extends Lambda implements Function1<Function1<? super Boolean, ? extends Unit>, Unit> {
    final /* synthetic */ m50 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o50(m50 m50) {
        super(1);
        this.this$0 = m50;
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
        kg8.b("AiIdPhotoSheet", 3, "getBeautyModelSupportCheckStrategy,  after download beauty model, init again.");
        this.this$0.e0();
        m50 m50 = this.this$0;
        Bitmap w = m50.w(true);
        Intrinsics.checkNotNullExpressionValue(w, "getPreviewBitmap(...)");
        Intrinsics.checkNotNullParameter(w, "bitmap");
        tz1 tz1 = m50.r;
        if (tz1 != null) {
            tz1.e(w);
        }
        function1.invoke(Boolean.TRUE);
    }
}
