package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tii;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetManager.kt */
/* loaded from: classes8.dex */
public interface q71 extends com.oplus.gallery.cobox.systemdependencies.asset.a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f8836a = a.f8837a;

    /* compiled from: AssetManager.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ a f8837a;

        static {
            a aVar = new a();
            f8837a = aVar;
            a(aVar, null, 7);
        }

        public static r71 a(a aVar, tii tii, int i) {
            h3b h3b;
            if ((i & 1) != 0) {
                LinkedList linkedList = tii.d;
                tii = tii.b.a();
            }
            if ((i & 4) != 0) {
                h3b = h3b.c;
            } else {
                h3b = null;
            }
            aVar.getClass();
            Intrinsics.checkNotNullParameter(tii, "preferBound");
            Intrinsics.checkNotNullParameter(h3b, "limitSize");
            return new r71(tii, false, h3b);
        }
    }

    tii c();
}
