package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.searchpage.SearchResultFragment;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class vsc implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11399a;

    public /* synthetic */ vsc(int i) {
        this.f11399a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11399a) {
            case 0:
                Uri[] uriArr = etc.t;
                return "getSubMediaSet mAlbums is null";
            default:
                int i = SearchResultFragment.E0;
                return "startAIAsk, click ai ask query no need search.";
        }
    }
}
