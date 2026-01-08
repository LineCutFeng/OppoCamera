package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.searchpage.SearchResultFragment;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class lk8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6810a;

    public /* synthetic */ lk8(int i) {
        this.f6810a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6810a) {
            case 0:
                return GalleryOpenProvider.p();
            case 1:
                int i = SearchResultFragment.E0;
                return "initAISearchLayout, repeat";
            default:
                return "decodeFileDescriptor";
        }
    }
}
