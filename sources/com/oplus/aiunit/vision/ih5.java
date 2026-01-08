package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeteriorationHintComponent.kt */
@SourceDebugExtension({"SMAP\nDeteriorationHintComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeteriorationHintComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/DeteriorationHintComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,157:1\n260#2:158\n262#2,2:159\n*S KotlinDebug\n*F\n+ 1 DeteriorationHintComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/DeteriorationHintComponent\n*L\n61#1:158\n63#1:159,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ih5 implements fla {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f5497a;
    public final LayoutInflater b;
    public final Function1<View, Unit> c;
    public final Function1<View, Unit> d;
    public boolean e;
    public View f;

    /* compiled from: DeteriorationHintComponent.kt */
    @SourceDebugExtension({"SMAP\nDeteriorationHintComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeteriorationHintComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/DeteriorationHintComponent$updateViewPosition$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,157:1\n262#2,2:158\n*S KotlinDebug\n*F\n+ 1 DeteriorationHintComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/DeteriorationHintComponent$updateViewPosition$1$1\n*L\n73#1:158,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ih5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ih5 ih5) {
            super(1);
            this.this$0 = ih5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            View view = this.this$0.f;
            if (view != null) {
                view.setVisibility(z ? 0 : 8);
            }
        }
    }

    public ih5(ala ala, LayoutInflater layoutInflater, ImageQualityEnhanceSection.b.a aVar, ImageQualityEnhanceSection.b.C0927b bVar) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(aVar, "attachView");
        Intrinsics.checkNotNullParameter(bVar, "detachView");
        this.f5497a = ala;
        this.b = layoutInflater;
        this.c = aVar;
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void a() {
        View view = this.f;
        if (view != null) {
            view.post(new lzj(this, 9));
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void b() {
        if (this.e && this.f == null) {
            int i = R$layout.picture3d_editor_image_quality_enhance_hint_view;
            View inflate = this.b.inflate(i, (ViewGroup) ((RelativeLayout) this.f5497a.e().findViewById(R$id.photo_editor_ui_framework)), false);
            inflate.setVisibility(4);
            Intrinsics.checkNotNull(inflate);
            this.c.invoke(inflate);
            this.f = inflate;
            a();
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void c() {
        View view = this.f;
        if (view != null) {
            view.setEnabled(true);
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void destroy() {
        View view = this.f;
        if (view != null) {
            this.d.invoke(view);
        }
    }

    @Override // com.oplus.aiunit.vision.fla
    public final void setVisible(boolean z) {
        int i;
        View view = this.f;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }
}
