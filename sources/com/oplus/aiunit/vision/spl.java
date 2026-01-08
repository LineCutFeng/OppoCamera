package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag;
import com.oplus.tblplayer.retriever.IMediaMetadataRetriever;
import com.oplus.tblplayer.retriever.MediaMetadataRetrieverWrapper;
import com.oplus.tblplayer.retriever.TBLMediaMetadataRetriever;
import java.io.FileDescriptor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* compiled from: TBLVideoThumbnailDecoder.kt */
/* loaded from: classes10.dex */
public final class spl extends uin {

    /* renamed from: a  reason: collision with root package name */
    public IMediaMetadataRetriever f10033a;
    public int b;
    public int c;

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10034a;

        static {
            int[] iArr = new int[OptionFlag.values().length];
            try {
                iArr[OptionFlag.OPTION_PREVIOUS_SYNC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OptionFlag.OPTION_NEXT_SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OptionFlag.OPTION_CLOSEST_SYNC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OptionFlag.OPTION_CLOSEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10034a = iArr;
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] retriever release";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[close] retriever release failed";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeFrameBitmapAtTime] can't decode bitmap because retriever is null, it may be released";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[decodeFrameBitmapAtTime] decode frame with specified time failed";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ TBLMediaMetadataRetriever $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(TBLMediaMetadataRetriever tBLMediaMetadataRetriever) {
            super(0);
            this.$this_apply = tBLMediaMetadataRetriever;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$this_apply.setTargetImageFormat(1);
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[runWithTryCatching] set data source with TBL retriever failed";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[runWithTryCatching] try to set data source with system retriever failed";
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $path;
        final /* synthetic */ spl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(spl spl, String str) {
            super(0);
            this.this$0 = spl;
            this.$path = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IMediaMetadataRetriever iMediaMetadataRetriever = this.this$0.f10033a;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.setDataSource(this.$path);
            }
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ FileDescriptor $fd;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(FileDescriptor fileDescriptor) {
            super(0);
            this.$fd = fileDescriptor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource, fileDescriptor : " + this.$fd;
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ FileDescriptor $fd;
        final /* synthetic */ spl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(spl spl, FileDescriptor fileDescriptor) {
            super(0);
            this.this$0 = spl;
            this.$fd = fileDescriptor;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IMediaMetadataRetriever iMediaMetadataRetriever = this.this$0.f10033a;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.setDataSource(this.$fd);
            }
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ Uri $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(Uri uri) {
            super(0);
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource, Uri : " + this.$uri;
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        final /* synthetic */ spl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(spl spl, Context context, Uri uri) {
            super(0);
            this.this$0 = spl;
            this.$context = context;
            this.$uri = uri;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IMediaMetadataRetriever iMediaMetadataRetriever = this.this$0.f10033a;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.setDataSource(this.$context, this.$uri);
            }
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ long $length;
        final /* synthetic */ long $offset;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j, long j2) {
            super(0);
            this.$offset = j;
            this.$length = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDataSource, offset : " + this.$offset + ", length : " + this.$length;
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<Unit> {
        final /* synthetic */ FileDescriptor $fd;
        final /* synthetic */ long $length;
        final /* synthetic */ long $offset;
        final /* synthetic */ spl this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(spl spl, FileDescriptor fileDescriptor, long j, long j2) {
            super(0);
            this.this$0 = spl;
            this.$fd = fileDescriptor;
            this.$offset = j;
            this.$length = j2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            IMediaMetadataRetriever iMediaMetadataRetriever = this.this$0.f10033a;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.setDataSource(this.$fd, this.$offset, this.$length);
            }
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(int i) {
            super(0);
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setThumbnailSize], size=" + this.$size;
        }
    }

    /* compiled from: TBLVideoThumbnailDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setThumbnailSize] extract video size from metadata failed";
        }
    }

    public spl() {
        TBLMediaMetadataRetriever tBLMediaMetadataRetriever = new TBLMediaMetadataRetriever();
        s(new f(tBLMediaMetadataRetriever));
        this.f10033a = tBLMediaMetadataRetriever;
    }

    @Override // com.oplus.aiunit.vision.uin
    public final dsa a(int i2) {
        return c(i2, 0);
    }

    @Override // com.oplus.aiunit.vision.uin
    public final dsa c(int i2, long j2) {
        return k(j2, i2, OptionFlag.OPTION_CLOSEST_SYNC);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            kg8.c("TBLVideoThumbnailDecoder", 3, b.INSTANCE);
            IMediaMetadataRetriever iMediaMetadataRetriever = this.f10033a;
            if (iMediaMetadataRetriever != null) {
                iMediaMetadataRetriever.release();
            }
            this.f10033a = null;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.m("TBLVideoThumbnailDecoder", 3, r3, c.INSTANCE);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(16:6|(2:8|(14:(2:11|(1:13)(2:14|15))(1:16)|50|19|(2:21|(12:28|(10:30|35|38|(1:40)|41|(1:43)|44|(1:46)(1:47)|48|49)|34|35|38|(0)|41|(0)|44|(0)(0)|48|49)(12:25|(10:27|35|38|(0)|41|(0)|44|(0)(0)|48|49)|34|35|38|(0)|41|(0)|44|(0)(0)|48|49))(12:31|(10:33|35|38|(0)|41|(0)|44|(0)(0)|48|49)|34|35|38|(0)|41|(0)|44|(0)(0)|48|49)|36|37|38|(0)|41|(0)|44|(0)(0)|48|49))(1:17)|18|50|19|(0)(0)|36|37|38|(0)|41|(0)|44|(0)(0)|48|49) */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0036 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:19:0x0032, B:21:0x0036, B:23:0x003a, B:25:0x003e, B:27:0x0042, B:28:0x0048, B:30:0x004c, B:31:0x0051, B:33:0x0055, B:35:0x005e), top: B:50:0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0051 A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:19:0x0032, B:21:0x0036, B:23:0x003a, B:25:0x003e, B:27:0x0042, B:28:0x0048, B:30:0x004c, B:31:0x0051, B:33:0x0055, B:35:0x005e), top: B:50:0x0032 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008e  */
    @Override // com.oplus.aiunit.vision.uin
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa k(long r11, int r13, com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag r14) {
        /*
            r10 = this;
            java.lang.String r0 = "optionFlag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.oplus.tblplayer.retriever.IMediaMetadataRetriever r0 = r10.f10033a
            java.lang.String r1 = "TBLVideoThumbnailDecoder"
            r2 = 3
            r3 = 0
            if (r0 != 0) goto L_0x0013
            com.oplus.aiunit.vision.spl$d r10 = com.oplus.aiunit.vision.spl.d.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r10)
            return r3
        L_0x0013:
            int[] r0 = com.oplus.aiunit.vision.spl.a.f10034a
            int r14 = r14.ordinal()
            r14 = r0[r14]
            r0 = 1
            if (r14 == r0) goto L_0x0030
            r4 = 2
            if (r14 == r4) goto L_0x0031
            if (r14 == r2) goto L_0x002e
            r0 = 4
            if (r14 != r0) goto L_0x0028
            r7 = r2
            goto L_0x0032
        L_0x0028:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        L_0x002e:
            r7 = r4
            goto L_0x0032
        L_0x0030:
            r0 = 0
        L_0x0031:
            r7 = r0
        L_0x0032:
            kotlin.Result$Companion r14 = kotlin.Result.Companion     // Catch: all -> 0x0063
            if (r13 > 0) goto L_0x0051
            int r8 = r10.c     // Catch: all -> 0x0063
            if (r8 == 0) goto L_0x0048
            int r9 = r10.b     // Catch: all -> 0x0063
            if (r9 == 0) goto L_0x0048
            com.oplus.tblplayer.retriever.IMediaMetadataRetriever r4 = r10.f10033a     // Catch: all -> 0x0063
            if (r4 == 0) goto L_0x005d
            r5 = r11
            android.graphics.Bitmap r10 = r4.getScaledFrameAtTime(r5, r7, r8, r9)     // Catch: all -> 0x0063
            goto L_0x005e
        L_0x0048:
            com.oplus.tblplayer.retriever.IMediaMetadataRetriever r10 = r10.f10033a     // Catch: all -> 0x0063
            if (r10 == 0) goto L_0x005d
            android.graphics.Bitmap r10 = r10.getFrameAtTime(r11, r7)     // Catch: all -> 0x0063
            goto L_0x005e
        L_0x0051:
            com.oplus.tblplayer.retriever.IMediaMetadataRetriever r4 = r10.f10033a     // Catch: all -> 0x0063
            if (r4 == 0) goto L_0x005d
            r5 = r11
            r8 = r13
            r9 = r13
            android.graphics.Bitmap r10 = r4.getScaledFrameAtTime(r5, r7, r8, r9)     // Catch: all -> 0x0063
            goto L_0x005e
        L_0x005d:
            r10 = r3
        L_0x005e:
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)     // Catch: all -> 0x0063
            goto L_0x006e
        L_0x0063:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.Companion
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m99constructorimpl(r10)
        L_0x006e:
            java.lang.Throwable r11 = kotlin.Result.m102exceptionOrNullimpl(r10)
            if (r11 == 0) goto L_0x0079
            com.oplus.aiunit.vision.spl$e r12 = com.oplus.aiunit.vision.spl.e.INSTANCE
            com.oplus.aiunit.vision.kg8.m(r1, r2, r11, r12)
        L_0x0079:
            boolean r11 = kotlin.Result.m105isFailureimpl(r10)
            if (r11 == 0) goto L_0x0080
            goto L_0x0081
        L_0x0080:
            r3 = r10
        L_0x0081:
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            android.graphics.Bitmap r10 = com.oplus.aiunit.vision.w85.l(r3)
            com.oplus.aiunit.vision.dsa r11 = new com.oplus.aiunit.vision.dsa
            if (r10 != 0) goto L_0x008e
            com.oplus.gallery.standard_lib.codec.ImageCode r12 = com.oplus.gallery.standard_lib.codec.ImageCode.FAILED
            goto L_0x0090
        L_0x008e:
            com.oplus.gallery.standard_lib.codec.ImageCode r12 = com.oplus.gallery.standard_lib.codec.ImageCode.SUCCESS
        L_0x0090:
            r11.<init>(r10, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.spl.k(long, int, com.oplus.gallery.standard_lib.codec.videoframe.OptionFlag):com.oplus.aiunit.vision.dsa");
    }

    @Override // com.oplus.aiunit.vision.uin
    public final boolean m() {
        if (this.f10033a != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void n(int i2) {
        Object obj;
        int i3;
        int i4;
        String extractMetadata;
        String extractMetadata2;
        if (i2 <= 0) {
            kg8.H("TBLVideoThumbnailDecoder", 3, new p(i2));
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            IMediaMetadataRetriever iMediaMetadataRetriever = this.f10033a;
            if (iMediaMetadataRetriever == null || (extractMetadata2 = iMediaMetadataRetriever.extractMetadata(19)) == null) {
                i3 = 0;
            } else {
                Intrinsics.checkNotNull(extractMetadata2);
                i3 = Integer.parseInt(extractMetadata2);
            }
            this.b = i3;
            IMediaMetadataRetriever iMediaMetadataRetriever2 = this.f10033a;
            if (iMediaMetadataRetriever2 == null || (extractMetadata = iMediaMetadataRetriever2.extractMetadata(18)) == null) {
                i4 = 0;
            } else {
                Intrinsics.checkNotNull(extractMetadata);
                i4 = Integer.parseInt(extractMetadata);
            }
            this.c = i4;
            int i5 = this.b;
            if (!(i5 == 0 || i4 == 0)) {
                float f2 = (float) i2;
                float max = Math.max(f2 / ((float) i4), f2 / ((float) i5));
                if (max < 1.0f) {
                    this.c = MathKt.roundToInt(((float) this.c) * max);
                    this.b = MathKt.roundToInt(((float) this.b) * max);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.m("TBLVideoThumbnailDecoder", 3, r6, q.INSTANCE);
            this.c = 0;
            this.b = 0;
        }
    }

    public final void s(Function0<Unit> function0) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            function0.invoke();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.m("TBLVideoThumbnailDecoder", 3, r0, g.INSTANCE);
            close();
            this.f10033a = new MediaMetadataRetrieverWrapper();
            try {
                function0.invoke();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
            if (r4 != null) {
                kg8.m("TBLVideoThumbnailDecoder", 3, r4, h.INSTANCE);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        s(new i(this, str));
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(FileDescriptor fileDescriptor) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        kg8.c("TBLVideoThumbnailDecoder", 3, new j(fileDescriptor));
        s(new k(this, fileDescriptor));
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        kg8.c("TBLVideoThumbnailDecoder", 3, new l(uri));
        s(new m(this, context, uri));
    }

    @Override // com.oplus.aiunit.vision.uin
    public final void setDataSource(FileDescriptor fileDescriptor, long j2, long j3) {
        Intrinsics.checkNotNullParameter(fileDescriptor, "fd");
        kg8.c("TBLVideoThumbnailDecoder", 3, new n(j2, j3));
        s(new o(this, fileDescriptor, j2, j3));
    }
}
