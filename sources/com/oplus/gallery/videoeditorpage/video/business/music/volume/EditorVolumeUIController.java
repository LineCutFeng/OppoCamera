package com.oplus.gallery.videoeditorpage.video.business.music.volume;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.yfj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;

/* loaded from: classes11.dex */
public class EditorVolumeUIController extends EditorTrackBaseUIController<Object> {
    public a A;
    public COUISeekBar B;
    public AppCompatTextView C;
    public final d6a z;

    /* loaded from: classes11.dex */
    public interface a {
        void m(float f);

        void v();
    }

    public EditorVolumeUIController(Context context, EditorControlView editorControlView, du6 du6, igm igm, d6a d6a) {
        super(context, editorControlView, du6, igm);
        this.c = context;
        this.z = d6a;
        kg8.b("EditorVolumeUIController", 3, "EditorVolumeUIController,mCurClip=" + d6a);
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final int C(@NonNull AppUiResponder.b bVar) {
        return R$layout.videoeditor_music_track_menu_volume_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void O() {
        super.O();
        this.B = (COUISeekBar) this.i.findViewById(R$id.seek_volume);
        this.C = (AppCompatTextView) this.i.findViewById(R$id.tv_progress_value);
        ((AppCompatTextView) this.i.findViewById(R$id.tv_progress)).setText(T());
        this.B.setMax(200);
        this.B.setOnSeekBarChangeListener(new b(this));
        n0();
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorTrackBaseUIController, com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final void P() {
        super.P();
        COUISeekBar cOUISeekBar = this.B;
        if (cOUISeekBar != null) {
            cOUISeekBar.setOnSeekBarChangeListener(null);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int Q() {
        return R$id.overlap_container;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final int T() {
        if (this.z instanceof ipa) {
            return R$string.videoeditor_str_resource_volume;
        }
        return R$string.videoeditor_volume;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController
    public final boolean Y() {
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        n0();
    }

    public final void n0() {
        ConstraintLayout constraintLayout = (ConstraintLayout) this.i.findViewById(R$id.volume_seekbar_container);
        if (constraintLayout != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) constraintLayout.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
            if (yfj.v(this.c)) {
                Context context = this.c;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = yfj.t(context.getResources().getDisplayMetrics().widthPixels, context);
            }
        }
    }
}
