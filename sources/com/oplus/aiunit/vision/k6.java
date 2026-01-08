package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: AIBestTakeStrategy.kt */
/* loaded from: classes10.dex */
public final class k6 extends l6 {
    public final int l = R$id.strategy_specific_ai_best_take;
    public final List<doj> m;

    public k6() {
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
        doj doj12 = AIBestTakeSection.l0;
        this.m = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, doj11, AIBestTakeSection.l0});
    }

    @Override // com.oplus.aiunit.vision.l6, com.oplus.aiunit.vision.g7a
    public final int e() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.l6, com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.g7a
    public final int u() {
        return 0;
    }
}
