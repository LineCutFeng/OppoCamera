package com.oplus.aiunit.vision;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n*L\n1#1,432:1\n2028#2,2:433\n*E\n"})
/* loaded from: classes9.dex */
public final class ejf implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f3712a;
    public final /* synthetic */ PhotoContainerSection b;

    public ejf(PhotoPager photoPager, PhotoContainerSection photoContainerSection) {
        this.f3712a = photoPager;
        this.b = photoContainerSection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.E0(new ColorDrawable(ViewCompat.MEASURED_STATE_MASK), null);
    }
}
