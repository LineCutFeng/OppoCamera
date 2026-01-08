package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing.AiCompositionCapsuleView;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.common.net.AcNetworkBase;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class yz4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12776a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yz4(int i, Object obj, Object obj2) {
        this.f12776a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12776a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((zz4) obj2).c.j((Set) obj);
                return;
            case 1:
                Function1 function1 = (Function1) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Intrinsics.checkNotNullParameter(function1, "$onCaptured");
                Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
                function1.invoke(bitmap);
                return;
            case 2:
                lz2 lz2 = (lz2) obj2;
                AiCompositionCapsuleView aiCompositionCapsuleView = (AiCompositionCapsuleView) obj;
                Intrinsics.checkNotNullParameter(lz2, "this$0");
                Intrinsics.checkNotNullParameter(aiCompositionCapsuleView, "$it");
                lz2.b.a(aiCompositionCapsuleView);
                return;
            case 3:
                jyj jyj = (jyj) obj2;
                Sensor sensor = (Sensor) obj;
                Intrinsics.checkNotNullParameter(jyj, "this$0");
                Intrinsics.checkNotNullParameter(sensor, "$sensor");
                Set<Function1> set = (Set) jyj.c.get(Integer.valueOf(sensor.getType()));
                if (set != null) {
                    for (Function1 function12 : set) {
                    }
                    return;
                }
                return;
            default:
                AcChainManager.b((Context) obj2, (AcNetworkBase) obj);
                return;
        }
    }
}
