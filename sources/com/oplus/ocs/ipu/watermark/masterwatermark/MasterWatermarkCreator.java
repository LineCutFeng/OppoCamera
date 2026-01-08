package com.oplus.ocs.ipu.watermark.masterwatermark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.apl;
import com.oplus.aiunit.vision.gon;
import com.oplus.aiunit.vision.gzb;
import com.oplus.aiunit.vision.ix2;
import com.oplus.aiunit.vision.m0c;
import com.oplus.aiunit.vision.uac;
import com.oplus.aiunit.vision.xac;
import com.oplus.aiunit.vision.xdo;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkCreator;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkCustomParams;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class MasterWatermarkCreator {
    private static final String CITY_CODE = "cityCode";
    private static final String COUNTRY_CODE = "countryCode";
    private static final String OFFLINE_TIME = "offlineTime";
    private static final String PUBLISH_TIME = "publishTime";
    private static final String SYSTEM_PROPERTY_OPLUS_REGION = "persist.sys.oplus.region";
    private static final String SYSTEM_PROPERTY_OPPO_REGION = "persist.sys.oppo.region";
    private static final String TAG = "MasterWatermarkCreator-aiMaster";

    private static MasterWatermarkCustomParams buildParamsFromJson(Context context, WatermarkYuvInfo watermarkYuvInfo) {
        Size size;
        boolean z;
        if (watermarkYuvInfo.isHasselbladXpanType()) {
            size = watermarkYuvInfo.mXpanCropSize;
        } else {
            size = watermarkYuvInfo.mPictureSize;
        }
        MasterWatermarkCustomParams masterWatermarkCustomParams = new MasterWatermarkCustomParams();
        masterWatermarkCustomParams.setYuvInfo(watermarkYuvInfo);
        MasterWatermarkJsonReader masterWatermarkJsonReader = new MasterWatermarkJsonReader(context, masterWatermarkCustomParams, watermarkYuvInfo.jsonObject);
        masterWatermarkJsonReader.readSize(masterWatermarkCustomParams);
        masterWatermarkJsonReader.readOffsetScales(masterWatermarkCustomParams);
        masterWatermarkJsonReader.readBackground(context, masterWatermarkCustomParams);
        int leftMargin = masterWatermarkCustomParams.getLeftMargin();
        int topMargin = masterWatermarkCustomParams.getTopMargin();
        int rightMargin = masterWatermarkCustomParams.getRightMargin();
        int bottomMargin = masterWatermarkCustomParams.getBottomMargin();
        if (watermarkYuvInfo.mImageStageType == 0) {
            z = true;
        } else {
            z = false;
        }
        Size calculateFinalSize = calculateFinalSize(size, leftMargin, topMargin, rightMargin, bottomMargin, z);
        masterWatermarkJsonReader.traverseBitmapArray(context, masterWatermarkCustomParams, calculateFinalSize);
        masterWatermarkCustomParams.setFinalPictureSize(calculateFinalSize);
        m0c.f(TAG, new Supplier(calculateFinalSize, size, watermarkYuvInfo) { // from class: com.oplus.aiunit.vision.sac

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Size f9823a;
            public final /* synthetic */ Size b;
            public final /* synthetic */ WatermarkYuvInfo c;

            {
                this.f9823a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return MasterWatermarkCreator.lambda$buildParamsFromJson$2(this.f9823a, this.b, this.c);
            }
        });
        return masterWatermarkCustomParams;
    }

    public static Size calculateFinalSize(Size size, @NonNull JSONObject jSONObject) {
        try {
            int i = jSONObject.getInt(MasterWatermarkJsonReader.BASE_IMAGE_SIZE);
            JSONObject jSONObject2 = jSONObject.getJSONObject("size");
            return calculateFinalSize(size, MasterWatermarkElementProcessor.dp2Pixel(size, jSONObject2.getDouble("leftMargin"), i), MasterWatermarkElementProcessor.dp2Pixel(size, jSONObject2.getDouble("topMargin"), i), MasterWatermarkElementProcessor.dp2Pixel(size, jSONObject2.getDouble("rightMargin"), i), MasterWatermarkElementProcessor.dp2Pixel(size, jSONObject2.getDouble("bottomMargin"), i), false);
        } catch (JSONException e) {
            m0c.d(TAG, "calculateFinalSize error!", e);
            return size;
        }
    }

    public static WatermarkBitmapHold createWatermarkBitmapHold(Context context, WatermarkYuvInfo watermarkYuvInfo) {
        Bitmap[] bitmapArr;
        gon.a aVar;
        int i;
        int i2;
        WatermarkYuvInfo watermarkYuvInfo2 = watermarkYuvInfo;
        JSONObject jSONObject = watermarkYuvInfo2.jsonObject;
        gon.a aVar2 = null;
        if (jSONObject == null) {
            m0c.c(TAG, "createWatermarkBitmapHold, json file is null");
            return null;
        } else if (isStyleExpired(jSONObject)) {
            m0c.c(TAG, "createWatermarkBitmapHold, watermark style expired.");
            return null;
        } else if (isSystemRegionOverScope(watermarkYuvInfo2.jsonObject)) {
            m0c.c(TAG, "createWatermarkBitmapHold, watermark over system region scope.");
            return null;
        } else {
            m0c.f(TAG, new uac());
            Size size = watermarkYuvInfo2.mPictureSize;
            MasterWatermarkCustomParams buildParamsFromJson = buildParamsFromJson(context, watermarkYuvInfo);
            m0c.f(TAG, new Supplier() { // from class: com.oplus.aiunit.vision.vac
                @Override // java.util.function.Supplier
                public final Object get() {
                    return MasterWatermarkCreator.lambda$createWatermarkBitmapHold$1(MasterWatermarkCustomParams.this);
                }
            });
            WatermarkBitmapHold watermarkBitmapHold = new WatermarkBitmapHold();
            watermarkBitmapHold.setWatermarkType(9);
            watermarkBitmapHold.setBitmapList(buildParamsFromJson.getBitmapList());
            watermarkBitmapHold.setUpperBitmapList(buildParamsFromJson.getUpperBitmapList());
            watermarkBitmapHold.setDownBitmapList(buildParamsFromJson.getDownBitmapList());
            watermarkBitmapHold.setBufferList(buildParamsFromJson.getBufferList());
            watermarkBitmapHold.setBorderXList(buildParamsFromJson.getBorderXList());
            watermarkBitmapHold.setBorderYList(buildParamsFromJson.getBorderYList());
            watermarkBitmapHold.setWatermarkWidthArray(buildParamsFromJson.getBitmapWidthList());
            watermarkBitmapHold.setWatermarkHeightArray(buildParamsFromJson.getBitmapHeightList());
            watermarkBitmapHold.setYuvInfo(buildParamsFromJson.getYuvInfo());
            watermarkBitmapHold.setIsRotateStyle(buildParamsFromJson.getRotateStyle());
            int height = buildParamsFromJson.getFinalPictureSize().getHeight();
            if (buildParamsFromJson.getYuvInfo().isHasselbladXpanType()) {
                height = Math.max(size.getHeight(), height);
            }
            watermarkBitmapHold.setMakeupImageWidth(buildParamsFromJson.getFinalPictureSize().getWidth());
            watermarkBitmapHold.setMakeupImageHeight(height);
            watermarkBitmapHold.setMakeupImageStartX(buildParamsFromJson.getStartX());
            watermarkBitmapHold.setMakeupImageStartY(buildParamsFromJson.getStartY());
            watermarkBitmapHold.setBackgroundType(buildParamsFromJson.getBackgroundType());
            watermarkBitmapHold.setBackgroundColor(buildParamsFromJson.getBackgroundColor());
            watermarkBitmapHold.setBackgroundPath(buildParamsFromJson.getBackgroundPath());
            if (watermarkYuvInfo2.is10bitEnable) {
                Bitmap[] bitmapList = watermarkBitmapHold.getBitmapList();
                int length = bitmapList.length;
                gon.a[] aVarArr = new gon.a[length];
                int i3 = 0;
                int i4 = 0;
                while (i4 < bitmapList.length) {
                    Bitmap bitmap = bitmapList[i4];
                    if (bitmap == null) {
                        bitmapArr = bitmapList;
                        aVar = aVar2;
                        aVarArr[i4] = aVar;
                    } else if (!watermarkYuvInfo2.is10bitEnable || watermarkYuvInfo2.isFromVisual || (bitmap.getHeight() >= 520 && bitmap.getWidth() >= 520)) {
                        bitmapArr = bitmapList;
                        aVar = aVar2;
                    } else {
                        int i5 = watermarkBitmapHold.getBorderXList()[i4];
                        int i6 = watermarkBitmapHold.getBorderYList()[i4];
                        int max = Math.max(bitmap.getWidth(), 520);
                        int max2 = Math.max(bitmap.getHeight(), 520);
                        int width = 520 - bitmap.getWidth();
                        int height2 = 520 - bitmap.getHeight();
                        if (width >= i5) {
                            i = i3;
                        } else {
                            i = Math.max(width, i3);
                        }
                        if (width < i5) {
                            i5 -= Math.max(width, i3);
                        }
                        if (height2 >= i6) {
                            i2 = height2;
                        } else {
                            i2 = i3;
                        }
                        if (height2 < i6) {
                            i6 -= Math.max(height2, i3);
                        }
                        Bitmap b = gon.b(max, max2, Bitmap.Config.ARGB_8888);
                        bitmapArr = bitmapList;
                        new Canvas(b).drawBitmap(bitmap, new Rect(i3, i3, bitmap.getWidth(), bitmap.getHeight()), new Rect(i, i2, bitmap.getWidth() + i, bitmap.getHeight() + i2), new Paint());
                        gon.a aVar3 = new gon.a();
                        aVar3.f4687a = b;
                        aVar3.b = i5;
                        aVar3.c = i6;
                        aVarArr[i4] = aVar3;
                        aVar = null;
                    }
                    i4++;
                    bitmapList = bitmapArr;
                    aVar2 = aVar;
                    i3 = 0;
                    watermarkYuvInfo2 = watermarkYuvInfo;
                }
                for (int i7 = 0; i7 < length; i7++) {
                    gon.a aVar4 = aVarArr[i7];
                    if (!(aVar4 == null || aVar4.f4687a == null)) {
                        Bitmap[] bitmapList2 = watermarkBitmapHold.getBitmapList();
                        bitmapList2[i7] = aVarArr[i7].f4687a;
                        watermarkBitmapHold.setBitmapList(bitmapList2);
                        if (buildParamsFromJson.getUpperBitmapList()[i7] != null) {
                            buildParamsFromJson.getUpperBitmapList()[i7] = bitmapList2[i7];
                        }
                        if (buildParamsFromJson.getDownBitmapList()[i7] != null) {
                            buildParamsFromJson.getDownBitmapList()[i7] = bitmapList2[i7];
                        }
                        int[] borderXList = watermarkBitmapHold.getBorderXList();
                        borderXList[i7] = aVarArr[i7].b;
                        watermarkBitmapHold.setBorderXList(borderXList);
                        int[] borderYList = watermarkBitmapHold.getBorderYList();
                        borderYList[i7] = aVarArr[i7].c;
                        watermarkBitmapHold.setBorderYList(borderYList);
                        int[] watermarkWidthArray = watermarkBitmapHold.getWatermarkWidthArray();
                        watermarkWidthArray[i7] = aVarArr[i7].f4687a.getWidth();
                        watermarkBitmapHold.setWatermarkWidthArray(watermarkWidthArray);
                        int[] watermarkHeightArray = watermarkBitmapHold.getWatermarkHeightArray();
                        watermarkHeightArray[i7] = aVarArr[i7].f4687a.getHeight();
                        watermarkBitmapHold.setWatermarkHeightArray(watermarkHeightArray);
                    }
                }
                watermarkBitmapHold.setUpperBitmapList(buildParamsFromJson.getUpperBitmapList());
                watermarkBitmapHold.setDownBitmapList(buildParamsFromJson.getDownBitmapList());
            }
            if (buildParamsFromJson.isColorEnable()) {
                watermarkBitmapHold.setColorEnable(buildParamsFromJson.isColorEnable());
                watermarkBitmapHold.setColorRadius(buildParamsFromJson.getColorRadius());
                watermarkBitmapHold.setColorBlurScope(buildParamsFromJson.getColorBlurScope());
                watermarkBitmapHold.setColorCount(buildParamsFromJson.getColorCount());
                watermarkBitmapHold.setColorDistance(buildParamsFromJson.getColorDistance());
                watermarkBitmapHold.setColorX(buildParamsFromJson.getColorX());
                watermarkBitmapHold.setColorY(buildParamsFromJson.getColorY());
                watermarkBitmapHold.setColorType(buildParamsFromJson.getColorType());
            }
            updateElementExtInfos(watermarkBitmapHold, buildParamsFromJson);
            return watermarkBitmapHold;
        }
    }

    public static int[] getWatermarkFinalPictureParams(@NonNull Size size, int i, int i2, int i3, int i4, int i5) {
        int dp2Pixel = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i2, i);
        int dp2Pixel2 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i3, i);
        int dp2Pixel3 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i4, i);
        int dp2Pixel4 = MasterWatermarkElementProcessor.dp2Pixel(size, (double) i5, i);
        Size calculateFinalSize = calculateFinalSize(size, dp2Pixel, dp2Pixel2, dp2Pixel3, dp2Pixel4, false);
        return new int[]{dp2Pixel, dp2Pixel2, dp2Pixel3, dp2Pixel4, calculateFinalSize.getWidth(), calculateFinalSize.getHeight()};
    }

    @Deprecated
    private static boolean isOverGeographicalScope(WatermarkYuvInfo watermarkYuvInfo) {
        try {
            JSONObject jSONObject = watermarkYuvInfo.jsonObject;
            ix2 ix2 = watermarkYuvInfo.mWatermarkUserConfigure.mCameraAddress;
            if (ix2 == null) {
                return false;
            }
            if (jSONObject.has("countryCode")) {
                String string = jSONObject.getString("countryCode");
                if (!string.equals(ix2.h)) {
                    m0c.b(TAG, new Supplier(string) { // from class: com.oplus.aiunit.vision.wac

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f11620a;

                        {
                            this.f11620a = r1;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return lda.b("isOverGeographicalScope, countryCode: ", this.f11620a);
                        }
                    });
                    return true;
                }
            }
            if (jSONObject.has(CITY_CODE)) {
                String string2 = jSONObject.getString(CITY_CODE);
                Iterator<gzb.a> it = gzb.d.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw null;
                } else if (!string2.equals(null)) {
                    m0c.b(TAG, new xac(string2, 0));
                    return true;
                }
            }
            return false;
        } catch (JSONException e) {
            m0c.d(TAG, "isOverGeographicalScope error!", e);
            return false;
        }
    }

    public static boolean isStyleExpired(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(OFFLINE_TIME) && jSONObject.has(PUBLISH_TIME)) {
                    String string = jSONObject.getString(PUBLISH_TIME);
                    String string2 = jSONObject.getString(OFFLINE_TIME);
                    DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate parse = LocalDate.parse(string, ofPattern);
                    LocalDate parse2 = LocalDate.parse(string2, ofPattern);
                    LocalDate now = LocalDate.now();
                    m0c.b(TAG, new Supplier(string, string2, now) { // from class: com.oplus.aiunit.vision.yac

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ String f12469a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ LocalDate c;

                        {
                            this.f12469a = r1;
                            this.b = r2;
                            this.c = r3;
                        }

                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return MasterWatermarkCreator.lambda$isStyleExpired$3(this.f12469a, this.b, this.c);
                        }
                    });
                    if (!now.isAfter(parse2)) {
                        if (!now.isBefore(parse)) {
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Exception e) {
                m0c.d(TAG, "isStyleExpiry error!", e);
            }
        }
        return false;
    }

    public static boolean isSystemRegionOverScope(JSONObject jSONObject) {
        try {
            if (jSONObject.has("countryCode")) {
                String string = jSONObject.getString("countryCode");
                ArrayList arrayList = new ArrayList(Arrays.asList(string.split(",")));
                String b = apl.b("persist.sys.oplus.region");
                if (TextUtils.isEmpty(b)) {
                    b = apl.b(SYSTEM_PROPERTY_OPPO_REGION);
                }
                m0c.a(TAG, new Function(string) { // from class: com.oplus.aiunit.vision.tac

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ String f10264a;

                    {
                        this.f10264a = r1;
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return k03.b("isSystemRegionOverScope, regions: ", this.f10264a, ", region: ", (String) obj);
                    }
                }, b);
                if (!arrayList.contains(b)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            m0c.d(TAG, "isOverGeographicalScope error!", e);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$buildParamsFromJson$2(Size size, Size size2, WatermarkYuvInfo watermarkYuvInfo) {
        return "buildParamsFromJson, finalPicture: " + size + ", pictureSize: " + size2 + ", yuvPictureSize: " + watermarkYuvInfo.mPictureSize + ", mXpanCropSize: " + watermarkYuvInfo.mXpanCropSize;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$createWatermarkBitmapHold$0() {
        return "createWatermarkBitmapHold start";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$createWatermarkBitmapHold$1(MasterWatermarkCustomParams masterWatermarkCustomParams) {
        return "createWatermarkBitmapHold end, params: " + masterWatermarkCustomParams;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String lambda$isStyleExpired$3(String str, String str2, LocalDate localDate) {
        StringBuilder a2 = xdo.a("isStyleExpiry, publishString: ", str, ", offlineString: ", str2, ", currentDate: ");
        a2.append(localDate);
        return a2.toString();
    }

    public static byte[] list2ByteArray(ArrayList<byte[]> arrayList) {
        Iterator<byte[]> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().length;
        }
        byte[] bArr = new byte[i];
        Iterator<byte[]> it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            byte[] next = it2.next();
            System.arraycopy(next, 0, bArr, i2, next.length);
            i2 += next.length;
        }
        return bArr;
    }

    private static void updateElementExtInfos(WatermarkBitmapHold watermarkBitmapHold, MasterWatermarkCustomParams masterWatermarkCustomParams) {
        watermarkBitmapHold.setStyleId(masterWatermarkCustomParams.getStyleId());
        watermarkBitmapHold.setElementExtInfosLeft(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosLeft()));
        watermarkBitmapHold.setElementExtInfosTop(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosTop()));
        watermarkBitmapHold.setElementExtInfosRight(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosRight()));
        watermarkBitmapHold.setElementExtInfosBottom(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosBottom()));
        watermarkBitmapHold.setElementExtInfosOverlay(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosOverlay()));
        watermarkBitmapHold.setElementExtInfosBackground(list2ByteArray(masterWatermarkCustomParams.getElementExtInfosBackground()));
        watermarkBitmapHold.setCompositeExtInfo(masterWatermarkCustomParams.getCompositeExtInfo());
        watermarkBitmapHold.setElementsNumArray(new int[]{masterWatermarkCustomParams.getElementExtInfosLeft().size(), masterWatermarkCustomParams.getElementExtInfosTop().size(), masterWatermarkCustomParams.getElementExtInfosRight().size(), masterWatermarkCustomParams.getElementExtInfosBottom().size(), masterWatermarkCustomParams.getElementExtInfosOverlay().size(), masterWatermarkCustomParams.getElementExtInfosBackground().size()});
    }

    private static Size calculateFinalSize(Size size, int i, int i2, int i3, int i4, boolean z) {
        int width = size.getWidth() + i + i3;
        int height = size.getHeight() + i2 + i4;
        if (z) {
            return new Size(width, height);
        }
        return new Size(gon.c(width), gon.c(height));
    }
}
