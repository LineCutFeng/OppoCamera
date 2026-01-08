package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.oplus.aiunit.vision.rah;
import com.oplus.aiunit.vision.uj3;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelector;
import com.oplus.gallery.videoeditorpage.widget.EditTimelineView;

/* loaded from: classes11.dex */
public class PipSelectorTab extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public View f15814a;
    public ImageView b;
    public View c;
    public View d;
    public a e;

    /* loaded from: classes11.dex */
    public interface a {
    }

    public PipSelectorTab(Context context) {
        super(context);
        View inflate = LayoutInflater.from(context).inflate(R$layout.engine_pip_select_tab_view, this);
        this.f15814a = inflate;
        this.b = (ImageView) inflate.findViewById(R$id.edit_pip_icon_thumb);
        this.c = this.f15814a.findViewById(R$id.icon_layout);
        this.d = this.f15814a.findViewById(R$id.edit_pip_line);
        this.c.setOnClickListener(this);
        addOnLayoutChangeListener(new rah(this));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PipSelector.c cVar;
        a aVar = this.e;
        if (aVar != null && (cVar = ((b) aVar).b.d) != null) {
            ((EditTimelineView) ((uj3) cVar).f10832a).getClass();
        }
    }

    public void setOnTabClickListener(a aVar) {
        this.e = aVar;
    }

    public void setThumbViewImage(Bitmap bitmap) {
        this.b.setImageBitmap(bitmap);
    }
}
