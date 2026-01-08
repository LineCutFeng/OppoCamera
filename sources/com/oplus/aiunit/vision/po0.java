package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class po0 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8585a;

    public /* synthetic */ po0(int i) {
        this.f8585a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8585a) {
            case 0:
                return "getAllAlbumsToCloud: albums is null";
            case 1:
                return "[getAllPoiAddress] Query all addresses keywords error";
            default:
                return GalleryOpenProvider.i();
        }
    }
}
