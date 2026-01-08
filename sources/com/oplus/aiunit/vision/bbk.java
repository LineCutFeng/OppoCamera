package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 ShareViewBinding.kt\ncom/oplus/gallery/sharepage/view/ShareViewBinding\n*L\n1#1,432:1\n690#2,2:433\n*E\n"})
/* loaded from: classes10.dex */
public final class bbk implements View.OnLayoutChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f2295a;

    public bbk(ShareViewBinding shareViewBinding) {
        this.f2295a = shareViewBinding;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        ShareGalleryAdapter shareGalleryAdapter = this.f2295a.m;
        if (shareGalleryAdapter != null) {
            shareGalleryAdapter.B();
        }
    }
}
