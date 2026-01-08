package com.oplus.aiunit.vision.detector.face;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.vision.slot.face.FaceOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceOmniDirectionalDetector.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \b2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\bB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/detector/face/FaceOmniDirectionalDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/vision/slot/face/FaceOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "createOutputSlot", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FaceOmniDirectionalDetector extends FrameDetector<FrameInputSlot, FaceOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: FaceOmniDirectionalDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/detector/face/FaceOmniDirectionalDetector$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FaceOmniDirectionalDetector(Context context) {
        super(context, "face_omnidirectional_detection");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public FaceOutputSlot createOutputSlot() {
        return new FaceOutputSlot(this);
    }
}
