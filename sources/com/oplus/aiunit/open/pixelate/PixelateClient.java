package com.oplus.aiunit.open.pixelate;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PixelateClient.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/open/pixelate/PixelateClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", SearchProtocol.ARG_REQUEST, "", "bitmap", "Landroid/graphics/Bitmap;", "jsonStr", "Companion", "aiunit.sdk.pixelate_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PixelateClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "PixelateClient";

    /* compiled from: PixelateClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/open/pixelate/PixelateClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.pixelate_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PixelateClient(Context context) {
        super(context, new PixelateDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String request(Bitmap bitmap, String str) {
        return (String) runAction(new AIConnector.Action<String>(this, bitmap, str) { // from class: com.oplus.aiunit.open.pixelate.PixelateClient$request$1
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ String $jsonStr;
            final /* synthetic */ PixelateClient this$0;

            {
                this.this$0 = r1;
                this.$bitmap = r2;
                this.$jsonStr = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) PixelateClient.access$getDetector(this.this$0).createInputSlot();
                if (this.$bitmap != null) {
                    String access$getTAG = PixelateClient.access$getTAG(this.this$0);
                    AILog.i(access$getTAG, " bitmap " + this.$bitmap);
                    bitmapInputSlot.setValue(this.$bitmap, false);
                }
                bitmapInputSlot.setJsonSource(this.$jsonStr);
                bitmapInputSlot.setCustomParam("context", PixelateClient.access$getContext(this.this$0).getPackageName());
                FrameOutputSlot createOutputSlot = PixelateClient.access$getDetector(this.this$0).createOutputSlot();
                PixelateClient.access$getDetector(this.this$0).process(bitmapInputSlot, createOutputSlot);
                String access$getTAG2 = PixelateClient.access$getTAG(this.this$0);
                AILog.i(access$getTAG2, " jsonStr " + this.$jsonStr + " output " + createOutputSlot.getJsonResult());
                return createOutputSlot.getJsonResult();
            }
        });
    }
}
