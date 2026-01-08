package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class exe implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3886a;

    public /* synthetic */ exe(int i) {
        this.f3886a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3886a) {
            case 0:
                return "run, cancel";
            case 1:
                List<String> list = q64.f8820a;
                return "decodeThumbnail";
            default:
                return GalleryOpenProvider.x();
        }
    }
}
