package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class vdb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11200a;

    public /* synthetic */ vdb(int i) {
        this.f11200a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11200a) {
            case 0:
                Gson gson = ydb.f12510a;
                return "writeLargeJsonArray  error.";
            default:
                int[] iArr = SearchActivity.o0;
                return "checkAiCaptionCondition, aiUnitDownloadAbility close error";
        }
    }
}
