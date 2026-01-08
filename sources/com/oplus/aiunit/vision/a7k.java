package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$ItemViewHolder\n*L\n1#1,432:1\n72#2:433\n73#2:438\n544#3,4:434\n*E\n"})
/* loaded from: classes10.dex */
public final class a7k implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryAdapter.ItemViewHolder f1819a;

    public a7k(ShareGalleryAdapter.ItemViewHolder itemViewHolder) {
        this.f1819a = itemViewHolder;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        ShareGalleryAdapter.ItemViewHolder itemViewHolder = this.f1819a;
        itemViewHolder.D();
        itemViewHolder.getClass();
        itemViewHolder.getClass();
    }
}
