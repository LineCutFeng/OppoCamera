package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: AIRepairStrategy.kt */
/* loaded from: classes10.dex */
public final class o9 extends rf {
    public final int i = R$id.strategy_specific_ai_dereflection;
    public final int j = R$string.title_ai_repair_deReflection;
    public final List<doj> k;

    public o9() {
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
        doj doj12 = AIRepairSection.y;
        this.k = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, doj11, AIRepairSection.y});
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final int e() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.rf, com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.g7a
    public final int u() {
        return 0;
    }
}
