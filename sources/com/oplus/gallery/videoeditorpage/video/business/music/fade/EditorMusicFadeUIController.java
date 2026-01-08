package com.oplus.gallery.videoeditorpage.video.business.music.fade;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBindings;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicFadeLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorMusicFadeUIController.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/music/fade/EditorMusicFadeUIController;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorTrackBaseUIController;", "", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorMusicFadeUIController extends EditorTrackBaseUIController<Object> {
    public VideoeditorMusicFadeLayoutBinding A;
    public final a z;

    /* compiled from: EditorMusicFadeUIController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void J(boolean z);

        void s(long j, long j2);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorMusicFadeUIController(Context context, a aVar, EditorControlView editorControlView, du6 du6, igm igm) {
        super(context, editorControlView, du6, igm);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "onSeekBarChangeListener");
        Intrinsics.checkNotNullParameter(editorControlView, "rootView");
        Intrinsics.checkNotNullParameter(du6, "state");
        this.z = aVar;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        return R$layout.videoeditor_music_fade_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        View view = this.i;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R$id.rl_fade_in;
        if (((RelativeLayout) ViewBindings.findChildViewById(view, i)) != null) {
            i = R$id.rl_fade_out;
            if (((RelativeLayout) ViewBindings.findChildViewById(view, i)) != null) {
                i = R$id.seek_bar_container;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout2 != null) {
                    i = R$id.seek_fade_in;
                    COUISeekBar cOUISeekBar = (COUISeekBar) ViewBindings.findChildViewById(view, i);
                    if (cOUISeekBar != null) {
                        i = R$id.seek_fade_out;
                        COUISeekBar cOUISeekBar2 = (COUISeekBar) ViewBindings.findChildViewById(view, i);
                        if (cOUISeekBar2 != null) {
                            i = R$id.tv_in;
                            if (((TextView) ViewBindings.findChildViewById(view, i)) != null) {
                                i = R$id.tv_in_value;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R$id.tv_out;
                                    if (((TextView) ViewBindings.findChildViewById(view, i)) != null) {
                                        i = R$id.tv_out_value;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            VideoeditorMusicFadeLayoutBinding videoeditorMusicFadeLayoutBinding = new VideoeditorMusicFadeLayoutBinding(constraintLayout, constraintLayout2, cOUISeekBar, cOUISeekBar2, textView, textView2);
                                            this.A = videoeditorMusicFadeLayoutBinding;
                                            cOUISeekBar.setOnSeekBarChangeListener(new b(videoeditorMusicFadeLayoutBinding, this, cOUISeekBar));
                                            cOUISeekBar2.setOnSeekBarChangeListener(new c(videoeditorMusicFadeLayoutBinding, this, cOUISeekBar2));
                                            n0();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        return R$string.videoeditor_fade;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        n0();
    }

    public final void n0() {
        ConstraintLayout constraintLayout;
        VideoeditorMusicFadeLayoutBinding videoeditorMusicFadeLayoutBinding = this.A;
        if (videoeditorMusicFadeLayoutBinding != null && (constraintLayout = videoeditorMusicFadeLayoutBinding.b) != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            layoutParams.width = -1;
            Context context = this.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            if (yfj.v(context)) {
                Context context2 = this.c;
                Intrinsics.checkNotNullExpressionValue(context2, "mContext");
                layoutParams.width = yfj.t(this.c.getResources().getDisplayMetrics().widthPixels, context2);
            }
        }
    }
}
