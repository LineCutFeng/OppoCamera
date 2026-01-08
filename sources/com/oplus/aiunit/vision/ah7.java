package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportCShotActionBuilder.kt */
@SourceDebugExtension({"SMAP\nExportCShotActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportCShotActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/ExportCShotActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n1#2:70\n*E\n"})
/* loaded from: classes8.dex */
public final class ah7 extends os {
    public Integer d;
    public Long e;
    public List<fue> f;
    public Boolean g;
    public String h;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("id", this.d);
        hashMap.put("cshot_id", this.e);
        hashMap.put("paths", this.f);
        hashMap.put("in_locked_mode", this.g);
        hashMap.put("origin_set_path", this.h);
        return hashMap;
    }
}
