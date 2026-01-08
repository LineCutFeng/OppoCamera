package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.re8;
import com.oplus.gallery.pictureeditorpage.base.processor.beauty.BeautyEntry;
import java.util.Map;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: IpuBeautyProcessor.kt */
/* loaded from: classes10.dex */
public final class y9b implements re8.a<yyl> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s9b f12459a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Map<BeautyEntry, Integer> d;

    public y9b(s9b s9b, boolean z, boolean z2, Map<BeautyEntry, Integer> map) {
        this.f12459a = s9b;
        this.b = z;
        this.c = z2;
        this.d = map;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean a(re8.c cVar) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final Object b(re8.c cVar) {
        if (cVar.b) {
            kg8.c("IpuBeautyProcessor", 3, v9b.INSTANCE);
            return null;
        } else if (cVar.d == null) {
            kg8.c("IpuBeautyProcessor", 3, w9b.INSTANCE);
            return null;
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new x9b(this.f12459a, this.b, this.c, this.d, null), 2, null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.re8.a
    public final boolean onRelease() {
        return true;
    }
}
