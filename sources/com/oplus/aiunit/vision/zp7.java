package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FastCaptureBitmapRequester.kt */
@SourceDebugExtension({"SMAP\nFastCaptureBitmapRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastCaptureBitmapRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/FastCaptureBitmapRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,352:1\n1#2:353\n*E\n"})
/* loaded from: classes9.dex */
public final class zp7 implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13090a;
    public final swb b;
    public final rxi c;
    public final z1a d;
    public final g5a e;
    public final c7a f;
    public final com.oplus.gallery.business_lib.model.data.fastcapture.a g;
    public final k5a h;
    public final int i;
    public final boolean j;
    public final Lazy k;
    public final Lazy l;

    /* compiled from: FastCaptureBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<lu2> {
        final /* synthetic */ zp7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zp7 zp7) {
            super(0);
            this.this$0 = zp7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lu2 invoke() {
            zp7 zp7 = this.this$0;
            fue fue = zp7.b.f10117a.b;
            if (fue != null) {
                return mu2.c(fue, 0, null, zp7.c.f, 6);
            }
            return null;
        }
    }

    /* compiled from: FastCaptureBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ zp7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(zp7 zp7) {
            super(0);
            this.this$0 = zp7;
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            h7a h7a = (h7a) this.this$0.d.c(h7a.class);
            boolean z = false;
            if (h7a != null) {
                try {
                    Boolean l6 = h7a.l6("feature_is_support_camera_jpeg_exif_thumbnail", false);
                    AutoCloseableKt.closeFinally(h7a, null);
                    z = Intrinsics.areEqual(l6, Boolean.TRUE);
                } finally {
                    try {
                        throw th;
                    } catch (Throwable th) {
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x003c, code lost:
        if (r9.isCancelled() == true) goto L_0x0040;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zp7(android.content.Context r2, com.oplus.aiunit.vision.swb r3, com.oplus.aiunit.vision.rxi r4, com.oplus.aiunit.vision.z1a r5, com.oplus.aiunit.vision.g5a r6, com.oplus.aiunit.vision.c7a r7, com.oplus.gallery.business_lib.model.data.fastcapture.a r8, com.oplus.aiunit.vision.k5a r9) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "resourceKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "abilityBus"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "fastCaptureDetector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r1.<init>()
            r1.f13090a = r2
            r1.b = r3
            r1.c = r4
            r1.d = r5
            r1.e = r6
            r1.f = r7
            r1.g = r8
            r1.h = r9
            int r2 = r4.f9686a
            int r2 = com.oplus.aiunit.vision.m6m.e(r2)
            r1.i = r2
            if (r9 == 0) goto L_0x003f
            boolean r2 = r9.isCancelled()
            r3 = 1
            if (r2 != r3) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r3 = 0
        L_0x0040:
            r1.j = r3
            com.oplus.aiunit.vision.zp7$a r2 = new com.oplus.aiunit.vision.zp7$a
            r2.<init>(r1)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r1.k = r2
            com.oplus.aiunit.vision.zp7$b r2 = new com.oplus.aiunit.vision.zp7$b
            r2.<init>(r1)
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2)
            r1.l = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zp7.<init>(android.content.Context, com.oplus.aiunit.vision.swb, com.oplus.aiunit.vision.rxi, com.oplus.aiunit.vision.z1a, com.oplus.aiunit.vision.g5a, com.oplus.aiunit.vision.c7a, com.oplus.gallery.business_lib.model.data.fastcapture.a, com.oplus.aiunit.vision.k5a):void");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r3v18, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa<android.graphics.Bitmap> request() {
        /*
            r10 = this;
            long r0 = java.lang.System.currentTimeMillis()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "FastCaptureBitmapRequester.getBitmapFromCache("
            r3.<init>(r4)
            kotlin.Lazy r4 = r10.k
            java.lang.Object r4 = r4.getValue()
            com.oplus.aiunit.vision.lu2 r4 = (com.oplus.aiunit.vision.lu2) r4
            r3.append(r4)
            r4 = 46
            r3.append(r4)
            com.oplus.aiunit.vision.rxi r5 = r10.c
            int r6 = r5.f9686a
            r3.append(r6)
            r3.append(r4)
            boolean r4 = r10.j
            r6 = 41
            java.lang.String r3 = com.oplus.aiunit.vision.lg2.c(r3, r4, r6)
            com.oplus.aiunit.vision.oq7 r6 = new com.oplus.aiunit.vision.oq7
            r6.<init>(r10)
            java.lang.Object r3 = com.oplus.aiunit.vision.qi8.b(r3, r6)
            r2.element = r3
            r6 = 0
            if (r4 == 0) goto L_0x0042
            goto L_0x00b2
        L_0x0042:
            r4 = 1
            if (r3 != 0) goto L_0x006e
            com.oplus.aiunit.vision.nq7 r3 = new com.oplus.aiunit.vision.nq7
            r3.<init>(r10)
            java.lang.String r7 = "FastCaptureBitmapRequester.requestSource"
            java.lang.Object r3 = com.oplus.aiunit.vision.qi8.b(r7, r3)
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            com.oplus.aiunit.vision.sy4 r7 = r5.f
            boolean r7 = com.oplus.aiunit.vision.bse.g(r7)
            if (r7 != 0) goto L_0x0060
            int r7 = r10.i
            android.graphics.Bitmap r3 = com.oplus.aiunit.vision.w52.t(r3, r7, r4)
        L_0x0060:
            r2.element = r3
            if (r3 == 0) goto L_0x006e
            com.oplus.aiunit.vision.lq7 r7 = new com.oplus.aiunit.vision.lq7
            r7.<init>(r10, r3)
            java.lang.String r3 = "FastCaptureBitmapRequester.saveBitmapToCache"
            com.oplus.aiunit.vision.qi8.b(r3, r7)
        L_0x006e:
            T r3 = r2.element
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            if (r3 == 0) goto L_0x009a
            float r7 = r5.d
            r8 = 0
            int r9 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r9 != 0) goto L_0x007c
            goto L_0x007d
        L_0x007c:
            r4 = 0
        L_0x007d:
            if (r4 != 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r7 = r8
        L_0x0081:
            int r4 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r4 > 0) goto L_0x0086
            goto L_0x009b
        L_0x0086:
            android.content.Context r4 = r10.f13090a
            com.oplus.aiunit.vision.s72 r4 = com.oplus.aiunit.vision.s72.b(r4)
            android.graphics.Bitmap r4 = r4.a(r3, r7)
            r3.recycle()
            java.lang.String r3 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r3)
            r3 = r4
            goto L_0x009b
        L_0x009a:
            r3 = r6
        L_0x009b:
            r2.element = r3
            if (r3 == 0) goto L_0x00a7
            com.oplus.aiunit.vision.pxa r4 = new com.oplus.aiunit.vision.pxa
            boolean r5 = r5.o
            r4.<init>(r3, r5)
            r6 = r4
        L_0x00a7:
            com.oplus.aiunit.vision.mq7 r3 = new com.oplus.aiunit.vision.mq7
            r3.<init>(r0, r10, r2)
            java.lang.String r10 = "FastCaptureBitmapRequester"
            r0 = 3
            com.oplus.aiunit.vision.kg8.c(r10, r0, r3)
        L_0x00b2:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zp7.request():java.lang.Object");
    }
}
