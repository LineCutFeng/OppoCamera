package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FeatureGetter.kt */
@SourceDebugExtension({"SMAP\nFeatureGetter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeatureGetter.kt\ncom/oplus/gallery/framework/abilities/config/storage/LegacyCloudFeatureGetter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
/* loaded from: classes9.dex */
public final class amb implements iaa {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f1988a;

    public amb(Function0<Boolean> function0) {
        this.f1988a = function0;
    }

    @Override // com.oplus.aiunit.vision.iaa
    public final Boolean get() {
        Function0<Boolean> function0 = this.f1988a;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }
}
