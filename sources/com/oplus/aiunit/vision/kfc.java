package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.dmp.sdk.analyzer.local.dict.manager.DictManager;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class kfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6286a;

    public /* synthetic */ kfc(int i) {
        this.f6286a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6286a) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                return ((DynamicScheme) obj).tertiaryPalette;
            default:
                return DictManager.a((DictConfig) obj);
        }
    }
}
