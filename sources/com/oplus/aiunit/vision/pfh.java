package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class pfh implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8485a;

    public /* synthetic */ pfh(int i) {
        this.f8485a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8485a) {
            case 0:
                return "[insertGeoDirectly] Query the same address";
            case 1:
                List<String> list = q64.f8820a;
                return "isSupportCodecWithSpecifyMimeType, can't get support type beacuse codecInfos is null";
            case 2:
                return "[dealBitmap] cpuFrame is null";
            case 3:
                return GalleryOpenProvider.b();
            default:
                int i = SearchResultFragment.E0;
                return "refreshGridLayout, view==null";
        }
    }
}
