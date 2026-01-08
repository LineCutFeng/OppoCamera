package com.oplus.gallery.cobox.systemdependencies.asset;

import com.oplus.aiunit.vision.h3b;
import com.oplus.aiunit.vision.r71;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetManager.kt */
/* loaded from: classes8.dex */
public interface a {
    public static final C0716a b = C0716a.f13783a;

    /* compiled from: AssetManager.kt */
    /* renamed from: com.oplus.gallery.cobox.systemdependencies.asset.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0716a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ C0716a f13783a;
        public static final r71 b;

        static {
            C0716a aVar = new C0716a();
            f13783a = aVar;
            b = b(aVar, false, 3);
        }

        public static r71 a(boolean z, h3b h3b) {
            Intrinsics.checkNotNullParameter(h3b, "limitSize");
            return new r71(z, h3b, 1);
        }

        public static r71 b(C0716a aVar, boolean z, int i) {
            h3b h3b;
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                h3b = h3b.c;
            } else {
                h3b = null;
            }
            aVar.getClass();
            return a(z, h3b);
        }
    }

    h3b a();

    boolean b();
}
