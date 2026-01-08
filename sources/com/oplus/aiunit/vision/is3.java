package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r86;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class is3 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5617a;
    public final /* synthetic */ Object b;

    public /* synthetic */ is3(Object obj, int i) {
        this.f5617a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f5617a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return dic.a((List) obj, new StringBuilder("cancelDownloadFiles, files size="));
            case 1:
                Object obj2 = fp7.u;
                return "loopScanUpdateInvisibleFace, personId=" + ((y15) obj).f12357a;
            default:
                return "onLayout DefaultDisplayRect = " + ((r86.b) obj).o;
        }
    }
}
