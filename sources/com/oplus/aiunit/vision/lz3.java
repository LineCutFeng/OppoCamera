package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.vy3;
import com.oplus.gallery.cobox.components.ExportType;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.workflow.ExportResultStatus;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CoBoxExportWorker.kt */
@SourceDebugExtension({"SMAP\nCoBoxExportWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxExportWorker.kt\ncom/oplus/gallery/cobox/systemdependencies/export/CoBoxExportWorker\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1493:1\n1#2:1494\n288#3,2:1495\n*S KotlinDebug\n*F\n+ 1 CoBoxExportWorker.kt\ncom/oplus/gallery/cobox/systemdependencies/export/CoBoxExportWorker\n*L\n1070#1:1495,2\n*E\n"})
/* loaded from: classes8.dex */
public final class lz3 {

    /* renamed from: a  reason: collision with root package name */
    public final yi7 f6978a;
    public final Context b;
    public final xj9 c;
    public final kk9 d;
    public final zen e;
    public boolean f;
    public xh7 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public ssa m;
    public jen n;
    public int o;
    public oic r;
    public boolean s;
    public boolean t;
    public boolean u;
    public com.oplus.gallery.cobox.assets.b x;
    public final HandlerThread y;
    public final i14 z;
    public final ArrayList p = new ArrayList();
    public h3b q = h3b.c;
    public final AtomicBoolean v = new AtomicBoolean(false);
    public final AtomicBoolean w = new AtomicBoolean(false);

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final m71 f6979a;
        public final t1 b;
        public final h3b c;
        public final boolean d;
        public final boolean e;
        public final yk7 f;

        public a(fx3 fx3, t1 t1Var, h3b h3b, boolean z, boolean z2, yk7 yk7) {
            Intrinsics.checkNotNullParameter(fx3, "assetMgr");
            Intrinsics.checkNotNullParameter(t1Var, "configs");
            Intrinsics.checkNotNullParameter(h3b, "viewportSize");
            Intrinsics.checkNotNullParameter(yk7, "outExportable");
            this.f6979a = fx3;
            this.b = t1Var;
            this.c = h3b;
            this.d = z;
            this.e = z2;
            this.f = yk7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f6979a, aVar.f6979a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d && this.e == aVar.e && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            return this.f.hashCode() + rd5.a(this.e, rd5.a(this.d, (hashCode2 + ((hashCode + (this.f6979a.hashCode() * 31)) * 31)) * 31, 31), 31);
        }

