package com.oplus.aiunit.vision;

import android.view.View;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.basebiz.uikit.activity.PermissionsGuideActivity;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.widget.infotag.PhotoTagContainer;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdSection;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumDynamicFragment;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class lm2 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6831a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lm2(Object obj, int i) {
        this.f6831a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f6831a;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initViewHolderBind$lambda$12$lambda$11((COUIUserStatementDialog) obj, view);
                return;
            case 1:
                int i2 = PermissionsGuideActivity.F;
                ((PermissionsGuideActivity) obj).i0();
                return;
            case 2:
                PhotoCropComponent photoCropComponent = (PhotoCropComponent) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
                Intrinsics.checkNotNullParameter(photoCropComponent, "this$0");
                DynamicVisibility dynamicVisibility = photoCropComponent.e;
                if (dynamicVisibility == null || j7l.a(dynamicVisibility)) {
                    z = false;
                }
                if (!z) {
                    PhotoMenuControlViewModel.v(photoCropComponent.i().L(), R$id.action_crop, false, null, 6);
                    photoCropComponent.o(DynamicVisibility.HIDE_IMMEDIATELY, "click", elf.INSTANCE);
                    return;
                }
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                int i3 = PhotoTagContainer.k;
                Intrinsics.checkNotNullParameter(function0, "$block");
                function0.invoke();
                return;
            case 4:
                AihdSection aihdSection = (AihdSection) obj;
                doj doj = AihdSection.B;
                Intrinsics.checkNotNullParameter(aihdSection, "this$0");
                if (!e8k.g()) {
                    aihdSection.A0(null);
                    return;
                }
                return;
            case 5:
                SharedAlbumDynamicFragment sharedAlbumDynamicFragment = (SharedAlbumDynamicFragment) obj;
                int i4 = SharedAlbumDynamicFragment.Y;
                Intrinsics.checkNotNullParameter(sharedAlbumDynamicFragment, "this$0");
                PanelDialog.g gVar = sharedAlbumDynamicFragment.V;
                if (gVar != null) {
                    gVar.t0();
                    return;
                }
                return;
            default:
                MemoriesActivity memoriesActivity = (MemoriesActivity) obj;
                if (memoriesActivity.U.c()) {
                    kg8.e("MemoriesActivity", "toggleBars mShowBars = " + memoriesActivity.j0 + ", isNormalState = " + memoriesActivity.U.c(), null);
                    if (memoriesActivity.j0) {
                        View view2 = memoriesActivity.V;
                        if (view2 != null) {
                            view2.setVisibility(4);
                        }
                        ControlBarView controlBarView = memoriesActivity.X;
                        if (controlBarView != null) {
                            controlBarView.setVisibility(4);
                        }
                        View view3 = memoriesActivity.W;
                        if (view3 != null) {
                            view3.setVisibility(4);
                        }
                        memoriesActivity.w0(false);
                        memoriesActivity.j0 = false;
                        return;
                    }
                    View view4 = memoriesActivity.V;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    ControlBarView controlBarView2 = memoriesActivity.X;
                    if (controlBarView2 != null) {
                        controlBarView2.setVisibility(0);
                    }
                    View view5 = memoriesActivity.W;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    memoriesActivity.w0(true);
                    memoriesActivity.j0 = true;
                    return;
                }
                return;
        }
    }
}
