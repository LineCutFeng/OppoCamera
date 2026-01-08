package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class uyb implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11031a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uyb(int i, Object obj, Object obj2) {
        this.f11031a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f11031a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 1:
                Function1 function1 = (Function1) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Intrinsics.checkNotNullParameter(function1, "$onCaptured");
                Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
                function1.invoke(bitmap);
                return;
            case 2:
                rl rlVar = (rl) obj2;
                c cVar = (c) obj;
                Intrinsics.checkNotNullParameter(rlVar, "$this_apply");
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                if (!rlVar.b) {
                    cVar.B.add(rlVar);
                    return;
                }
                return;
            case 3:
                ((da3) obj2).a((Context) obj);
                return;
            case 4:
                ((PassthroughShaderProgram) obj2).lambda$onError$1((Exception) obj);
                return;
            default:
                jyj jyj = (jyj) obj2;
                SensorEvent sensorEvent = (SensorEvent) obj;
                Intrinsics.checkNotNullParameter(jyj, "this$0");
                Intrinsics.checkNotNullParameter(sensorEvent, "$event");
                Set<Function1> set = (Set) jyj.c.get(Integer.valueOf(sensorEvent.sensor.getType()));
                if (set != null) {
                    for (Function1 function12 : set) {
                        function12.invoke(sensorEvent);
                    }
                    return;
                }
                return;
        }
    }
}
