package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ebi;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ur7 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"DISTINCT _global_id"};
        StringBuilder sb = new StringBuilder("(local_media._global_id IS NOT NULL AND local_media._global_id IS NOT '' AND local_media._file_upload_status = 2) AND ");
        Pattern pattern = m65.f7057a;
        sb.append(ut1.c(list.size(), "_data").toString());
        aVar.g = sb.toString();
        aVar.h = (String[]) list.toArray(new String[0]);
        aVar.m = new del("_global_id");
        return (List) aVar.b().a();
    }
}
