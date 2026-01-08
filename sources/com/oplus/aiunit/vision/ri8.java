package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import android.util.ArrayMap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParam.kt */
/* loaded from: classes9.dex */
public final class ri8 extends i89 {
    public IHdrMetadataPack f;
    public final String g = "GainGpuData";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ri8(int i, int i2, int i3, int i4, HardwareBuffer hardwareBuffer, UHdrMetadataPack uHdrMetadataPack) {
        super(i, i2, i3, i4, hardwareBuffer);
        Intrinsics.checkNotNullParameter(uHdrMetadataPack, "metadataPack");
        this.f = uHdrMetadataPack;
    }

    @Override // com.oplus.aiunit.vision.i89
    public final void a(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ArrayMap arrayMap = (ArrayMap) map;
        arrayMap.put("metadataPack", this.f);
        arrayMap.put(Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER, this.e);
    }

    @Override // com.oplus.aiunit.vision.i89, com.oplus.aiunit.vision.gna
    public final String getTag() {
        return this.g;
    }
}
