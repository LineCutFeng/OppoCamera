package com.oplus.gallery.videoeditorpage.video;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.od6;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.rki;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.ydn;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.engine.GalleryEditorVideoView;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.memories.ui.BottomActionBar;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.ExportPlayBackView;
import com.oplus.gallery.videoeditorpage.video.business.exportolive.VideoOliveCoverView;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoExportOliveFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/VideoExportOliveFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/BaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoExportOliveFragment extends BaseFragment implements View.OnClickListener {
    public static final /* synthetic */ int b0 = 0;
    public GalleryEditorVideoView D;
    public View E;
    public View F;
    public ExportPlayBackView G;
    public View H;
    public RelativeLayout O;
    public FrameLayout P;
    public BottomActionBar Q;
    public TextView R;
    public TextView S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final Lazy C = LazyKt.lazy(new a(this));
    public final rki a0 = new rki(this, 1);

    /* compiled from: VideoExportOliveFragment.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<FragmentActivity> {
        final /* synthetic */ VideoExportOliveFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(VideoExportOliveFragment videoExportOliveFragment) {
            super(0);
            this.this$0 = videoExportOliveFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final FragmentActivity invoke() {
            return this.this$0.requireActivity();
        }
    }

    public final void G2(AppUiResponder.b bVar) {
        boolean z;
        int i;
        int i2;
        GalleryEditorVideoView galleryEditorVideoView;
        int q = ogj.q(bVar.f14055a.f14056a.intValue());
        float j = ydn.j(2, bVar);
        int i3 = R$dimen.video_editor_export_olive_toolbar_height;
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        int k = ydn.k(i3, (Activity) value, bVar);
        RelativeLayout relativeLayout = this.O;
        View view = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = k;
        RelativeLayout relativeLayout2 = this.O;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout2 = null;
        }
        boolean z2 = true;
        relativeLayout2.setGravity(1);
        RelativeLayout relativeLayout3 = this.O;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout3 = null;
        }
        relativeLayout3.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout4 = this.O;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout4 = null;
        }
        relativeLayout4.setVisibility(0);
        int a2 = ogj.a(ydn.i(1.0f, q));
        RelativeLayout relativeLayout5 = this.O;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout5 = null;
        }
        RelativeLayout relativeLayout6 = (RelativeLayout) relativeLayout5.findViewById(R$id.export_olive_menu_layout);
        if (relativeLayout6 != null) {
            relativeLayout6.getLayoutParams().width = a2;
        }
        RelativeLayout relativeLayout7 = this.O;
        if (relativeLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout7 = null;
        }
        FrameLayout frameLayout = (FrameLayout) relativeLayout7.findViewById(R$id.export_olive_thumb_layout);
        if (frameLayout != null) {
            frameLayout.setScaleX(j);
            frameLayout.setScaleY(j);
            frameLayout.setTranslationY(((1.0f - j) * ((float) getResources().getDimensionPixelSize(R$dimen.video_editor_export_olive_trim_view_height))) / ((float) 2));
        }
        RelativeLayout relativeLayout8 = this.O;
        if (relativeLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout8 = null;
        }
        ExportPlayBackView exportPlayBackView = (ExportPlayBackView) relativeLayout8.findViewById(R$id.preview_export_video);
        if (exportPlayBackView != null) {
            exportPlayBackView.setScaleX(j);
            exportPlayBackView.setScaleY(j);
            exportPlayBackView.setTranslationY((1.0f - j) * ((float) getResources().getDimensionPixelSize(R$dimen.video_editor_export_olive_playback_view_margin_top)));
        }
        RelativeLayout relativeLayout9 = this.O;
        if (relativeLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            relativeLayout9 = null;
        }
        relativeLayout9.requestLayout();
        if (ogj.q(bVar.b.f14056a.intValue()) <= 540) {
            z = true;
        } else {
            z = false;
        }
        View view2 = this.E;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftEdgeView");
            view2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        if (layoutParams2 != null) {
            i = layoutParams2.width;
        } else {
            i = 0;
        }
        int i4 = this.U;
        View view3 = this.F;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightEdgeView");
        } else {
            view = view3;
        }
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 != null) {
            i2 = layoutParams3.width;
        } else {
            i2 = 0;
        }
        int l = ydn.l(this.W, bVar, 1) + this.T + this.Y + this.Z;
        if (z) {
            i4 = this.V;
            l = ydn.l(this.X, bVar, 2) + this.T;
        }
        GalleryEditorVideoView galleryEditorVideoView2 = this.D;
        if (galleryEditorVideoView2 == null || galleryEditorVideoView2.getPaddingBottom() != l) {
            z2 = false;
        }
        if (!z2 && (galleryEditorVideoView = this.D) != null) {
            galleryEditorVideoView.setPadding(i, i4, i2, l);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.T = getResources().getDimensionPixelSize(R$dimen.video_editor_titlebar_height);
        this.U = getResources().getDimensionPixelSize(R$dimen.video_editor_preview_safe_area_size);
        this.V = getResources().getDimensionPixelSize(R$dimen.video_editor_preview_safe_area_size_landscape);
        this.W = getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_height);
        this.X = getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_height_landscape);
        getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_width_landscape);
        this.Y = getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_common_height);
        this.Z = getResources().getDimensionPixelSize(R$dimen.video_editor_toolbar_common_area_margin_top);
        View findViewById = view.findViewById(R$id.videoeditor_ui_framework);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.H = findViewById;
        this.D = (GalleryEditorVideoView) view.findViewById(R$id.video_engine_view);
        View findViewById2 = view.findViewById(R$id.preview_area);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) findViewById2;
        View findViewById3 = view.findViewById(R$id.start_safe_area);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.E = findViewById3;
        View findViewById4 = view.findViewById(R$id.end_safe_area);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.F = findViewById4;
        View findViewById5 = view.findViewById(R$id.preview_export_video);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.G = (ExportPlayBackView) findViewById5;
        View findViewById6 = view.findViewById(R$id.toolbar_container);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.O = (RelativeLayout) findViewById6;
        View findViewById7 = view.findViewById(R$id.export_olive_thumb_layout);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.P = (FrameLayout) findViewById7;
        View findViewById8 = view.findViewById(R$id.export_title_bar);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.Q = (BottomActionBar) findViewById8;
        int i = R$id.editor_id_text_action_cancel;
        View findViewById9 = view.findViewById(i);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        this.R = (TextView) findViewById9;
        int i2 = R$id.editor_id_text_action_done;
        View findViewById10 = view.findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
        this.S = (TextView) findViewById10;
        View findViewById11 = view.findViewById(R$id.video_cover_view);
        Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
        VideoOliveCoverView videoOliveCoverView = (VideoOliveCoverView) findViewById11;
        View findViewById12 = view.findViewById(R$id.video_thumb_view);
        Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
        GalleryVideoThumbnailView galleryVideoThumbnailView = (GalleryVideoThumbnailView) findViewById12;
        BottomActionBar bottomActionBar = null;
        if (galleryVideoThumbnailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
            galleryVideoThumbnailView = null;
        }
        galleryVideoThumbnailView.addOnLayoutChangeListener(this.a0);
        ExportPlayBackView exportPlayBackView = this.G;
        if (exportPlayBackView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exportPlayBackView");
            exportPlayBackView = null;
        }
        exportPlayBackView.setOnClickListener(this);
        TextView textView = this.R;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView = null;
        }
        textView.setOnClickListener(this);
        TextView textView2 = this.S;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDone");
            textView2 = null;
        }
        textView2.setOnClickListener(this);
        ArrayList arrayList = new ArrayList();
        ExportPlayBackView exportPlayBackView2 = this.G;
        if (exportPlayBackView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exportPlayBackView");
            exportPlayBackView2 = null;
        }
        boolean z = true;
        ObjectAnimator a2 = od6.a(exportPlayBackView2, 200, true);
        FrameLayout frameLayout = this.P;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("thumbLayout");
            frameLayout = null;
        }
        ObjectAnimator a3 = od6.a(frameLayout, 200, true);
        BottomActionBar bottomActionBar2 = this.Q;
        if (bottomActionBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomActionBar");
            bottomActionBar2 = null;
        }
        ObjectAnimator a4 = od6.a(bottomActionBar2, 200, true);
        arrayList.add(a2);
        arrayList.add(a3);
        arrayList.add(a4);
        od6.b(arrayList, 200, null);
        BottomActionBar bottomActionBar3 = this.Q;
        if (bottomActionBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomActionBar");
            bottomActionBar3 = null;
        }
        bottomActionBar3.setIsDrawTips(false);
        BottomActionBar bottomActionBar4 = this.Q;
        if (bottomActionBar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomActionBar");
            bottomActionBar4 = null;
        }
        bottomActionBar4.setTitle(getString(R$string.videoeditor_editor_export_olive));
        BottomActionBar bottomActionBar5 = this.Q;
        if (bottomActionBar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomActionBar");
        } else {
            bottomActionBar = bottomActionBar5;
        }
        TextView textView3 = bottomActionBar.f15682a;
        if (textView3 != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView3.getLayoutParams();
            if (textView3.getVisibility() != 0 || TextUtils.isEmpty(textView3.getText())) {
                z = false;
            }
            if (z) {
                layoutParams.addRule(16, i2);
                layoutParams.addRule(17, i);
            } else {
                layoutParams.addRule(16, R$id.editor_id_action_done);
                layoutParams.addRule(17, R$id.editor_id_action_cancel);
            }
            textView3.setLayoutParams(layoutParams);
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.videoeditor_editor_exportolive_layout;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        G2(bVar);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        e8k.g();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, com.oplus.gallery.foundation.ui.BaseUiFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
    }
}
