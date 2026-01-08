package com.oplus.gallery.business_lib.template.editor.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.ol6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import java.util.List;

/* loaded from: classes8.dex */
public class EditorMenuAdapter<T extends sl6> extends BaseRecyclerAdapter<T> {
    public final int o;
    public final String p;

    public EditorMenuAdapter(Context context, List<T> list) {
        super(context, list);
        this.o = context.getResources().getColor(R$color.base_white, null);
        this.p = context.getResources().getString(R$string.hint_button_talkback);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public BaseRecycleViewHolder C(int i, View view) {
        EditorAnimViewHolder editorAnimViewHolder = new EditorAnimViewHolder(view, (mla) null, new go6());
        V(editorAnimViewHolder);
        ViewCompat.setAccessibilityDelegate(view, new ol6(this));
        return editorAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public int D(int i) {
        return R$layout.base_editor_menu_item_layout;
    }

    /* renamed from: R */
    public void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        float f;
        int i2;
        ((RelativeLayout) baseRecycleViewHolder.itemView).setId(sl6.getViewId());
        TextView U = U(baseRecycleViewHolder);
        if (sl6.getTextId() != 0) {
            U.setText(sl6.getTextId());
        } else {
            U.setText(sl6.getText());
        }
        if (sl6.getTextColor() != 0) {
            U.setTextColor(sl6.getTextColor());
        } else {
            U.setTextColor(this.o);
        }
        ViewGroup.LayoutParams layoutParams = U.getLayoutParams();
        int i3 = R$dimen.base_editor_menu_item_text_height;
        if (this.n == 1) {
            layoutParams.height = -2;
        } else {
            layoutParams.height = this.d.getResources().getDimensionPixelOffset(i3);
        }
        U.setLayoutParams(layoutParams);
        View findViewById = baseRecycleViewHolder.findViewById(R$id.base_color_dot);
        if (findViewById != null) {
            if (sl6.isTopTipsShow()) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            findViewById.setVisibility(i2);
        }
        EditorMenuItemView T = T(baseRecycleViewHolder);
        T.setNormalDrawFlag(43);
        T.setSelectedDrawFlag(63);
        Bitmap image = sl6.getImage();
        if (image != null) {
            T.setImageIcon(image);
        }
        if (sl6.getIconResId() != 0) {
            T.setIconResource(sl6.getIconResId());
        }
        T.setDrawBackgroundColor(true);
        T.setDrawForegroundColor(true);
        T.setCenterText(sl6.getCenterText());
        if (sl6.getLoadProgress() != sl6.getOldLoadProgress()) {
            T.d(sl6.getOldLoadProgress(), sl6.getLoadProgress());
        } else {
            if (!sl6.isDisableStyle()) {
                f = sl6.getLoadProgress();
            } else {
                f = 0.0f;
            }
            T.setProgress(f);
        }
        T.setDrawCenterIcon(TextUtils.isEmpty(sl6.getCenterText()));
        T.setTextColor(sl6.getTextColor());
    }

    public View S(View view) {
        View findViewById;
        if (!(view instanceof ViewGroup) || (findViewById = view.findViewById(R$id.base_editorMenuItem_item_icon)) == null) {
            return view;
        }
        return findViewById;
    }

    public EditorMenuItemView T(BaseRecycleViewHolder baseRecycleViewHolder) {
        return (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
    }

    public TextView U(BaseRecycleViewHolder baseRecycleViewHolder) {
        return (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name);
    }

    public final void V(EditorAnimViewHolder editorAnimViewHolder) {
        View view = editorAnimViewHolder.itemView;
        editorAnimViewHolder.j(S(view));
        view.setOnTouchListener(new View.OnTouchListener(editorAnimViewHolder) { // from class: com.oplus.aiunit.vision.nl6

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ BaseRecycleViewHolder f7639a;

            {
                this.f7639a = r1;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                BaseRecycleViewHolder baseRecycleViewHolder = this.f7639a;
                if (action == 0) {
                    ((zia) baseRecycleViewHolder).e();
                    return false;
                } else if (action != 1 && action != 3) {
                    return false;
                } else {
                    ((zia) baseRecycleViewHolder).l();
                    return false;
                }
            }
        });
    }
}
