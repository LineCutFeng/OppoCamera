package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.tjf;
import com.oplus.gallery.photo_page.ui.section.playback.overlay.PhotoPlaybackOverlay;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class spg implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10031a;
    public final /* synthetic */ Object b;

    public /* synthetic */ spg(Object obj, int i) {
        this.f10031a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f10031a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                PhotoPlaybackOverlay photoPlaybackOverlay = (PhotoPlaybackOverlay) obj2;
                qch qch = (qch) obj;
                Intrinsics.checkNotNullParameter(photoPlaybackOverlay, "this$0");
                if (qch == null) {
                    photoPlaybackOverlay.f();
                } else if (qch.a(photoPlaybackOverlay.k)) {
                    photoPlaybackOverlay.j(qch, false);
                }
                photoPlaybackOverlay.k = qch;
                return;
            default:
                c cVar = (c) obj2;
                tjf.c cVar2 = (tjf.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                Intrinsics.checkNotNullParameter(cVar2, "it");
                kg8.c("PhotoFuncViewModel", 3, new wsf(cVar2));
                cVar.p();
                cVar.j();
                return;
        }
    }
}
