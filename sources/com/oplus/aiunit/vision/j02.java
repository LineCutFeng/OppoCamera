package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautySection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: BeautyStrategy.kt */
/* loaded from: classes10.dex */
public final class j02 implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f5702a = R$id.strategy_beauty;
    public final List<doj> b = CollectionsKt.listOf((Object[]) new doj[]{PageContainerSection.H, NotificationSection.s, OperatingSection.x, PreviewSection.e0, TransitionSection.y, BeautySection.E});
    public final int c = R$string.picture3d_editor_text_beauty;
    public final boolean d = true;
    public final boolean e = true;
    public final boolean f = true;
    public final EffectPattern g;

    public j02() {
        n4a n4a;
        EffectPattern effectPattern;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        if (n4a.b() == BeautyFeatureType.IPU) {
            effectPattern = EffectPattern.MULTI_EFFECT;
        } else {
            effectPattern = EffectPattern.SINGLE_EFFECT_WITH_CONTEXT;
        }
        this.g = effectPattern;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return this.d;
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
    public final int e() {
        return this.f5702a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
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
        return this.f;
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
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int r() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean s() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final int u() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final void t() {
    }
}
