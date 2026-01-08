package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.kq;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractVideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class oq extends Lambda implements Function0<Unit> {
    final /* synthetic */ kq this$0;
    final /* synthetic */ kq.c this$1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oq(kq kqVar, kq.c cVar) {
        super(0);
        this.this$0 = kqVar;
        this.this$1 = cVar;
    }

    public static final void invoke$lambda$2(kq kqVar, kq.c cVar) {
        Intrinsics.checkNotNullParameter(kqVar, "this$0");
        Intrinsics.checkNotNullParameter(cVar, "this$1");
        xjn xjn = kqVar.n;
        if (xjn != null) {
            kq kqVar2 = cVar.f6423a;
            if (Long.valueOf(kqVar2.l).equals(0)) {
                kg8.b(kqVar2.i(), 3, "totalDuration is 0, reset 1");
                kqVar2.l = 1;
            }
            kqVar.p += (int) ((((float) xjn.c) / ((float) kqVar.l)) * ((float) 100));
        }
        kq.e eVar = kqVar.r;
        eVar.removeMessages(6);
        cVar.c(100);
        eVar.removeMessages(2);
        eVar.sendEmptyMessage(2);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kq kqVar = this.this$0;
        tpa tpa = kqVar.j;
        if (tpa != null) {
            xjn xjn = kqVar.n;
            if (xjn != null) {
                kq.g(kqVar);
                String str = xjn.f12307a;
                Pair<Boolean, Uri> a2 = tpa.a(new tt7(str).r());
                boolean booleanValue = a2.getFirst().booleanValue();
                Uri second = a2.getSecond();
                ConcurrentHashMap<String, Uri> concurrentHashMap = kqVar.i;
                if (!booleanValue) {
                    if (second != null) {
                        concurrentHashMap.put(str, second);
                    } else {
                        kqVar.h(1, false);
                        return;
                    }
                } else if (second != null) {
                    concurrentHashMap.put(str, second);
                }
            }
            tpa.c(new nq(this.this$0, this.this$1));
        }
    }
}
