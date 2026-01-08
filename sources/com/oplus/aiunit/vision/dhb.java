package com.oplus.aiunit.vision;

import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class dhb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3270a;
    public final /* synthetic */ Serializable b;

    public /* synthetic */ dhb(Serializable serializable, int i) {
        this.f3270a = i;
        this.b = serializable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f3270a;
        Serializable serializable = this.b;
        switch (i) {
            case 0:
                return sn4.a("onReload exception:", (Exception) serializable);
            default:
                return lda.b("saveByAndroidExif, datetaken error globalId=", (String) serializable);
        }
    }
}
