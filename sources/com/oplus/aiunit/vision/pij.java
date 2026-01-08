package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.data.CompositeData;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class pij implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8518a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pij(Object obj, int i) {
        this.f8518a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f8518a;
        Object obj = this.b;
        switch (i) {
            case 0:
                int[] iArr = SearchActivity.o0;
                return "onEnterGallery. event=" + ((pa7) obj).f8405a;
            default:
                CompositeData compositeData = (CompositeData) obj;
                return "ID:" + compositeData.galleryId + ", score:" + compositeData.rrfScore;
        }
    }
}
