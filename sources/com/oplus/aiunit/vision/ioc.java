package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class ioc implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5575a;

    public /* synthetic */ ioc(int i) {
        this.f5575a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f5575a) {
            case 0:
                return "onMediaChange, not allow do media sync";
            default:
                return "[initTravelLocatePref.onPreferenceChanged] cannot set value";
        }
    }
}
