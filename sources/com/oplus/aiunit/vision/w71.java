package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fx3;
import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetRefresher.kt */
/* loaded from: classes8.dex */
public final class w71 implements AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final ly3 f11587a;
    public final i06 b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e = LazyKt.lazy(new y71(this));
    public final AtomicBoolean f = new AtomicBoolean();

    /* compiled from: AssetRefresher.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11588a;

        static {
            int[] iArr = new int[ContentType.values().length];
            try {
                iArr[ContentType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ContentType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ContentType.AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ContentType.WATERMARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11588a = iArr;
        }
    }

    public w71(ly3 ly3, Lazy lazy, Lazy lazy2, fx3.c cVar) {
        Intrinsics.checkNotNullParameter(ly3, "context");
        Intrinsics.checkNotNullParameter(lazy, "gxRuntimeProvider");
        Intrinsics.checkNotNullParameter(lazy2, "gxExecutorProvider");
        Intrinsics.checkNotNullParameter(cVar, "dynamicRangeTransformer");
        this.f11587a = ly3;
        this.b = cVar;
        this.c = lazy;
        this.d = lazy2;
    }

    public final bb8 a() {
        return (bb8) this.e.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.aiunit.vision.yhc r9) {
        /*
        // Method dump skipped, instructions count: 393
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w71.c(com.oplus.aiunit.vision.yhc):void");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f.compareAndSet(false, true)) {
            a().close();
        }
    }
}
