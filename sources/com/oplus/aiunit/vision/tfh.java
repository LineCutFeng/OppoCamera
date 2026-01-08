package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.searchpage.SearchResultFragment;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class tfh implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10332a;

    public /* synthetic */ tfh(int i) {
        this.f10332a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10332a) {
            case 0:
                return "[insertGeoDirectly] Query the same address";
            case 1:
                return GalleryOpenProvider.L();
            case 2:
                int i = SearchResultFragment.E0;
                return "stopAIAsk, not support andes search or mAIAskContainer is null";
            default:
                return "decodeFileDescriptor";
        }
    }
}
