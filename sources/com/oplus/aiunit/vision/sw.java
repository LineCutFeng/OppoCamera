package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EffectPattern;
import com.oplus.gallery.photoeditor.editingvvm.aiassistant.AiAssistantSection;
import com.oplus.gallery.photoeditor.editingvvm.ailogo.AILogoSection;
import com.oplus.gallery.photoeditor.editingvvm.notification.NotificationSection;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingSection;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.PreviewSection;
import com.oplus.gallery.photoeditor.editingvvm.transition.TransitionSection;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* compiled from: AiAssistantStrategy.kt */
/* loaded from: classes10.dex */
public final class sw implements e9a {

    /* renamed from: a  reason: collision with root package name */
    public final int f10112a = R$string.picture3d_editor_text_ai_assistant;
    public final int b = R$id.strategy_ai_assistant;
    public final EffectPattern c = EffectPattern.MULTI_EFFECT_WITH_CONTEXT;
    public final List<doj> d = CollectionsKt.listOf((Object[]) new doj[]{PageContainerSection.H, NotificationSection.s, OperatingSection.x, PreviewSection.e0, TransitionSection.y, AILogoSection.u, AiAssistantSection.y});

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean b() {
        return true;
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
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final int f() {
        return this.f10112a;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean g() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean h() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean i() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.g7a
    public final List<doj> k() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean l() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.e9a
    public final boolean m() {
        return true;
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
        return this.c;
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