        public final String toString() {
            return "ExportConfigData(assetMgr=" + this.f6979a + ", configs=" + this.b + ", viewportSize=" + this.c + ", enableVideoHdr=" + this.d + ", isWideColorGamut=" + this.e + ", outExportable=" + this.f + ")";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6980a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[ExportType.values().length];
            try {
                iArr[ExportType.LIVEPHOTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6980a = iArr;
            int[] iArr2 = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr2[LayoutManager.LayoutClassification.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[LayoutManager.LayoutClassification.RESIZEABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[ExportErrorCode.values().length];
            try {
                iArr3[ExportErrorCode.EXPORT_CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            c = iArr3;
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[createImageEncoder][exporting]";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<zk7, Unit> {
        final /* synthetic */ lz3 this$0;

        /* compiled from: CoBoxExportWorker.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<zh7, Unit> {
            final /* synthetic */ zk7 $this_invoke;
            final /* synthetic */ lz3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(zk7 zk7, lz3 lz3) {
                super(1);
                this.$this_invoke = zk7;
                this.this$0 = lz3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(zh7 zh7) {
                invoke(zh7);
                return Unit.INSTANCE;
            }

            public final void invoke(zh7 zh7) {
                Unit unit;
                if (zh7 != null) {
                    this.this$0.i(6, zh7);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    lz3 lz3 = this.this$0;
                    lz3.i = true;
                    lz3.i(1, null);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(lz3 lz3) {
            super(1);
            this.this$0 = lz3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zk7 zk7) {
            invoke(zk7);
            return Unit.INSTANCE;
        }

        public final void invoke(zk7 zk7) {
            Intrinsics.checkNotNullParameter(zk7, "$this$invoke");
            zk7.a(new a(zk7, this.this$0));
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onComplete][exporting] is already complete";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ ExportErrorCode $code;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ExportErrorCode exportErrorCode) {
            super(0);
            this.$code = exportErrorCode;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            ExportErrorCode exportErrorCode = this.$code;
            return "[onError][exporting] code:" + exportErrorCode;
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestCancel][exporting]";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ long $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j) {
            super(0);
            this.$result = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return aw.a("[writeExif][exporting] failed. updateExifTagFlags result:", this.$result);
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ xh7 $localOption;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(xh7 xh7) {
            super(0);
            this.$localOption = xh7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return zxh.a("[writeExif][exporting] openFileDescriptor failed. exportDestination.path：", this.$localOption.k);
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lda.b("[writeExif][exporting] catch exception: ", this.$it.getMessage());
        }
    }

    public lz3(yi7 yi7, Context context, xj9 xj9, vy3.a aVar, vy3.m mVar) {
        Intrinsics.checkNotNullParameter(yi7, "reply");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xj9, "runtime");
        Intrinsics.checkNotNullParameter(aVar, "gxExecutor");
        Intrinsics.checkNotNullParameter(mVar, "exportResult");
        this.f6978a = yi7;
        this.b = context;
        this.c = xj9;
        this.d = aVar;
        this.e = mVar;
        HandlerThread a2 = de3.a("CoBoxExportWorker");
        this.y = a2;
        this.z = new i14(this, a2.getLooper());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r25v0, resolved type: com.oplus.aiunit.vision.lz3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.zh7, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x039a, code lost:
        if (((java.lang.Boolean) r8).booleanValue() != r7) goto L_0x039d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0234  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x02bf  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02c6  */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0375  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x03a0  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x024c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.aiunit.vision.lz3 r25) {
        /*
        // Method dump skipped, instructions count: 1004
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lz3.a(com.oplus.aiunit.vision.lz3):void");
    }

    public static boolean c(t1 t1Var) {
        int i2 = b.b[t1Var.Q0().d().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return false;
        }
        if (i2 == 3 || i2 == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void b(xh7 xh7) {
        if (this.m == null) {
            cj.f("CoBoxExportWorker", c.INSTANCE);
            ssa ssa = new ssa(this.b, this.c, this.d);
            d dVar = new d(this);
            rsa rsa = ssa.d;
            rsa.getClass();
            Intrinsics.checkNotNullParameter(dVar, NotificationCompat.CATEGORY_EVENT);
            dVar.invoke((d) rsa);
            this.m = ssa;
        }
    }

    public final boolean d() {
        return this.f6978a.b();
    }

    public final void e(zh7 zh7) {
        boolean z;
        Unit unit = null;
        if (this.u) {
            cj.g("CoBoxExportWorker", null, e.INSTANCE);
            return;
        }
        this.u = true;
        yi7 yi7 = this.f6978a;
        if (zh7 != null) {
            if (b.c[zh7.f13001a.ordinal()] == 1) {
                yi7.g(new zi7(ExportResultStatus.CANCEL, null));
            } else {
                this.e.d().invoke(zh7);
                yi7.g(new zi7(ExportResultStatus.FAIL, null));
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            ExportResultStatus exportResultStatus = ExportResultStatus.SUCCESS;
            Pair[] pairArr = new Pair[2];
            xh7 xh7 = this.g;
            boolean z2 = false;
            if (xh7 == null || !xh7.o) {
                z = false;
            } else {
                z = true;
            }
            pairArr[0] = TuplesKt.to("ext_olive_hdr_image", Boolean.valueOf(z));
            xh7 xh72 = this.g;
            if (xh72 != null && xh72.p) {
                z2 = true;
            }
            pairArr[1] = TuplesKt.to("ext_olive_hdr_video", Boolean.valueOf(z2));
            yi7.g(new zi7(exportResultStatus, lzc.b(MapsKt.mutableMapOf(pairArr))));
        }
    }

    public final void f(ExportErrorCode exportErrorCode) {
        cj.f("CoBoxExportWorker", new f(exportErrorCode));
        i(6, new zh7(exportErrorCode));
    }

    public final void g(float f2) {
        if (!d() && !this.u) {
            this.f6978a.a().invoke(Float.valueOf(f2));
        }
    }

    public final void h() {
        yi7 yi7 = this.f6978a;
        if (!yi7.isCancelled()) {
            cj.f("CoBoxExportWorker", g.INSTANCE);
            yi7.d();
            this.z.removeMessages(5);
            e(new zh7(ExportErrorCode.EXPORT_CANCEL));
        }
    }

    public final void i(int i2, Object obj) {
        i14 i14 = this.z;
        if (obj == null) {
            i14.sendEmptyMessage(i2);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i2;
        obtain.obj = obj;
        i14.sendMessage(obtain);
    }

    public final boolean j(xh7 xh7) {
        Object obj;
        boolean z;
        ExportErrorCode exportErrorCode;
        Unit unit;
        ExportErrorCode exportErrorCode2;
        Unit unit2;
        if (xh7 == null) {
            return false;
        }
        ExportType exportType = xh7.m;
        try {
            Result.Companion companion = Result.Companion;
            ParcelFileDescriptor openFileDescriptor = this.b.getContentResolver().openFileDescriptor(xh7.k, OpenFileMode.MODE_READ_AND_WRITE.getMode());
            if (openFileDescriptor != null) {
                ExifInterface exifInterface = new ExifInterface(openFileDescriptor.getFileDescriptor());
                vd7.e(exifInterface, xh7.r);
                if (exportType == ExportType.LIVEPHOTO) {
                    if (exifInterface.getAttribute(ExifInterface.TAG_USER_COMMENT) != null) {
                        long d2 = vd7.d(exifInterface);
                        if (d2 == -1) {
                            cj.g("CoBoxExportWorker", null, new h(d2));
                            CloseableKt.closeFinally(openFileDescriptor, null);
                            return false;
                        }
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    if (unit2 == null) {
                        exifInterface.setAttribute(ExifInterface.TAG_USER_COMMENT, "Oplus_8388608");
                        exifInterface.saveAttributes();
                    }
                }
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(openFileDescriptor, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (unit == null) {
            cj.g("CoBoxExportWorker", null, new i(xh7));
            if (exportType == ExportType.LIVEPHOTO) {
                exportErrorCode2 = ExportErrorCode.EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR;
            } else {
                exportErrorCode2 = ExportErrorCode.EXPORT_IMAGE_WRITE_EXIF_ERROR;
            }
            f(exportErrorCode2);
            return false;
        }
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
        if (r12 == null) {
            return true;
        }
        cj.d("CoBoxExportWorker", null, new j(r12), 2);
        String message = r12.getMessage();
        if (message == null) {
            z = false;
        } else {
            z = StringsKt__StringsKt.contains$default(message, "ENOSPC", false, 2, (Object) null);
        }
        if (!z) {
            if (exportType == ExportType.LIVEPHOTO) {
                exportErrorCode = ExportErrorCode.EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR;
            } else {
                exportErrorCode = ExportErrorCode.EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR;
            }
            f(exportErrorCode);
        } else {
            f(ExportErrorCode.EXPORT_NO_SPACE_ERROR);
        }
        return false;
    }
}
