package com.oplus.gallery.videoeditorpage.resource.manager.filter;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Pair;
import com.oplus.aiunit.vision.cz7;
import com.oplus.aiunit.vision.uz7;
import com.oplus.aiunit.vision.xz7;
import com.oplus.ocs.camera.ipuapi.IPUClient;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public class IpuFilterManager {
    private static final float DEFAULT_SCALE_SIZE = 1.0f;
    private static final String FILTER_TYPE_ORIGIN = "filter.type.origin";
    private static final String TAG = "IpuFilterManager";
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
