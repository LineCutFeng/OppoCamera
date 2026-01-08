package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.controler.BaseCustomTrimUIScheme;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditorRingtoneUIScheme.kt */
/* loaded from: classes11.dex */
public final class wdn extends BaseCustomTrimUIScheme {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wdn(BaseActivity baseActivity, ViewGroup viewGroup, ch6 ch6) {
        super(baseActivity, viewGroup, ch6);
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
    }

    @Override // com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.videoeditor_frame_ringtone_trimvideo_layout_landscape;
        }
        return R$layout.videoeditor_frame_ringtone_trimvideo_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.controler.BaseCustomTrimUIScheme
    public final void a() {
        RelativeLayout.LayoutParams layoutParams;
        Lazy lazy = this.f;
        ViewGroup.LayoutParams layoutParams2 = ((EditorPreviewView) lazy.getValue()).getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = null;
        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        BaseActivity baseActivity = this.f15857a;
        if (layoutParams != null) {
            layoutParams.topMargin = baseActivity.getResources().getDimensionPixelSize(R$dimen.dp_42);
            ((EditorPreviewView) lazy.getValue()).requestLayout();
        }
        Lazy lazy2 = this.h;
        ViewGroup.LayoutParams layoutParams4 = ((View) lazy2.getValue()).getLayoutParams();
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams3 = (RelativeLayout.LayoutParams) layoutParams4;
        }
        if (layoutParams3 != null) {
            layoutParams3.height = baseActivity.i1(true);
            ((View) lazy2.getValue()).requestLayout();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.controler.BaseCustomTrimUIScheme
    public final void b() {
        this.k.d(this, null);
    }
}
