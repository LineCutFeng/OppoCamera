package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ratio;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.l49;
import com.oplus.aiunit.vision.m49;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.photoeditor.R$array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GifSynthesisRatioUIController.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/gifsynthesis/ratio/GifSynthesisRatioUIController$initTabView$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGifSynthesisRatioUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisRatioUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ratio/GifSynthesisRatioUIController$initTabView$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,241:1\n262#2,2:242\n*S KotlinDebug\n*F\n+ 1 GifSynthesisRatioUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/ratio/GifSynthesisRatioUIController$initTabView$1\n*L\n113#1:242,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GifSynthesisRatioUIController$initTabView$1 extends EditorMenuAdapter<sl6> {
    public final float q = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);
    public final int r = this.d.getColor(R$color.base_editor_menu_item_mask);
    public final /* synthetic */ l49 s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifSynthesisRatioUIController$initTabView$1(l49 l49, Context context, ArrayList<sl6> arrayList) {
        super(context, arrayList);
        this.s = l49;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.q);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null) {
            editorMenuItemView.setForceDrawOutBorder(true);
        }
        editorMenuItemBorderAnimViewHolder.f(new m49(this, editorMenuItemView));
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        super.z(baseRecycleViewHolder, i, sl6);
        int i2 = R$id.base_editorMenuItem_item_name;
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(i2);
        Intrinsics.checkNotNullExpressionValue(textView, "getNameTextView(...)");
        textView.setVisibility(0);
        l49 l49 = this.s;
        l49.getClass();
        int i3 = 2;
        if (i > 0) {
            TextView textView2 = (TextView) baseRecycleViewHolder.findViewById(i2);
            Context context = l49.c;
            Intrinsics.checkNotNullExpressionValue(context, "mContext");
            String string = context.getString(R$string.base_talkback_ratio);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String[] stringArray = context.getResources().getStringArray(R$array.picture_gif_ratio_pairs);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str : stringArray) {
                Intrinsics.checkNotNull(str);
                List list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String format = String.format(string, Arrays.copyOf(new Object[]{(String) list.get(0), (String) list.get(1)}, 2));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                arrayList.add(format);
            }
            textView2.setContentDescription(((String[]) arrayList.toArray(new String[0]))[i - 1]);
        }
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(47);
        editorMenuItemView.setSelectedDrawFlag(127);
        if (editorMenuItemView.isSelected()) {
            i3 = 1;
        }
        zt1.b(baseRecycleViewHolder, i3);
    }
}
