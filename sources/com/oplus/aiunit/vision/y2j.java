package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestrictWatermarkMetadataRequest.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMetadataRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMetadataRequest.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/RestrictWatermarkMetadataRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n1#2:136\n*E\n"})
/* loaded from: classes9.dex */
public final class y2j extends d<Object, z2j> {

    /* renamed from: a  reason: collision with root package name */
    public final String f12381a;
    public final boolean b;
    public final String c = "RestrictWatermarkRequest";
    public final String d = rhe.a("/api/watermark/v1/limited-watermark/config");
    public final x2j e;
    public final LinkedHashMap f;
    public final sdb g;
    public final w2j h;
    public final am4<z2j> i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0091, code lost:
        if (r5 == true) goto L_0x0095;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public y2j(android.content.Context r3, com.oplus.aiunit.vision.x51 r4, java.lang.String r5, boolean r6) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            r2.<init>(r3, r0)
            r2.f12381a = r5
            r2.b = r6
            java.lang.String r6 = "RestrictWatermarkRequest"
            r2.c = r6
            boolean r6 = com.oplus.aiunit.vision.rhe.f9484a
            com.oplus.aiunit.vision.rhe r6 = com.oplus.aiunit.vision.rhe.a.f9485a
            r6.getClass()
            java.lang.String r6 = "/api/watermark/v1/limited-watermark/config"
            java.lang.String r6 = com.oplus.aiunit.vision.rhe.a(r6)
            r2.d = r6
            com.oplus.aiunit.vision.x2j r6 = new com.oplus.aiunit.vision.x2j
            r6.<init>(r3, r2)
            r2.e = r6
            r3 = 1
            r6 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0058
            if (r5 == 0) goto L_0x003e
            java.util.Locale r0 = java.util.Locale.ROOT     // Catch: all -> 0x0058
            java.lang.String r0 = r5.toLowerCase(r0)     // Catch: all -> 0x0058
            java.lang.String r5 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)     // Catch: all -> 0x0058
        L_0x003e:
            java.lang.String r5 = "cn"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)     // Catch: all -> 0x0058
            if (r5 != 0) goto L_0x004e
            boolean r5 = com.oplus.aiunit.vision.y11.i.a()     // Catch: all -> 0x0058
            if (r5 == 0) goto L_0x004e
            r5 = r3
            goto L_0x004f
        L_0x004e:
            r5 = r6
        L_0x004f:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: all -> 0x0058
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0058
            goto L_0x0063
        L_0x0058:
            r5 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0063:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.Result.m105isFailureimpl(r5)
            if (r1 == 0) goto L_0x006c
            r5 = r0
        L_0x006c:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.util.LinkedHashMap r5 = com.oplus.aiunit.vision.f1a.a(r5)
            java.lang.String r4 = r4.b
            java.lang.String r0 = "aesKey"
            r5.put(r0, r4)
            r2.f = r5
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r5 = r2.f12381a
            if (r5 == 0) goto L_0x0094
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x0090
            r5 = r3
            goto L_0x0091
        L_0x0090:
            r5 = r6
        L_0x0091:
            if (r5 != r3) goto L_0x0094
            goto L_0x0095
        L_0x0094:
            r3 = r6
        L_0x0095:
            if (r3 == 0) goto L_0x009e
            java.lang.String r3 = "areaCode"
            java.lang.String r5 = r2.f12381a
            r4.put(r3, r5)
        L_0x009e:
            com.oplus.aiunit.vision.sdb r3 = new com.oplus.aiunit.vision.sdb
            r3.<init>(r4)
            r2.g = r3
            com.oplus.aiunit.vision.w2j r3 = new com.oplus.aiunit.vision.w2j
            r3.<init>()
            r2.h = r3
            com.oplus.aiunit.vision.am4 r3 = new com.oplus.aiunit.vision.am4
            r3.<init>()
            r2.i = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y2j.<init>(android.content.Context, com.oplus.aiunit.vision.x51, java.lang.String, boolean):void");
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final bx2 getCallbackConvert() {
        return this.i;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final Map<String, String> getHeader() {
        return this.f;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getLogTag() {
        return this.c;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final tu1 getRequestParam() {
        return this.g;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final vvd getResponseConvert() {
        return this.h;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final lom getTrafficStrategy() {
        return this.e;
    }

    @Override // com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest
    public final String getUrl() {
        return this.d;
    }
}
