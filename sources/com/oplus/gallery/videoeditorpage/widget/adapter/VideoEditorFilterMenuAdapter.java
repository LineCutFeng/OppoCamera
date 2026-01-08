package com.oplus.gallery.videoeditorpage.widget.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ldn;
import com.oplus.aiunit.vision.mdn;
import com.oplus.aiunit.vision.ndn;
import com.oplus.aiunit.vision.odn;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditorFilterMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/adapter/VideoEditorFilterMenuAdapter;", "Lcom/oplus/gallery/videoeditorpage/widget/adapter/VideoEditorMenuAdapter;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class VideoEditorFilterMenuAdapter extends VideoEditorMenuAdapter {
    public final Lazy q;
    public final Lazy r = LazyKt.lazy(new odn(this));

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditorFilterMenuAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "data");
        this.q = LazyKt.lazy(new ndn(context));
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        float f;
        int i2;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        view.setId(sl6.getViewId());
        TextView U = U(baseRecycleViewHolder);
        boolean z = true;
        if (U == null) {
            kg8.s("VideoEditorFilterMenuAdapter", 3, null, mdn.INSTANCE, 4);
        } else {
            if (sl6.getTextId() != 0) {
                U.setText(sl6.getTextId());
            } else {
                U.setText(sl6.getText());
            }
            if (sl6.getTextColor() != 0) {
                U.setTextColor(sl6.getTextColor());
            } else {
                U.setTextColor(((Number) this.q.getValue()).intValue());
            }
            ViewGroup.LayoutParams layoutParams = U.getLayoutParams();
            if (this.n == 1) {
                layoutParams.height = -2;
            } else {
                layoutParams.height = ((Number) this.r.getValue()).intValue();
            }
            U.setLayoutParams(layoutParams);
        }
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
        if (T == null) {
            kg8.s("VideoEditorFilterMenuAdapter", 3, null, ldn.INSTANCE, 4);
            return;
        }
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
            z = false;
        }
        if (!z) {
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
}
