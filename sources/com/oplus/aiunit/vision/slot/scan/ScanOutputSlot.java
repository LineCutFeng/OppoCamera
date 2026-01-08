package com.oplus.aiunit.vision.slot.scan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.result.scan.BarcodeFormat;
import com.oplus.aiunit.vision.result.scan.ByteArrayEntity;
import com.oplus.aiunit.vision.result.scan.DetectData;
import com.oplus.aiunit.vision.result.scan.QBarScanResult;
import com.oplus.aiunit.vision.result.scan.ScanResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ScanOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "temp", "Lcom/oplus/aiunit/vision/result/scan/ScanResult;", "getResult", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ScanOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public ScanResult f9983a;

    /* compiled from: ScanOutputSlot.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/slot/scan/ScanOutputSlot$Companion;", "", "()V", "PARAM_KEY_DECODE_BITMAP_PREFIX", "", "PARAM_KEY_DETECT_BITMAP_PREFIX", "TAG", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ScanOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final ScanResult getResult() {
        boolean z;
        String str;
        JSONObject jSONObject;
        String str2;
        int i;
        JSONArray jSONArray;
        String str3;
        BarcodeFormat barcodeFormat;
        IBitmap iBitmap;
        byte[] bArr;
        Bitmap bitmap;
        ParamPackage paramPackage;
        String str4;
        int i2;
        JSONArray jSONArray2;
        JSONObject jSONObject2;
        String str5;
        IBitmap iBitmap2;
        byte[] bArr2;
        Bitmap bitmap2;
        ParamPackage paramPackage2;
        String str6 = "optString(...)";
        ScanResult scanResult = this.f9983a;
        if (scanResult != null) {
            return scanResult;
        }
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject3 = new JSONObject(jsonResult);
            ScanResult scanResult2 = new ScanResult();
            JSONArray optJSONArray = jSONObject3.optJSONArray("detectResult");
            String str7 = "rect_right";
            if (optJSONArray != null) {
                ArrayList<DetectData> arrayList = new ArrayList<>();
                int length = optJSONArray.length();
                int i3 = 0;
                while (i3 < length) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                    if (optJSONObject != null) {
                        int optInt = optJSONObject.optInt("mIndex");
                        str5 = str6;
                        jSONObject2 = jSONObject3;
                        jSONArray2 = optJSONArray;
                        i2 = length;
                        str4 = str7;
                        DetectData detectData = new DetectData(null, null, new Rect(optJSONObject.optInt("rect_left"), optJSONObject.optInt("rect_top"), optJSONObject.optInt(str7), optJSONObject.optInt("rect_bottom")), optJSONObject.optInt("codeFormat"), (float) optJSONObject.optDouble("score", 0.0d), (float) optJSONObject.optDouble("blurScore", 0.0d));
                        FramePackage framePackage = getFramePackage();
                        if (framePackage == null || (paramPackage2 = framePackage.getParamPackage()) == null) {
                            iBitmap2 = null;
                        } else {
                            iBitmap2 = (IBitmap) paramPackage2.getParamCallback("custom::scan_detect_bitmap_" + optInt);
                        }
                        if (!(iBitmap2 == null || (bitmap2 = iBitmap2.getBitmap()) == null)) {
                            Intrinsics.checkNotNull(bitmap2);
                            detectData.setOriginBitmap(bitmap2);
                        }
                        FramePackage framePackage2 = getFramePackage();
                        if (framePackage2 != null) {
                            bArr2 = framePackage2.removeShareMemory("custom::scan_detect_bitmap_" + optInt);
                        } else {
                            bArr2 = null;
                        }
                        if (bArr2 != null) {
                            detectData.setByteEntity(new ByteArrayEntity(bArr2, optJSONObject.optInt("detect_byte_entity_width"), optJSONObject.optInt("detect_byte_entity_height")));
                        }
                        arrayList.add(detectData);
                    } else {
                        str5 = str6;
                        jSONObject2 = jSONObject3;
                        jSONArray2 = optJSONArray;
                        str4 = str7;
                        i2 = length;
                    }
                    i3++;
                    str6 = str5;
                    jSONObject3 = jSONObject2;
                    optJSONArray = jSONArray2;
                    length = i2;
                    str7 = str4;
                }
                str2 = str6;
                jSONObject = jSONObject3;
                str = str7;
                scanResult2.setDetectResult(arrayList);
            } else {
                str2 = str6;
                jSONObject = jSONObject3;
                str = str7;
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("decodeResult");
            if (optJSONArray2 != null) {
                ArrayList<QBarScanResult> arrayList2 = new ArrayList<>();
                int length2 = optJSONArray2.length();
                int i4 = 0;
                while (i4 < length2) {
                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i4);
                    if (optJSONObject2 != null) {
                        int optInt2 = optJSONObject2.optInt("mIndex");
                        QBarScanResult qBarScanResult = new QBarScanResult();
                        String optString = optJSONObject2.optString("mShowResult");
                        str3 = str2;
                        Intrinsics.checkNotNullExpressionValue(optString, str3);
                        qBarScanResult.setMShowResult(optString);
                        try {
                            String optString2 = optJSONObject2.optString("mScanType");
                            Intrinsics.checkNotNullExpressionValue(optString2, str3);
                            barcodeFormat = BarcodeFormat.valueOf(optString2);
                        } catch (IllegalArgumentException unused) {
                            barcodeFormat = BarcodeFormat.ERROR_FORMAT;
                        }
                        qBarScanResult.setMScanType(barcodeFormat);
                        qBarScanResult.setMScore((float) optJSONObject2.optDouble("mScore", 0.0d));
                        qBarScanResult.setMMaxZoomValue(optJSONObject2.optInt("mMaxZoomValue"));
                        int optInt3 = optJSONObject2.optInt("rect_left");
                        int optInt4 = optJSONObject2.optInt("rect_top");
                        jSONArray = optJSONArray2;
                        i = length2;
                        int optInt5 = optJSONObject2.optInt(str);
                        str = str;
                        qBarScanResult.setMRect(new Rect(optInt3, optInt4, optInt5, optJSONObject2.optInt("rect_bottom")));
                        FramePackage framePackage3 = getFramePackage();
                        if (framePackage3 == null || (paramPackage = framePackage3.getParamPackage()) == null) {
                            iBitmap = null;
                        } else {
                            iBitmap = (IBitmap) paramPackage.getParamCallback("custom::scan_decode_bitmap_" + optInt2);
                        }
                        if (!(iBitmap == null || (bitmap = iBitmap.getBitmap()) == null)) {
                            Intrinsics.checkNotNull(bitmap);
                            qBarScanResult.setDecodeImg(bitmap);
                        }
                        FramePackage framePackage4 = getFramePackage();
                        if (framePackage4 != null) {
                            bArr = framePackage4.removeShareMemory("custom::scan_decode_bitmap_" + optInt2);
                        } else {
                            bArr = null;
                        }
                        if (bArr != null) {
                            qBarScanResult.setByteArrayEntity(new ByteArrayEntity(bArr, optJSONObject2.optInt("decode_byte_entity_width"), optJSONObject2.optInt("decode_byte_entity_height")));
                        }
                        arrayList2.add(qBarScanResult);
                    } else {
                        jSONArray = optJSONArray2;
                        i = length2;
                        str3 = str2;
                    }
                    i4++;
                    str2 = str3;
                    optJSONArray2 = jSONArray;
                    length2 = i;
                }
                scanResult2.setDecodeResult(arrayList2);
            }
            this.f9983a = scanResult2;
            return scanResult2;
        } catch (Exception e) {
            it1.b(e, new StringBuilder("getResult failed. "), "ScanOutputSlot");
            return null;
        }
    }
}
