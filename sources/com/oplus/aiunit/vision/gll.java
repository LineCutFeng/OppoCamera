package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gll implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4633a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gll(Object obj, int i) {
        this.f4633a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f4633a;
        Object obj = this.b;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder("updateLocalDir, invalidateUpdate: ");
                return q62.a(que.b, (String) obj, sb);
            case 1:
                return GalleryOpenProvider.k((Exception) obj);
            default:
                return "getNextCover mInVideo = true, info = " + ((MediaInfo) obj);
        }
    }
}
