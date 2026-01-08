package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformParam.kt */
@SourceDebugExtension({"SMAP\nTransformParam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformParam.kt\ncom/oplus/gallery/foundation/hdrtransform/data/TransformData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
/* loaded from: classes9.dex */
public class ypm<T> implements gna {

    /* renamed from: a  reason: collision with root package name */
    public final T f12664a;
    public final T b;

    public ypm(T t, T t2) {
        this.f12664a = t;
        this.b = t2;
    }

    public void a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ArrayMap arrayMap = (ArrayMap) map;
        arrayMap.put("inputData", this.f12664a);
        arrayMap.put("outputData", this.b);
    }

    public final T b() {
        return this.f12664a;
    }

    public final T c() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.gna
    public String getTag() {
        return "TransformData";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getTag());
        sb.append('(');
        ArrayMap arrayMap = new ArrayMap();
        a(arrayMap);
        return q15.a(sb, CollectionsKt___CollectionsKt.joinToString$default(arrayMap.entrySet(), null, null, null, 0, null, null, 63, null), ')');
    }
}
