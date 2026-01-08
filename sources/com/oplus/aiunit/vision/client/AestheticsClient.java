package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.AestheticsDetector;
import com.oplus.aiunit.vision.slot.picture.ScoreOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AestheticsClient.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/client/AestheticsClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/ScoreOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "", "bitmap", "Landroid/graphics/Bitmap;", "useShMem", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class AestheticsClient extends AIConnector<BitmapInputSlot, ScoreOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: AestheticsClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/AestheticsClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AestheticsClient(Context context) {
        super(context, new AestheticsDetector(context), "AestheticsClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ float process$default(AestheticsClient aestheticsClient, Bitmap bitmap, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return aestheticsClient.process(bitmap, z);
    }

    @JvmOverloads
    public final float process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, false, 2, null);
    }

    @JvmOverloads
    public final float process(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Float f = (Float) runAction(new AIConnector.Action<Float>(this, bitmap, z) { // from class: com.oplus.aiunit.vision.client.AestheticsClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ AestheticsClient f2840a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ boolean c;

            {
                this.f2840a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Float failure(ErrorCode errorCode, String str) {
                return (Float) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Float run() {
                float f2;
                FrameInputSlot createInputSlot = AestheticsClient.access$getDetector(this.f2840a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = AestheticsClient.access$getDetector(this.f2840a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ScoreOutputSlot scoreOutputSlot = (ScoreOutputSlot) createOutputSlot;
                if (bitmapInputSlot.setValue(this.b, this.c) == 0) {
                    AestheticsClient.access$getDetector(this.f2840a).process(bitmapInputSlot, scoreOutputSlot);
                    f2 = scoreOutputSlot.getScore();
                } else {
                    f2 = 0.0f;
                }
                return Float.valueOf(f2);
            }
        });
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }
}
