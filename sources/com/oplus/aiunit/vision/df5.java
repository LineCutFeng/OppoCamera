package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.nhi;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.Set;

/* compiled from: DetailSolution.kt */
/* loaded from: classes8.dex */
public final class df5 extends nhi {
    public final ugl g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public df5(com.oplus.aiunit.vision.ugl r3, com.oplus.aiunit.vision.nhi r4) {
        /*
            r2 = this;
            java.lang.String r0 = "summarySolution"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r1 = "recordsSolution"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            com.oplus.aiunit.vision.kte r4 = r4.f7603a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "records"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>(r4)
            r2.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.df5.<init>(com.oplus.aiunit.vision.ugl, com.oplus.aiunit.vision.nhi):void");
    }

    @Override // com.oplus.aiunit.vision.nhi, com.oplus.aiunit.vision.szk
    public final Uri a() {
        return this.g.c;
    }

    @Override // com.oplus.aiunit.vision.nhi, com.oplus.aiunit.vision.szk
    public final Uri b() {
        return this.g.e;
    }

    @Override // com.oplus.aiunit.vision.nhi, com.oplus.aiunit.vision.szk
    public final Set<y61> c() {
        return this.g.g;
    }

    @Override // com.oplus.aiunit.vision.nhi
    public final LayoutOrientation e() {
        return this.g.h;
    }

    @Override // com.oplus.aiunit.vision.nhi
    public final String toString() {
        String id = getId();
        SolutionType type = getType();
        int d = d();
        ugl ugl = this.g;
        LayoutOrientation layoutOrientation = ugl.h;
        nhi.a aVar = this.f;
        int width = aVar.getWidth();
        int height = aVar.getHeight();
        StringBuilder sb = new StringBuilder("DetailSolution[id:");
        sb.append(id);
        sb.append(", type:");
        sb.append(type);
        sb.append(", capacity:");
        sb.append(d);
        sb.append(", orientation:");
        sb.append(layoutOrientation);
        sb.append(", src:'");
        sb.append(ugl.c);
        sb.append("', thumb:'");
        sb.append(ugl.e);
        sb.append("', aspectRatios:");
        sb.append(ugl.g);
        sb.append(", sceneSize:");
        sb.append(width);
        sb.append("x");
        return cic.a(sb, height, "]");
    }
}
