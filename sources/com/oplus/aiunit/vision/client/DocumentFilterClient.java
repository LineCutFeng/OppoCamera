package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.data.DocumentFilterResult;
import com.oplus.aiunit.vision.detector.picture.DocumentFilterDetector;
import com.oplus.aiunit.vision.slot.picture.DocumentFilterOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentFilterClient.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/client/DocumentFilterClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/FrameInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/DocumentFilterOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "jsonResult", "", "getJsonResult", "processStage", "Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "bitmap", "Landroid/graphics/Bitmap;", "type", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DocumentFilterClient extends AIConnector<FrameInputSlot, DocumentFilterOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public String f2850a = "";

    /* compiled from: DocumentFilterClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/DocumentFilterClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentFilterClient(Context context) {
        super(context, new DocumentFilterDetector(context), "DocumentFilter_Client");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getJsonResult() {
        return this.f2850a;
    }

    public final DocumentFilterResult processStage(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return (DocumentFilterResult) runAction(new AIConnector.Action<DocumentFilterResult>(this, bitmap, i) { // from class: com.oplus.aiunit.vision.client.DocumentFilterClient$processStage$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ DocumentFilterClient f2851a;
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ int c;

            {
                this.f2851a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DocumentFilterResult failure(ErrorCode errorCode, String str) {
                return (DocumentFilterResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DocumentFilterResult run() {
                FrameInputSlot createInputSlot = DocumentFilterClient.access$getDetector(this.f2851a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                FrameOutputSlot createOutputSlot = DocumentFilterClient.access$getDetector(this.f2851a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                DocumentFilterOutputSlot documentFilterOutputSlot = (DocumentFilterOutputSlot) createOutputSlot;
                createInputSlot.setTargetBitmap(this.b);
                createInputSlot.setCustomParam("type", String.valueOf(this.c));
                String access$getTAG = DocumentFilterClient.access$getTAG(this.f2851a);
                AILog.d(access$getTAG, "type: " + this.c);
                ErrorCode process = DocumentFilterClient.access$getDetector(this.f2851a).process(createInputSlot, documentFilterOutputSlot);
                DocumentFilterClient.access$setJsonResult$p(this.f2851a, "DocumentFilterClient process success");
                return documentFilterOutputSlot.getResult(process.value());
            }
        });
    }
}
