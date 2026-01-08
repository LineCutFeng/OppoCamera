package com.oplus.aiunit.vision;

import com.arcsoft.livebroadcast.ArcSpotlightBeautyGPU;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.a;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.b;
import java.util.Map;

/* compiled from: BeautyProcessor.java */
/* loaded from: classes10.dex */
public final class a02 extends lzl {
    public a i;

    @Override // com.oplus.aiunit.vision.lzl
    public final void a() {
        if (this.i == null) {
            this.i = new a();
            kg8.d("BeautyProcessor", "createEngine");
        }
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final boolean b(int i, int i2) {
        a aVar = this.i;
        if (aVar == null) {
            kg8.K("BeautyProcessor", "initEngine,engine is null!", null);
            return false;
        }
        ArcSpotlightBeautyGPU arcSpotlightBeautyGPU = aVar.f15320a;
        try {
            if (arcSpotlightBeautyGPU.initialize() == 0) {
                aVar.b = true;
                BeautyEntry.BeautyType[] values = BeautyEntry.BeautyType.values();
                for (BeautyEntry.BeautyType beautyType : values) {
                    if (beautyType.getBeautyFeature() != null) {
                        arcSpotlightBeautyGPU.setFeatureLevel(beautyType.getBeautyFeature(), 0);
                    }
                }
            }
        } catch (Exception e) {
            kg8.M("BeautyEngine", e);
        }
        k3c.a(new StringBuilder("initEngine: "), aVar.b, "BeautyEngine", null);
        return aVar.b;
    }

    @Override // com.oplus.aiunit.vision.lzl
    public final void e() {
        boolean z;
        a aVar = this.i;
        if (aVar != null && (z = aVar.b)) {
            if (z) {
                try {
                    aVar.f15320a.uninitialize();
                } catch (Exception e) {
                    kg8.M("BeautyEngine", e);
                }
                aVar.b = false;
                kg8.n("BeautyEngine", "release");
            }
            this.i = null;
            kg8.d("BeautyProcessor", "releaseEngine");
        }
    }

    public final synchronized void k(sz1 sz1, yyl yyl, BeautyEntry beautyEntry, Map<BeautyEntry, Integer> map, kae kae) {
        if (this.i == null) {
            kg8.I("BeautyProcessor", "doBeauty, BeautyEngine is null!");
            return;
        }
        g(kae);
        i(new b(this.i, sz1, yyl, beautyEntry, map));
    }
}
