package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class h64 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4932a;

    public /* synthetic */ h64(int i) {
        this.f4932a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f4932a) {
            case 0:
                List<String> list = q64.f8820a;
                return "getDecodeThumbnailStream open file from mediaId failed.";
            default:
                int i = SearchResultFragment.E0;
                return "startAIAsk, not support andes search or mAIAskContainer is null";
        }
    }
}
