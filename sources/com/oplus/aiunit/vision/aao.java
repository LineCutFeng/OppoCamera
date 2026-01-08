package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import java.io.InputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvImageDecoder.kt */
/* loaded from: classes10.dex */
public final class aao {

    /* renamed from: a  reason: collision with root package name */
    public final ww9 f1844a = new ww9();
    public boolean b;

    /* compiled from: YuvImageDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$time, new StringBuilder("decodeInternalCompatOS12. consume="));
        }
    }

    public final t9o a(InputStream inputStream, BitmapFactory.Options options, boolean z) {
        ww9 ww9 = this.f1844a;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            try {
                if (!this.b) {
                    ww9.a();
                    this.b = true;
                }
                int i = options.inSampleSize;
                long currentTimeMillis = System.currentTimeMillis();
                zw9 b = ww9.b(inputStream, i, z);
                if (bi8.e0()) {
                    kg8.c("YuvImageDecoder", 3, new a(currentTimeMillis));
                }
                t9o c = dao.c(b);
                if (this.b) {
                    ww9.c();
                    this.b = false;
                }
                return c;
            } catch (Exception e) {
                kg8.o("YuvImageDecoder", "decode(inputStream, inSampleSize, isDirectBuffer) ", e);
                if (!this.b) {
                    return null;
                }
                ww9.c();
                this.b = false;
                return null;
            }
        } catch (Throwable th) {
            if (this.b) {
                ww9.c();
                this.b = false;
            }
            throw th;
        }
    }
}
