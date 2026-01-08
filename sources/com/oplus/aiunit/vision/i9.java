package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$raw;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairType;
import com.oplus.tbluniformeditor.plugins.aieditpicture.Constant;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIDeFogMongoTemplate.kt */
/* loaded from: classes10.dex */
public final class i9 implements jc {

    /* renamed from: a  reason: collision with root package name */
    public final List<AIRepairIntroductionDialog> f5393a = CollectionsKt.listOf(new AIRepairIntroductionDialog(R$drawable.picture3d_editor_ic_introduction_de_fog_mongo, R$string.picture3d_editor_text_ai_deFogMongo_introduction_eliminate_reflections_title, R$string.base_aideFogMongo_dialog_title_functional_experience_description, R$raw.picture_editor_ai_edit_picture_guide_defog_anim, true));
    public final String b = Constant.CMD_DEFOG;
    public final int c = R$string.picture3d_editor_text_deReflection_unknown_error;
    public final int d = R$string.picture3d_editor_text_dereflection_refuse_error;
    public final int e = R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea;
    public final AIRepairType f = AIRepairType.DEFOG;

    @Override // com.oplus.aiunit.vision.jc
    public final int a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final gc c(Application application) {
        Intrinsics.checkNotNullParameter(application, "context");
        return new gc(application, new hc(0, 0), "");
    }

    @Override // com.oplus.aiunit.vision.jc
    public final String d() {
        return "first_using_ai_defog_introduction";
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int e() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int f() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final int g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final AIRepairType getType() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.jc
    public final List<AIRepairIntroductionDialog> h() {
        return this.f5393a;
    }
}
