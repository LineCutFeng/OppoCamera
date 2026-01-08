package com.oplus.tbluniformeditor.ipu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.util.Pair;
import com.oplus.aiunit.vision.cz7;
import com.oplus.aiunit.vision.uz7;
import com.oplus.aiunit.vision.xz7;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.tbluniformeditor.ipu.bean.IpuSourceInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public class IpuFilterManager {
    private static final float DEFAULT_SCALE_SIZE = 1.0f;
    private static final String FILTER_TYPE_800T = "800t.bin";
    private static final String FILTER_TYPE_CCD_COLD = "ccd_base_cold.bin";
    private static final String FILTER_TYPE_CCD_WARM = "ccd_base_warm.bin";
    private static final String FILTER_TYPE_ORIGIN = "filter.type.origin";
    private static final String GLOW_SATURATION = "glow_saturation";
    private static final String LUX_INDEX = "lux_index";
    private static final String REALME_BLAND = "realme";
    private final Context mContext;
    private xz7 mFilterProcessUnit = null;
    private ProcessConfig mProcessConfig;

    public IpuFilterManager(Context context) {
        this.mProcessConfig = null;
        this.mContext = context;
        this.mProcessConfig = getProcessConfig();
    }

    private cz7 getFilterInitParam(int i) {
        cz7 cz7 = new cz7();
        cz7.f3056a = i;
        return cz7;
    }

    private ProcessConfig getProcessConfig() {
        ProcessConfig processConfig = new ProcessConfig();
        processConfig.c = ProcessConfig.RenderMode.SAVE;
        processConfig.b = ProcessConfig.Format.BITMAP;
        processConfig.f15984a = 1.0f;
        return processConfig;
    }

    private boolean isRealmeBland() {
        return Build.BRAND.equalsIgnoreCase(REALME_BLAND);
    }

    public void drawFrame(IpuSourceInfo ipuSourceInfo, boolean z) {
        float f;
        if (this.mFilterProcessUnit != null) {
            uz7 uz7 = new uz7();
            uz7.c = 1;
            uz7.e = ipuSourceInfo.getTextureWidth();
            uz7.f = ipuSourceInfo.getTextureHeight();
            uz7.g = ipuSourceInfo.getInputTextureId();
            uz7.h = ipuSourceInfo.getOutputTextureId();
            String filterType = ipuSourceInfo.getFilterType();
            if (!filterType.equals(FILTER_TYPE_ORIGIN)) {
                uz7.l = filterType;
                uz7.d = ipuSourceInfo.getIntensity();
            }
            if (FILTER_TYPE_800T.equals(filterType)) {
                Float luxIndex = ipuSourceInfo.getLuxIndex();
                HashMap<String, Object> hashMap = new HashMap<>();
                if (luxIndex != null) {
                    hashMap.put("lux_index", luxIndex);
                }
                Float filterSaturation = ipuSourceInfo.getFilterSaturation();
                if (filterSaturation != null) {
                    f = filterSaturation.floatValue();
                } else {
                    f = 1.0f;
                }
                hashMap.put(GLOW_SATURATION, Float.valueOf(f));
                uz7.q = hashMap;
            }
            if (FILTER_TYPE_CCD_COLD.equals(filterType) || FILTER_TYPE_CCD_WARM.equals(filterType)) {
                Float colorTemperature = ipuSourceInfo.getColorTemperature();
                if (colorTemperature != null) {
                    uz7.r = colorTemperature.floatValue();
                }
                Rect[] faceList = ipuSourceInfo.getFaceList();
                if (faceList != null) {
                    uz7.p = faceList;
                }
            }
            uz7.j = ipuSourceInfo.getSoftLightType();
            if (z) {
                uz7.i = 34842;
            }
            ProcessConfig processConfig = new ProcessConfig();
            processConfig.c = ProcessConfig.RenderMode.PREVIEW;
            processConfig.b = ProcessConfig.Format.BITMAP;
            this.mFilterProcessUnit.a(uz7, processConfig);
        }
    }

    public List<Bitmap> getIpuFilterBitmaps(List<String> list, Bitmap bitmap) {
        xz7 xz7 = (xz7) IPUClient.a(this.mContext, xz7.class);
        xz7.b(getFilterInitParam(3), bitmap);
        ArrayList arrayList = new ArrayList();
        uz7 uz7 = new uz7();
        for (int i = 0; i < list.size(); i++) {
            HashMap hashMap = new HashMap();
            hashMap.put("drawing_item_filter_type", list.get(i));
            arrayList.add(hashMap);
            uz7.m = arrayList;
            uz7.n = bitmap;
            uz7.o = Bitmap.Config.ARGB_8888;
            uz7.c = 9;
        }
        List<Bitmap> list2 = xz7.a(uz7, this.mProcessConfig).f11497a;
        xz7.f();
        return list2;
    }

    public Pair<List<HashMap<String, Object>>, Boolean> getIpuFilterItems() {
        xz7 xz7 = (xz7) IPUClient.a(this.mContext, xz7.class);
        xz7.b(getFilterInitParam(10), null);
        uz7 uz7 = new uz7();
        uz7.c = 10;
        uz7.k = isRealmeBland();
        List<HashMap<String, Object>> list = xz7.a(uz7, this.mProcessConfig).b;
        boolean e = xz7.e();
        xz7.f();
        return new Pair<>(list, Boolean.valueOf(e));
    }

    public void initFilterProcessUnit() {
        this.mFilterProcessUnit = (xz7) IPUClient.a(this.mContext, xz7.class);
        this.mFilterProcessUnit.b(getFilterInitParam(1), null);
    }

    public void release() {
        xz7 xz7 = this.mFilterProcessUnit;
        if (xz7 != null) {
            xz7.f();
            this.mFilterProcessUnit = null;
        }
        this.mProcessConfig = null;
    }
}
