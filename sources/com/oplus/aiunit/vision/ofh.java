package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ofh implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8027a;

    public /* synthetic */ ofh(int i) {
        this.f8027a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8027a) {
            case 0:
                return "[insertGeoDirectly] Query the same address";
            case 1:
                List<String> list = q64.f8820a;
                return "isSupportCodecWithSpecifyMimeType, mimeType can't be null or empty";
            default:
                int i = SearchResultFragment.E0;
                return "showSearchGridResultContent, mSearchResultGridAdapter is null";
        }
    }
}
