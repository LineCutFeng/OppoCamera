package com.oplus.aiunit.eraser.client;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.InpaintClient;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.eraser.data.PreProcessResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.eraser.data.SegmentTags;
import com.oplus.aiunit.eraser.detector.InpaintDetector;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.bg8;
import com.oplus.aiunit.vision.d2b;
import com.oplus.aiunit.vision.d73;
import com.oplus.aiunit.vision.de3;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class InpaintClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1648a;
    public final Lazy b;
    public InternalPaintCallback c;
    public Handler d = new Handler(de3.a("inpaint-client").getLooper());

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes6.dex */
    public final class InternalPaintCallback implements PaintingCallback {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1649a;
        public PaintingCallback b;
        public PreProcessResult c;
        public int d;
        public ValueAnimator f;
        public volatile boolean e = true;
        public int g = 1;

        public InternalPaintCallback(Bitmap bitmap, PaintingCallback paintingCallback) {
            this.f1649a = bitmap;
            this.b = paintingCallback;
        }

        public static final void a(ValueAnimator valueAnimator, InternalPaintCallback internalPaintCallback) {
            Intrinsics.checkNotNullParameter(valueAnimator, "$this_apply");
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            internalPaintCallback.f = null;
        }

        public final void destroy() {
            AILog.d(InpaintClient.this.getTAG(), "InternalPaintCallback destroy()");
            this.f1649a = null;
            this.c = null;
            this.b = null;
            this.e = false;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                InpaintClient.this.d.post(new bg8(2, valueAnimator, this));
            }
        }

        public final PreProcessResult getPreData() {
            return this.c;
        }

        public final int getRunType() {
            return this.g;
        }

        public final ValueAnimator getThresholdAnimator() {
            return this.f;
        }

        public final int getTotalProgress() {
            return this.d;
        }

        public final boolean isRunning() {
            return this.e;
        }

        @Override // com.oplus.aiunit.eraser.client.PaintingCallback
        public void onComplete(int i, InpaintingResult inpaintingResult) {
            int i2;
            String tag;
            String str;
            Bitmap img;
            Bitmap bitmap;
            String str2;
            String tag2 = InpaintClient.this.getTAG();
            PaintingCallback paintingCallback = this.b;
            if (paintingCallback != null) {
                i2 = paintingCallback.hashCode();
            } else {
                i2 = 0;
            }
            AILog.d(tag2, "onComplete = " + i + " ,callback = " + i2);
            if (!this.e) {
                tag = InpaintClient.this.getTAG();
                str = "onComplete() start call back canceled by user.";
            } else {
                if (!(inpaintingResult == null || (img = inpaintingResult.getImg()) == null)) {
                    InpaintClient inpaintClient = InpaintClient.this;
                    PreProcessResult preProcessResult = this.c;
                    if (!(preProcessResult == null || this.g != 1 || preProcessResult.getCrop() == null || preProcessResult.getCoords() == null)) {
                        AILog.d(inpaintClient.getTAG(), "onComplete superResolution start");
                        Bitmap superResolution = InpaintClient.access$getImageSRClient(inpaintClient).superResolution(img, 0);
                        if (superResolution == null) {
                            bitmap = img;
                        } else {
                            bitmap = superResolution;
                        }
                        AILog.d(inpaintClient.getTAG(), "onComplete superResolution end");
                        if (!this.e) {
                            tag = inpaintClient.getTAG();
                            str = "onComplete() superResImg call back canceled by user.";
                        } else {
                            AILog.d(inpaintClient.getTAG(), "onComplete postProcess start");
                            ImageProcessClient a2 = inpaintClient.a();
                            Bitmap bitmap2 = this.f1649a;
                            Intrinsics.checkNotNull(bitmap2);
                            Bitmap mask512 = preProcessResult.getMask512();
                            Bitmap crop = preProcessResult.getCrop();
                            Intrinsics.checkNotNull(crop);
                            int[] coords = preProcessResult.getCoords();
                            Intrinsics.checkNotNull(coords);
                            Bitmap postProcess = a2.postProcess(bitmap2, mask512, crop, bitmap, coords);
                            String tag3 = inpaintClient.getTAG();
                            if (postProcess != null) {
                                str2 = InpaintClientKt.toSimpleString(postProcess);
                            } else {
                                str2 = null;
                            }
                            AILog.d(tag3, "processStage() 0 postProcess end. " + str2);
                            inpaintingResult.setImg(postProcess);
                            if (postProcess == null) {
                                inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
                                inpaintingResult.setMsg("post process result is null.");
                            }
                        }
                    }
                }
                if (!this.e) {
                    tag = InpaintClient.this.getTAG();
                    str = "onComplete() end call back canceled by user.";
                } else {
                    PaintingCallback paintingCallback2 = this.b;
                    if (paintingCallback2 != null) {
                        if (i == 1) {
                            destroy();
                            paintingCallback2.onProgress(100);
                        }
                        paintingCallback2.onComplete(i, inpaintingResult);
                        return;
                    }
                    return;
                }
            }
            AILog.d(tag, str);
        }

        @Override // com.oplus.aiunit.eraser.client.PaintingCallback
        public void onProgress(int i) {
            int i2;
            String tag = InpaintClient.this.getTAG();
            AILog.d(tag, "onProgress = " + i);
            PaintingCallback paintingCallback = this.b;
            if (paintingCallback != null && (i2 = this.d + i) <= 95) {
                this.d = i2;
                paintingCallback.onProgress(i2);
            }
        }

        public final void setPreData(PreProcessResult preProcessResult) {
            this.c = preProcessResult;
        }

        public final void setRunType(int i) {
            this.g = i;
        }

        public final void setRunning(boolean z) {
            this.e = z;
        }

        public final void setThresholdAnimator(ValueAnimator valueAnimator) {
            this.f = valueAnimator;
        }

        public final void setTotalProgress(int i) {
            this.d = i;
        }

        public final void startThresholdAnimation() {
            AILog.d(InpaintClient.this.getTAG(), "startThresholdAnimation()");
            InpaintClient.this.d.post(new d73(this, 2));
        }

        public static final void a(InternalPaintCallback internalPaintCallback) {
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            ValueAnimator valueAnimator = internalPaintCallback.f;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                valueAnimator.cancel();
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(internalPaintCallback.d, 95);
            ofInt.setDuration(8000L);
            ofInt.addUpdateListener(new d2b(internalPaintCallback));
            internalPaintCallback.f = ofInt;
            ofInt.start();
        }

        public static final void a(InternalPaintCallback internalPaintCallback, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(internalPaintCallback, "this$0");
            Intrinsics.checkNotNullParameter(valueAnimator, "it");
            PaintingCallback paintingCallback = internalPaintCallback.b;
            if (paintingCallback != null) {
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                paintingCallback.onProgress(((Integer) animatedValue).intValue());
            }
        }
    }

    @SourceDebugExtension({"SMAP\nInpaintClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InpaintClient.kt\ncom/oplus/aiunit/eraser/client/InpaintClient$PaintAction\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,528:1\n1855#2,2:529\n1855#2,2:531\n1855#2,2:533\n*S KotlinDebug\n*F\n+ 1 InpaintClient.kt\ncom/oplus/aiunit/eraser/client/InpaintClient$PaintAction\n*L\n456#1:529,2\n461#1:531,2\n465#1:533,2\n*E\n"})
    /* loaded from: classes6.dex */
    public final class PaintAction implements AIConnector.Action<InpaintingResult> {

        /* renamed from: a  reason: collision with root package name */
        public Bitmap f1650a;
        public Bitmap b;
        public Bitmap c;
        public SegmentData d;
        public int e;
        public Integer f;
        public InternalPaintCallback g;
        public boolean h;
        public final /* synthetic */ InpaintClient i;

        public PaintAction(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "mask");
            this.i = inpaintClient;
            this.f1650a = bitmap;
            this.b = bitmap2;
            this.c = bitmap3;
            this.d = segmentData;
            this.e = i;
            this.f = num;
            this.g = internalPaintCallback;
            this.h = z;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public InpaintingResult failure(ErrorCode errorCode, String str) {
            Intrinsics.checkNotNullParameter(errorCode, "code");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            InpaintingResult inpaintingResult = new InpaintingResult();
            inpaintingResult.setCode(errorCode.value());
            inpaintingResult.setMsg(str);
            inpaintingResult.setSpecificCode(0);
            InternalPaintCallback internalPaintCallback = this.g;
            if (internalPaintCallback != null) {
                internalPaintCallback.onComplete(1, inpaintingResult);
            }
            return inpaintingResult;
        }

        public final Bitmap getBitmap() {
            return this.f1650a;
        }

        public final InternalPaintCallback getCallback() {
            return this.g;
        }

        public final Bitmap getMask() {
            return this.b;
        }

        public final boolean getNeedDilate() {
            return this.h;
        }

        public final SegmentData getSegmentData() {
            return this.d;
        }

        public final Bitmap getSegmentMask() {
            return this.c;
        }

        public final Integer getTimeout() {
            return this.f;
        }

        public final int getType() {
            return this.e;
        }

        @Override // com.oplus.aiunit.core.AIConnector.Action
        public InpaintingResult run() {
            Bitmap bitmap;
            InternalPaintCallback internalPaintCallback;
            List<String> en;
            List<String> cn;
            InpaintingResult inpaintingResult;
            String str;
            FrameInputSlot createInputSlot = this.i.getDetector().createInputSlot();
            Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
            BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) createInputSlot;
            AILog.d(this.i.getTAG(), "PaintAction() start");
            if (bitmapInputSlot.setValue(this.f1650a, true, true) != 0) {
                inpaintingResult = new InpaintingResult();
                inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
                str = "PaintAction(),set bitmap failed.";
            } else {
                Bitmap bitmap2 = this.b;
                Boolean bool = Boolean.TRUE;
                if (bitmapInputSlot.setBitmap(bitmap2, "mask", bool) < 0) {
                    inpaintingResult = new InpaintingResult();
                    inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
                    str = "PaintAction(),set mask failed.";
                } else {
                    FrameOutputSlot createOutputSlot = this.i.getDetector().createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    bitmapInputSlot.setMessenger(new InpaintClient$PaintAction$run$3(this, this.i));
                    bitmapInputSlot.setProcessCallback(new InpaintClient$PaintAction$run$4(this.i, createOutputSlot, this));
                    JSONObject jSONObject = new JSONObject();
                    SegmentData segmentData = this.d;
                    boolean z = false;
                    IBitmap iBitmap = null;
                    if (segmentData != null) {
                        Bitmap bitmap3 = this.c;
                        if (bitmap3 != null) {
                            if (!(bitmapInputSlot.setBitmap(bitmap3, "seg_mask", bool) < 0)) {
                                bitmap3 = null;
                            }
                            if (bitmap3 != null) {
                                inpaintingResult = new InpaintingResult();
                                inpaintingResult.setCode(ErrorCode.kErrorProcessFail.value());
                                str = "PaintAction(),set segmentMask failed.";
                            }
                        }
                        JSONArray jSONArray = new JSONArray();
                        List<Integer> ids = segmentData.getIds();
                        if (ids != null) {
                            for (Number number : ids) {
                                jSONArray.put(number.intValue());
                            }
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        SegmentTags tags = segmentData.getTags();
                        if (!(tags == null || (cn = tags.getCn()) == null)) {
                            for (String str2 : cn) {
                                jSONArray2.put(str2);
                            }
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        SegmentTags tags2 = segmentData.getTags();
                        if (!(tags2 == null || (en = tags2.getEn()) == null)) {
                            for (String str3 : en) {
                                jSONArray3.put(str3);
                            }
                        }
                        jSONObject2.putOpt("cn", jSONArray2);
                        jSONObject2.putOpt("en", jSONArray3);
                        jSONObject.putOpt("ids", jSONArray);
                        jSONObject.putOpt(GalleryOpenProvider.COLUMN_TAGS, jSONObject2);
                    }
                    jSONObject.put("type", this.e);
                    Integer num = this.f;
                    if (num != null) {
                        jSONObject.put(RequestParamConstant.PARAM_KEY_TIME_OUT, num.intValue());
                    }
                    bitmapInputSlot.setJsonSource(jSONObject.toString());
                    bitmapInputSlot.setCustomParam("type", String.valueOf(this.e));
                    bitmapInputSlot.setCustomParam("input_source", "2");
                    bitmapInputSlot.setCustomParam("need_dilate", String.valueOf(this.h));
                    InternalPaintCallback internalPaintCallback2 = this.g;
                    if (internalPaintCallback2 != null && internalPaintCallback2.getRunType() == 0) {
                        z = true;
                    }
                    if (z && (internalPaintCallback = this.g) != null) {
                        internalPaintCallback.startThresholdAnimation();
                    }
                    ErrorCode process = this.i.getDetector().process(bitmapInputSlot, createOutputSlot);
                    FramePackage framePackage = createOutputSlot.getFramePackage();
                    ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                    if (paramPackage != null) {
                        iBitmap = (IBitmap) paramPackage.getParamCallback("result");
                    }
                    InpaintingResult.Companion companion = InpaintingResult.Companion;
                    int value = process.value();
                    String jsonResult = createOutputSlot.getJsonResult();
                    Intrinsics.checkNotNullExpressionValue(jsonResult, "getJsonResult(...)");
                    InpaintingResult fromJson = companion.fromJson(value, jsonResult);
                    InpaintClient inpaintClient = this.i;
                    if (iBitmap == null || (bitmap = iBitmap.getBitmap()) == null) {
                        bitmap = createOutputSlot.getBitmap("result");
                    }
                    fromJson.setImg(bitmap);
                    AILog.d(inpaintClient.getTAG(), "process result = " + fromJson);
                    InternalPaintCallback internalPaintCallback3 = this.g;
                    if (internalPaintCallback3 != null) {
                        internalPaintCallback3.onComplete(1, fromJson);
                    }
                    return fromJson;
                }
            }
            inpaintingResult.setMsg(str);
            return inpaintingResult;
        }

        public final void setBitmap(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.f1650a = bitmap;
        }

        public final void setCallback(InternalPaintCallback internalPaintCallback) {
            this.g = internalPaintCallback;
        }

        public final void setMask(Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(bitmap, "<set-?>");
            this.b = bitmap;
        }

        public final void setNeedDilate(boolean z) {
            this.h = z;
        }

        public final void setSegmentData(SegmentData segmentData) {
            this.d = segmentData;
        }

        public final void setSegmentMask(Bitmap bitmap) {
            this.c = bitmap;
        }

        public final void setTimeout(Integer num) {
            this.f = num;
        }

        public final void setType(int i) {
            this.e = i;
        }

        public /* synthetic */ PaintAction(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(inpaintClient, bitmap, bitmap2, bitmap3, (i2 & 8) != 0 ? null : segmentData, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? null : num, internalPaintCallback, (i2 & 128) != 0 ? true : z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public InpaintClient(Context context) {
        super(context, new InpaintDetector(context), "InpaintClient");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1648a = LazyKt.lazy(new Function0<ImageProcessClient>(context) { // from class: com.oplus.aiunit.eraser.client.InpaintClient$imageProcessClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f1653a;

            {
                this.f1653a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageProcessClient invoke() {
                return new ImageProcessClient(this.f1653a);
            }
        });
        this.b = LazyKt.lazy(new Function0<ImageInpaintingSRClient>(context) { // from class: com.oplus.aiunit.eraser.client.InpaintClient$imageSRClient$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f1654a;

            {
                this.f1654a = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageInpaintingSRClient invoke() {
                return new ImageInpaintingSRClient(this.f1654a);
            }
        });
    }

    public static final void access$dispatch(InpaintClient inpaintClient, PaintingCallback paintingCallback, FramePackage framePackage) {
        inpaintClient.getClass();
        int paramInt = framePackage.getParamInt("package:process_progress");
        if (paramInt < 0) {
            paramInt = 0;
        } else if (paramInt > 100) {
            paramInt = 100;
        }
        paintingCallback.onProgress(paramInt);
    }

    public static final ImageInpaintingSRClient access$getImageSRClient(InpaintClient inpaintClient) {
        return (ImageInpaintingSRClient) inpaintClient.b.getValue();
    }

    public static /* synthetic */ InpaintingResult process$default(InpaintClient inpaintClient, PreProcessResult preProcessResult, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z, int i2, Object obj) {
        int i3;
        Integer num2;
        boolean z2;
        if ((i2 & 4) != 0) {
            i3 = 1;
        } else {
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 32) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        return inpaintClient.process(preProcessResult, segmentData, i3, num2, internalPaintCallback, z2);
    }

    public static /* synthetic */ InpaintingResult processStage$default(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z, int i2, Object obj) {
        Bitmap bitmap5;
        Integer num2;
        boolean z2;
        if ((i2 & 64) != 0) {
            bitmap5 = null;
        } else {
            bitmap5 = bitmap4;
        }
        if ((i2 & 128) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 256) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        return inpaintClient.processStage(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap5, num2, z2);
    }

    public static /* synthetic */ void processStageAsync$default(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z, int i2, Object obj) {
        Bitmap bitmap5;
        Integer num2;
        boolean z2;
        if ((i2 & 64) != 0) {
            bitmap5 = null;
        } else {
            bitmap5 = bitmap4;
        }
        if ((i2 & 128) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i2 & 256) != 0) {
            z2 = true;
        } else {
            z2 = z;
        }
        inpaintClient.processStageAsync(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap5, num2, z2);
    }

    public final Bitmap a(int i, int i2) {
        String tag = getTAG();
        AILog.d(tag, "transformBlankBitmap() " + i + "," + i2);
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ALPHA_8);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(new byte[ByteBuffer.allocate(createBitmap.getByteCount()).array().length]));
        return createBitmap;
    }

    public final Bitmap expandBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled() || bitmap.getByteCount() <= 1) {
            return null;
        }
        return a().expandMask(bitmap);
    }

    public final String init() {
        return a().init();
    }

    public final InpaintingResult process(PreProcessResult preProcessResult, SegmentData segmentData, int i, Integer num, InternalPaintCallback internalPaintCallback, boolean z) {
        Intrinsics.checkNotNullParameter(preProcessResult, "preData");
        return (InpaintingResult) runAction(new PaintAction(this, preProcessResult.getImg512(), preProcessResult.getMask512(), preProcessResult.getSegMask512(), segmentData, i, num, internalPaintCallback, z));
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, null, null, false, 448, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, null, null, false, 448, null);
    }

    @Override // com.oplus.aiunit.core.AIConnector
    public void stop() {
        InternalPaintCallback internalPaintCallback = this.c;
        InpaintDetector inpaintDetector = null;
        if (internalPaintCallback != null) {
            internalPaintCallback.destroy();
            this.c = null;
        }
        this.d.removeCallbacksAndMessages(null);
        ((ImageInpaintingSRClient) this.b.getValue()).stop();
        a().stop();
        FrameDetector<BitmapInputSlot, FrameOutputSlot> detector = getDetector();
        if (detector instanceof InpaintDetector) {
            inpaintDetector = (InpaintDetector) detector;
        }
        if (inpaintDetector != null) {
            inpaintDetector.release();
        }
        super.stop();
    }

    public final ImageProcessClient a() {
        return (ImageProcessClient) this.f1648a.getValue();
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, null, false, ModuleType.TYPE_SYSTEM_SETTING, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, null, false, ModuleType.TYPE_SYSTEM_SETTING, null);
    }

    public static final void a(InpaintClient inpaintClient, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(inpaintClient, "this$0");
        Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "$mask");
        Intrinsics.checkNotNullParameter(paintingCallback, "$callback");
        inpaintClient.processStage(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, z);
    }

    @JvmOverloads
    public final InpaintingResult processStage(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        return processStage$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, false, 256, null);
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        processStageAsync$default(this, bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, false, 256, null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x00a6, code lost:
        if (r0.isRunning() == true) goto L_0x00aa;
     */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.eraser.data.InpaintingResult processStage(android.graphics.Bitmap r12, android.graphics.Bitmap r13, android.graphics.Bitmap r14, com.oplus.aiunit.eraser.data.SegmentData r15, int r16, com.oplus.aiunit.eraser.client.PaintingCallback r17, android.graphics.Bitmap r18, java.lang.Integer r19, boolean r20) {
        /*
        // Method dump skipped, instructions count: 352
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.client.InpaintClient.processStage(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Bitmap, com.oplus.aiunit.eraser.data.SegmentData, int, com.oplus.aiunit.eraser.client.PaintingCallback, android.graphics.Bitmap, java.lang.Integer, boolean):com.oplus.aiunit.eraser.data.InpaintingResult");
    }

    @JvmOverloads
    public final void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "mask");
        Intrinsics.checkNotNullParameter(paintingCallback, Constants.METHOD_CALLBACK);
        getDetector().getExecutor().execute(new Runnable(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, num, z) { // from class: com.oplus.aiunit.vision.b2b
            public final /* synthetic */ Bitmap b;
            public final /* synthetic */ Bitmap c;
            public final /* synthetic */ Bitmap d;
            public final /* synthetic */ SegmentData e;
            public final /* synthetic */ int f;
            public final /* synthetic */ PaintingCallback g;
            public final /* synthetic */ Bitmap h;
            public final /* synthetic */ Integer i;
            public final /* synthetic */ boolean j;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
                this.h = r8;
                this.i = r9;
                this.j = r10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                InpaintClient.a(InpaintClient.this, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
            }
        });
    }
}
