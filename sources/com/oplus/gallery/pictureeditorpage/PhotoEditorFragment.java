package com.oplus.gallery.pictureeditorpage;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.aiunit.vision.au;
import com.oplus.aiunit.vision.gt1;
import com.oplus.aiunit.vision.n58;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoEditorFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/PhotoEditorFragment;", "Lcom/oplus/gallery/pictureeditorpage/BasePictureFragment;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PhotoEditorFragment extends BasePictureFragment {

    /* compiled from: PhotoEditorFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends gt1 {
        public final /* synthetic */ PhotoEditorFragment b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoEditorFragment photoEditorFragment) {
            super(photoEditorFragment);
            this.b = photoEditorFragment;
        }

        @Override // com.oplus.aiunit.vision.gt1, com.oplus.aiunit.vision.n58
        public final void b(WindowInsetsCompat windowInsetsCompat, boolean z) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            super.b(windowInsetsCompat, z);
            PhotoEditorFragment photoEditorFragment = this.b;
            if (photoEditorFragment.k().i.f14056a.booleanValue()) {
                Insets d = qol.d(windowInsetsCompat, true);
                photoEditorFragment.I0(d.left, 0, d.right, 0);
                return;
            }
            photoEditorFragment.I0(0, 0, 0, 0);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int E2() {
        return 0;
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment
    public final void I2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        if (arguments != null) {
            a1().h(arguments);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.picture3d_fragment_photo_editor;
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        super.a(bVar);
        View view = this.v;
        if (view != null) {
            view.requestLayout();
        }
    }

    @Override // com.oplus.gallery.pictureeditorpage.BasePictureFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, com.oplus.gallery.foundation.ui.systembar.FragmentSystemBarController.a
    public final n58 i() {
        return new a(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void v2(CTAHelper.CTAUserOp cTAUserOp) {
        Intrinsics.checkNotNullParameter(cTAUserOp, OpMergeEffect.EFFECT_NAME);
        au d = a1().d();
        if (d != null) {
            d.d(true);
        }
    }
}
