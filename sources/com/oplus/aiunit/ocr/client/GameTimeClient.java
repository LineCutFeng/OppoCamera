package com.oplus.aiunit.ocr.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.ocr.common.GameType;
import com.oplus.aiunit.ocr.detector.OcrGameTimeDetector;
import com.oplus.aiunit.ocr.slot.GameTimeOutputSlot;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GameTimeClient.kt */
/* loaded from: classes7.dex */
public final class GameTimeClient extends AIConnector<FrameInputSlot, GameTimeOutputSlot> {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GameTimeClient";

    /* compiled from: GameTimeClient.kt */
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GameTimeClient(Context context) {
        super(context, new OcrGameTimeDetector(context), TAG);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ String process$default(GameTimeClient gameTimeClient, Bitmap bitmap, GameType gameType, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            gameType = GameType.WZ;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return gameTimeClient.process(bitmap, gameType, z);
    }

    @JvmOverloads
    public final String process(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return process$default(this, bitmap, null, false, 6, null);
    }

    public static /* synthetic */ String process$default(GameTimeClient gameTimeClient, byte[] bArr, int i, int i2, ImageFormat imageFormat, GameType gameType, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            imageFormat = ImageFormat.RGBA;
        }
        if ((i3 & 16) != 0) {
            gameType = GameType.WZ;
        }
        return gameTimeClient.process(bArr, i, i2, imageFormat, gameType);
    }

