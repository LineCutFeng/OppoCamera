package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareGalleryAdapter.kt */
/* loaded from: classes10.dex */
public final class d7k extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryAdapter f3146a;

    public d7k(ShareGalleryAdapter shareGalleryAdapter) {
        this.f3146a = shareGalleryAdapter;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f3146a.f);
    }
}
