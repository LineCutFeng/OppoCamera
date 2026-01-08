package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.dict.DmpSdkDictManager;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class fu0 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4280a;

    public /* synthetic */ fu0(int i) {
        this.f4280a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4280a) {
            case 0:
                return Integer.valueOf(((xt0) obj).f12256a);
            default:
                return DmpSdkDictManager.lambda$putDictsToProviderPath$0((String) obj);
        }
    }
}
