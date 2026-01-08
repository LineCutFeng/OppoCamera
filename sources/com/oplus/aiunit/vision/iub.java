package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class iub implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5638a;

    public /* synthetic */ iub(int i) {
        this.f5638a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5638a) {
            case 0:
                Uri[] uriArr = r.E;
                return "bucketIdList is empty";
            case 1:
                String[] strArr = mwb.E;
                return "[ensureValid] is DJQuick File，skip reset invalid flag into INVALID_NORMAL";
            default:
                int[] iArr = SearchActivity.o0;
                return "checkAiCaptionCondition, isUserCancelDownload: true";
        }
    }
}
