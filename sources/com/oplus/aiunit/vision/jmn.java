package com.oplus.aiunit.vision;

import android.media.MediaCodec;
import android.view.animation.PathInterpolator;
import androidx.core.view.ViewKt;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class jmn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5959a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jmn(Object obj, int i) {
        this.f5959a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5959a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ViewKt.a((Function0) obj);
                return;
            case 1:
                PhotoPagerSection photoPagerSection = (PhotoPagerSection) obj;
                PathInterpolator pathInterpolator = PhotoPagerSection.X;
                Intrinsics.checkNotNullParameter(photoPagerSection, "this$0");
                asf d = e7j.d(photoPagerSection.D().H());
                if (d != null) {
                    photoPagerSection.N0(d);
                    return;
                }
                return;
            case 2:
                eh6 eh6 = (eh6) obj;
                ((j97) eh6.g).c.b.f11340a = new pil(eh6.q.A.getUpdateImagePack().c());
                if (eh6.g.L(eh6.r) == 7) {
                    eh6.f.post(new b73(eh6, 1));
                    return;
                }
                return;
            case 3:
                ((q6d) obj).U();
                return;
            default:
                ((MediaCodec) obj).start();
                return;
        }
    }
}
