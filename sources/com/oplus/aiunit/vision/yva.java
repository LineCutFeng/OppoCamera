package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: ImageQualityEnhanceStrategy.kt */
/* loaded from: classes10.dex */
public final class yva extends awa {
    public final int i = R$id.strategy_specific_image_quality_enhance;
    public final List<doj> j;

    public yva() {
        int i = PageContainerSection.F;
        doj doj = PageContainerSection.H;
        doj doj2 = NotificationSection.s;
        doj doj3 = NotificationSection.s;
        doj doj4 = OperatingSection.x;
        doj doj5 = OperatingSection.x;
        doj doj6 = PreviewSection.e0;
        doj doj7 = PreviewSection.e0;
        doj doj8 = TransitionSection.y;
        doj doj9 = TransitionSection.y;
        doj doj10 = AILogoSection.u;
        doj doj11 = AILogoSection.u;
        doj doj12 = ImageQualityEnhanceSection.C;
        this.j = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, doj11, ImageQualityEnhanceSection.C});
    }

    @Override // com.oplus.aiunit.vision.awa, com.oplus.aiunit.vision.g7a
    public final int e() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.awa, com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.g7a
    public final int u() {
        return 0;
    }
}
