package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.MosaicEntry;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.a;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.c;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.d;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoMosaicJob.kt */
/* loaded from: classes10.dex */
public final class ag1 implements na1.b<c> {

    /* renamed from: a  reason: collision with root package name */
    public final d f1917a;
    public final Set<SensitiveRegion> b;
    public final MosaicEntry.Pattern c;
    public final boolean d;

    public ag1(a aVar, HashSet hashSet, MosaicEntry.Pattern pattern, boolean z) {
        Intrinsics.checkNotNullParameter(aVar, "autoMosaicEngine");
        Intrinsics.checkNotNullParameter(hashSet, "regions");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.f1917a = aVar;
        this.b = hashSet;
        this.c = pattern;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final c b(na1.d dVar) {
        c cVar;
        long currentTimeMillis = System.currentTimeMillis();
        Set<SensitiveRegion> set = this.b;
        if (set.isEmpty() || dVar == null || dVar.isCancelled()) {
            cVar = new c(null, this.d, this.c, this.b, true);
        } else {
            Bitmap a2 = this.f1917a.a(set, this.c);
            if (a2 == null) {
                cVar = new c(null, this.d, this.c, this.b, false);
            } else {
                cVar = new c(a2, this.d, this.c, this.b, true);
            }
        }
        StringBuilder sb = new StringBuilder("onRun, time=");
        kg8 kg8 = kg8.f6299a;
        edo.a(currentTimeMillis, sb, " isSuccess=");
        sb.append(cVar.e);
        sb.append(" bitmap=");
        sb.append(cVar.f15306a);
        kg8.e("AutoMosaicJob", sb.toString(), null);
        return cVar;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return true;
    }
}
