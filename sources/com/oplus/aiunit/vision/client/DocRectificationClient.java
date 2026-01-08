package com.oplus.aiunit.vision.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.BitmapInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.protocol.common.ImageFormat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.detector.doc.DocRectificationDetector;
import com.oplus.aiunit.vision.it1;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DocRectificationClient.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J0\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000eJ \u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\u001e¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/client/DocRectificationClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/core/base/BitmapInputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "docDetect", "Landroid/graphics/Bitmap;", "bitmap", "orientation", "Lcom/oplus/aiunit/vision/client/Rotate;", "docDetect$aiunit_sdk_vision_release", "docDetectByte", "", "yuvData", "", "width", "", "height", "docDetectByteWithTrack", "blur", "", "steady", "docDetectPoint", "docRectify", "docRectifyByPoint", "points", "docRectifyByte", "edgeDetect", "(Landroid/graphics/Bitmap;)Ljava/lang/Boolean;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DocRectificationClient extends AIConnector<BitmapInputSlot, FrameOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: DocRectificationClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/DocRectificationClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DocRectificationClient(Context context) {
        super(context, new DocRectificationDetector(context), "DocRectificationClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Bitmap docDetect$aiunit_sdk_vision_release(Bitmap bitmap, Rotate rotate) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rotate, "orientation");
        if (bitmap.isRecycled()) {
            AILog.e(getTAG(), "docDetect() bitmap is recycled.");
            return null;
        }
        String tag = getTAG();
        AILog.d(tag, "docDetect() bitmap = " + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER + bitmap.getConfig().name());
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, rotate, bitmap) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docDetect$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ DocRectificationClient f2842a;
            public final /* synthetic */ Rotate b;
            public final /* synthetic */ Bitmap c;

            {
                this.f2842a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                Bitmap.Config config;
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2842a).createInputSlot();
                Rotate rotate2 = this.b;
                Bitmap bitmap2 = this.c;
                bitmapInputSlot.setCustomParam("method_id", "doc_detect");
                bitmapInputSlot.setCustomParam("orientation", String.valueOf(rotate2.getValue()));
                bitmapInputSlot.setValue(bitmap2, false);
                FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2842a).createOutputSlot();
                DocRectificationClient.access$getDetector(this.f2842a).process(bitmapInputSlot, createOutputSlot);
                FramePackage framePackage = createOutputSlot.getFramePackage();
                String str = null;
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                String access$getTAG = DocRectificationClient.access$getTAG(this.f2842a);
                StringBuilder sb = new StringBuilder("docDetect() result = ");
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                if (!(bitmap3 == null || (config = bitmap3.getConfig()) == null)) {
                    str = config.name();
                }
                sb.append(str);
                AILog.d(access$getTAG, sb.toString());
                return bitmap3;
            }
        });
    }

    public final synchronized int[] docDetectByte(byte[] bArr, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(bArr, "yuvData");
        AILog.d(getTAG(), "docDetectByte() bitmap = " + bArr.length + FileHighlighter.PARAMS_DIVIDER + i + FileHighlighter.PARAMS_DIVIDER + i2);
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i >= 1 && i2 >= 1) {
            return (int[]) runAction(new AIConnector.Action<int[]>(this, i, i2, bArr) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docDetectByte$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ DocRectificationClient f2843a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ byte[] d;

                {
                    this.f2843a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public int[] failure(ErrorCode errorCode, String str) {
                    return (int[]) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public int[] run() {
                    int[] iArr;
                    JSONArray optJSONArray;
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2843a).createInputSlot();
                    int i3 = this.b;
                    int i4 = this.c;
                    byte[] bArr2 = this.d;
                    bitmapInputSlot.setCustomParam("method_id", "doc_detect_byte");
                    bitmapInputSlot.setCustomParam("doc_width", String.valueOf(i3));
                    bitmapInputSlot.setCustomParam("doc_height", String.valueOf(i4));
                    bitmapInputSlot.setTargetData(bArr2, i3, i4, ImageFormat.YUV_NV21);
                    try {
                        FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2843a).createOutputSlot();
                        DocRectificationClient.access$getDetector(this.f2843a).process(bitmapInputSlot, createOutputSlot);
                        optJSONArray = new JSONObject(createOutputSlot.getJsonResult()).optJSONArray("ret_array");
                    } catch (Exception e) {
                        it1.b(e, new StringBuilder("docDetectByte err. "), DocRectificationClient.access$getTAG(this.f2843a));
                    }
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        iArr = new int[length];
                        for (int i5 = 0; i5 < length; i5++) {
                            Object obj = optJSONArray.get(i5);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i5] = ((Integer) obj).intValue();
                        }
                        String access$getTAG = DocRectificationClient.access$getTAG(this.f2843a);
                        StringBuilder sb = new StringBuilder("docDetectByte() result = ");
                        String arrays = Arrays.toString(iArr);
                        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                        sb.append(arrays);
                        AILog.d(access$getTAG, sb.toString());
                        return iArr;
                    }
                    iArr = null;
                    String access$getTAG = DocRectificationClient.access$getTAG(this.f2843a);
                    StringBuilder sb = new StringBuilder("docDetectByte() result = ");
                    String arrays = Arrays.toString(iArr);
                    Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                    sb.append(arrays);
                    AILog.d(access$getTAG, sb.toString());
                    return iArr;
                }
            });
        }
        AILog.e(getTAG(), "docDetectByte() params is invalid.");
        return null;
    }

    public final synchronized int[] docDetectByteWithTrack(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(bArr, "yuvData");
        AILog.d(getTAG(), "docDetectByteWithTrack() bitmap = " + bArr.length + FileHighlighter.PARAMS_DIVIDER + i + FileHighlighter.PARAMS_DIVIDER + i2);
        if (bArr.length == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && i >= 1 && i2 >= 1) {
            return (int[]) runAction(new AIConnector.Action<int[]>(this, z, z2, i, i2, bArr) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docDetectByteWithTrack$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ DocRectificationClient f2844a;
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;
                public final /* synthetic */ byte[] f;

                {
                    this.f2844a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public int[] failure(ErrorCode errorCode, String str) {
                    return (int[]) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public int[] run() {
                    int[] iArr;
                    JSONArray optJSONArray;
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2844a).createInputSlot();
                    boolean z4 = this.b;
                    boolean z5 = this.c;
                    int i3 = this.d;
                    int i4 = this.e;
                    byte[] bArr2 = this.f;
                    bitmapInputSlot.setCustomParam("method_id", "doc_detect_byte_with_track");
                    bitmapInputSlot.setCustomParam("blur", String.valueOf(z4));
                    bitmapInputSlot.setCustomParam("steady", String.valueOf(z5));
                    bitmapInputSlot.setCustomParam("doc_width", String.valueOf(i3));
                    bitmapInputSlot.setCustomParam("doc_height", String.valueOf(i4));
                    bitmapInputSlot.setTargetData(bArr2, i3, i4, ImageFormat.YUV_NV21);
                    try {
                        FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2844a).createOutputSlot();
                        DocRectificationClient.access$getDetector(this.f2844a).process(bitmapInputSlot, createOutputSlot);
                        optJSONArray = new JSONObject(createOutputSlot.getJsonResult()).optJSONArray("ret_array");
                    } catch (Exception e) {
                        it1.b(e, new StringBuilder("docDetectByteWithTrack err. "), DocRectificationClient.access$getTAG(this.f2844a));
                    }
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        iArr = new int[length];
                        for (int i5 = 0; i5 < length; i5++) {
                            Object obj = optJSONArray.get(i5);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                            iArr[i5] = ((Integer) obj).intValue();
                        }
                        String access$getTAG = DocRectificationClient.access$getTAG(this.f2844a);
                        StringBuilder sb = new StringBuilder("docDetectByteWithTrack() result = ");
                        String arrays = Arrays.toString(iArr);
                        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                        sb.append(arrays);
                        AILog.d(access$getTAG, sb.toString());
                        return iArr;
                    }
                    iArr = null;
                    String access$getTAG = DocRectificationClient.access$getTAG(this.f2844a);
                    StringBuilder sb = new StringBuilder("docDetectByteWithTrack() result = ");
                    String arrays = Arrays.toString(iArr);
                    Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                    sb.append(arrays);
                    AILog.d(access$getTAG, sb.toString());
                    return iArr;
                }
            });
        }
        AILog.e(getTAG(), "docDetectByteWithTrack() params is invalid.");
        return null;
    }

    public final int[] docDetectPoint(Bitmap bitmap, Rotate rotate) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rotate, "orientation");
        if (bitmap.isRecycled()) {
            AILog.e(getTAG(), "docDetectPoint() bitmap is recycled.");
            return null;
        }
        String tag = getTAG();
        AILog.d(tag, "docDetectPoint() bitmap = " + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER + bitmap.getConfig().name());
        return (int[]) runAction(new AIConnector.Action<int[]>(this, rotate, bitmap) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docDetectPoint$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ DocRectificationClient f2845a;
            public final /* synthetic */ Rotate b;
            public final /* synthetic */ Bitmap c;

            {
                this.f2845a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public int[] failure(ErrorCode errorCode, String str) {
                return (int[]) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public int[] run() {
                int[] iArr;
                JSONArray optJSONArray;
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2845a).createInputSlot();
                Rotate rotate2 = this.b;
                Bitmap bitmap2 = this.c;
                bitmapInputSlot.setCustomParam("method_id", "doc_detect_point");
                bitmapInputSlot.setCustomParam("orientation", String.valueOf(rotate2.getValue()));
                bitmapInputSlot.setValue(bitmap2, false);
                try {
                    FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2845a).createOutputSlot();
                    DocRectificationClient.access$getDetector(this.f2845a).process(bitmapInputSlot, createOutputSlot);
                    optJSONArray = new JSONObject(createOutputSlot.getJsonResult()).optJSONArray("ret_array");
                } catch (Exception e) {
                    it1.b(e, new StringBuilder("docDetectPoint err. "), DocRectificationClient.access$getTAG(this.f2845a));
                }
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    iArr = new int[length];
                    for (int i = 0; i < length; i++) {
                        Object obj = optJSONArray.get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                        iArr[i] = ((Integer) obj).intValue();
                    }
                    String access$getTAG = DocRectificationClient.access$getTAG(this.f2845a);
                    StringBuilder sb = new StringBuilder("docDetectPoint() result = ");
                    String arrays = Arrays.toString(iArr);
                    Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                    sb.append(arrays);
                    AILog.d(access$getTAG, sb.toString());
                    return iArr;
                }
                iArr = null;
                String access$getTAG = DocRectificationClient.access$getTAG(this.f2845a);
                StringBuilder sb = new StringBuilder("docDetectPoint() result = ");
                String arrays = Arrays.toString(iArr);
                Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                sb.append(arrays);
                AILog.d(access$getTAG, sb.toString());
                return iArr;
            }
        });
    }

    public final Bitmap docRectify(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            AILog.e(getTAG(), "docRectify() bitmap is recycled.");
            return null;
        }
        String tag = getTAG();
        AILog.d(tag, "docRectify() bitmap = " + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER + bitmap.getConfig().name());
        return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docRectify$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ DocRectificationClient f2846a;
            public final /* synthetic */ Bitmap b;

            {
                this.f2846a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap failure(ErrorCode errorCode, String str) {
                return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Bitmap run() {
                Bitmap.Config config;
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2846a).createInputSlot();
                Bitmap bitmap2 = this.b;
                bitmapInputSlot.setCustomParam("method_id", "doc_rectify");
                bitmapInputSlot.setValue(bitmap2, false);
                FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2846a).createOutputSlot();
                DocRectificationClient.access$getDetector(this.f2846a).process(bitmapInputSlot, createOutputSlot);
                FramePackage framePackage = createOutputSlot.getFramePackage();
                String str = null;
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                String access$getTAG = DocRectificationClient.access$getTAG(this.f2846a);
                StringBuilder sb = new StringBuilder("docRectify() result = ");
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                sb.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                if (!(bitmap3 == null || (config = bitmap3.getConfig()) == null)) {
                    str = config.name();
                }
                sb.append(str);
                AILog.d(access$getTAG, sb.toString());
                return bitmap3;
            }
        });
    }

    public final Bitmap docRectifyByPoint(Bitmap bitmap, int[] iArr) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(iArr, "points");
        if (bitmap.isRecycled()) {
            AILog.e(getTAG(), "docRectifyByPoint() bitmap is recycled.");
            return null;
        }
        String tag = getTAG();
        AILog.d(tag, "docRectifyByPoint() bitmap = " + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER + bitmap.getConfig().name());
        String tag2 = getTAG();
        StringBuilder sb = new StringBuilder("docRectifyByPoint() points = ");
        String arrays = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        AILog.d(tag2, sb.toString());
        if (iArr.length >= 8) {
            return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, bitmap, iArr) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docRectifyByPoint$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ DocRectificationClient f2847a;
                public final /* synthetic */ Bitmap b;
                public final /* synthetic */ int[] c;

                {
                    this.f2847a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap failure(ErrorCode errorCode, String str) {
                    return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap run() {
                    Bitmap.Config config;
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2847a).createInputSlot();
                    FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2847a).createOutputSlot();
                    Bitmap bitmap2 = this.b;
                    int[] iArr2 = this.c;
                    DocRectificationClient docRectificationClient = this.f2847a;
                    bitmapInputSlot.setCustomParam("method_id", "doc_rectify_by_point");
                    bitmapInputSlot.setValue(bitmap2, false);
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    for (int i : iArr2) {
                        jSONArray.put(i);
                    }
                    jSONObject.put("point_array", jSONArray);
                    bitmapInputSlot.setJsonSource(jSONObject.toString());
                    AILog.d(DocRectificationClient.access$getTAG(docRectificationClient), "docRectifyByPoint() points = " + jSONArray);
                    DocRectificationClient.access$getDetector(this.f2847a).process(bitmapInputSlot, createOutputSlot);
                    FramePackage framePackage = createOutputSlot.getFramePackage();
                    String str = null;
                    ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                    IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                    Bitmap bitmap3 = iBitmap != null ? iBitmap.getBitmap() : null;
                    String access$getTAG = DocRectificationClient.access$getTAG(this.f2847a);
                    StringBuilder sb2 = new StringBuilder("docRectifyByPoint() result = ");
                    sb2.append(bitmap3 != null ? Integer.valueOf(bitmap3.getWidth()) : null);
                    sb2.append(FileHighlighter.PARAMS_DIVIDER);
                    sb2.append(bitmap3 != null ? Integer.valueOf(bitmap3.getHeight()) : null);
                    sb2.append(FileHighlighter.PARAMS_DIVIDER);
                    if (!(bitmap3 == null || (config = bitmap3.getConfig()) == null)) {
                        str = config.name();
                    }
                    sb2.append(str);
                    AILog.d(access$getTAG, sb2.toString());
                    return bitmap3;
                }
            });
        }
        AILog.e(getTAG(), "docRectifyByPoint() points array length less than 8.");
        return null;
    }

    public final synchronized Bitmap docRectifyByte(byte[] bArr, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(bArr, "yuvData");
        AILog.d(getTAG(), "docRectifyByte() byteArray = " + bArr.length + FileHighlighter.PARAMS_DIVIDER + i + FileHighlighter.PARAMS_DIVIDER + i2);
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i >= 1 && i2 >= 1) {
            return (Bitmap) runAction(new AIConnector.Action<Bitmap>(this, i, i2, bArr) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$docRectifyByte$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ DocRectificationClient f2848a;
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;
                public final /* synthetic */ byte[] d;

                {
                    this.f2848a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap failure(ErrorCode errorCode, String str) {
                    return (Bitmap) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                @Override // com.oplus.aiunit.core.AIConnector.Action
                public Bitmap run() {
                    Bitmap.Config config;
                    BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2848a).createInputSlot();
                    int i3 = this.b;
                    int i4 = this.c;
                    byte[] bArr2 = this.d;
                    bitmapInputSlot.setCustomParam("method_id", "doc_rectify_byte");
                    bitmapInputSlot.setCustomParam("doc_width", String.valueOf(i3));
                    bitmapInputSlot.setCustomParam("doc_height", String.valueOf(i4));
                    bitmapInputSlot.setTargetData(bArr2, i3, i4, ImageFormat.YUV_NV21);
                    FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2848a).createOutputSlot();
                    DocRectificationClient.access$getDetector(this.f2848a).process(bitmapInputSlot, createOutputSlot);
                    FramePackage framePackage = createOutputSlot.getFramePackage();
                    String str = null;
                    ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                    IBitmap iBitmap = paramPackage != null ? (IBitmap) paramPackage.getParamCallback("result") : null;
                    Bitmap bitmap = iBitmap != null ? iBitmap.getBitmap() : null;
                    String access$getTAG = DocRectificationClient.access$getTAG(this.f2848a);
                    StringBuilder sb = new StringBuilder("docRectifyByte() result = ");
                    sb.append(bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    sb.append(bitmap != null ? Integer.valueOf(bitmap.getHeight()) : null);
                    sb.append(FileHighlighter.PARAMS_DIVIDER);
                    if (!(bitmap == null || (config = bitmap.getConfig()) == null)) {
                        str = config.name();
                    }
                    sb.append(str);
                    AILog.d(access$getTAG, sb.toString());
                    return bitmap;
                }
            });
        }
        AILog.e(getTAG(), "docRectifyByte() params is invalid.");
        return null;
    }

    public final Boolean edgeDetect(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            AILog.e(getTAG(), "edgeDetect() bitmap is recycled.");
            return null;
        }
        String tag = getTAG();
        AILog.d(tag, "edgeDetect() bitmap = " + bitmap.getWidth() + FileHighlighter.PARAMS_DIVIDER + bitmap.getHeight() + FileHighlighter.PARAMS_DIVIDER + bitmap.getConfig().name());
        return (Boolean) runAction(new AIConnector.Action<Boolean>(this, bitmap) { // from class: com.oplus.aiunit.vision.client.DocRectificationClient$edgeDetect$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ DocRectificationClient f2849a;
            public final /* synthetic */ Bitmap b;

            {
                this.f2849a = r1;
                this.b = r2;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Boolean failure(ErrorCode errorCode, String str) {
                return (Boolean) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public Boolean run() {
                BitmapInputSlot bitmapInputSlot = (BitmapInputSlot) DocRectificationClient.access$getDetector(this.f2849a).createInputSlot();
                Bitmap bitmap2 = this.b;
                bitmapInputSlot.setCustomParam("method_id", "edge_detect");
                bitmapInputSlot.setValue(bitmap2, false);
                FrameOutputSlot createOutputSlot = DocRectificationClient.access$getDetector(this.f2849a).createOutputSlot();
                DocRectificationClient.access$getDetector(this.f2849a).process(bitmapInputSlot, createOutputSlot);
                FramePackage framePackage = createOutputSlot.getFramePackage();
                Boolean bool = null;
                ParamPackage paramPackage = framePackage != null ? framePackage.getParamPackage() : null;
                if (paramPackage != null) {
                    bool = Boolean.valueOf(paramPackage.getParamBoolean("is_edge"));
                }
                String access$getTAG = DocRectificationClient.access$getTAG(this.f2849a);
                AILog.d(access$getTAG, "edgeDetect() isEdge = " + bool);
                return bool;
            }
        });
    }
}
