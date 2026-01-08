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

/* compiled from: AIDeBlurTemplate.kt */
/* loaded from: classes10.dex */
public final class f9 implements jc {

    /* renamed from: a  reason: collision with root package name */
    public final String f4041a = "first_using_ai_deblur_introduction";
    public final List<AIRepairIntroductionDialog> b = CollectionsKt.listOf(new AIRepairIntroductionDialog(R$drawable.picture3d_editor_ic_introduction_de_blur, R$string.picture3d_editor_text_ai_repair_introduction_fix_blur_title, R$string.picture3d_editor_text_ai_repair_introduction_fix_blur_desc, R$raw.picture_editor_ai_repair_guide_deblur_anim, true));
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final AIRepairType h;

    public f9() {
        String str;
        boolean e = bq4.e("feature_is_support_rm_ai_deblur", false, 6);
        if (!e) {
            str = Constant.CMD_DEBLUR;
        } else {
            str = Constant.CMD_SHARPEN;
        }
        this.c = str;
        this.d = vb.b(R$string.picture3d_editor_text_repair_fail_because_network);
        this.e = R$string.picture3d_editor_text_deblur_unknown_error;
        this.f = R$string.picture3d_editor_text_deblur_refuse_error;
        this.g = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
        this.h = AIRepairType.DEBLURING;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final gc c(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        return new gc(application, new hc(com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_ai_de_blur_statement, com.oplus.gallery.framework.abilities.authorizing.R$string.authorizing_request_network_deblur), DetectName.VISION_IMAGE_DEBLUR);
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String d() {
        return this.f4041a;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int e() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int f() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int g() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final AIRepairType getType() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final List<AIRepairIntroductionDialog> h() {
        return this.b;
    }
}
