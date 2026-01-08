package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import com.oplus.aiunit.vision.sum;
import com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment;

/* compiled from: SelectionPreviewFragment.kt */
/* loaded from: classes8.dex */
public final class d implements SelectionPreviewFragment.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectionPreviewFragment f13397a;

    public d(SelectionPreviewFragment selectionPreviewFragment) {
        this.f13397a = selectionPreviewFragment;
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment.a
    public final void b(int i) {
        sum.a("onScroll: from bottom position ", i, "SelectionPreviewFragment", null);
        SelectionPreviewTopFragment selectionPreviewTopFragment = this.f13397a.e0;
        if (selectionPreviewTopFragment != null) {
            selectionPreviewTopFragment.G3(i, false);
        }
    }

    @Override // com.oplus.gallery.albumsetpage.selection.pictures.preview.ui.SelectionPreviewFragment.a
    public final void a(int i) {
    }
}
