package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class a64 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1798a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a64(Object obj, int i) {
        this.f1798a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f1798a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return lda.b("isSupportCodecWithSpecifyMimeType, support type:", (String) obj);
            default:
                return "updateMemoriesInfo, newInfo: " + ((xtc) obj);
        }
    }
}
