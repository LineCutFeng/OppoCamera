package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.asset.IAvAsset;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.framework.abilities.editing.track.IAvTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IAvEditor.kt */
/* loaded from: classes9.dex */
public interface b4a {

    /* compiled from: IAvEditor.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static /* synthetic */ d4a c(b4a b4a, a4a a4a, AvEffect avEffect, boolean z, Function1 function1, int i) {
            String str;
            if ((i & 4) != 0) {
                str = "";
            } else {
                str = null;
            }
            if ((i & 8) != 0) {
                z = true;
            }
            return b4a.t0(a4a, avEffect, str, z, function1);
        }

        public static /* synthetic */ void d(b4a b4a, d4a d4a, boolean z, Function1 function1, int i) {
            String str;
            if ((i & 2) != 0) {
                str = "";
            } else {
                str = null;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            b4a.s(d4a, str, z, function1);
        }

        public static /* synthetic */ int e(b4a b4a, a4a a4a, d4a d4a, boolean z, boolean z2, int i) {
            String str;
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str = "";
            } else {
                str = null;
            }
            if ((i & 16) != 0) {
                z2 = true;
            }
            return b4a.n0(a4a, d4a, z, str, z2);
        }
    }

    fh1 Q(a4a a4a, int i, AvEffect avEffect, String str, boolean z, Function1 function1);

    wg1 c(IAvTrack iAvTrack, IAvAsset iAvAsset, fhm fhm, String str);

    int m(a4a a4a, d4a d4a);

    int n0(a4a a4a, d4a d4a, boolean z, String str, boolean z2);

    void s(d4a d4a, String str, boolean z, Function1<? super e4a, Unit> function1);

    fh1 t0(a4a a4a, AvEffect avEffect, String str, boolean z, Function1 function1);
}
