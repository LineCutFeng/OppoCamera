package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import com.oplus.tbluniformeditor.plugins.airepair.Constant;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIDeReflectionTemplate.kt */
/* loaded from: classes10.dex */
public final class r9 implements jc {

    /* renamed from: a  reason: collision with root package name */
    public final List<AIRepairIntroductionDialog> f9333a = CollectionsKt.listOf(new AIRepairIntroductionDialog(R$drawable.picture3d_editor_ic_introduction_de_reflection, R$string.picture3d_editor_text_ai_repair_introduction_eliminate_reflections_title, R$string.picture3d_editor_text_ai_repair_introduction_eliminate_reflections_desc, R$raw.picture_editor_ai_repair_guide_dereflection_anim, true));
    public final String b = Constant.CMD_DEREFRESH;
    public final int c = vb.b(R$string.picture3d_editor_text_deRefresh_fail_because_network);
    public final int d = R$string.picture3d_editor_text_deReflection_unknown_error;
    public final int e = R$string.picture3d_editor_text_dereflection_refuse_error;
    public final int f = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
    public final AIRepairType g = AIRepairType.DEREFLECTION;

    @Override // com.oplus.aiunit.vision.jc
    public final int a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final gc c(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        return new gc(application, new hc(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_de_reflection_statement, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_dereflection), DetectName.VISION_IMAGE_DEBLUR);
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String d() {
        return "first_using_ai_dereflection_introduction";
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int e() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int f() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int g() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final AIRepairType getType() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final List<AIRepairIntroductionDialog> h() {
        return this.f9333a;
    }
}
