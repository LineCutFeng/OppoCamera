package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: WatermarkStrategy.kt */
/* loaded from: classes10.dex */
public class mzn implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f7394a = R$id.strategy_watermark;
    public final List<doj> b = CollectionsKt.listOf((Object[]) new doj[]{PageContainerSection.H, NotificationSection.s, OperatingSection.x, PreviewSection.e0, TransitionSection.y, WatermarkSection.X});
    public final int c = R$string.picture_editor_text_watermark;
    public final boolean d = true;
    public final boolean e = true;
    public final EffectPattern f = EffectPattern.SINGLE_EFFECT;

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int d() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int e() {
        return this.f7394a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public int f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean h() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean l() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int n() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final u7a o() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int p() {
        return R$string.picture3d_button_save;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final EffectPattern q() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int r() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public boolean s() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public int u() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final void t() {
    }
}
