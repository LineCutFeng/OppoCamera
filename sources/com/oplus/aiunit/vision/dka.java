package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;

/* compiled from: IResourcingAbility.kt */
/* loaded from: classes9.dex */
public interface dka extends AutoCloseable {

    /* compiled from: IResourcingAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ pxa a(dka dka, sxi sxi, rxi rxi, k5a k5a, int i) {
            if ((i & 2) != 0) {
                rxi = new rxi(0, 0, 0, null, null, null, 63);
            }
            if ((i & 4) != 0) {
                k5a = null;
            }
            return dka.I(sxi, rxi, k5a, null);
        }

        public static /* synthetic */ pxa b(dka dka, sxi sxi, rxi rxi, Class cls, int i) {
            if ((i & 2) != 0) {
                rxi = new rxi(0, 0, 0, null, null, null, 63);
            }
            if ((i & 16) != 0) {
                cls = null;
            }
            return dka.F7(sxi, rxi, cls);
        }

        public static /* synthetic */ qja c(dka dka, sxi sxi, cy2 cy2, int i) {
            rxi rxi;
            if ((i & 2) != 0) {
                rxi = new rxi(0, 0, 0, null, null, null, 63);
            } else {
                rxi = null;
            }
            if ((i & 4) != 0) {
                cy2 = null;
            }
            return dka.t2(sxi, rxi, cy2);
        }
    }

    Bitmap A6(sxi sxi, Intent intent, byi byi);

    pxa E5(sxi sxi, cy2 cy2);

    pxa F7(sxi sxi, rxi rxi, Class cls);

    pxa<Bitmap> I(sxi sxi, rxi rxi, k5a k5a, Lifecycle lifecycle);

    AVPlayer M1(sxi sxi, vh1 vh1, cy2 cy2);

    qja t2(sxi sxi, rxi rxi, k5a k5a);
}
