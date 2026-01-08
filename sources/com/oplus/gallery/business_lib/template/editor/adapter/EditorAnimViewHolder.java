package com.oplus.gallery.business_lib.template.editor.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.ry0;
import com.oplus.aiunit.vision.zia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAnimViewHolder.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecycleViewHolder;", "Lcom/oplus/aiunit/vision/mla;", "Lcom/oplus/aiunit/vision/zia;", "Lcom/oplus/aiunit/vision/h3a;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class EditorAnimViewHolder extends BaseRecycleViewHolder implements mla, zia, h3a {
    public final mla b;
    public final zia c;

    public /* synthetic */ EditorAnimViewHolder(View view, mla mla, int i) {
        this(view, (i & 2) != 0 ? null : mla, (i & 4) != 0 ? new go6() : null);
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void e() {
        zia zia = this.c;
        if (zia != null) {
            zia.e();
        }
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void f(ry0 ry0) {
        zia zia = this.c;
        if (zia != null) {
            zia.f(ry0);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void i(EditorAnimViewHolder editorAnimViewHolder) {
        mla mla = this.b;
        if (mla != null) {
            mla.i(editorAnimViewHolder);
        }
    }

    @Override // com.oplus.aiunit.vision.krj
    public final boolean isSelected() {
        mla mla = this.b;
        if (mla != null) {
            return mla.isSelected();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void j(View view) {
        zia zia = this.c;
        if (zia != null) {
            zia.j(view);
        }
    }

    @Override // com.oplus.aiunit.vision.zia
    public final void l() {
        zia zia = this.c;
        if (zia != null) {
            zia.l();
        }
    }

    @Override // com.oplus.aiunit.vision.qz9
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        mla mla = this.b;
        if (mla != null) {
            mla.onViewRecycled(viewHolder);
        }
        zia zia = this.c;
        if (zia != null) {
            zia.onViewRecycled(viewHolder);
        }
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void setSelectedState(int i) {
        mla mla = this.b;
        if (mla != null) {
            mla.setSelectedState(i);
        }
    }

    @Override // com.oplus.aiunit.vision.mla
    public final void v(boolean z) {
        mla mla = this.b;
        if (mla != null) {
            mla.v(z);
        }
    }

    @Override // com.oplus.aiunit.vision.krj
    public final void y(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        mla mla = this.b;
        if (mla != null) {
            mla.y(i, drawable);
        }
    }

    @Override // com.oplus.aiunit.vision.h3a
    public void z(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "value");
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAnimViewHolder(View view, mla mla, zia zia) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.b = mla;
        this.c = zia;
    }
}
