package com.oplus.gallery.sharepage.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.oplus.aiunit.vision.h7k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShareGalleryRecyclerAdapter.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/ShareGalleryRecyclerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareGalleryRecyclerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGalleryRecyclerAdapter.kt\ncom/oplus/gallery/sharepage/widget/ShareGalleryRecyclerAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,99:1\n147#2,8:100\n147#2,8:108\n147#2,8:116\n147#2,8:124\n147#2,8:132\n*S KotlinDebug\n*F\n+ 1 ShareGalleryRecyclerAdapter.kt\ncom/oplus/gallery/sharepage/widget/ShareGalleryRecyclerAdapter\n*L\n49#1:100,8\n52#1:108,8\n54#1:116,8\n58#1:124,8\n60#1:132,8\n*E\n"})
/* loaded from: classes10.dex */
public abstract class ShareGalleryRecyclerAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {

    /* renamed from: a  reason: collision with root package name */
    public ShareGalleryRecyclerView f15505a;
    public final h7k b = new h7k(this);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f15505a = (ShareGalleryRecyclerView) recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH vh, int i, List<Object> list) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(vh, "holder");
        Intrinsics.checkNotNullParameter(list, "payloads");
        super.onBindViewHolder(vh, i, list);
        boolean z3 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (i == getItemCount() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                z3 = false;
            }
        }
        h7k h7k = this.b;
        if (z3) {
            View view = vh.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            z(view);
            vh.itemView.addOnLayoutChangeListener(h7k);
            return;
        }
        vh.itemView.removeOnLayoutChangeListener(h7k);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f15505a = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x009a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(android.view.View r8) {
        /*
        // Method dump skipped, instructions count: 274
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerAdapter.z(android.view.View):void");
    }
}
