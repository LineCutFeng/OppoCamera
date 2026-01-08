package com.oplus.gallery.videoeditorpage.memories.business.data;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qf3;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.xb5;
import com.oplus.aiunit.vision.xw1;
import com.oplus.aiunit.vision.y5m;
import com.oplus.aiunit.vision.zta;
import com.oplus.aiunit.vision.zv0;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import java.util.List;
import java.util.UUID;

/* loaded from: classes11.dex */
public class EditorAssetsMenuAdapter<T extends sl6> extends EditorMenuAdapter<T> {
    public final int q;

    public EditorAssetsMenuAdapter(List list, Context context) {
        super(context, list);
        this.q = 0;
        this.q = 0;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        int i2 = this.q;
        if (i2 == 0) {
            return R$layout.videoeditor_editor_menu_assets_item_layout;
        }
        return i2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: com.oplus.aiunit.vision.sl6 */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        zta.a aVar;
        Bitmap bitmap;
        ViewGroup viewGroup = (ViewGroup) baseRecycleViewHolder.itemView;
        if (sl6.getViewId() == -1) {
            viewGroup.setId(View.generateViewId());
        } else {
            viewGroup.setId(sl6.getViewId());
        }
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_name);
        if (sl6.getName() != null && !sl6.getName().isEmpty()) {
            textView.setText(sl6.getName());
        } else if (sl6.getTextId() != 0) {
            textView.setText(sl6.getTextId());
        } else {
            textView.setText(sl6.getText());
        }
        int i2 = R$dimen.videoeditor_menu_item_text_height;
        boolean z = true;
        if (this.n == 1) {
            i2 = R$dimen.videoeditor_menu_item_text_height_landscape;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.height = this.d.getResources().getDimensionPixelOffset(i2);
        textView.setLayoutParams(layoutParams);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(47);
        editorMenuItemView.setSelectedDrawFlag(127);
        Bitmap image = sl6.getImage();
        if (image != null) {
            editorMenuItemView.c(image, null);
        }
        if (sl6.getIconResId() != 0) {
            editorMenuItemView.setIconResource(sl6.getIconResId());
        }
        editorMenuItemView.setDrawBackgroundColor(true);
        editorMenuItemView.setDrawForegroundColor(true);
        editorMenuItemView.setCenterText(sl6.getCenterText());
        editorMenuItemView.setTextColor(sl6.getTextColor());
        if (sl6 instanceof Item) {
            zta c = zta.c();
            c.getClass();
            editorMenuItemView.setTag(sl6);
            zv0 zv0 = new zv0(editorMenuItemView);
            synchronized (c) {
                if (sl6.toString() != null) {
                    kg8.e("BaseThumbnailLoader", "start item: " + sl6.toString(), null);
                }
                aVar = new zta.a();
                String str = sl6.toString();
                synchronized (c) {
                    bitmap = xw1.h.get(str);
                }
            }
            if (bitmap != null) {
                kg8.e("BaseThumbnailLoader", "start getBitmapFromMemoryCache,bitmap:  " + bitmap, null);
                c.f.post(new qf3(2, zv0, sl6, bitmap));
            } else {
                y5m y5m = new y5m();
                y5m.f12418a = sl6;
                y5m.b = zv0;
                String obj = sl6.toString();
                if (TextUtils.isEmpty(obj)) {
                    y5m.c = UUID.randomUUID().toString();
                } else {
                    y5m.c = obj;
                }
                xw1.a aVar2 = new xw1.a(c.f, c.d, y5m, aVar);
                if (!c.f12295a.contains(aVar2)) {
                    c.f12295a.addLast(aVar2);
                    c.c.put(sl6, aVar2);
                } else {
                    synchronized (aVar2) {
                        synchronized (aVar2) {
                            if (aVar2.f8344a != 2) {
                                z = false;
                            }
                        }
                    }
                    if (z) {
                        aVar2.f8344a = 0;
                    }
                }
                if (!(zv0 instanceof xb5)) {
                    c.b();
                } else {
                    xb5 xb5 = (xb5) zv0;
                    throw null;
                }
            }
        }
        editorMenuItemView.setDrawForegroundColor(false);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final EditorMenuItemView T(BaseRecycleViewHolder baseRecycleViewHolder) {
        return (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final TextView U(BaseRecycleViewHolder baseRecycleViewHolder) {
        return (TextView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_name);
    }
}
