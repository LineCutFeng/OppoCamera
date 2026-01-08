package com.oplus.aiunit.vision;

import com.google.common.base.Function;
import com.google.common.collect.Range;
import com.google.common.net.MediaType;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class oza implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8282a;

    public /* synthetic */ oza(int i) {
        this.f8282a = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f8282a) {
            case 0:
                return ((Range) obj).upperBound();
            default:
                return MediaType.a((String) obj);
        }
    }
}
