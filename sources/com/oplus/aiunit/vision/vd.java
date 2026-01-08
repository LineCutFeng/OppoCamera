package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: AIGraffitiStrategy.kt */
/* loaded from: classes10.dex */
public final class vd extends qk1 {
    public final List<doj> d;
    public final int c = R$id.strategy_ai_graffiti;
    public final int e = R$string.basebiz_ai_graffiti_guide_panel_title;
    public final boolean f = true;
    public final boolean g = true;
    public final boolean h = true;

    public vd() {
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
        doj doj10 = AIGraffitiSection.e0;
        this.d = CollectionsKt.listOf((Object[]) new doj[]{doj, doj3, doj5, doj7, doj9, AIGraffitiSection.e0});
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final int e() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qk1, com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.h;
    }
}
