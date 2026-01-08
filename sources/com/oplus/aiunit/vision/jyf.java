package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class jyf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hitTheSubject;
    final /* synthetic */ Rect $imageBound;
    final /* synthetic */ long $isSubjectInTapLocationTime;
    final /* synthetic */ osb $lnsTapLocation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jyf(long j, boolean z, osb osb, Rect rect) {
        super(0);
        this.$isSubjectInTapLocationTime = j;
        this.$hitTheSubject = z;
        this.$lnsTapLocation = osb;
        this.$imageBound = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onLnSViewDataChanged] isSubjectInTapLocation cost time = ");
        long j = this.$isSubjectInTapLocationTime;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", hitTheSubject = ");
        sb.append(this.$hitTheSubject);
        sb.append("  lnsTapLocation = ");
        sb.append(this.$lnsTapLocation);
        sb.append("  imageBound = ");
        sb.append(this.$imageBound);
        return sb.toString();
    }
}
