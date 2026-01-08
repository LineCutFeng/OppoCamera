package com.oplus.gallery.videoeditorpage.widget.colorpicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.uk4;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.widget.colorpicker.ColorPickerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ColorPickerAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerAdapter$ViewHolder;", "ViewHolder", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ColorPickerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15910a;
    public final List<uk4> b;
    public int c;
    public Function2<? super Integer, ? super uk4, Unit> d;

    /* compiled from: ColorPickerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/colorpicker/ColorPickerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final ColorPickerItemView f15911a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.color_picker_item_view);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f15911a = (ColorPickerItemView) findViewById;
        }
    }

    public ColorPickerAdapter() {
        throw null;
    }

    public ColorPickerAdapter(Context context) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "items");
        this.f15910a = context;
        this.b = arrayList;
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        boolean z;
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        uk4 uk4 = this.b.get(i);
        ColorPickerItemView colorPickerItemView = viewHolder2.f15911a;
        colorPickerItemView.setItemData(uk4);
        if (i == this.c) {
            z = true;
        } else {
            z = false;
        }
        colorPickerItemView.setSelected(z);
        viewHolder2.itemView.setOnClickListener(new View.OnClickListener(i, uk4) { // from class: com.oplus.aiunit.vision.tk4
            public final /* synthetic */ int b;
            public final /* synthetic */ uk4 c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2;
                ColorPickerAdapter colorPickerAdapter = ColorPickerAdapter.this;
                Intrinsics.checkNotNullParameter(colorPickerAdapter, "this$0");
                uk4 uk42 = this.c;
                Intrinsics.checkNotNullParameter(uk42, "$item");
                int i3 = this.b;
                if (colorPickerAdapter.z(i3) && i3 != (i2 = colorPickerAdapter.c)) {
                    colorPickerAdapter.c = i3;
                    if (colorPickerAdapter.z(i2)) {
                        colorPickerAdapter.notifyItemChanged(i2);
                    }
                    colorPickerAdapter.notifyItemChanged(colorPickerAdapter.c);
                }
                Function2<? super Integer, ? super uk4, Unit> function2 = colorPickerAdapter.d;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(i3), uk42);
                }
            }
        });
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f15910a).inflate(R$layout.videoeditor_color_picker_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(inflate);
    }

    public final boolean z(int i) {
        if (i < 0 || i >= this.b.size()) {
            return false;
        }
        return true;
    }
}
