package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XqipResourceRequester.kt */
@SourceDebugExtension({"SMAP\nXqipResourceRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XqipResourceRequester.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/bitmap/XqipResourceRequester\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
/* loaded from: classes9.dex */
public final class s8o implements p4a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9802a;
    public final uwb b;
    public final rxi c;
    public final z1a d;
    public final g5a e;
    public final c7a f;
    public final k5a g;

    public s8o(Context context, uwb uwb, rxi rxi, z1a z1a, g5a g5a, c7a c7a, k5a k5a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uwb, "originalResource");
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        this.f9802a = context;
        this.b = uwb;
        this.c = rxi;
        this.d = z1a;
        this.e = g5a;
        this.f = c7a;
        this.g = k5a;
    }

    public final Bitmap a(qwb qwb) {
        swb swb;
        gm gmVar;
        pxa<Bitmap> i;
        Bitmap bitmap;
        rxi rxi = this.c;
        float f = rxi.d;
        sxi b = txi.b(qwb);
        if (b instanceof swb) {
            swb = (swb) b;
        } else {
            swb = null;
        }
        if (swb == null) {
            return null;
        }
        rxi.d = 0.0f;
        Unit unit = Unit.INSTANCE;
        g5a g5a = this.e;
        c7a c7a = this.f;
        k5a k5a = this.g;
        if (!t0d.j(swb.f())) {
            rue rue = z1n.f12811a;
            qwb qwb2 = swb.f10117a;
            if (!z1n.i(qwb2.b)) {
                if (t0d.n(swb.f()) || z1n.j(qwb2.b)) {
                    gmVar = new txb(this.f9802a, swb, rxi, this.d, g5a, c7a, k5a);
                } else {
                    kg8.u("XqipResourceRequesterCopy", null, new r8o(swb), 2);
                    gmVar = null;
                }
                if (gmVar != null || (i = gmVar.request()) == null || (bitmap = i.f8733a) == null) {
                    return null;
                }
                rxi.d = f;
                g5a.g.K.getClass();
                Bitmap u = w52.u(bitmap, null, ((float) g5a.g.a.d.b) / ((float) bitmap.getWidth()), true);
                Intrinsics.checkNotNull(u);
                float f2 = rxi.d;
                if (f2 <= 0.0f) {
                    return u;
                }
                Bitmap a2 = s72.b(this.f9802a).a(u, f2);
                u.recycle();
                Intrinsics.checkNotNullExpressionValue(a2, "apply(...)");
                return a2;
            }
        }
        gmVar = new vvb(this.f9802a, swb, rxi, this.d, g5a, c7a, k5a);
        return gmVar != null ? null : null;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x008b */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.oplus.aiunit.vision.pxa] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0061 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:11:0x002f, B:15:0x0035, B:18:0x003b, B:20:0x003f, B:22:0x0045, B:23:0x004f, B:25:0x0055, B:28:0x0061, B:30:0x0065, B:32:0x0071, B:34:0x007d, B:36:0x0081, B:38:0x0085, B:41:0x008d, B:42:0x0092), top: B:47:0x002f }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x008d A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:11:0x002f, B:15:0x0035, B:18:0x003b, B:20:0x003f, B:22:0x0045, B:23:0x004f, B:25:0x0055, B:28:0x0061, B:30:0x0065, B:32:0x0071, B:34:0x007d, B:36:0x0081, B:38:0x0085, B:41:0x008d, B:42:0x0092), top: B:47:0x002f }] */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pxa<android.graphics.Bitmap> request() {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            com.oplus.aiunit.vision.k5a r2 = r9.g
            if (r2 == 0) goto L_0x000e
            boolean r2 = r2.isCancelled()
            if (r2 != r0) goto L_0x000e
            r2 = r0
            goto L_0x000f
        L_0x000e:
            r2 = r1
        L_0x000f:
            r3 = 0
            if (r2 == 0) goto L_0x0014
            goto L_0x00a9
        L_0x0014:
            com.oplus.aiunit.vision.rxi r2 = r9.c
            com.oplus.aiunit.vision.yu2 r4 = r2.a()
            com.oplus.aiunit.vision.yu2$d r5 = com.oplus.aiunit.vision.yu2.d.b
            boolean r4 = r4.a(r5)
            com.oplus.aiunit.vision.yu2 r2 = r2.a()
            com.oplus.aiunit.vision.yu2$i r5 = com.oplus.aiunit.vision.yu2.i.b
            boolean r2 = r2.a(r5)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch: all -> 0x009a
            if (r4 != 0) goto L_0x0034
            goto L_0x0035
        L_0x0034:
            r0 = r1
        L_0x0035:
            com.oplus.aiunit.vision.g5a r4 = r9.e     // Catch: all -> 0x009a
            com.oplus.aiunit.vision.uwb r6 = r9.b
            if (r4 == 0) goto L_0x005e
            com.oplus.aiunit.vision.abb r7 = r6.d     // Catch: all -> 0x009a
            if (r7 == 0) goto L_0x004f
            com.oplus.aiunit.vision.g5a$g r4 = r4.W0()     // Catch: all -> 0x009a
            if (r4 == 0) goto L_0x005e
            com.oplus.aiunit.vision.abb r7 = r6.d     // Catch: all -> 0x009a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: all -> 0x009a
            android.graphics.Bitmap r0 = r4.g(r7, r0)     // Catch: all -> 0x009a
            goto L_0x005f
        L_0x004f:
            com.oplus.aiunit.vision.g5a$g r4 = r4.W0()     // Catch: all -> 0x009a
            if (r4 == 0) goto L_0x005e
            java.lang.String r7 = r6.f11003a     // Catch: all -> 0x009a
            int r8 = r6.b     // Catch: all -> 0x009a
            android.graphics.Bitmap r0 = r4.f(r8, r7, r0)     // Catch: all -> 0x009a
            goto L_0x005f
        L_0x005e:
            r0 = r3
        L_0x005f:
            if (r0 == 0) goto L_0x007b
            com.oplus.aiunit.vision.c7a r9 = r9.f     // Catch: all -> 0x009a
            if (r9 == 0) goto L_0x008b
            java.lang.Boolean r2 = r9.n5()     // Catch: all -> 0x009a
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: all -> 0x009a
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)     // Catch: all -> 0x009a
            if (r2 == 0) goto L_0x008b
            android.graphics.ColorSpace$Named r2 = android.graphics.ColorSpace.Named.SRGB     // Catch: all -> 0x009a
            android.graphics.ColorSpace r2 = android.graphics.ColorSpace.get(r2)     // Catch: all -> 0x009a
            r9.e0(r2, r0)     // Catch: all -> 0x009a
            goto L_0x008b
        L_0x007b:
            if (r2 == 0) goto L_0x008a
            T r0 = r5.element     // Catch: all -> 0x009a
            if (r0 != 0) goto L_0x008a
            com.oplus.aiunit.vision.qwb r0 = r6.c     // Catch: all -> 0x009a
            if (r0 == 0) goto L_0x008a
            android.graphics.Bitmap r0 = r9.a(r0)     // Catch: all -> 0x009a
            goto L_0x008b
        L_0x008a:
            r0 = r3
        L_0x008b:
            if (r0 == 0) goto L_0x0092
            com.oplus.aiunit.vision.pxa r3 = new com.oplus.aiunit.vision.pxa     // Catch: all -> 0x009a
            r3.<init>(r0, r1)     // Catch: all -> 0x009a
        L_0x0092:
            r5.element = r3     // Catch: all -> 0x009a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: all -> 0x009a
            kotlin.Result.m99constructorimpl(r9)     // Catch: all -> 0x009a
            goto L_0x00a4
        L_0x009a:
            r9 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            kotlin.Result.m99constructorimpl(r9)
        L_0x00a4:
            T r9 = r5.element
            r3 = r9
            com.oplus.aiunit.vision.pxa r3 = (com.oplus.aiunit.vision.pxa) r3
        L_0x00a9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s8o.request():java.lang.Object");
    }
}
