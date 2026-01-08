package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.aiunit.vision.cln;
import com.oplus.aiunit.vision.pkn;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: VideoWatermarkEditorImpl.kt */
/* loaded from: classes10.dex */
public final class vkn extends Lambda implements Function0<String> {
    final /* synthetic */ cln.a $it;
    final /* synthetic */ Ref.ObjectRef<RectF> $newVideoDisplayRect;
    final /* synthetic */ float $scaleX;
    final /* synthetic */ float $scaleY;
    final /* synthetic */ pkn.a $sizeScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vkn(float f, float f2, pkn.a aVar, Ref.ObjectRef<RectF> objectRef, cln.a aVar2) {
        super(0);
        this.$scaleX = f;
        this.$scaleY = f2;
        this.$sizeScale = aVar;
        this.$newVideoDisplayRect = objectRef;
        this.$it = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "recoverEffect scaleX:" + this.$scaleX + " scaleY=" + this.$scaleY + ",sizeScale=" + this.$sizeScale + " after newVideoDisplayRect:" + this.$newVideoDisplayRect.element + " newHollowWatermarkSize:" + this.$it.b;
    }
}
