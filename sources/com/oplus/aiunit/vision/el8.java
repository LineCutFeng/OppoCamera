package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class el8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3742a;

    public /* synthetic */ el8(int i) {
        this.f3742a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3742a) {
            case 0:
                return GalleryOpenProvider.s();
            case 1:
                int[] iArr = SearchActivity.o0;
                return "onActivityResult, get base permission.";
            default:
                return "[generateResult] invalid index!";
        }
    }
}
