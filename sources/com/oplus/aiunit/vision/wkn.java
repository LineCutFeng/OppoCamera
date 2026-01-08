package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.cln;
import com.oplus.aiunit.vision.pkn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class wkn extends Lambda implements Function0<String> {
    final /* synthetic */ cln.a $it;
    final /* synthetic */ RectF $newVideoDisplayRect;
    final /* synthetic */ Ref.DoubleRef $ratio;
    final /* synthetic */ pkn.a $sizeScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wkn(Ref.DoubleRef doubleRef, pkn.a aVar, RectF rectF, cln.a aVar2) {
        super(0);
        this.$ratio = doubleRef;
        this.$sizeScale = aVar;
        this.$newVideoDisplayRect = rectF;
        this.$it = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "reduceSpecIfNeed ratio: " + this.$ratio.element + ",sizeScale=" + this.$sizeScale + ", after newVideoDisplayRect:" + this.$newVideoDisplayRect + " newHollowWatermarkSize:" + this.$it.b;
    }
}
