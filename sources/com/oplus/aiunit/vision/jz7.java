package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.pictureeditorpage.app.filter.processor.FilterLoader;

/* compiled from: FilterManager.java */
/* loaded from: classes10.dex */
public final class jz7 implements na1.c<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kz7 f6099a;

    public jz7(kz7 kz7) {
        this.f6099a = kz7;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(Bitmap bitmap) {
        Bitmap bitmap2 = bitmap;
        kz7 kz7 = this.f6099a;
        if (bitmap2 != null) {
            na1.e eVar = kz7.f;
            if (eVar != null) {
                eVar.cancel();
            }
            na1.e a2 = kz7.b.c.f7693a.a(new FilterLoader(kz7.c, bitmap2), null);
            kz7.f = a2;
            if (a2 == null) {
                kz7.e = 3;
                kg8.K("FilterManager", "startFilterJob, mCurrentFuture is null!", null);
                return;
            }
            return;
        }
        kz7.e = 3;
    }
}
