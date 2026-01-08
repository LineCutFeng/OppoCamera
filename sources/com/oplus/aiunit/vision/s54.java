package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class s54 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9764a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s54(Object obj, int i) {
        this.f9764a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f9764a;
        Object obj = this.b;
        switch (i) {
            case 0:
                StringBuilder sb = new StringBuilder("decodeThumbnailForSpecialRatio filePath = ");
                return q62.a(que.b, (String) obj, sb);
            default:
                return dic.a((List) obj, new StringBuilder("cancelUploadFiles, files size="));
        }
    }
}