    @JvmOverloads
    public final String process(Bitmap bitmap, GameType gameType) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(gameType, "type");
        return process$default(this, bitmap, gameType, false, 4, null);
    }

    @JvmOverloads
    public final String process(byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        return process$default(this, bArr, i, i2, null, null, 24, null);
    }

    @JvmOverloads
    public final String process(byte[] bArr, int i, int i2, ImageFormat imageFormat) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Intrinsics.checkNotNullParameter(imageFormat, "format");
        return process$default(this, bArr, i, i2, imageFormat, null, 16, null);
    }

    @JvmOverloads
    public final String process(Bitmap bitmap, GameType gameType, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(gameType, "type");
        return (String) runAction(new AIConnector.Action<String>(this, gameType, z, bitmap) { // from class: com.oplus.aiunit.ocr.client.GameTimeClient$process$1
            public final /* synthetic */ boolean $autoCut;
            public final /* synthetic */ Bitmap $bitmap;
            public final /* synthetic */ GameType $type;
            public final /* synthetic */ GameTimeClient this$0;

            {
                this.this$0 = r1;
                this.$type = r2;
                this.$autoCut = r3;
                this.$bitmap = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            /* JADX WARNING: Removed duplicated region for block: B:11:0x0069  */
            /* JADX WARNING: Removed duplicated region for block: B:12:0x0079  */
            @Override // com.oplus.aiunit.core.AIConnector.Action
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public java.lang.String run() {
                /*
                    r8 = this;
                    com.oplus.aiunit.ocr.client.GameTimeClient r0 = r8.this$0
                    com.oplus.aiunit.core.base.FrameDetector r0 = com.oplus.aiunit.ocr.client.GameTimeClient.access$getDetector(r0)
                    com.oplus.aiunit.core.base.FrameInputSlot r0 = r0.createInputSlot()
                    java.lang.String r1 = "createInputSlot(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    com.oplus.aiunit.ocr.common.GameType r1 = r8.$type
                    java.lang.String r1 = r1.getAlias()
                    java.lang.String r2 = "gametype"
                    r0.setCustomParam(r2, r1)
                    com.oplus.aiunit.ocr.client.GameTimeClient r1 = r8.this$0
                    com.oplus.aiunit.core.base.FrameDetector r1 = com.oplus.aiunit.ocr.client.GameTimeClient.access$getDetector(r1)
                    com.oplus.aiunit.core.base.FrameOutputSlot r1 = r1.createOutputSlot()
                    java.lang.String r2 = "createOutputSlot(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    com.oplus.aiunit.ocr.slot.GameTimeOutputSlot r1 = (com.oplus.aiunit.ocr.slot.GameTimeOutputSlot) r1
                    boolean r2 = r8.$autoCut
                    if (r2 == 0) goto L_0x0066
                    android.graphics.Bitmap r2 = r8.$bitmap
                    int r2 = r2.getWidth()
                    int r2 = r2 / 2
                    com.oplus.aiunit.ocr.common.GameType r3 = r8.$type     // Catch: IllegalArgumentException -> 0x0066
                    com.oplus.aiunit.ocr.common.GameType r4 = com.oplus.aiunit.ocr.common.GameType.WZ     // Catch: IllegalArgumentException -> 0x0066
                    if (r3 != r4) goto L_0x004b
                    android.graphics.Bitmap r3 = r8.$bitmap     // Catch: IllegalArgumentException -> 0x0066
                    int r2 = r2 + -320
                    r4 = 640(0x280, float:8.97E-43)
                    r5 = 300(0x12c, float:4.2E-43)
                    r6 = 0
                    android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r3, r2, r6, r4, r5)     // Catch: IllegalArgumentException -> 0x0066
                    goto L_0x0067
                L_0x004b:
                    android.graphics.Bitmap r3 = r8.$bitmap     // Catch: IllegalArgumentException -> 0x0066
                    double r4 = (double) r2     // Catch: IllegalArgumentException -> 0x0066
                    r6 = 4601778099247172813(0x3fdccccccccccccd, double:0.45)
                    double r6 = r6 * r4
                    int r6 = (int) r6     // Catch: IllegalArgumentException -> 0x0066
                    int r2 = r2 - r6
                    r6 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
                    double r4 = r4 * r6
                    int r4 = (int) r4     // Catch: IllegalArgumentException -> 0x0066
                    r5 = 80
                    r6 = 280(0x118, float:3.92E-43)
                    android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r3, r2, r5, r4, r6)     // Catch: IllegalArgumentException -> 0x0066
                    goto L_0x0067
                L_0x0066:
                    r2 = 0
                L_0x0067:
                    if (r2 == 0) goto L_0x0079
                    r0.setTargetBitmap(r2)
                    com.oplus.aiunit.ocr.client.GameTimeClient r8 = r8.this$0
                    com.oplus.aiunit.core.base.FrameDetector r8 = com.oplus.aiunit.ocr.client.GameTimeClient.access$getDetector(r8)
                    r8.process(r0, r1)
                    r2.recycle()
                    goto L_0x0087
                L_0x0079:
                    android.graphics.Bitmap r2 = r8.$bitmap
                    r0.setTargetBitmap(r2)
                    com.oplus.aiunit.ocr.client.GameTimeClient r8 = r8.this$0
                    com.oplus.aiunit.core.base.FrameDetector r8 = com.oplus.aiunit.ocr.client.GameTimeClient.access$getDetector(r8)
                    r8.process(r0, r1)
                L_0x0087:
                    java.lang.String r8 = r1.getResult()
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.ocr.client.GameTimeClient$process$1.run():java.lang.String");
            }
        });
    }

    @JvmOverloads
    public final String process(byte[] bArr, int i, int i2, ImageFormat imageFormat, GameType gameType) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Intrinsics.checkNotNullParameter(imageFormat, "format");
        Intrinsics.checkNotNullParameter(gameType, "type");
        return (String) runAction(new AIConnector.Action<String>(this, gameType, bArr, i, i2, imageFormat) { // from class: com.oplus.aiunit.ocr.client.GameTimeClient$process$2
            public final /* synthetic */ byte[] $bytes;
            public final /* synthetic */ ImageFormat $format;
            public final /* synthetic */ int $height;
            public final /* synthetic */ GameType $type;
            public final /* synthetic */ int $width;
            public final /* synthetic */ GameTimeClient this$0;

            {
                this.this$0 = r1;
                this.$type = r2;
                this.$bytes = r3;
                this.$width = r4;
                this.$height = r5;
                this.$format = r6;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameInputSlot createInputSlot = GameTimeClient.access$getDetector(this.this$0).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                createInputSlot.setCustomParam("gametype", this.$type.getAlias());
                FrameOutputSlot createOutputSlot = GameTimeClient.access$getDetector(this.this$0).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                GameTimeOutputSlot gameTimeOutputSlot = (GameTimeOutputSlot) createOutputSlot;
                createInputSlot.setTargetData(this.$bytes, this.$width, this.$height, this.$format);
                GameTimeClient.access$getDetector(this.this$0).process(createInputSlot, gameTimeOutputSlot);
                return gameTimeOutputSlot.getResult();
            }
        });
    }
}
