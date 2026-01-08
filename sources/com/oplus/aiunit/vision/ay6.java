package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectParamsHelper.kt */
@SourceDebugExtension({"SMAP\nEffectParamsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectParamsHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EffectParamsHelper\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n337#2:135\n1855#3:136\n1855#3,2:137\n1856#3:139\n1855#3:140\n1864#3,3:141\n1856#3:144\n*S KotlinDebug\n*F\n+ 1 EffectParamsHelper.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/EffectParamsHelper\n*L\n93#1:135\n104#1:136\n105#1:137,2\n104#1:139\n120#1:140\n122#1:141,3\n120#1:144\n*E\n"})
/* loaded from: classes10.dex */
public final class ay6 {

    /* renamed from: a  reason: collision with root package name */
    public final o07 f2142a;
    public final Lazy b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: EffectParamsHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<C0101a> {
        public static final a INSTANCE = new a();

        /* compiled from: EffectParamsHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.ay6$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0101a implements f32 {
            @Override // com.oplus.aiunit.vision.f32
            public final Bitmap a(int i, int i2, Bitmap.Config config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return w42.f(i, i2, config);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0101a invoke() {
            return new C0101a();
        }
    }

    /* compiled from: EffectParamsHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[extractSelectedLayer] expandPoints is empty";
        }
    }

    public ay6(o07 o07) {
        Intrinsics.checkNotNullParameter(o07, "clientManager");
        this.f2142a = o07;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x00a2, code lost:
        if (r8 == null) goto L_0x00a4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.vkb a(android.graphics.Bitmap r20, android.graphics.Bitmap r21, boolean r22) {
        /*
        // Method dump skipped, instructions count: 624
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ay6.a(android.graphics.Bitmap, android.graphics.Bitmap, boolean):com.oplus.aiunit.vision.vkb");
    }
}
