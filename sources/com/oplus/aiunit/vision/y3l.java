package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.SpeederMode;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: SpeederParams.kt */
/* loaded from: classes11.dex */
public final class y3l {

    /* renamed from: a */
    public final double f12393a;
    public final String b;
    public final String c;
    public final boolean d;
    public final SpeederMode e;

    /* compiled from: SpeederParams.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        @JvmStatic
        public static y3l a(double d, boolean z) {
            boolean z2;
            String str;
            SpeederMode speederMode = SpeederMode.SPEEDER_LINEAR;
            if (d == 1.0d) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                str = "";
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                str = dob.a(new Object[]{Double.valueOf(d)}, 1, Locale.ENGLISH, "%.1fx", "format(...)");
            }
            return new y3l(d, "", str, z, speederMode);
        }

        public static /* synthetic */ y3l b(double d, int i) {
            boolean z;
            if ((i & 1) != 0) {
                d = 1.0d;
            }
            if ((i & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            return a(d, z);
        }
    }

    static {
        new a();
    }

    public y3l(double d, String str, String str2, boolean z, SpeederMode speederMode) {
        this.f12393a = d;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = speederMode;
    }

    public final boolean a() {
        if (this.e == SpeederMode.SPEEDER_CURVE) {
            return true;
        }
        return false;
    }
}
