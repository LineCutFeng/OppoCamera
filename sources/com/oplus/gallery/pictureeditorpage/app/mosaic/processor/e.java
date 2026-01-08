package com.oplus.gallery.pictureeditorpage.app.mosaic.processor;

import com.oplus.aiunit.vision.qm7;
import com.oplus.aiunit.vision.rtl;
import com.oplus.aiunit.vision.sri;
import com.oplus.aiunit.vision.t51;
import com.oplus.channel.client.utils.Constants;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MosaicProcessor.java */
/* loaded from: classes10.dex */
public final class e extends sri {
    public b j = null;

    public e(rtl rtl) {
        super(rtl);
        qm7 qm7 = new qm7();
        synchronized (this) {
            this.h = qm7;
        }
    }

    public final void l(HashSet hashSet, t51 t51) {
        b bVar = this.j;
        if (bVar != null) {
            Intrinsics.checkNotNullParameter(hashSet, "regions");
            Intrinsics.checkNotNullParameter(t51, Constants.METHOD_CALLBACK);
            bVar.c.b(hashSet, t51);
        }
    }

    @Override // com.oplus.aiunit.vision.sri
    public final void k() {
    }
}
