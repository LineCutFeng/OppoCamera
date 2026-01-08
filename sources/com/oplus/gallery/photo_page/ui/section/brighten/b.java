package com.oplus.gallery.photo_page.ui.section.brighten;

import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.tmc;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR.b $dstHdrContent;
    final /* synthetic */ i9f.b $loadingStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(i9f.b bVar, PhotoBrightenSectionCompatLHDR.b bVar2) {
        super(0);
        this.$loadingStatus = bVar;
        this.$dstHdrContent = bVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[startHdrImageAnimationIfNeed] loadingId=");
        sb.append(this.$loadingStatus.f5402a);
        sb.append(", dstHdrContent.id=");
        sb.append(this.$dstHdrContent.f14327a);
        sb.append(", loadingStartTime=");
        return tmc.a(sb, this.$loadingStatus.b, ", id don't match, skip!");
    }
}
