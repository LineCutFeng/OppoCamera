package com.oplus.gallery.videoeditorpage.memories.ui.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.muc;
import com.oplus.aiunit.vision.qn6;
import com.oplus.aiunit.vision.v6g;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.resource.room.bean.PhotoItem;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class PhotoMenuDataAdapter extends BaseRecyclerAdapter<PhotoItem> {
    public PhotoMenuDataAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, @NonNull View view) {
        v6g v6g = new v6g(view, new qn6());
        ImageView imageView = (ImageView) v6g.findViewById(R$id.icon_image);
        Drawable drawable = this.d.getDrawable(R$drawable.videoeditor_memories_editor_menu_photo_item_foreground);
        if (!(drawable == null || imageView == null)) {
            int alpha = Color.alpha(COUIThemeUtils.getThemeAttrColor(view.getContext(), R$attr.gColorPrimary));
            drawable.setAlpha(alpha);
            imageView.setForeground(drawable);
            v6g.v(true);
            v6g.i(v6g);
            v6g.C(0.0f);
            v6g.m(0.0f);
            v6g.s((((float) alpha) * 1.0f) / 255.0f);
        }
        return v6g;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.videoeditor_memories_editor_photo_menu_item_layout;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, PhotoItem photoItem) {
        int i2;
        PhotoItem photoItem2 = photoItem;
        ImageView imageView = (ImageView) baseRecycleViewHolder.findViewById(R$id.icon_image);
        MediaInfo mediaInfo = new MediaInfo(this.d, photoItem2.getFilePath());
        String str = mediaInfo.mUri;
        imageView.setTag(str);
        Bitmap bitmap = (Bitmap) muc.m.get(str);
        StringBuilder a2 = be8.a("bindData position = ", i, ", imageView.uri = ");
        a2.append(imageView.getTag());
        a2.append(", uri = ");
        a2.append(str);
        a2.append(", bmp = ");
        a2.append(bitmap);
        kg8.e("PhotoMenuDataAdapter", a2.toString(), null);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        } else {
            muc.j(mediaInfo, imageView);
        }
        if (photoItem2.isSelected()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }
}
