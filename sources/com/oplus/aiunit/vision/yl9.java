package com.oplus.aiunit.vision;

import android.hardware.usb.UsbDevice;
import com.oplus.aiunit.vision.kad;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class yl9 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12599a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yl9(int i, Object obj, Object obj2) {
        this.f12599a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12599a) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                npm.a(((zl9) this.b).h, (List) this.c);
                return null;
            default:
                kad kad = (kad) this.b;
                UsbDevice usbDevice = (UsbDevice) this.c;
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                synchronized (kad.c) {
                    if (kad.c(usbDevice) != null) {
                        BuildersKt.launch(y41.f12395a, Dispatchers.getMain(), CoroutineStart.DEFAULT, new Function2() { // from class: com.oplus.aiunit.vision.jad
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj3, Object obj4) {
                                kad kad2 = kad.this;
                                CoroutineScope coroutineScope3 = (CoroutineScope) obj3;
                                Continuation continuation3 = (Continuation) obj4;
                                synchronized (kad2.b) {
                                    Iterator<kad.b> it = kad2.b.iterator();
                                    while (it.hasNext()) {
                                        it.next().a();
                                    }
                                }
                                return null;
                            }
                        });
                    }
                }
                return null;
        }
    }
}
