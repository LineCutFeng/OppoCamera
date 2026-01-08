package com.oplus.gallery.pictureeditorpage.base.processor.beauty;

import com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU;
import com.arcsoft.livebroadcast.ArcSpotlightVersion;
import com.oplus.aiunit.vision.kg8;

/* compiled from: BeautyEngine.java */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final ArcSpotlightBeautyGPU f15320a;
    public boolean b = false;

    public a() {
        int i;
        ArcSpotlightBeautyGPU arcSpotlightBeautyGPU = new ArcSpotlightBeautyGPU();
        this.f15320a = arcSpotlightBeautyGPU;
        ArcSpotlightVersion version = arcSpotlightBeautyGPU.getVersion();
        StringBuilder sb = new StringBuilder("BeautyEngine, version: ");
        if (version != null) {
            i = version.Version;
        } else {
            i = 0;
        }
        sb.append(i);
        kg8.d("BeautyEngine", sb.toString());
    }
}
