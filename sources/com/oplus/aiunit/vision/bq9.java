package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageDrawableRequester.kt */
/* loaded from: classes9.dex */
public final class bq9 implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2468a;
    public final sxi b;
    public final rxi c;

    /* compiled from: HdrImageDrawableRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[request], not support the key.";
        }
    }

    public bq9(Context context, sxi sxi, rxi rxi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sxi, "resourceKey");
        Intrinsics.checkNotNullParameter(rxi, "options");
        this.f2468a = context;
        this.b = sxi;
        this.c = rxi;
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x0279 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.aiunit.vision.pxa<android.graphics.drawable.Drawable>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARNING: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0289  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa<android.graphics.drawable.Drawable> request() {
        /*
        // Method dump skipped, instructions count: 874
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bq9.request():com.oplus.aiunit.vision.pxa");
    }
}
