package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.data.SceneData;
import com.oplus.aiunit.vision.dq3;
import com.oplus.gallery.searchpage.SearchActivity;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nt3 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7755a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nt3(Object obj, int i) {
        this.f7755a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f7755a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return dic.a((List) obj, new StringBuilder("getDataMediaIdMap, filePaths size = "));
            case 1:
                int i2 = dq3.b.f3376a;
                return lda.b("PackageChangedReceiver.onReceive, pkgName=", (String) obj);
            default:
                int[] iArr = SearchActivity.o0;
                return "checkAiCaptionCondition, sceneData: " + ((SceneData) obj);
        }
    }
}
