package com.oplus.aiunit.vision;

import androidx.graphics.lowlatency.TextureProducer;
import com.oplus.aiunit.vision.jkd;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class nzl implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7850a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nzl(int i, Object obj, Object obj2) {
        this.f7850a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f7850a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                TextureProducer.requestRender$lambda$4((TextureProducer) obj2, obj);
                return;
            default:
                jkd jkd = (jkd) obj2;
                jkd.a aVar = (jkd.a) obj;
                Intrinsics.checkNotNullParameter(jkd, "this$0");
                Intrinsics.checkNotNullParameter(aVar, "this$1");
                jkd.h(aVar.f5932a);
                return;
        }
    }
}
