package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import com.oplus.gallery.cobox.systemdependencies.playback.FrameType;
import com.oplus.gallery.cobox.technologies.i;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageEncoderImpl.kt */
@SourceDebugExtension({"SMAP\nImageEncoderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEncoderImpl.kt\ncom/oplus/gallery/cobox/codec/export/impl/ImageEncoderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SupportExt.kt\ncom/oplus/gallery/cobox/codec/misc/SupportExtKt\n*L\n1#1,417:1\n1#2:418\n27#3,3:419\n27#3,3:422\n*S KotlinDebug\n*F\n+ 1 ImageEncoderImpl.kt\ncom/oplus/gallery/cobox/codec/export/impl/ImageEncoderImpl\n*L\n200#1:419,3\n335#1:422,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ssa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f10058a;
    public final xj9 b;
    public final kk9 c;
    public final rsa d = new rsa();
    public final Lazy e = LazyKt.lazy(new usa(this));

    /* compiled from: ImageEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ zri $renderTarget;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zri zri) {
            super(0);
            this.$renderTarget = zri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            FrameType frameType;
            zri zri = this.$renderTarget;
            if (zri != null) {
                Intrinsics.checkNotNullParameter(zri, "<this>");
                int i = zri.t.getInt("frame_type");
                FrameType.Companion.getClass();
                frameType = FrameType.IMAGE;
                if (i != frameType.ordinal()) {
                    FrameType frameType2 = FrameType.VIDEO;
                    if (i == frameType2.ordinal()) {
                        frameType = frameType2;
                    }
                }
            } else {
                frameType = null;
            }
            return "[exportImage] the target is not image: " + frameType;
        }
    }

    /* compiled from: ImageEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release][exporting]";
        }
    }

    /* compiled from: ImageEncoderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ssa this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ssa ssa) {
            super(0);
            this.this$0 = ssa;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.getClass();
            ((i) this.this$0.e.getValue()).close();
        }
    }

    public ssa(Context context, xj9 xj9, kk9 kk9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xj9, "exportRuntime");
        Intrinsics.checkNotNullParameter(kk9, "gxExecutor");
        this.f10058a = context;
        this.b = xj9;
        this.c = kk9;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:29|(2:31|(8:33|(1:36)|37|74|38|(2:40|(2:42|43)(7:44|(1:46)(2:47|(1:49)(1:50))|51|52|(1:54)|55|68))(1:56)|67|68))|34|(0)|37|74|38|(0)(0)|67|68) */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0136, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0137, code lost:
        r7 = kotlin.Result.Companion;
        r4 = com.oplus.aiunit.vision.vp1.c(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x013d, code lost:
        if (r4 != null) goto L_0x013f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x013f, code lost:
        com.oplus.aiunit.vision.cj.d("ImageEncoderImpl", null, new com.oplus.aiunit.vision.ysa(r12, r4), 2);
        r12 = r4.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x014b, code lost:
        if (r12 == null) goto L_0x014d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x014d, code lost:
        r12 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x014f, code lost:
        r12 = kotlin.text.StringsKt__StringsKt.contains$default(r12, "ENOSPC", false, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0155, code lost:
        if (r12 == false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0157, code lost:
        b(com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode.EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x015d, code lost:
        b(com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode.EXPORT_NO_SPACE_ERROR);
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00c9 A[Catch: all -> 0x0121, TRY_ENTER, TryCatch #2 {all -> 0x0136, blocks: (B:38:0x00bb, B:43:0x00de, B:55:0x011d, B:56:0x0128, B:40:0x00c9, B:42:0x00d1, B:52:0x010f, B:54:0x0115, B:44:0x00e3, B:46:0x00e7, B:47:0x00f2, B:49:0x00f6, B:50:0x00fa, B:51:0x00fd), top: B:74:0x00bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0128 A[Catch: all -> 0x0136, TRY_LEAVE, TryCatch #2 {all -> 0x0136, blocks: (B:38:0x00bb, B:43:0x00de, B:55:0x011d, B:56:0x0128, B:40:0x00c9, B:42:0x00d1, B:52:0x010f, B:54:0x0115, B:44:0x00e3, B:46:0x00e7, B:47:0x00f2, B:49:0x00f6, B:50:0x00fa, B:51:0x00fd), top: B:74:0x00bb }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.oplus.aiunit.vision.xh7 r12, com.oplus.aiunit.vision.zri r13) {
        /*
        // Method dump skipped, instructions count: 376
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ssa.a(com.oplus.aiunit.vision.xh7, com.oplus.aiunit.vision.zri):void");
    }

    public final void b(ExportErrorCode exportErrorCode) {
        this.d.f9599a.invoke(new zh7(exportErrorCode));
    }

    public final void c() {
        cj.f("ImageEncoderImpl", b.INSTANCE);
        this.c.a(new c(this));
    }
}
