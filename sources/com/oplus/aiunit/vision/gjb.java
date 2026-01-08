package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class gjb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4605a;

    public /* synthetic */ gjb(int i) {
        this.f4605a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4605a) {
            case 0:
                return "verify current label list MD5 failed!";
            case 1:
                List<String> list = q64.f8820a;
                return "isSupportDolbyGpuDecoder";
            case 2:
                int i = SearchResultFragment.E0;
                return "updateSuggestionResult SearchResultLoader send";
            default:
                return "decodeByteArray";
        }
    }
}
