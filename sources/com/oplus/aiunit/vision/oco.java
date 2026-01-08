package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yd1;
import com.oplus.cardwidget.serviceLayer.BaseInterfaceLayerProvider;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface oco<T extends yd1> extends zco {
    void b(String str, Function1<? super byte[], Unit> function1);

    void c(List list, BaseInterfaceLayerProvider.f fVar);

    void d(byte[] bArr, BaseInterfaceLayerProvider.g gVar);

    void unObserve(String str);
}
