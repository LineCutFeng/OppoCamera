package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.prk;

/* compiled from: CreateMemoriesHelper.java */
/* loaded from: classes8.dex */
public final class wx4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11894a;
    public prk b;
    public final k16 c;
    public final a d = new a();

    /* compiled from: CreateMemoriesHelper.java */
    /* loaded from: classes8.dex */
    public class a implements prk.b {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void a() {
            wx4 wx4 = wx4.this;
            k16 k16 = wx4.c;
            if (k16 != null) {
                k16.a();
            }
            prk prk = wx4.b;
            if (prk != null) {
                prk.a();
                wx4.b = null;
            }
        }

        @Override // com.oplus.aiunit.vision.prk.b
        public final void b(String str) {
            wx4 wx4 = wx4.this;
            k16 k16 = wx4.c;
            if (k16 != null) {
                k16.b(str);
            }
            prk prk = wx4.b;
            if (prk != null) {
                prk.a();
                wx4.b = null;
            }
        }
    }

    public wx4(FragmentActivity fragmentActivity, r5c r5c) {
        this.f11894a = fragmentActivity;
        this.c = r5c;
    }
}
