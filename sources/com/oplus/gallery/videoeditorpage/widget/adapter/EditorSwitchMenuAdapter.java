package com.oplus.gallery.videoeditorpage.widget.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rw6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorSwitchMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/adapter/EditorSwitchMenuAdapter;", "Lcom/oplus/gallery/videoeditorpage/widget/adapter/VideoEditorMenuAdapter;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class EditorSwitchMenuAdapter extends VideoEditorMenuAdapter {
    public final float q;
    public final float r;
    public final float s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;

    /* compiled from: EditorSwitchMenuAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "bindData. menuItemView is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSwitchMenuAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "menuItemListData");
        Resources resources = context.getResources();
        int i = R$dimen.base_editor_menu_state_disable_alpha;
        this.q = resources.getFloat(i);
        this.r = resources.getFloat(i);
        this.s = resources.getFloat(R$dimen.base_editor_menu_state_default_alpha);
        this.t = resources.getColor(R$color.adjust_editor_menu_item_mask, null);
        this.u = resources.getColor(R$color.adjust_editor_menu_item_normal_mask, null);
        resources.getColor(R$color.adjust_editor_menu_item_progress_undone_color, null);
        resources.getColor(R$color.adjust_editor_menu_item_normal_progress_undone_color, null);
        this.v = e0m.a(context);
        this.w = resources.getColor(com.oplus.gallery.videoeditorpage.R$color.videoeditor_video_editor_bg, null);
        this.x = e0m.b(context);
        this.y = resources.getColor(com.oplus.gallery.videoeditorpage.R$color.editor_caption_color_hint, null);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder = new EditorViewAlphaAnimViewHolder(view, new rw6(), new go6());
        V(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.v(true);
        editorViewAlphaAnimViewHolder.i(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.m(this.q);
        editorViewAlphaAnimViewHolder.C(this.r);
        editorViewAlphaAnimViewHolder.s(this.s);
        return editorViewAlphaAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public int D(int i) {
        return R$layout.base_editor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView T = T(baseRecycleViewHolder);
        if (T != null) {
            T.setNormalDrawFlag(AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL);
            T.setSelectedDrawFlag(147);
            boolean z = true;
            T.setDrawBackgroundColor(true);
            X(baseRecycleViewHolder, i, sl6, T);
            TextView U = U(baseRecycleViewHolder);
            if (U != null) {
                if (!sl6.isSelected()) {
                    z = false;
                }
                if (!z || sl6.isDisableStyle()) {
                    i2 = this.y;
                } else {
                    i2 = this.w;
                }
                U.setTextColor(i2);
                return;
            }
            return;
        }
        kg8.s("EditorSwitchMenuAdapter", 3, null, a.INSTANCE, 4);
    }

    public int W(int i, sl6 sl6) {
        boolean z;
        if (!sl6.isDisableStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        return 2;
    }

    public void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        int i2;
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        if (editorMenuItemView.isSelected()) {
            i2 = this.t;
        } else {
            i2 = this.u;
        }
        editorMenuItemView.setItemBackgroundColor(i2);
        editorMenuItemView.setProgressUndoneColor(this.x);
        int i3 = this.v;
        editorMenuItemView.setProgressDoneColor(i3);
        editorMenuItemView.setDrawProgress(true);
        editorMenuItemView.setDrawZeroProgress(false);
        editorMenuItemView.setProgressPaintCap(Paint.Cap.ROUND);
        editorMenuItemView.setTextColor(i3);
        if (baseRecycleViewHolder != null) {
            zt1.b(baseRecycleViewHolder, W(i, sl6));
        }
    }
}
