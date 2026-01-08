package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* compiled from: MosaicRecord.kt */
@SourceDebugExtension({"SMAP\nMosaicRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicRecordKt$linkArgOf$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
/* loaded from: classes10.dex */
public final class z4d extends ObservableProperty<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2<Map<String, Object>, Object, Unit> f12840a;
    public final /* synthetic */ yde b;
    public final /* synthetic */ String c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z4d(yde yde, Object obj, String str, Function2 function2) {
        super(obj);
        this.f12840a = function2;
        this.b = yde;
        this.c = str;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty<?> kProperty, Object obj, Object obj2) {
        Unit unit;
        Intrinsics.checkNotNullParameter(kProperty, "property");
        if (!Intrinsics.areEqual(obj, obj2)) {
            yde yde = this.b;
            Function2<Map<String, Object>, Object, Unit> function2 = this.f12840a;
            if (function2 != null) {
                function2.invoke(yde.d(), obj2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                yde.d().put(this.c, obj2);
            }
        }
    }
}
