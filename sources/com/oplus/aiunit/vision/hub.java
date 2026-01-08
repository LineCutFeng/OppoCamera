package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.local.set.r;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class hub implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5231a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hub(r rVar, String str) {
        this.c = rVar;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f5231a;
        String str = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                r rVar = (r) obj;
                StringBuilder sb = new StringBuilder("getCoverItems bucketP:");
                sb.append(rVar.k0());
                sb.append(",");
                sb.append(rVar.b);
                sb.append(",");
                return q62.a(que.b, str, sb);
            default:
                return k03.b("saveByAndroidExif, globalId=", str, " userComment=", (String) obj);
        }
    }

    public /* synthetic */ hub(String str, String str2) {
        this.b = str;
        this.c = str2;
    }
}
