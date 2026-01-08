package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoPlaybackSection.kt */
/* loaded from: classes9.dex */
public final class grg<T> implements FlowCollector {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPlaybackSection f4719a;

    public grg(PhotoPlaybackSection photoPlaybackSection) {
        this.f4719a = photoPlaybackSection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0092  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.jj5 r7 = (com.oplus.aiunit.vision.jj5) r7
            int r7 = com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection.B
            com.oplus.gallery.photo_page.ui.section.playback.PhotoPlaybackSection r6 = r6.f4719a
            java.lang.Object r7 = r6.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r7 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r7
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r7 = r7.H()
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.jj5> r7 = r7.f
            java.lang.Object r7 = r7.getValue()
            com.oplus.aiunit.vision.jj5 r7 = (com.oplus.aiunit.vision.jj5) r7
            if (r7 != 0) goto L_0x001c
            goto L_0x00c7
        L_0x001c:
            kotlin.Lazy r8 = r6.A
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x002c
            goto L_0x00c7
        L_0x002c:
            r8 = 1
            java.lang.String r0 = ""
            java.lang.String r1 = "codecType"
            java.lang.String r2 = "<this>"
            r3 = 0
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r4 = r7.f5920a
            if (r4 == 0) goto L_0x004f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            com.oplus.gallery.foundation.util.collections.ExtraMap r5 = r4.k
            java.lang.String r5 = r5.getString(r1, r0)
            boolean r5 = com.oplus.aiunit.vision.t0d.g(r5)
            if (r5 != 0) goto L_0x004d
            boolean r4 = r4.j()
            if (r4 == 0) goto L_0x004f
        L_0x004d:
            r4 = r8
            goto L_0x0050
        L_0x004f:
            r4 = r3
        L_0x0050:
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r7 = r7.b
            if (r7 == 0) goto L_0x006c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            com.oplus.gallery.foundation.util.collections.ExtraMap r2 = r7.k
            java.lang.String r0 = r2.getString(r1, r0)
            boolean r0 = com.oplus.aiunit.vision.t0d.g(r0)
            if (r0 != 0) goto L_0x006b
            boolean r7 = r7.j()
            if (r7 == 0) goto L_0x006a
            goto L_0x006b
        L_0x006a:
            r8 = r3
        L_0x006b:
            r3 = r8
        L_0x006c:
            if (r4 != 0) goto L_0x0071
            if (r3 != 0) goto L_0x0071
            goto L_0x00c7
        L_0x0071:
            android.content.Context r6 = r6.B()
            if (r6 == 0) goto L_0x00c7
            android.content.Context r6 = r6.getApplicationContext()
            boolean r7 = r6 instanceof com.oplus.gallery.framework.app.GalleryApplication
            r8 = 0
            if (r7 == 0) goto L_0x0083
            com.oplus.gallery.framework.app.GalleryApplication r6 = (com.oplus.gallery.framework.app.GalleryApplication) r6
            goto L_0x0084
        L_0x0083:
            r6 = r8
        L_0x0084:
            if (r6 == 0) goto L_0x008d
            java.lang.Class<com.oplus.aiunit.vision.pba> r7 = com.oplus.aiunit.vision.pba.class
            java.lang.AutoCloseable r6 = r6.a(r7)
            goto L_0x008e
        L_0x008d:
            r6 = r8
        L_0x008e:
            com.oplus.aiunit.vision.pba r6 = (com.oplus.aiunit.vision.pba) r6
            if (r6 == 0) goto L_0x00c7
            r7 = 12000(0x2ee0, float:1.6816E-41)
            r0 = 500(0x1f4, double:2.47E-321)
            if (r3 == 0) goto L_0x00b1
            com.oplus.gallery.framework.abilities.hardware.f r2 = r6.v5()     // Catch: all -> 0x00c0
            if (r2 == 0) goto L_0x00a3
            com.oplus.gallery.framework.abilities.hardware.IScreen$EdrScene r3 = com.oplus.gallery.framework.abilities.hardware.IScreen.EdrScene.IMAGE_EDR_EXIT     // Catch: all -> 0x00c0
            r2.c(r3, r7, r0)     // Catch: all -> 0x00c0
        L_0x00a3:
            com.oplus.gallery.framework.abilities.hardware.f r7 = r6.v5()     // Catch: all -> 0x00c0
            if (r7 == 0) goto L_0x00bc
            com.oplus.gallery.framework.abilities.hardware.IScreen$EdrScene r2 = com.oplus.gallery.framework.abilities.hardware.IScreen.EdrScene.IMAGE_EDR_ENTER     // Catch: all -> 0x00c0
            r3 = 2100(0x834, float:2.943E-42)
            r7.c(r2, r3, r0)     // Catch: all -> 0x00c0
            goto L_0x00bc
        L_0x00b1:
            com.oplus.gallery.framework.abilities.hardware.f r2 = r6.v5()     // Catch: all -> 0x00c0
            if (r2 == 0) goto L_0x00bc
            com.oplus.gallery.framework.abilities.hardware.IScreen$EdrScene r3 = com.oplus.gallery.framework.abilities.hardware.IScreen.EdrScene.IMAGE_EDR_EXIT     // Catch: all -> 0x00c0
            r2.c(r3, r7, r0)     // Catch: all -> 0x00c0
        L_0x00bc:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r6, r8)
            goto L_0x00c7
        L_0x00c0:
            r7 = move-exception
            throw r7     // Catch: all -> 0x00c2
        L_0x00c2:
            r8 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r6, r7)
            throw r8
        L_0x00c7:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.grg.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
