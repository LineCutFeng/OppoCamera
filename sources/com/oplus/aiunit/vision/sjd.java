package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.nlp.detector.AddressExtractDetector;
import com.oplus.aiunit.nlp.result.NlpEntity;
import com.oplus.aiunit.nlp.slot.NlpInputSlot;
import com.oplus.aiunit.nlp.slot.NlpOutputSlot;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NlpFeature.kt */
/* loaded from: classes5.dex */
public final class sjd extends m90<AddressExtractDetector, NlpInputSlot, NlpOutputSlot, List<? extends NlpEntity>, String, Void> {
    public final Context g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sjd(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = context;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.core.base.FrameDetector] */
    @Override // com.oplus.aiunit.vision.m90
    public final void a(AddressExtractDetector addressExtractDetector) {
        Intrinsics.checkNotNullParameter(addressExtractDetector, "detector");
    }

    @Override // com.oplus.aiunit.vision.m90
    public final Object b(FrameOutputSlot frameOutputSlot, Object obj) {
        NlpOutputSlot nlpOutputSlot = (NlpOutputSlot) frameOutputSlot;
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(nlpOutputSlot, "outputSlot");
        return nlpOutputSlot.getResult();
    }

    @Override // com.oplus.aiunit.vision.m90
    public final void h(FrameInputSlot frameInputSlot, Object obj) {
        NlpInputSlot nlpInputSlot = (NlpInputSlot) frameInputSlot;
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(nlpInputSlot, "inputSlot");
        if (str != null) {
            nlpInputSlot.setValue(str);
        }
    }

    /* renamed from: j */
    public final AddressExtractDetector c() {
        Context applicationContext = this.g.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new AddressExtractDetector(applicationContext);
    }
}
