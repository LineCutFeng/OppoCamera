package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.core.widget.ContentLoadingProgressBar;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import com.oplus.gallery.business_lib.viewmodel.base.ListViewModel;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeIntroductionDialogBuilder;
import com.oplus.gallery.pictureeditorpage.app.blur.BlurView;
import com.oplus.gallery.pictureeditorpage.app.blur.b;
import com.oplus.gallery.pictureeditorpage.app.enhance.common.EnhanceMenuDataAdapter;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import com.oplusos.vfxsdk.doodleengine.toolkit.Toolkit;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ws4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11832a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ws4(Object obj, int i) {
        this.f11832a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11832a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ContentLoadingProgressBar.c((ContentLoadingProgressBar) obj);
                return;
            case 1:
                i53.a((CardCaseAlbumFragment) obj);
                return;
            case 2:
                BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) obj;
                int i2 = BaseAlbumFragment.R1;
                Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                ListViewModel<Data, TViewData> listViewModel = baseAlbumFragment.k0;
                if (listViewModel != 0) {
                    int selectedItemCount = listViewModel.getSelectedItemCount();
                    Set<fue> selectedItems = listViewModel.getSelectedItems();
                    baseAlbumFragment.e5(selectedItems, selectedItemCount);
                    if (selectedItemCount == 0) {
                        baseAlbumFragment.T0 = false;
                    }
                    kg8.c(baseAlbumFragment.d0, 3, new BaseAlbumFragment.b1(selectedItemCount, baseAlbumFragment));
                    OneTouchShareController oneTouchShareController = baseAlbumFragment.E1;
                    if (oneTouchShareController != null) {
                        oneTouchShareController.j(selectedItems);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                int i3 = AIBestTakeIntroductionDialogBuilder.e;
                ((EffectiveAnimationView) obj).playAnimation();
                return;
            case 4:
                BlurView blurView = ((b) obj).B;
                return;
            case 5:
                mhl mhl = (mhl) obj;
                Intrinsics.checkNotNullParameter(mhl, "this$0");
                pe6 pe6 = mhl.e.h;
                Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.supertext.adjust.EditorSuperTextAdjustUIController");
                dt6 dt6 = (dt6) pe6;
                dt6.C0(dt6.E);
                EnhanceMenuDataAdapter enhanceMenuDataAdapter = dt6.C;
                if (enhanceMenuDataAdapter != null) {
                    enhanceMenuDataAdapter.F(dt6.F);
                }
                kim.g(R$string.picture3d_enhance_text_apply_fail);
                return;
            case 6:
                Toolkit toolkit = (Toolkit) obj;
                Intrinsics.checkNotNullParameter(toolkit, "this$0");
                Toolkit.access$getToolkitListener$p(toolkit);
                if (Toolkit.access$getPaintView$p(toolkit) != null) {
                    View access$getUndo$p = Toolkit.access$getUndo$p(toolkit);
                    if (access$getUndo$p != null) {
                        PaintView access$getPaintView$p = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p);
                        access$getUndo$p.setEnabled(access$getPaintView$p.getUndoStatus());
                    }
                    View access$getRedo$p = Toolkit.access$getRedo$p(toolkit);
                    if (access$getRedo$p != null) {
                        PaintView access$getPaintView$p2 = Toolkit.access$getPaintView$p(toolkit);
                        Intrinsics.checkNotNull(access$getPaintView$p2);
                        access$getRedo$p.setEnabled(access$getPaintView$p2.getRedoStatus());
                        return;
                    }
                    return;
                }
                return;
            default:
                OpenIDHelper.a((Context) obj);
                return;
        }
    }
}
