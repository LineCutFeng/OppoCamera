package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class i14 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lz3 f5315a;

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage][exporting] EXPORT_WORK_IMAGE_COMPLETE";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage][exporting] EXPORT_WORK_VIDEO_COMPLETE";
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
            return "[handleMessage][exporting] EXPORT_WORK_EOF";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage][exporting] EXPORT_WORK_CANCEL";
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ int $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$progress = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return bic.a("[handleMessage][exporting] EXPORT_WORK_PROGRESS progress=", this.$progress);
        }
    }

    /* compiled from: CoBoxExportWorker.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[handleMessage][exporting] EXPORT_WORK_ERROR";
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
            return "[handleMessage][exporting] EXPORT_WORK_ALL_COMPLETE";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i14(lz3 lz3, Looper looper) {
        super(looper);
        this.f5315a = lz3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: android.media.MediaCodecInfo$VideoCapabilities */
    /* JADX DEBUG: Multi-variable search result rejected for r0v96, resolved type: com.oplus.aiunit.vision.ot4 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v44, resolved type: android.media.MediaCodecInfo$VideoCapabilities */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(25:62|(3:64|(1:66)(1:67)|68)(1:69)|70|(1:72)(1:(1:75)(1:76))|73|(1:78)(1:(1:81)(2:82|(1:84)))|79|85|(16:87|(2:89|(2:91|(2:93|(2:95|(2:97|(2:99|(2:101|(2:103|(1:105))(1:106))(1:107))(1:108))(1:109))(1:110))(1:111))(1:112))(1:113)|115|(2:117|(3:119|(2:121|(2:123|(2:125|(2:127|(1:129)(1:131))(1:132))(1:133))(1:134))|135)(1:136))(1:137)|138|(1:143)(1:142)|144|198|145|148|(1:150)(5:152|194|153|156|(1:158)(8:196|159|162|(1:164)(1:165)|166|(2:168|(2:202|170))(1:171)|172|204))|151|166|(0)(0)|172|204)|114|115|(0)(0)|138|(1:140)|143|144|198|145|148|(0)(0)|151|166|(0)(0)|172|204) */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x03bb, code lost:
        if (r7 != 33554432) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x040e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x040f, code lost:
        r4 = kotlin.Result.Companion;
        r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x03a1  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x03cb  */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x0421  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0432  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0497  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0178  */
    @Override // android.os.Handler
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void handleMessage(android.os.Message r28) {
        /*
        // Method dump skipped, instructions count: 1460
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i14.handleMessage(android.os.Message):void");
    }
}
