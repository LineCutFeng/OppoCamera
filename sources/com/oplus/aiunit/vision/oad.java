package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MtpImageRequest.kt */
@SourceDebugExtension({"SMAP\nMtpImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MtpImageRequest.kt\ncom/oplus/gallery/business_lib/cache/imagerequest/MtpImageRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes8.dex */
public final class oad implements ecb<dsa> {

    /* renamed from: a  reason: collision with root package name */
    public final pad f7960a;
    public final int b;

    public oad(rxi rxi, pad pad) {
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(pad, "mtpImage");
        this.f7960a = pad;
        this.b = rxi.f9686a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.ecb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa e(com.oplus.aiunit.vision.fcb r10) {
        /*
            r9 = this;
            java.lang.String r0 = "jc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = r9.b
            boolean r1 = com.oplus.aiunit.vision.m6m.j(r0)
            r8 = 0
            com.oplus.aiunit.vision.pad r9 = r9.f7960a
            if (r1 == 0) goto L_0x0033
            com.oplus.aiunit.vision.lad r1 = r9.W
            com.oplus.aiunit.vision.kad r1 = r1.c()
            int r2 = r9.V
            java.lang.String r2 = android.hardware.usb.UsbDevice.getDeviceName(r2)
            int r3 = r9.a0
            android.mtp.MtpDevice r1 = r1.b(r2)
            if (r1 != 0) goto L_0x0026
            r1 = r8
            goto L_0x002a
        L_0x0026:
            byte[] r1 = r1.getThumbnail(r3)
        L_0x002a:
            if (r1 != 0) goto L_0x0031
            byte[] r9 = r9.g0()
            goto L_0x0037
        L_0x0031:
            r2 = r1
            goto L_0x0038
        L_0x0033:
            byte[] r9 = r9.g0()
        L_0x0037:
            r2 = r9
        L_0x0038:
            java.lang.String r9 = "MtpImageRequest"
            if (r2 != 0) goto L_0x0042
            java.lang.String r10 = "decoding thumbnail failed bytes is null!"
            com.oplus.aiunit.vision.kg8.K(r9, r10, r8)
            goto L_0x009a
        L_0x0042:
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0074
            r5 = 0
            r6 = 960(0x3c0, float:1.345E-42)
            r3 = 0
            int r4 = r2.length     // Catch: all -> 0x0074
            r1 = r10
            r7 = r0
            android.graphics.Bitmap r10 = com.oplus.aiunit.vision.q64.f(r1, r2, r3, r4, r5, r6, r7)     // Catch: all -> 0x0074
            if (r10 == 0) goto L_0x006f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: all -> 0x0074
            boolean r0 = com.oplus.aiunit.vision.m6m.j(r0)     // Catch: all -> 0x0074
            r1 = 960(0x3c0, float:1.345E-42)
            r2 = 1
            if (r0 == 0) goto L_0x0062
            android.graphics.Bitmap r10 = com.oplus.aiunit.vision.w52.t(r10, r1, r2)     // Catch: all -> 0x0074
            goto L_0x0066
        L_0x0062:
            android.graphics.Bitmap r10 = com.oplus.aiunit.vision.w52.w(r10, r1, r2)     // Catch: all -> 0x0074
        L_0x0066:
            if (r10 == 0) goto L_0x009a
            com.oplus.aiunit.vision.dsa r0 = new com.oplus.aiunit.vision.dsa     // Catch: all -> 0x0074
            r0.<init>(r10, r8)     // Catch: all -> 0x0074
            r8 = r0
            goto L_0x009a
        L_0x006f:
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r8)     // Catch: all -> 0x0074
            goto L_0x007f
        L_0x0074:
            r10 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x007f:
            java.lang.Throwable r10 = kotlin.Result.m102exceptionOrNullimpl(r10)
            if (r10 == 0) goto L_0x009a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "decoding thumbnail failed="
            r0.<init>(r1)
            java.lang.String r10 = r10.getMessage()
            r0.append(r10)
            java.lang.String r10 = r0.toString()
            com.oplus.aiunit.vision.kg8.K(r9, r10, r8)
        L_0x009a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oad.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
    }
}
