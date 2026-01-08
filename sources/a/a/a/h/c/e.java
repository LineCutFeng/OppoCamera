package a.a.a.h.c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.cco;
import com.oplus.aiunit.vision.jco;
import com.oplus.aiunit.vision.tco;
import com.oplus.aiunit.vision.uco;

/* compiled from: NetworkChangeCollect.java */
/* loaded from: classes.dex */
public class e extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final tco f8a;

    /* compiled from: NetworkChangeCollect.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            if (eVar.f8a != null) {
                ((jco) eVar.f8a).a(new cco("Network_Info", uco.a(), (byte) 4, null, null));
            }
        }
    }

    public e(tco tco) {
        this.f8a = tco;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        new Thread(new a()).start();
    }
}
