package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.transition.b;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yjb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12579a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yjb(Object obj, int i) {
        this.f12579a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f12579a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return dic.a((List) obj, new StringBuilder("convert ok size="));
            default:
                ((b) obj).w.B(false);
                return null;
        }
    }
}
