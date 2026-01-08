package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.qr5;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerMissionChecker;
import com.oplus.gallery.pictureeditorpage.app.sticker.ui.StickerView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorPmStickerUIController.kt */
/* loaded from: classes10.dex */
public final class fo6 extends pe6 implements qr5.b {
    public final Lazy A = LazyKt.lazy(new a(this));

    /* compiled from: EditorPmStickerUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<j42> {
        final /* synthetic */ fo6 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fo6 fo6) {
            super(0);
            this.this$0 = fo6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j42 invoke() {
            return new j42(this.this$0.c);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fo6(q8h q8h, ViewGroup viewGroup, eo6 eo6) {
        super(q8h, viewGroup, eo6);
        Intrinsics.checkNotNullParameter(eo6, "state");
        new l8i(this, 2);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ((j42) this.A.getValue()).d();
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        i0(null, false);
        PmStickerMissionChecker.b = null;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        et4.b(context, PmStickerMissionChecker.f14969a);
        Intrinsics.throwUninitializedPropertyAccessException("stickerViewModel");
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int N() {
        return R$layout.picture3d_editor_pm_sticker_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_pm_sticker_menu_layout_landscape;
        }
        return R$layout.picture3d_editor_pm_sticker_menu_layout;
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final Bitmap a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i, pd6);
        Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void d0() {
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        if (s6o.j()) {
            throw null;
        }
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    @VisibleForTesting
    public final void e0() {
        View findViewById = this.g.findViewById(R$id.pm_sticker_horizontal_list);
        Intrinsics.checkNotNull(findViewById, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.pmsticker.PmStickerLinearListView");
        PmStickerLinearListView pmStickerLinearListView = (PmStickerLinearListView) findViewById;
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        new StickerView(context, (float) context.getResources().getDimensionPixelSize(R$dimen.pciture3d_editor_default_pm_sticker_size));
        Intrinsics.throwUninitializedPropertyAccessException("stickerListView");
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void f0(boolean z) {
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        throw null;
    }

    @Override // com.oplus.aiunit.vision.qr5.b
    public final boolean q() {
        Intrinsics.throwUninitializedPropertyAccessException("stickerView");
        throw null;
    }
}
