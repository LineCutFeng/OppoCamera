package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.oplus.aiunit.vision.qn6;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuThumbAdapter.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/gifsynthesis/addphoto/adapter/PhotoMenuThumbAdapter$onCreateViewHolder$holder$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorViewAlphaAnimViewHolder;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PhotoMenuThumbAdapter$onCreateViewHolder$holder$1 extends EditorViewAlphaAnimViewHolder {
    public final /* synthetic */ ImageView e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMenuThumbAdapter$onCreateViewHolder$holder$1(View view, ImageView imageView, qn6 qn6) {
        super(view, qn6, null);
        this.e = imageView;
        Intrinsics.checkNotNull(view);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder, com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
    public final void z(Object obj) {
        Drawable foreground;
        Intrinsics.checkNotNullParameter(obj, "value");
        if ((obj instanceof Integer) && (foreground = this.e.getForeground()) != null) {
            foreground.setAlpha(((Number) obj).intValue());
        }
    }
}
