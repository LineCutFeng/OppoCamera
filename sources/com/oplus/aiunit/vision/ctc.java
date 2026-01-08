package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.searchpage.SearchResultFragment;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ctc implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2983a;

    public /* synthetic */ ctc(int i) {
        this.f2983a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f2983a) {
            case 0:
                return "run, cancel after load";
            case 1:
                return GalleryOpenProvider.v();
            default:
                int i = SearchResultFragment.a.d;
                return "mSearchResultGuideAdapter handleListAdapter";
        }
    }
}
