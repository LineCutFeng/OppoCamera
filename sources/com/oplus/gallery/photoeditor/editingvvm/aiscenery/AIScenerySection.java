package com.oplus.gallery.photoeditor.editingvvm.aiscenery;

import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIScenerySection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aiscenery/AIScenerySection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIScenerySection extends BaseEditingSection {
    public static final doj r = new doj(AIScenerySection.class);
    public final a q = a.INSTANCE;

    /* compiled from: AIScenerySection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final void invoke(int i) {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AIScenerySection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreate]";
        }
    }

    /* compiled from: AIScenerySection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy]";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AIScenerySection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return R$layout.picture3d_editor_aihd_toolbar;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return R$dimen.picture3d_editor_ai_scenery_toolbar_width;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        kg8.c("AIScenerySection", 3, b.INSTANCE);
        han.i(this.j, "AISceneryVM/Status", "AIScenerySection", this.q);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        super.onDestroy();
        kg8.c("AIScenerySection", 3, c.INSTANCE);
        han.r(this.j, "AISceneryVM/Status", "AIScenerySection", this.q);
    }

    @Override // com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.wna
    public final void onWindowFocusChanged(boolean z) {
    }
}
