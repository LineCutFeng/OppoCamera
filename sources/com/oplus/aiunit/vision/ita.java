package com.oplus.aiunit.vision;

import android.widget.Toast;
import com.oplus.aiunit.toolkits.callback.SettingsCallback;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageFeature.kt */
@SourceDebugExtension({"SMAP\nImageFeature.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageFeature.kt\ncom/oplus/gallery/business_lib/model/data/face/data/ImageFeatureKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,140:1\n13309#2,2:141\n*S KotlinDebug\n*F\n+ 1 ImageFeature.kt\ncom/oplus/gallery/business_lib/model/data/face/data/ImageFeatureKt\n*L\n118#1:141,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ita implements SettingsCallback, sba {

    /* renamed from: a  reason: collision with root package name */
    public static int f5629a;
    public static final ita b = new ita();
    public static Toast c;

    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.ArrayList b(com.oplus.aiunit.vision.hta[] r16, com.oplus.aiunit.vision.qlc r17, android.graphics.Bitmap r18, int r19, boolean r20) {
        /*
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.String r4 = "imageFeatures"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            java.lang.String r4 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r0.length
            r7 = 3
            r8 = 1
            if (r5 < r7) goto L_0x001e
            r5 = r8
            goto L_0x001f
        L_0x001e:
            r5 = 0
        L_0x001f:
            long r9 = java.lang.System.currentTimeMillis()
            int r7 = r0.length
            r11 = 0
        L_0x0025:
            if (r11 >= r7) goto L_0x00a8
            r12 = r0[r11]
            byte[] r13 = r12.b
            if (r13 == 0) goto L_0x0038
            int r13 = r13.length
            if (r13 != 0) goto L_0x0032
            r13 = r8
            goto L_0x0033
        L_0x0032:
            r13 = 0
        L_0x0033:
            r13 = r13 ^ r8
            if (r13 != r8) goto L_0x0038
            r13 = r8
            goto L_0x0039
        L_0x0038:
            r13 = 0
        L_0x0039:
            if (r13 == 0) goto L_0x008e
            int r13 = r0.length
            com.oplus.aiunit.vision.w15 r14 = new com.oplus.aiunit.vision.w15
            r14.<init>()
            r14.c(r12)
            com.oplus.aiunit.vision.zn7 r15 = r12.c
            android.graphics.Rect r15 = r15.b
            int r15 = r15.width()
            float r15 = (float) r15
            com.oplus.aiunit.vision.zn7 r6 = r12.c
            android.graphics.Rect r6 = r6.b
            int r6 = r6.height()
            float r6 = (float) r6
            float r15 = r15 * r6
            int r6 = r12.d
            int r8 = r12.e
            int r6 = r6 * r8
            float r6 = (float) r6
            float r15 = r15 / r6
            r6 = 1
            if (r13 != r6) goto L_0x0068
            r8 = 0
            int r8 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r8 < 0) goto L_0x0068
            r14.s = r6
        L_0x0068:
            float r6 = r12.g
            r14.j = r6
            float r6 = r12.h
            r14.D = r6
            r6 = 0
            r14.d = r6
            com.oplus.aiunit.vision.xm7 r8 = r12.i
            r14.b(r8)
            if (r20 == 0) goto L_0x007c
            r14.b0 = r12
        L_0x007c:
            r14.d(r3, r1)
            r14.t = r9
            if (r5 == 0) goto L_0x0087
            if (r2 == 0) goto L_0x0087
            r14.U = r2
        L_0x0087:
            r14.T = r1
            r4.add(r14)
            r12 = 1
            goto L_0x00a3
        L_0x008e:
            r6 = 0
            int r8 = r17.G()
            r12 = 1
            if (r8 != r12) goto L_0x00a3
            com.oplus.aiunit.vision.w15 r8 = new com.oplus.aiunit.vision.w15
            r8.<init>()
            r8.d(r3, r1)
            r8.K = r12
            r4.add(r8)
        L_0x00a3:
            int r11 = r11 + 1
            r8 = r12
            goto L_0x0025
        L_0x00a8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ita.b(com.oplus.aiunit.vision.hta[], com.oplus.aiunit.vision.qlc, android.graphics.Bitmap, int, boolean):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.sba
    public Object a(Map map) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        Float f;
        float f2;
        Float f3;
        float f4;
        Float f5;
        Integer num;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(map, "hdrInfoOutMap");
        Object obj = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN);
        Integer num2 = null;
        if (obj instanceof float[]) {
            fArr = (float[]) obj;
        } else {
            fArr = null;
        }
        if (fArr == null) {
            fArr = new float[0];
        }
        Object obj2 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX);
        if (obj2 instanceof float[]) {
            fArr2 = (float[]) obj2;
        } else {
            fArr2 = null;
        }
        if (fArr2 == null) {
            fArr2 = new float[0];
        }
        Object obj3 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA);
        if (obj3 instanceof float[]) {
            fArr3 = (float[]) obj3;
        } else {
            fArr3 = null;
        }
        if (fArr3 == null) {
            fArr3 = new float[0];
        }
        Object obj4 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR);
        if (obj4 instanceof float[]) {
            fArr4 = (float[]) obj4;
        } else {
            fArr4 = null;
        }
        if (fArr4 == null) {
            fArr4 = new float[0];
        }
        Object obj5 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR);
        if (obj5 instanceof float[]) {
            fArr5 = (float[]) obj5;
        } else {
            fArr5 = null;
        }
        if (fArr5 == null) {
            fArr5 = new float[0];
        }
        Object obj6 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR);
        if (obj6 instanceof Float) {
            f = (Float) obj6;
        } else {
            f = null;
        }
        float f6 = 1.0f;
        if (f != null) {
            f2 = f.floatValue();
        } else {
            f2 = 1.0f;
        }
        Object obj7 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR);
        if (obj7 instanceof Float) {
            f3 = (Float) obj7;
        } else {
            f3 = null;
        }
        if (f3 != null) {
            f4 = f3.floatValue();
        } else {
            f4 = 1.0f;
        }
        Object obj8 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE);
        if (obj8 instanceof Float) {
            f5 = (Float) obj8;
        } else {
            f5 = null;
        }
        if (f5 != null) {
            f6 = f5.floatValue();
        }
        Object obj9 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_BASE_IMAGE_TYPE);
        if (obj9 instanceof Integer) {
            num = (Integer) obj9;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Object obj10 = map.get(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_TYPE);
        if (obj10 instanceof Integer) {
            num2 = (Integer) obj10;
        }
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        return new UltraHdrInfo(fArr, fArr2, fArr3, fArr4, fArr5, f2, f4, f6, i, i2);
    }

    @Override // com.oplus.aiunit.vision.sba
    public LinkedHashMap convert(Object obj) {
        UltraHdrInfo ultraHdrInfo = (UltraHdrInfo) obj;
        Intrinsics.checkNotNullParameter(ultraHdrInfo, "ultraHdrInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.GLOBAL_KEY_HDR_TYPE, IPluginMetaDelegate.HdrScheme.SCHEME_ULTRA_HDR);
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MIN, ultraHdrInfo.getRatioMin());
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_RATIO_MAX, ultraHdrInfo.getRatioMax());
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_GAMMA, ultraHdrInfo.getGamma());
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_SDR, ultraHdrInfo.getEpsilonSdr());
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_EPSILON_HDR, ultraHdrInfo.getEpsilonHdr());
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_SDR, Float.valueOf(ultraHdrInfo.getDisplayRatioSdr()));
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_DSP_RATIO_HDR, Float.valueOf(ultraHdrInfo.getDisplayRatioHdr()));
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_SCALE, Float.valueOf(ultraHdrInfo.getScale()));
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_BASE_IMAGE_TYPE, Integer.valueOf(ultraHdrInfo.getBaseImageType()));
        linkedHashMap.put(Constants.GLOBAL_KEY_ULTRA_HDR_INFO_KEY_TYPE, Integer.valueOf(ultraHdrInfo.getType()));
        return linkedHashMap;
    }

    @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
    public void onError(int i) {
        kg8.j(3, "SearchActivity", "checkAIUnitPrivacy. onError code: " + i);
    }

    @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
    public void onSwitch(int i) {
        mq.b("checkAIUnitPrivacy. onSwitch status: ", i, "SearchActivity", 3);
    }

    @Override // com.oplus.aiunit.toolkits.callback.SettingsCallback
    public void onUI(int i) {
        mq.b("checkAIUnitPrivacy. onUI status: ", i, "SearchActivity", 3);
    }
}
