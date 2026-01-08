package com.oplus.aiunit.eraser.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.meicam.sdk.NvsCaptureSceneInfo;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.detector.ImageProcessDetector;
import com.oplus.aiunit.eraser.slot.ImageProcessOutputSlot;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ImageProcessClient extends AIConnector<FrameInputSlot, ImageProcessOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageProcessClient(Context context) {
        super(context, new ImageProcessDetector(context), "ImageProcessClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final synchronized Bitmap expandMask(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "maskImg");
        if (!bitmap.isRecycled() && bitmap.getByteCount() != 0) {
            return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap) { // from class: com.oplus.aiunit.eraser.client.ImageProcessClient$expandMask$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ ImageProcessClient f1642a;
                public final /* synthetic */ Bitmap b;

                {
                    this.f1642a = r1;
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap failure(ErrorCode errorCode, String str) {
                    return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap run() {
                    FrameInputSlot createInputSlot = ImageProcessClient.access$getDetector(this.f1642a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    if (createInputSlot.setTargetBitmap(this.b, "mask_img", Boolean.TRUE) != 0) {
                        return null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("method_id", 3);
                    createInputSlot.setJsonSource(jSONObject.toString());
                    FrameOutputSlot createOutputSlot = ImageProcessClient.access$getDetector(this.f1642a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    ImageProcessOutputSlot imageProcessOutputSlot = (ImageProcessOutputSlot) createOutputSlot;
                    ImageProcessClient.access$getDetector(this.f1642a).process(createInputSlot, imageProcessOutputSlot);
                    return imageProcessOutputSlot.getExpandMaskResult();
                }
            });
        }
        AILog.d(getTAG(), "expandMask() param is invalid.");
        return null;
    }

    public final String init() {
        return (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.eraser.client.ImageProcessClient$init$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageProcessClient f1643a;

            {
                this.f1643a = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameInputSlot createInputSlot = ImageProcessClient.access$getDetector(this.f1643a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("method_id", 0);
                createInputSlot.setJsonSource(jSONObject.toString());
                FrameOutputSlot createOutputSlot = ImageProcessClient.access$getDetector(this.f1643a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                ImageProcessOutputSlot imageProcessOutputSlot = (ImageProcessOutputSlot) createOutputSlot;
                ImageProcessClient.access$getDetector(this.f1643a).process(createInputSlot, imageProcessOutputSlot);
                String jsonResult = imageProcessOutputSlot.getJsonResult();
                Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
                return jsonResult;
            }
        });
    }

    public final synchronized Bitmap postProcess(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, int[] iArr) {
        boolean z;
        Intrinsics.checkNotNullParameter(bitmap, "orgImg");
        Intrinsics.checkNotNullParameter(bitmap2, "maskBitmap");
        Intrinsics.checkNotNullParameter(bitmap3, "cropBitmap");
        Intrinsics.checkNotNullParameter(bitmap4, "inpaintImg");
        Intrinsics.checkNotNullParameter(iArr, "coords");
        if (!bitmap.isRecycled() && !bitmap2.isRecycled() && !bitmap3.isRecycled() && !bitmap4.isRecycled()) {
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, bitmap2, bitmap3, bitmap4, iArr) { // from class: com.oplus.aiunit.eraser.client.ImageProcessClient$postProcess$1

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ ImageProcessClient f1644a;
                    public final /* synthetic */ Bitmap b;
                    public final /* synthetic */ Bitmap c;
                    public final /* synthetic */ Bitmap d;
                    public final /* synthetic */ Bitmap e;
                    public final /* synthetic */ int[] f;

                    {
                        this.f1644a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                        this.f = r6;
                    }

                    @Override // com.oplus.aiunit.core.AIConnector.Action
                    public Bitmap failure(ErrorCode errorCode, String str) {
                        return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                    }

                    @Override // com.oplus.aiunit.core.AIConnector.Action
                    public Bitmap run() {
                        String access$getTAG;
                        String str;
                        FrameInputSlot createInputSlot = ImageProcessClient.access$getDetector(this.f1644a).createInputSlot();
                        Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                        Bitmap bitmap5 = this.b;
                        Boolean bool = Boolean.TRUE;
                        if (createInputSlot.setTargetBitmap(bitmap5, "org_img", bool) != 0) {
                            access$getTAG = ImageProcessClient.access$getTAG(this.f1644a);
                            str = "postProcess() set orgImg failed.";
                        } else if (createInputSlot.setBitmap(this.c, "mask", bool) < 0) {
                            access$getTAG = ImageProcessClient.access$getTAG(this.f1644a);
                            str = "postProcess() set mask failed.";
                        } else if (createInputSlot.setBitmap(this.d, NvsCaptureSceneInfo.CAPTURESCENE_INFO_IMAGE_FILLMODE_CROP, bool) < 0) {
                            access$getTAG = ImageProcessClient.access$getTAG(this.f1644a);
                            str = "postProcess() set cropBitmap failed.";
                        } else if (createInputSlot.setBitmap(this.e, "inpaint_img", bool) < 0) {
                            access$getTAG = ImageProcessClient.access$getTAG(this.f1644a);
                            str = "postProcess() set inpaintImg failed.";
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("method_id", 2);
                            JSONArray jSONArray = new JSONArray();
                            for (int i : this.f) {
                                jSONArray.put(i);
                            }
                            jSONObject.put("coords", jSONArray);
                            createInputSlot.setJsonSource(jSONObject.toString());
                            FrameOutputSlot createOutputSlot = ImageProcessClient.access$getDetector(this.f1644a).createOutputSlot();
                            Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                            ImageProcessOutputSlot imageProcessOutputSlot = (ImageProcessOutputSlot) createOutputSlot;
                            ImageProcessClient.access$getDetector(this.f1644a).process(createInputSlot, imageProcessOutputSlot);
                            return imageProcessOutputSlot.getPostResult();
                        }
                        AILog.d(access$getTAG, str);
                        return null;
                    }
                });
            }
        }
        AILog.d(getTAG(), "postProcess() param is invalid.");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0030 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0016, B:7:0x001c, B:10:0x0024, B:16:0x0030, B:19:0x0044), top: B:24:0x0001 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized com.oplus.aiunit.eraser.data.PreProcessResult preProcess(android.graphics.Bitmap r10, android.graphics.Bitmap r11, android.graphics.Bitmap r12, android.graphics.Bitmap r13, boolean r14) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "orgImgBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)     // Catch: all -> 0x0050
            java.lang.String r0 = "maskBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)     // Catch: all -> 0x0050
            java.lang.String r0 = "personMaskBitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)     // Catch: all -> 0x0050
            boolean r0 = r10.isRecycled()     // Catch: all -> 0x0050
            if (r0 != 0) goto L_0x0044
            boolean r0 = r11.isRecycled()     // Catch: all -> 0x0050
            if (r0 != 0) goto L_0x0044
            boolean r0 = r12.isRecycled()     // Catch: all -> 0x0050
            if (r0 != 0) goto L_0x0044
            if (r13 == 0) goto L_0x002c
            boolean r0 = r13.isRecycled()     // Catch: all -> 0x0050
            r1 = 1
            if (r0 != r1) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r1 = 0
        L_0x002d:
            if (r1 == 0) goto L_0x0030
            goto L_0x0044
        L_0x0030:
            com.oplus.aiunit.eraser.client.ImageProcessClient$preProcess$1 r0 = new com.oplus.aiunit.eraser.client.ImageProcessClient$preProcess$1     // Catch: all -> 0x0050
            r2 = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: all -> 0x0050
            java.lang.Object r10 = r9.runAction(r0)     // Catch: all -> 0x0050
            com.oplus.aiunit.eraser.data.PreProcessResult r10 = (com.oplus.aiunit.eraser.data.PreProcessResult) r10     // Catch: all -> 0x0050
            monitor-exit(r9)
            return r10
        L_0x0044:
            java.lang.String r10 = r9.getTAG()     // Catch: all -> 0x0050
            java.lang.String r11 = "preProcess() param is invalid."
            com.oplus.aiunit.core.utils.AILog.d(r10, r11)     // Catch: all -> 0x0050
            monitor-exit(r9)
            r9 = 0
            return r9
        L_0x0050:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.client.ImageProcessClient.preProcess(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, boolean):com.oplus.aiunit.eraser.data.PreProcessResult");
    }
}
