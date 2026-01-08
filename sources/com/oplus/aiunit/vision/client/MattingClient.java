package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.MattingDetector;
import com.oplus.aiunit.vision.result.picture.MattingResult;
import com.oplus.aiunit.vision.slot.picture.MattingInputSlot;
import com.oplus.aiunit.vision.slot.picture.MattingOutputSlot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MattingClient.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J$\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/client/MattingClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "process", "", "Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "bitmap", "Landroid/graphics/Bitmap;", "options", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot$MattingOptions;", "mattingResultList", "uhdBitmap", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MattingClient extends AIConnector<MattingInputSlot, MattingOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: MattingClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/MattingClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public MattingClient(Context context) {
        super(context, new MattingDetector(context), "MattingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List process$default(MattingClient mattingClient, Bitmap bitmap, MattingInputSlot.MattingOptions mattingOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            mattingOptions = null;
        }
        return mattingClient.process(bitmap, mattingOptions);
    }

    @JvmOverloads
    public final List<MattingResult> process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, 2, null);
    }

    @JvmOverloads
    public final List<MattingResult> process(Bitmap bitmap, MattingInputSlot.MattingOptions mattingOptions) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (List) runAction(new AIConnector.Action<List<? extends MattingResult>>(this, bitmap, mattingOptions) { // from class: com.oplus.aiunit.vision.client.MattingClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MattingClient f2861a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ MattingInputSlot.MattingOptions c;

            {
                this.f2861a = r1;
                this.b = r2;
                this.c = r3;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.result.picture.MattingResult>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends MattingResult> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.result.picture.MattingResult>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends MattingResult> run() {
                FrameInputSlot createInputSlot = MattingClient.access$getDetector(this.f2861a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                MattingInputSlot mattingInputSlot = (MattingInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = MattingClient.access$getDetector(this.f2861a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                MattingOutputSlot mattingOutputSlot = (MattingOutputSlot) createOutputSlot;
                mattingInputSlot.setValue(this.b, this.c);
                MattingClient.access$getDetector(this.f2861a).process(mattingInputSlot, mattingOutputSlot);
                return mattingOutputSlot.getResult();
            }
        });
    }

    public final List<MattingResult> process(List<MattingResult> list, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(list, "mattingResultList");
        Intrinsics.checkNotNullParameter(bitmap, "uhdBitmap");
        return (List) runAction(new AIConnector.Action<List<? extends MattingResult>>(this, list, bitmap) { // from class: com.oplus.aiunit.vision.client.MattingClient$process$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ MattingClient f2862a;
            public final /* synthetic */ List<MattingResult> b;
            public final /* synthetic */ Bitmap c;

            {
                this.f2862a = r1;
                this.b = r2;
                this.c = r3;
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.result.picture.MattingResult>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends MattingResult> failure(ErrorCode errorCode, String str) {
                return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.result.picture.MattingResult>' to match base method */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            public List<? extends MattingResult> run() {
                FrameInputSlot createInputSlot = MattingClient.access$getDetector(this.f2862a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                MattingInputSlot mattingInputSlot = (MattingInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = MattingClient.access$getDetector(this.f2862a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                MattingOutputSlot mattingOutputSlot = (MattingOutputSlot) createOutputSlot;
                mattingInputSlot.setUhdInputs(this.b, this.c);
                MattingClient.access$getDetector(this.f2862a).process(mattingInputSlot, mattingOutputSlot);
                return mattingOutputSlot.getResult();
            }
        });
    }
}
