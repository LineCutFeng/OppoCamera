package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.util.ArrayMap;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformParam.kt */
@SourceDebugExtension({"SMAP\nTransformParam.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformParam.kt\ncom/oplus/gallery/foundation/hdrtransform/data/GpuData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
/* loaded from: classes9.dex */
public class i89 implements gna {

    /* renamed from: a  reason: collision with root package name */
    public final int f5388a;
    public final int b;
    public final int c;
    public final int d;
    public final HardwareBuffer e;

    public i89(int i, int i2, int i3, int i4, HardwareBuffer hardwareBuffer) {
        this.f5388a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = hardwareBuffer;
    }

    public void a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ArrayMap arrayMap = (ArrayMap) map;
        arrayMap.put("texId", Integer.valueOf(this.f5388a));
        arrayMap.put("width", Integer.valueOf(this.b));
        arrayMap.put("height", Integer.valueOf(this.c));
        arrayMap.put("format", Integer.valueOf(this.d));
        arrayMap.put(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, this.e);
    }

    @Override // com.oplus.aiunit.vision.gna
    public String getTag() {
        return "GpuData";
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
