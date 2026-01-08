package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class zgb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12988a;

    public /* synthetic */ zgb(int i) {
        this.f12988a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f12988a) {
            case 0:
                return "onReload, LabelAlbum is null !";
            case 1:
                int[] iArr = SearchActivity.o0;
                return "updateAndesSearchState true";
            default:
                return "[generateResult] result name is empty";
        }
    }
}
