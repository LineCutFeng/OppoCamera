package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: JpegOLiveReader.kt */
/* loaded from: classes9.dex */
public final class wcb {

    /* renamed from: a  reason: collision with root package name */
    public final t85 f11647a;
    public final boolean b;
    public Pair<? extends i6o, yvh> d;
    public final Logger c = Logger.getLogger("JpegOLiveReader");
    public final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new a(this));

    /* compiled from: JpegOLiveReader.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<List<adb>> {
        final /* synthetic */ wcb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(wcb wcb) {
            super(0);
            this.this$0 = wcb;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable, java.util.List<com.oplus.aiunit.vision.adb>] */
        @Override // kotlin.jvm.functions.Function0
        public final List<adb> invoke() {
            ycb ycb;
            InputStream a2 = this.this$0.f11647a.a();
            th = 0;
            if (a2 == null) {
                return th;
            }
            wcb wcb = this.this$0;
            try {
                Logger logger = wcb.c;
                boolean z = wcb.b;
                logger.info(Intrinsics.stringPlus("JpegOLiveReader, [parse] jpegSections first get. onlyDecode:", Boolean.valueOf(z)));
                Logger logger2 = cdb.f2737a;
                if (z) {
                    ycb = (ycb) zcb.b.getValue();
                } else {
                    ycb = zcb.a();
                }
                return cdb.a(a2, ycb);
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    CloseableKt.closeFinally(a2, th);
                }
            }
        }
    }

    public wcb(t85 t85, boolean z) {
        Intrinsics.checkNotNullParameter(t85, "readerSource");
        this.f11647a = t85;
        this.b = z;
    }

    public final List<adb> a() {
        return (List) this.e.getValue();
    }

    /* JADX INFO: finally extract failed */
    public final boolean b() {
        adb adb;
        yvh second;
        boolean z;
        InputStream a2 = this.f11647a.a();
        adb adb2 = null;
        if (a2 != null) {
            try {
                Logger logger = cdb.f2737a;
                ArrayList a3 = cdb.a(a2, (ycb) zcb.c.getValue());
                if (a3 == null) {
                    adb = null;
                } else {
                    adb = (adb) CollectionsKt.getOrNull(a3, 0);
                }
                CloseableKt.closeFinally(a2, null);
                adb2 = adb;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(a2, th);
                    throw th2;
                }
            }
        }
        if (adb2 == null) {
            return false;
        }
        Pair<? extends i6o, yvh> c = ddb.c(adb2);
        this.d = c;
        if (c == null || (second = c.getSecond()) == null) {
            return false;
        }
        if (second.b == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }
}
