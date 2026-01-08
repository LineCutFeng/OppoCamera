package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class j3n implements qja {

    /* renamed from: a  reason: collision with root package name */
    public final qja f5740a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new q3n(this));
    public final Lazy d = LazyKt.lazy(new p3n(this));
    public g52 e;
    public int f;
    public int g;
    public volatile boolean h;

    /* compiled from: UhdrBitmapRegionDecoder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decodeRegion. gainmap is too large, try to resize. ");
            Bitmap bitmap = this.$it;
            Intrinsics.checkNotNullExpressionValue(bitmap, "$it");
            sb.append(a42.v(bitmap));
            return sb.toString();
        }
    }

    public j3n(g52 g52, String str) {
        Intrinsics.checkNotNullParameter(g52, "contentRegionDecoder");
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f5740a = g52;
        this.b = str;
    }

    @Override // com.oplus.aiunit.vision.qja
    public final String a() {
        return this.f5740a.a();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final void b() {
        this.f5740a.b();
        g52 g52 = this.e;
        if (g52 != null) {
            g52.b();
        }
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final ad2 c() {
        return this.f5740a.c();
    }

    @Override // com.oplus.aiunit.vision.ooa
    public final void d(ad2 ad2) {
        Intrinsics.checkNotNullParameter(ad2, "tombstone");
        this.f5740a.d(ad2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x024b  */
    @Override // com.oplus.aiunit.vision.qja
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa e(android.graphics.Rect r25, android.graphics.BitmapFactory.Options r26, boolean r27) {
        /*
        // Method dump skipped, instructions count: 659
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j3n.e(android.graphics.Rect, android.graphics.BitmapFactory$Options, boolean):com.oplus.aiunit.vision.dsa");
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getHeight() {
        return this.f5740a.getHeight();
    }

    @Override // com.oplus.aiunit.vision.qja
    public final int getWidth() {
        return this.f5740a.getWidth();
    }
}
