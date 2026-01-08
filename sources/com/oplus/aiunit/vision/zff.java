package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Runnable.kt */
@SourceDebugExtension({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection\n*L\n1#1,18:1\n1248#2,2:19\n*E\n"})
/* loaded from: classes9.dex */
public final class zff implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoContainerSection f12977a;
    public final /* synthetic */ boolean b;

    public zff(PhotoContainerSection photoContainerSection, boolean z) {
        this.f12977a = photoContainerSection;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12977a.l0(this.b);
    }
}
