package com.oplus.gallery.videoeditorpage.widget.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.videoeditorpage.R$id;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditorMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/adapter/VideoEditorMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public class VideoEditorMenuAdapter extends EditorMenuAdapter<sl6> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VideoEditorMenuAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final View S(View view) {
        View findViewById;
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (!(view instanceof ViewGroup) || (findViewById = view.findViewById(R$id.id_editorMenuItem_item_icon)) == null) {
            return view;
        }
        return findViewById;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final EditorMenuItemView T(BaseRecycleViewHolder baseRecycleViewHolder) {
        if (baseRecycleViewHolder != null) {
            return (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
        }
        return null;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final TextView U(BaseRecycleViewHolder baseRecycleViewHolder) {
        TextView textView;
        TextView textView2 = null;
        if (baseRecycleViewHolder != null) {
            textView = (TextView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_name);
        } else {
            textView = null;
        }
        if (textView instanceof TextView) {
            textView2 = textView;
        }
        if (textView2 != null) {
            textView2.setForceDarkAllowed(false);
        }
        return textView2;
    }
}
