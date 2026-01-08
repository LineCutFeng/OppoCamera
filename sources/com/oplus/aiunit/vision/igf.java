package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$postDelayed$runnable$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n*L\n1#1,432:1\n1559#2,2:433\n*E\n"})
/* loaded from: classes9.dex */
public final class igf implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f5485a;
    public final /* synthetic */ e.b b;

    public igf(e.b bVar, PhotoContainerSection photoContainerSection) {
        this.f5485a = photoContainerSection;
        this.b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5485a.k0(this.b);
    }
}
