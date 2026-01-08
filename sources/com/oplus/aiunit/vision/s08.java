package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;

/* compiled from: FilterSource.java */
@Deprecated
/* loaded from: classes8.dex */
public final class s08 extends ymc {
    public s08() {
        super("filter");
        this.c.put(s1l.f9724a, 1);
        g();
    }

    @Override // com.oplus.aiunit.vision.mda
    public final MediaObject a(fue fue) {
        rue rue = this.d;
        int b = rue.b(fue);
        Uri uri = j45.f5743a;
        if (b == 1) {
            return new yy7(fue, j45.i(rue.f9633a.get().get(0))[0]);
        }
        throw new RuntimeException("bad path: " + fue);
    }
}
