package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.h6n;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.framework.abilities.scan2.googlepassscan.ContentSuggestionsHelper;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GooglePassScanAbility.kt */
@SourceDebugExtension({"SMAP\nGooglePassScanAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GooglePassScanAbility.kt\ncom/oplus/gallery/framework/abilities/scan2/googlepassscan/GooglePassScanAbility\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,305:1\n2645#2:306\n1864#2,3:308\n1#3:307\n12271#4,2:311\n215#5,2:313\n*S KotlinDebug\n*F\n+ 1 GooglePassScanAbility.kt\ncom/oplus/gallery/framework/abilities/scan2/googlepassscan/GooglePassScanAbility\n*L\n93#1:306\n93#1:308,3\n93#1:307\n116#1:311,2\n117#1:313,2\n*E\n"})
/* loaded from: classes9.dex */
public final class x79 extends fl implements jba {
    public final Context b;
    public dka d;
    public final x79 c = this;
    public final HashMap<Integer, c89> e = new HashMap<>();

    /* compiled from: GooglePassScanAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $cacheResult;
        final /* synthetic */ long $newExtTagFlags;
        final /* synthetic */ x79 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num, x79 x79, long j) {
            super(0);
            this.$cacheResult = num;
            this.this$0 = x79;
            this.$newExtTagFlags = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[updateClickedMediaExtCache] result：");
            sb.append(this.$cacheResult);
            sb.append(",isClicked:");
            x79 x79 = this.this$0;
            long j = this.$newExtTagFlags;
            x79.getClass();
            sb.append(((j >> 46) & 3) == 3);
            return sb.toString();
        }
    }

    public x79(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.d = (dka) ((AppAbilityBrokerImpl) z1a).c(dka.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0048  */
    @Override // com.oplus.aiunit.vision.jba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean L7(com.oplus.aiunit.vision.qlc r12, com.oplus.aiunit.vision.c89 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "scanInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            long r0 = r12.u()
            r2 = 46
            long r2 = r0 >> r2
            r4 = 3
            long r6 = r2 & r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L_0x001f
            r4 = r5
            goto L_0x0020
        L_0x001f:
            r4 = r6
        L_0x0020:
            r7 = -211106232532993(0xffff3fffffffffff, double:NaN)
            if (r4 == 0) goto L_0x0029
            r2 = r7
            goto L_0x003a
        L_0x0029:
            r9 = 2
            long r2 = r2 & r9
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x0032
            r2 = r5
            goto L_0x0033
        L_0x0032:
            r2 = r6
        L_0x0033:
            if (r2 == 0) goto L_0x003c
            r2 = -140737488355329(0xffff7fffffffffff, double:NaN)
        L_0x003a:
            long r2 = r2 & r0
            goto L_0x003d
        L_0x003c:
            r2 = r0
        L_0x003d:
            long r2 = r2 & r7
            r7 = 211106232532992(0xc00000000000, double:1.04300337117525E-309)
            long r2 = r2 | r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0079
            com.oplus.aiunit.vision.h6n r0 = r11.Y0(r2, r12)
            java.lang.Integer r0 = r0.a()
            com.oplus.aiunit.vision.x79$a r1 = new com.oplus.aiunit.vision.x79$a
            r1.<init>(r0, r11, r2)
            java.lang.String r4 = "GooglePassScanAbility"
            r7 = 3
            com.oplus.aiunit.vision.kg8.c(r4, r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 <= 0) goto L_0x0079
            r0 = 0
            com.oplus.aiunit.vision.u7n.b(r0, r6, r6)
            r12.b0(r2)
            java.util.HashMap<java.lang.Integer, com.oplus.aiunit.vision.c89> r11 = r11.e
            int r12 = r12.z()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.put(r12, r13)
            return r5
        L_0x0079:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x79.L7(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.c89):boolean");
    }

    public final h6n Y0(long j, qlc qlc) {
        h6n.a aVar = new h6n.a();
        aVar.g = "_id=" + qlc.z();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        ContentValues contentValues = new ContentValues();
        contentValues.put("ext_tag_flags", Long.valueOf(j));
        aVar.f = new ut4(contentValues);
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNullExpressionValue(h6n, "build(...)");
        return h6n;
    }

    public final c89 a1(Bitmap bitmap, qlc qlc) {
        boolean z;
        long j;
        Integer a2;
        c89 doDetect = ContentSuggestionsHelper.doDetect(this.b, bitmap);
        kg8.c("GooglePassScanAbility", 3, new u79(doDetect));
        if (doDetect.b) {
            return null;
        }
        long u = qlc.u();
        if (doDetect.f2681a != null) {
            z = true;
        } else {
            z = false;
        }
        long j2 = 2;
        if (z) {
            j = 2;
        } else {
            j = 1;
        }
        if (3 == j) {
            j2 = 3;
        }
        long j3 = (u & (~(j2 << 46))) | (j << 46);
        if (!(j3 == qlc.u() || (a2 = Y0(j3, qlc).a()) == null || a2.intValue() <= 0)) {
            u7n.b(null, 0, 0);
            qlc.b0(j3);
            this.e.put(Integer.valueOf(qlc.z()), doDetect);
            ynm.c(kom.b, "2006007090", "2006007", null, false, new d89(1), 12);
        }
        return doDetect;
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a9  */
    @Override // com.oplus.aiunit.vision.jba
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.c89 q4(android.graphics.Bitmap r14, com.oplus.aiunit.vision.qlc r15) {
        /*
            r13 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            com.oplus.aiunit.vision.r79 r0 = com.oplus.aiunit.vision.r79.INSTANCE
            java.lang.String r1 = "GooglePassScanAbility"
            r2 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            java.util.HashMap<java.lang.Integer, com.oplus.aiunit.vision.c89> r0 = r13.e
            int r3 = r15.z()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r3)
            com.oplus.aiunit.vision.c89 r0 = (com.oplus.aiunit.vision.c89) r0
            if (r0 == 0) goto L_0x0025
            android.app.PendingIntent r3 = r0.f2681a
            if (r3 == 0) goto L_0x0025
            r3 = 1
            goto L_0x0026
        L_0x0025:
            r3 = 0
        L_0x0026:
            if (r3 == 0) goto L_0x0031
            com.oplus.aiunit.vision.s79 r13 = new com.oplus.aiunit.vision.s79
            r13.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r13)
            return r0
        L_0x0031:
            if (r14 != 0) goto L_0x00b1
            java.lang.String r14 = "loadImage, fail to request bitmap, resourceKey="
            java.lang.String r0 = "loadImage, fail to create resourceKey, filePath:"
            r3 = 0
            com.oplus.aiunit.vision.sxi r4 = com.oplus.aiunit.vision.txi.b(r15)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            if (r4 != 0) goto L_0x0058
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            r14.<init>(r0)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.que r0 = com.oplus.aiunit.vision.que.b     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            java.lang.String r4 = r15.w()     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            java.lang.String r0 = r0.a(r4)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            r14.append(r0)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            java.lang.String r14 = r14.toString()     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.kg8.G(r2, r1, r14)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            goto L_0x00a0
        L_0x0058:
            int r6 = com.oplus.aiunit.vision.m6m.b()     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.yu2$f r10 = com.oplus.aiunit.vision.yu2.f.b     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.tjd r9 = com.oplus.aiunit.vision.tjd.f10378a     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.rxi r0 = new com.oplus.aiunit.vision.rxi     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            r7 = 0
            r8 = 0
            r11 = 0
            r12 = 38
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.dka r5 = r13.d     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            if (r5 == 0) goto L_0x007d
            r6 = 8
            com.oplus.aiunit.vision.pxa r0 = com.oplus.aiunit.vision.dka.a.a(r5, r4, r0, r3, r6)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            if (r0 == 0) goto L_0x007d
            T r0 = r0.f8733a     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            if (r0 != 0) goto L_0x00a1
        L_0x007d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            r0.<init>(r14)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            r0.append(r4)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            java.lang.String r14 = r0.toString()     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            com.oplus.aiunit.vision.kg8.G(r2, r1, r14)     // Catch: FileNotFoundException -> 0x0097, IOException -> 0x008d
            goto L_0x00a0
        L_0x008d:
            r14 = move-exception
            com.oplus.aiunit.vision.w79 r0 = new com.oplus.aiunit.vision.w79
            r0.<init>(r14)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
            goto L_0x00a0
        L_0x0097:
            r14 = move-exception
            com.oplus.aiunit.vision.v79 r0 = new com.oplus.aiunit.vision.v79
            r0.<init>(r14)
            com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
        L_0x00a0:
            r0 = r3
        L_0x00a1:
            if (r0 != 0) goto L_0x00a9
            com.oplus.aiunit.vision.t79 r13 = com.oplus.aiunit.vision.t79.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r13)
            return r3
        L_0x00a9:
            com.oplus.aiunit.vision.c89 r13 = r13.a1(r0, r15)
            com.oplus.aiunit.vision.w42.g(r0)
            return r13
        L_0x00b1:
            com.oplus.aiunit.vision.c89 r13 = r13.a1(r14, r15)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.x79.q4(android.graphics.Bitmap, com.oplus.aiunit.vision.qlc):com.oplus.aiunit.vision.c89");
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        dka dka = this.d;
        if (dka != null) {
            dka.close();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
