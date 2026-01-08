package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.videoeditorpage.R$id;

/* compiled from: PhotoMenuDataAdapter.java */
/* loaded from: classes11.dex */
public final class v6g extends EditorViewAlphaAnimViewHolder {
    public final ImageView e = (ImageView) this.itemView.findViewById(R$id.icon_image);

    public v6g(View view, qn6 qn6) {
        super(view, qn6, null);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder, com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
    public final void z(@NonNull Object obj) {
        Drawable foreground;
        if ((obj instanceof Integer) && (foreground = this.e.getForeground()) != null) {
            foreground.setAlpha(((Integer) obj).intValue());
        }
    }
}
