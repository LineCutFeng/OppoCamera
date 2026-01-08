package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportOliveTask.kt */
@SourceDebugExtension({"SMAP\nExportOliveTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportOliveTask.kt\ncom/oplus/gallery/videoeditorpage/video/business/output/task/ExportOliveTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1#2:285\n*E\n"})
/* loaded from: classes11.dex */
public final class pi7 extends yg7 {
    public final ch6 e;
    public final mkn f;
    public final wcj g;
    public Bitmap h;
    public final ii7<f4j> i;
    public boolean j;
    public long k;
    public boolean l;

    /* compiled from: ExportOliveTask.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] cover bitmap is invalid, get frame again";
        }
    }

    /* compiled from: ExportOliveTask.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$error = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[run] ExportOliveTask run error: " + this.$error;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pi7(ch6 ch6, mkn mkn, wcj wcj, Bitmap bitmap, ii7<f4j> ii7) {
        super(ch6);
        Intrinsics.checkNotNullParameter(ch6, "videoEngine");
        Intrinsics.checkNotNullParameter(wcj, "saveVideoData");
        Intrinsics.checkNotNullParameter(ii7, "exportOliveListener");
        this.e = ch6;
        this.f = mkn;
        this.g = wcj;
        this.h = bitmap;
        this.i = ii7;
    }

    public static final void g(pi7 pi7) {
        int i;
        if (pi7.j) {
            i = 11;
        } else {
            i = 10;
        }
        pi7.i.b(new eme<>(i, v3j.a(i), null));
    }

    @Override // com.oplus.aiunit.vision.yg7
    public final boolean c() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.yg7
    public final void e(boolean z) {
        this.j = z;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.aiunit.vision.ch6 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.oplus.aiunit.vision.moa, T, com.oplus.aiunit.vision.ni7] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack r3, java.util.ArrayList r4) {
        /*
            r2 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            com.oplus.aiunit.vision.ni7 r1 = new com.oplus.aiunit.vision.ni7
            r1.<init>(r2, r0, r3, r4)
            r0.element = r1
            com.oplus.aiunit.vision.ch6 r3 = r2.e
            r3.b(r1)
            com.oplus.aiunit.vision.oi7 r4 = new com.oplus.aiunit.vision.oi7
            r4.<init>(r2)
            r1 = 0
            boolean r4 = r2.f(r4, r1)
            if (r4 == 0) goto L_0x0025
            T r2 = r0.element
            com.oplus.aiunit.vision.moa r2 = (com.oplus.aiunit.vision.moa) r2
            r3.S(r2)
            return
        L_0x0025:
            long r0 = java.lang.System.currentTimeMillis()
            r2.b = r0
            com.oplus.aiunit.vision.wcj r4 = r2.g
            int r0 = r4.d
            boolean r1 = com.oplus.aiunit.vision.ikn.c(r0)
            if (r1 != 0) goto L_0x0045
            r1 = 8
            boolean r1 = com.oplus.aiunit.vision.ikn.b(r0, r1)
            if (r1 != 0) goto L_0x0045
            r1 = 16
            boolean r1 = com.oplus.aiunit.vision.ikn.b(r0, r1)
            if (r1 == 0) goto L_0x0046
        L_0x0045:
            r0 = 2
        L_0x0046:
            r4.d = r0
            com.oplus.aiunit.vision.v15 r0 = new com.oplus.aiunit.vision.v15
            com.oplus.aiunit.vision.ii7<com.oplus.aiunit.vision.f4j> r1 = r2.i
            java.lang.String r2 = r2.c
            r0.<init>(r3, r4, r2, r1)
            r0.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pi7.h(com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack, java.util.ArrayList):void");
    }

    public final void i() {
        Object obj;
        int i;
        ArrayList b2;
        boolean z;
        IHdrMetadataPack iHdrMetadataPack;
        Bitmap bitmap;
        ColorSpace colorSpace;
        Bitmap bitmap2;
        Gainmap gainmap;
        ii7<f4j> ii7 = this.i;
        wcj wcj = this.g;
        try {
            Result.Companion companion = Result.Companion;
            n7h.f7473a.getClass();
            b2 = n7h.b();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (b2.isEmpty()) {
            ii7.b(new eme<>(7, v3j.a(7)));
            return;
        }
        wcj.c(Long.valueOf(yqd.b(wcj.b(), wcj.a())));
        Bitmap bitmap3 = this.h;
        boolean z2 = true;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            kg8.x("ExportOliveTask", 3, a.INSTANCE);
            r3n b3 = new p09(this.k, this.e, this.f).b();
            Bitmap b4 = b3.b();
            if (b4 == null || b4.isRecycled()) {
                z2 = false;
            }
            if (!z2) {
                ii7.b(new eme<>(3, v3j.a(3)));
                return;
            } else {
                this.h = b3.b();
                iHdrMetadataPack = b3.a();
            }
        } else if (!h01.c() || (bitmap2 = this.h) == null || (gainmap = bitmap2.getGainmap()) == null) {
            iHdrMetadataPack = null;
        } else {
            Intrinsics.checkNotNull(gainmap);
            iHdrMetadataPack = new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.e(gainmap));
        }
        Bitmap bitmap4 = this.h;
        if (bitmap4 != null) {
            bitmap = yg7.d(bitmap4, wcj.b());
        } else {
            bitmap = null;
        }
        this.h = bitmap;
        if (bitmap != null) {
            colorSpace = bitmap.getColorSpace();
        } else {
            colorSpace = null;
        }
        l52.a(bitmap, colorSpace, new tt7(a()), Bitmap.CompressFormat.JPEG, 100);
        h(iHdrMetadataPack, b2);
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s("ExportOliveTask", 3, null, new b(r2), 4);
            if (this.j) {
                i = 5;
            } else {
                i = 8;
            }
            ii7.b(new eme<>(i, v3j.a(i)));
        }
    }
}
