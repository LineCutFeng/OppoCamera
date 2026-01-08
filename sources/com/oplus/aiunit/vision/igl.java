package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StylePool.kt */
/* loaded from: classes8.dex */
public final class igl implements ina {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<StyleType, StyleData> f5489a = new HashMap<>();

    public final void a() {
        this.f5489a.clear();
    }

    @Override // com.oplus.aiunit.vision.ina
    public final void addStyle(StyleType styleType, StyleData styleData) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        this.f5489a.put(styleType, styleData);
    }

    @Override // com.oplus.aiunit.vision.ina
    public final StyleData getStyle(StyleType styleType) {
        Intrinsics.checkNotNullParameter(styleType, "type");
        return this.f5489a.getOrDefault(styleType, e77.INSTANCE).copy();
    }
}
