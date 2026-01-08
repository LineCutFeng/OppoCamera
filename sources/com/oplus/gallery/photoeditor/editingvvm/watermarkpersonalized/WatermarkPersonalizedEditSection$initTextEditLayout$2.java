package com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkPersonalizedEditSection.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection$initTextEditLayout$2", "Landroidx/recyclerview/widget/LinearLayoutManager;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkPersonalizedEditSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkPersonalizedEditSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkpersonalized/WatermarkPersonalizedEditSection$initTextEditLayout$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3119:1\n1#2:3120\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkPersonalizedEditSection$initTextEditLayout$2 extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkPersonalizedEditSection f15114a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkPersonalizedEditSection$initTextEditLayout$2(WatermarkPersonalizedEditSection watermarkPersonalizedEditSection, int i, String str, Context context) {
        super(context);
        this.f15114a = watermarkPersonalizedEditSection;
        this.b = i;
        this.c = str;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        int i;
        List<T> list;
        WatermarkPersonalizedEditSection$initTextEditLayout$1 watermarkPersonalizedEditSection$initTextEditLayout$1 = this.f15114a.b0;
        if (watermarkPersonalizedEditSection$initTextEditLayout$1 == null || (list = watermarkPersonalizedEditSection$initTextEditLayout$1.c) == 0) {
            i = 0;
        } else {
            i = list.size();
        }
        if (this.b != WatermarkPersonalizedEditSection.i1 || i <= 1) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        if (getItemCount() > 3) {
            int i = WatermarkPersonalizedEditSection.i1;
            if (this.b == WatermarkPersonalizedEditSection.i1 && WatermarkMasterStyle.Companion.isTextStyle(this.c)) {
                return false;
            }
        }
        return super.isAutoMeasureEnabled();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getItemCount() > 3) {
            int i3 = WatermarkPersonalizedEditSection.i1;
            if (this.b == WatermarkPersonalizedEditSection.i1 && WatermarkMasterStyle.Companion.isTextStyle(this.c)) {
                Integer num = (Integer) this.f15114a.a1.getValue();
                if (num != null) {
                    setMeasuredDimension(i, num.intValue());
                    return;
                }
                return;
            }
        }
        super.onMeasure(recycler, state, i, i2);
    }
}
