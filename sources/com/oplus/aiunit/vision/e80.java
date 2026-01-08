package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;

/* compiled from: AiLightingVM.kt */
/* loaded from: classes10.dex */
public final class e80 extends Lambda implements Function3<Bitmap, rba, Boolean, Unit> {
    final /* synthetic */ CompletableDeferred<Unit> $receiveBitmapDeferred;
    final /* synthetic */ d80 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e80(d80 d80, CompletableDeferred<Unit> completableDeferred) {
        super(3);
        this.this$0 = d80;
        this.$receiveBitmapDeferred = completableDeferred;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba, Boolean bool) {
        invoke(bitmap, rba, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.this$0.l.put("ResultCoeBitmap", bitmap);
        this.this$0.l.put("ResultIsRelight", Boolean.valueOf(z));
        kg8.l("AiLightingVM", 3, "[acquireRenderResult] extras:" + this.this$0.l, null);
        this.$receiveBitmapDeferred.complete(Unit.INSTANCE);
    }
}
