package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;

/* compiled from: PhotoMenuPreviewSelectActionRule.kt */
/* loaded from: classes8.dex */
public final class gcg implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hcg f4530a;
    public final /* synthetic */ PhotoItemViewData b;
    public final /* synthetic */ qlc c;

    public gcg(hcg hcg, PhotoItemViewData photoItemViewData, qlc qlc) {
        this.f4530a = hcg;
        this.b = photoItemViewData;
        this.c = qlc;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            hcg hcg = this.f4530a;
            hcg.c.V().p(this.b.b, this.c);
            hcg.l.E3();
            return;
        }
        kg8.K("PhotoMenuPreviewSelectActionRule", dl2.a("[onFinished] download fail, errCode:", i, ", errMsg:", str), null);
    }
}
