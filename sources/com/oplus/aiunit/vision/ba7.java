package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.business_lib.template.editor.ui.WindowSizeForm;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EnhancerGuideInteractiveComponent.kt */
@SourceDebugExtension({"SMAP\nEnhancerGuideInteractiveComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnhancerGuideInteractiveComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/EnhancerGuideInteractiveComponent\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,171:1\n260#2:172\n262#2,2:173\n*S KotlinDebug\n*F\n+ 1 EnhancerGuideInteractiveComponent.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/sectioncomponent/component/EnhancerGuideInteractiveComponent\n*L\n71#1:172\n73#1:173,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ba7 extends wp1 {

    /* renamed from: a  reason: collision with root package name */
    public final ala<EditingFragment, EditingVM> f2276a;
    public final LayoutInflater b;
    public final Function1<View, Unit> c;
    public final Function1<View, Unit> d;
    public final Function1<View, Unit> e;
    public View f;
    public ImageButton g;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public ba7(ala<EditingFragment, EditingVM> ala, LayoutInflater layoutInflater, Function1<? super View, Unit> function1, Function1<? super View, Unit> function12, Function1<? super View, Unit> function13) {
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(function1, "attachView");
        Intrinsics.checkNotNullParameter(function12, "detachView");
        this.f2276a = ala;
        this.b = layoutInflater;
        this.c = function1;
        this.d = function12;
        this.e = function13;
    }

    @Override // com.oplus.aiunit.vision.wp1, com.oplus.aiunit.vision.fla
    public final void a() {
        View view = this.f;
        if (view != null) {
            view.post(new e31(this, 5));
        }
    }

    @Override // com.oplus.aiunit.vision.wp1, com.oplus.aiunit.vision.fla
    public final void b() {
        ImageButton imageButton = null;
        View inflate = this.b.inflate(R$layout.picture3d_editor_tips_interactive_view, (ViewGroup) null, false);
        this.f = inflate;
        Intrinsics.checkNotNull(inflate);
        this.c.invoke(inflate);
        ImageButton imageButton2 = (ImageButton) inflate.findViewById(R$id.tips_button);
        if (imageButton2 != null) {
            imageButton2.setEnabled(false);
            imageButton2.setOnClickListener(new bs4(this, 1));
            imageButton = imageButton2;
        }
        this.g = imageButton;
        d();
        nd6.d(this.f, true, AIProtocol.PROTOCOL_VERSION_AIGC_EXP, EventType.SCENE_MODE_LEARNING, vx0.c, null);
    }

    @Override // com.oplus.aiunit.vision.wp1, com.oplus.aiunit.vision.fla
    public final void c() {
        ImageButton imageButton = this.g;
        if (imageButton != null) {
            imageButton.setEnabled(true);
        }
    }

    public final void d() {
        View view = this.f;
        if (view == null) {
            kg8.K("EnhancerGuideInteractiveComponent", "[updateInteractiveViewPosition] interactiveView is null, skip update.", null);
            return;
        }
        Resources resources = view.getResources();
        AppUiResponder.b k = this.f2276a.Y().k();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (k.g.f14056a == AppUiResponder.ScreenMode.SMALL && k.e.f14056a.intValue() == 2) {
            WindowSizeForm.Companion.getClass();
            if (WindowSizeForm.a.a(k) != WindowSizeForm.TABLET_LANDSCAPE) {
                layoutParams.addRule(19, R$id.default_preview_area);
                layoutParams.setMarginEnd(resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhancer_tips_margin_end_small_landscape));
                layoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_tips_margin_top_small_landscape);
                view.setLayoutParams(layoutParams);
            }
        }
        layoutParams.setMarginEnd(resources.getDimensionPixelSize(R$dimen.picture3d_tips_margin_end));
        layoutParams.topMargin = resources.getDimensionPixelSize(R$dimen.picture3d_tips_interactive_margin_top);
        if (kw6.t(k)) {
            layoutParams.addRule(19, R$id.toolbar_container);
        } else {
            layoutParams.addRule(21);
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // com.oplus.aiunit.vision.wp1, com.oplus.aiunit.vision.fla
    public final void destroy() {
        View view = this.f;
        if (view != null) {
            this.d.invoke(view);
        }
        this.f = null;
    }

    @Override // com.oplus.aiunit.vision.wp1, com.oplus.aiunit.vision.fla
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
