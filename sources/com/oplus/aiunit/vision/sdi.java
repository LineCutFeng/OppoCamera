package com.oplus.aiunit.vision;

import java.util.function.Supplier;
import org.apache.commons.io.charset.CharsetEncoders;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class sdi implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9860a;

    public /* synthetic */ sdi(int i) {
        this.f9860a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f9860a) {
            case 0:
                return "create LonelyPlanet,/system/fonts/SysSans-En-Regular.ttf typeface successful";
            default:
                return CharsetEncoders.lambda$toCharsetEncoder$0();
        }
    }
}
