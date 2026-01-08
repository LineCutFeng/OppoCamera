package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.aiunit.core.data.DetectName;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import com.oplus.tbluniformeditor.plugins.aieditpicture.Constant;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIDeGlareTemplate.kt */
/* loaded from: classes10.dex */
public final class n9 implements jc {

    /* renamed from: a  reason: collision with root package name */
    public final List<AIRepairIntroductionDialog> f7493a = CollectionsKt.listOf(new AIRepairIntroductionDialog(R$drawable.picture3d_editor_ic_introduction_de_glare, R$string.picture3d_editor_text_ai_deglare_introduction_fix_blur_title, R$string.base_aideglare_dialog_title_functional_experience_description, R$raw.picture_editor_ai_edit_picture_guide_deglare_anim, true));
    public final String b = Constant.CMD_DEGLARE;
    public final int c = R$string.picture3d_editor_text_deglare_fail_because_network;
    public final int d = R$string.picture3d_editor_text_deglare_unknown_error;
    public final int e = R$string.picture3d_editor_text_deglare_refuse_error;
    public final int f = R$string.picture3d_editor_text_deglare_refuse_error_oversea;
    public final AIRepairType g = AIRepairType.DEGLARE;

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
        return new gc(application, new hc(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_deglare_statement, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_ai_deglare), DetectName.VISION_IMAGE_DEBLUR);
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String d() {
        return "first_using_ai_deglare_introduction";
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
        return this.f7493a;
    }
}
