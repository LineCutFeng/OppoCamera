package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import java.util.ArrayList;

/* compiled from: BaseListFragment.kt */
/* loaded from: classes8.dex */
public final class gr1 extends lk {
    public final ArrayList b;
    public final /* synthetic */ BaseListFragment<MediaObject, uln> c;

    public gr1(BaseListFragment<MediaObject, uln> baseListFragment) {
        this.c = baseListFragment;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(baseListFragment.F3());
        this.b = arrayList;
    }

    @Override // com.oplus.aiunit.vision.lk, com.oplus.aiunit.vision.e2a
    public final int b(int i, uln uln, int i2) {
        int S3 = this.c.S3(i, uln, i2);
        if (S3 > 0) {
            return S3;
        }
        return 1;
    }

    @Override // com.oplus.aiunit.vision.lk
    public final ArrayList d() {
        return this.b;
    }
}
