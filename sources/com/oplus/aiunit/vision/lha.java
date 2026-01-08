package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IPUWatermarkEditor.kt */
@SourceDebugExtension({"SMAP\nIPUWatermarkEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IPUWatermarkEditor.kt\ncom/oplus/gallery/framework/abilities/watermark/IPUWatermarkEditor\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,285:1\n30#2,7:286\n30#2,7:293\n*S KotlinDebug\n*F\n+ 1 IPUWatermarkEditor.kt\ncom/oplus/gallery/framework/abilities/watermark/IPUWatermarkEditor\n*L\n144#1:286,7\n154#1:293,7\n*E\n"})
/* loaded from: classes9.dex */
public final class lha implements kba {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6770a;
    public final w5f b;
    public kyn c;

    /* compiled from: IPUWatermarkEditor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "addWatermark: ipu init failed.";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: com.oplus.aiunit.vision.h7a */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable, java.lang.String] */
    public lha(Context context, z1a z1a) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f6770a = context;
        this.b = new w5f((String) null, false, false, false, false, 0, 127);
        h7a h7a = (h7a) z1a.c(h7a.class);
        if (h7a != 0) {
            try {
                Boolean l6 = h7a.l6("is_realme_brand", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                } else {
                    z = false;
                }
                Boolean l62 = h7a.l6("is_oneplus_brand", false);
                if (l62 != null) {
                    z2 = l62.booleanValue();
                } else {
                    z2 = false;
                }
                Boolean l63 = h7a.l6("is_region_cn", false);
                if (l63 != null) {
                    z3 = l63.booleanValue();
                } else {
                    z3 = false;
                }
                Boolean l64 = h7a.l6("is_tablet", false);
                if (l64 != null) {
                    z4 = l64.booleanValue();
                } else {
                    z4 = false;
                }
                th = 0;
                String R6 = h7a.R6("market_name", th);
                R6 = R6 == null ? Build.MODEL : R6;
                Integer d4 = h7a.d4(0, "first_api_level");
                if (d4 != null) {
                    i = d4.intValue();
                } else {
                    i = Build.VERSION.SDK_INT;
                }
                Intrinsics.checkNotNull(R6);
                this.b = new w5f(R6, z, z2, z3, z4, i, 64);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(h7a, th);
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:215:0x03bc, code lost:
        if (r10 == null) goto L_0x03be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a3, code lost:
        if (r13 == null) goto L_0x00a5;
     */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x019f  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x01a2  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x028d  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x02a1  */
    @Override // com.oplus.aiunit.vision.kba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pqn b(android.graphics.Bitmap r29, com.oplus.aiunit.vision.jsn r30) {
        /*
        // Method dump skipped, instructions count: 1006
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lha.b(android.graphics.Bitmap, com.oplus.aiunit.vision.jsn):com.oplus.aiunit.vision.pqn");
    }
}
