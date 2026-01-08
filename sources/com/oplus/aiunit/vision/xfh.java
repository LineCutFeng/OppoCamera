package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xfh implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12096a;

    public /* synthetic */ xfh(int i) {
        this.f12096a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f12096a) {
            case 0:
                return "getAllImageForPoiScanFromLocalMedia, cursor is null or empty";
            default:
                return GalleryOpenProvider.G();
        }
    }
}
