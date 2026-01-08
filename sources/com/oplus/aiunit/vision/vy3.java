package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ty3;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportConfigureSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportImageSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportLivePhotoSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportRunTimeSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.abnormal.ExportVideoSubErrorType;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.export.ExportErrorCode;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.io.File;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportManager.kt */
/* loaded from: classes8.dex */
public final class vy3 extends b16 implements ji7 {
    public final ly3 b;
    public final boolean d;
    public final boolean e;
    public lz3 l;
    public final String c = "export";
    public final Lazy f = LazyKt.lazy(new e(this));
    public final Lazy g = LazyKt.lazy(new o(this));
    public final Lazy h = LazyKt.lazy(new c(this));
    public final Lazy i = LazyKt.lazy(new d(this));
    public final Lazy j = LazyKt.lazy(new j(this));
    public final Lazy k = LazyKt.lazy(new f(this));
    public final Lazy m = LazyKt.lazy(new i(this));

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public final class a implements kk9 {

        /* renamed from: a  reason: collision with root package name */
        public final TaskManager f11467a;

        public a(TaskManager taskManager) {
            this.f11467a = taskManager;
        }

        @Override // com.oplus.aiunit.vision.kk9
        public final <R> rd8<R> a(Function0<? extends R> function0) {
            Intrinsics.checkNotNullParameter(function0, "onRun");
            TaskManager taskManager = this.f11467a;
            if (taskManager != null) {
                return taskManager.G0(TaskManager.Pipe.Output, true, function0);
            }
            return null;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11468a;

        static {
            int[] iArr = new int[ExportErrorCode.values().length];
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_DESTINATION_EMPTY_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_SAVE_TO_FILE_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_WRITE_EXIF_ERROR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_ENCODER_CREATE_ERROR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_ENCODER_START_ERROR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_DECODER_LOAD_ERROR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_DECODER_RUNTIME_ERROR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_VIDEO_MUXER_CREATE_ERROR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_RUNTIME_VIDEO_ENCODER_ERROR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_NO_SPACE_ERROR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[ExportErrorCode.NO_ERROR.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[ExportErrorCode.EXPORT_CANCEL.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            f11468a = iArr;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<fx3> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fx3 invoke() {
            wol wol = this.this$0.b.b().c.get("assets");
            if (wol instanceof fx3) {
                return (fx3) wol;
            }
            return null;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<xx3> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xx3 invoke() {
            wol wol = this.this$0.b.b().c.get("caching");
            Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.cache.CoBoxCachingManager");
            return (xx3) wol;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<t1> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final t1 invoke() {
            wol wol = this.this$0.b.b().c.get("configs");
            if (wol instanceof t1) {
                return (t1) wol;
            }
            return null;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<xj9> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final xj9 invoke() {
            return ((TaskManager) this.this$0.g.getValue()).p();
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            lz3 lz3 = this.this$0.l;
            Integer num = null;
            yi7 yi7 = lz3 != null ? lz3.f6978a : null;
            if (yi7 != null) {
                num = Integer.valueOf(yi7.hashCode());
            }
            return "[finishExport][exporting] finishExport: replyHash=" + num;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[finishExport] exportWork is null, did you have create it?";
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<a> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a((TaskManager) this.this$0.g.getValue());
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<w24> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w24 invoke() {
            wol wol = this.this$0.b.b().c.get("playback");
            Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.playback.CoBoxPlaybackManager");
            return (w24) wol;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startExport] already crate exportWorker";
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ xi7 $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(xi7 xi7) {
            super(0);
            this.$reply = xi7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return bic.a("[startExport][exporting] startExport: replyHash=", this.$reply.hashCode());
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class m implements zen {

        /* renamed from: a  reason: collision with root package name */
        public final d f11469a;
        public final a b;
        public final b c;
        public final c d;

        /* compiled from: CoBoxExportManager.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<zh7, Unit> {
            final /* synthetic */ vy3 this$0;

            /* compiled from: CoBoxExportManager.kt */
            /* renamed from: com.oplus.aiunit.vision.vy3$m$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0520a extends Lambda implements Function0<String> {
                public static final C0520a INSTANCE = new C0520a();

                public C0520a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onComplete] complete by error";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(vy3 vy3) {
                super(1);
                this.this$0 = vy3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(zh7 zh7) {
                invoke(zh7);
                return Unit.INSTANCE;
            }

            public final void invoke(zh7 zh7) {
                t1 t1Var;
                s1 E0;
                if (zh7 != null) {
                    vy3 vy3 = this.this$0;
                    cj.a("CoBoxExportManager", C0520a.INSTANCE);
                    lz3 lz3 = vy3.l;
                    ry3 ry3 = null;
                    yi7 yi7 = lz3 != null ? lz3.f6978a : null;
                    if (yi7 != null) {
                        cj.d("CoBoxExportManager", null, new dz3(zh7), 2);
                        int[] iArr = b.f11468a;
                        ExportErrorCode exportErrorCode = zh7.f13001a;
                        switch (iArr[exportErrorCode.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                switch (iArr[exportErrorCode.ordinal()]) {
                                    case 1:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_VIDEO_CREATE_TEMP_FILE_ERROR);
                                        break;
                                    case 2:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_VIDEO_CREATE_CACHE_DIR_ERROR);
                                        break;
                                    case 3:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_VIDEO_EXCEPTION_ERROR);
                                        break;
                                    case 4:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_NO_AUDIO_VIDEO_ERROR);
                                        break;
                                    case 5:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_VIDEO_UNSUPPORTED_RESOLUTION);
                                        break;
                                    case 6:
                                        ry3 = new ty3.a(yi7, ExportConfigureSubErrorType.EXPORT_CONFIG_VIDEO_ENCODER_CONFIG_ERROR);
                                        break;
                                }
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                                switch (iArr[exportErrorCode.ordinal()]) {
                                    case 7:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_CREATE_FRAME_BUFFER_ERROR);
                                        break;
                                    case 8:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_DESTINATION_EMPTY_ERROR);
                                        break;
                                    case 9:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_HWB_CREATE_BITMAP_EXCEPTION_ERROR);
                                        break;
                                    case 10:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_HWB_CREATE_BITMAP_NULL_ERROR);
                                        break;
                                    case 11:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_CREATE_BITMAP_NULL_ERROR);
                                        break;
                                    case 12:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_SAVE_TO_FILE_ERROR);
                                        break;
                                    case 13:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_SAVE_TO_FILE_EXCEPTION_ERROR);
                                        break;
                                    case 14:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_WRITE_EXIF_ERROR);
                                        break;
                                    case 15:
                                        ry3 = new ty3.d(yi7, ExportImageSubErrorType.EXPORT_IMAGE_WRITE_EXIF_EXCEPTION_ERROR);
                                        break;
                                }
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                                switch (iArr[exportErrorCode.ordinal()]) {
                                    case 16:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_ENCODER_CREATE_ERROR);
                                        break;
                                    case 17:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_ENCODER_START_ERROR);
                                        break;
                                    case 18:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_ENCODER_GET_INPUT_SURFACE_ERROR);
                                        break;
                                    case 19:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_DECODER_LOAD_ERROR);
                                        break;
                                    case 20:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_DECODER_RUNTIME_ERROR);
                                        break;
                                    case 21:
                                        ry3 = new ty3.i(yi7, ExportVideoSubErrorType.EXPORT_VIDEO_MUXER_CREATE_ERROR);
                                        break;
                                }
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                                switch (iArr[exportErrorCode.ordinal()]) {
                                    case 22:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_GET_PATH_FROM_URI_ERROR);
                                        break;
                                    case 23:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_UNSUPPORTED_SCHEME_ERROR);
                                        break;
                                    case 24:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_SAVE_TO_FILE_ERROR);
                                        break;
                                    case 25:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_SAVE_TO_FILE_EXCEPTION_ERROR);
                                        break;
                                    case 26:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_WRITE_EXIF_ERROR);
                                        break;
                                    case 27:
                                        ry3 = new ty3.e(yi7, ExportLivePhotoSubErrorType.EXPORT_LIVE_PHOTO_WRITE_EXIF_EXCEPTION_ERROR);
                                        break;
                                }
                            case 28:
                            case 29:
                                int i = iArr[exportErrorCode.ordinal()];
                                if (i != 28) {
                                    if (i == 29) {
                                        ry3 = new ty3.f(yi7, ExportRunTimeSubErrorType.EXPORT_RUNTIME_WRITE_SAMPLE_DATA_ERROR);
                                        break;
                                    }
                                } else {
                                    ry3 = new ty3.f(yi7, ExportRunTimeSubErrorType.EXPORT_RUNTIME_VIDEO_ENCODER_ERROR);
                                    break;
                                }
                                break;
                            case 30:
                                ry3 = new ty3.g(yi7, yi7.getOptions().c);
                                break;
                            case 31:
                            case 32:
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        if (ry3 != null && (t1Var = (t1) vy3.f.getValue()) != null && (E0 = t1Var.E0()) != null) {
                            E0.j(ry3);
                        }
                    }
                }
            }
        }

        /* compiled from: CoBoxExportManager.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<String, String, File> {
            final /* synthetic */ vy3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(vy3 vy3) {
                super(2);
                this.this$0 = vy3;
            }

            public final File invoke(String str, String str2) {
                File a2;
                Intrinsics.checkNotNullParameter(str, "prefix");
                Intrinsics.checkNotNullParameter(str2, "extension");
                xx3 xx3 = (xx3) this.this$0.i.getValue();
                xx3.getClass();
                Intrinsics.checkNotNullParameter(str, "prefix");
                Intrinsics.checkNotNullParameter(str2, "extension");
                vv2 vv2 = xx3.d;
                if (vv2 != null && (a2 = vv2.a(str, str2)) != null) {
                    return a2;
                }
                File cacheDir = xx3.b.getContext().getCacheDir();
                File file = new File(cacheDir + "/temp_collage");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, gg8.b(new Object[]{str, UUID.randomUUID().toString(), str2}, 3, "%s_temp_file_%s.%s", "format(...)"));
                if (file2.exists()) {
                    if (file2.isFile()) {
                        file2.delete();
                    } else {
                        xx3.V0(file2);
                    }
                }
                file2.createNewFile();
                return file2;
            }
        }

        /* compiled from: CoBoxExportManager.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function1<File, Unit> {
            final /* synthetic */ vy3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(vy3 vy3) {
                super(1);
                this.this$0 = vy3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(File file) {
                invoke(file);
                return Unit.INSTANCE;
            }

            public final void invoke(File file) {
                Unit unit;
                Object obj;
                Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                xx3 xx3 = (xx3) this.this$0.i.getValue();
                xx3.getClass();
                Intrinsics.checkNotNullParameter(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                vv2 vv2 = xx3.d;
                if (vv2 != null) {
                    vv2.b(file);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null && file.exists()) {
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.m99constructorimpl(Boolean.valueOf(file.delete()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                    if (r1 != null) {
                        cj.g("CoBoxCachingManager", null, new wx3(r1));
                    }
                }
            }
        }

        /* compiled from: CoBoxExportManager.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function1<Float, Unit> {
            final /* synthetic */ xi7 $reply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(xi7 xi7) {
                super(1);
                this.$reply = xi7;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                invoke(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f) {
                ((kz3) this.$reply).i = f;
            }
        }

        public m(xi7 xi7, vy3 vy3) {
            this.f11469a = new d(xi7);
            this.b = new a(vy3);
            this.c = new b(vy3);
            this.d = new c(vy3);
        }

        @Override // com.oplus.aiunit.vision.zen
        public final Function1<Float, Unit> a() {
            return this.f11469a;
        }

        @Override // com.oplus.aiunit.vision.zen
        public final Function1<File, Unit> b() {
            return this.d;
        }

        @Override // com.oplus.aiunit.vision.zen
        public final Function2<String, String, File> c() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.zen
        public final Function1<zh7, Unit> d() {
            return this.b;
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startExport] crate exportWorker success";
        }
    }

    /* compiled from: CoBoxExportManager.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<TaskManager> {
        final /* synthetic */ vy3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(vy3 vy3) {
            super(0);
            this.this$0 = vy3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TaskManager invoke() {
            wol wol = this.this$0.b.b().c.get("tasks");
            Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.task.TaskManager");
            return (TaskManager) wol;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0087, code lost:
        if (r4 != false) goto L_0x008b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public vy3(com.oplus.aiunit.vision.ly3 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "coboxContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.oplus.aiunit.vision.v44 r0 = r4.b()
            r3.<init>(r0)
            r3.b = r4
            java.lang.String r4 = "export"
            r3.c = r4
            com.oplus.aiunit.vision.vy3$e r4 = new com.oplus.aiunit.vision.vy3$e
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.f = r4
            com.oplus.aiunit.vision.vy3$o r4 = new com.oplus.aiunit.vision.vy3$o
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.g = r4
            com.oplus.aiunit.vision.vy3$c r4 = new com.oplus.aiunit.vision.vy3$c
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.h = r4
            com.oplus.aiunit.vision.vy3$d r4 = new com.oplus.aiunit.vision.vy3$d
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.i = r4
            com.oplus.aiunit.vision.vy3$j r4 = new com.oplus.aiunit.vision.vy3$j
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.j = r4
            com.oplus.aiunit.vision.vy3$f r4 = new com.oplus.aiunit.vision.vy3$f
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.k = r4
            com.oplus.aiunit.vision.vy3$i r4 = new com.oplus.aiunit.vision.vy3$i
            r4.<init>(r3)
            kotlin.Lazy r4 = kotlin.LazyKt.lazy(r4)
            r3.m = r4
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            r1 = 1
            r2 = 0
            if (r4 < r0) goto L_0x0069
            r4 = r1
            goto L_0x006a
        L_0x0069:
            r4 = r2
        L_0x006a:
            if (r4 == 0) goto L_0x008a
            com.oplus.gallery.cobox.hdr.SupportMode$a r4 = com.oplus.gallery.cobox.hdr.SupportMode.Companion
            kotlin.Lazy r0 = com.oplus.gallery.cobox.hdr.a.f13776a
            kotlin.Lazy r0 = com.oplus.gallery.cobox.hdr.a.f13776a
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.cobox.hdr.SupportMode r0 = (com.oplus.gallery.cobox.hdr.SupportMode) r0
            r4.getClass()
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            com.oplus.gallery.cobox.hdr.SupportMode r4 = com.oplus.gallery.cobox.hdr.SupportMode.NOT_SUPPORT
            if (r0 == r4) goto L_0x0086
            r4 = r1
            goto L_0x0087
        L_0x0086:
            r4 = r2
        L_0x0087:
            if (r4 == 0) goto L_0x008a
            goto L_0x008b
        L_0x008a:
            r1 = r2
        L_0x008b:
            r3.d = r1
            kotlin.Lazy r4 = com.oplus.aiunit.vision.n77.f7471a
            kotlin.Lazy r4 = com.oplus.aiunit.vision.n77.f7471a
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r3.e = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vy3.<init>(com.oplus.aiunit.vision.ly3):void");
    }

    @Override // com.oplus.aiunit.vision.ji7
    public final void J(xi7 xi7) {
        Intrinsics.checkNotNullParameter(xi7, "reply");
        if (this.l != null) {
            cj.g("CoBoxExportManager", null, k.INSTANCE);
            return;
        }
        cj.f("CoBoxExportManager", new l(xi7));
        this.l = new lz3((kz3) xi7, this.b.getContext(), (xj9) this.k.getValue(), (a) this.m.getValue(), new m(xi7, this));
        cj.g("CoBoxExportManager", null, n.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x02fa  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0395  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x03d5  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x0407  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x041c  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x042a  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x0547  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x054e  */
    @Override // com.oplus.aiunit.vision.ji7
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M(com.oplus.aiunit.vision.zri r31, com.oplus.aiunit.vision.yk7 r32) {
        /*
        // Method dump skipped, instructions count: 1610
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vy3.M(com.oplus.aiunit.vision.zri, com.oplus.aiunit.vision.yk7):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x001c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean V0() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.lz3 r3 = r3.l
            r0 = 1
            r1 = 0
            if (r3 == 0) goto L_0x0019
            boolean r2 = r3.i
            if (r2 == 0) goto L_0x0014
            boolean r2 = r3.l
            if (r2 == 0) goto L_0x0014
            boolean r2 = r3.u
            if (r2 == 0) goto L_0x0014
            r2 = r0
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            if (r2 != r0) goto L_0x0019
            r2 = r0
            goto L_0x001a
        L_0x0019:
            r2 = r1
        L_0x001a:
            if (r2 == 0) goto L_0x0030
            if (r3 == 0) goto L_0x0021
            com.oplus.aiunit.vision.yi7 r3 = r3.f6978a
            goto L_0x0022
        L_0x0021:
            r3 = 0
        L_0x0022:
            if (r3 == 0) goto L_0x002c
            boolean r3 = r3.isCompleted()
            if (r3 != r0) goto L_0x002c
            r3 = r0
            goto L_0x002d
        L_0x002c:
            r3 = r1
        L_0x002d:
            if (r3 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r0 = r1
        L_0x0031:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.vy3.V0():boolean");
    }

    @Override // com.oplus.aiunit.vision.ji7
    public final boolean a() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.ji7
    public final boolean g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.wol
    public final String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ji7
    public final boolean r0() {
        boolean z;
        boolean z2;
        boolean z3;
        g81 g81;
        g81 g812;
        lz3 lz3 = this.l;
        if (lz3 == null || !lz3.f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Lazy lazy = this.h;
            fx3 fx3 = (fx3) lazy.getValue();
            if (fx3 == null || (g812 = fx3.h) == null || !g812.g()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                fx3 fx32 = (fx3) lazy.getValue();
                if (fx32 == null || (g81 = fx32.i) == null || !g81.g()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ji7
    public final void y() {
        lz3 lz3 = this.l;
        if (lz3 == null) {
            cj.g("CoBoxExportManager", null, h.INSTANCE);
            return;
        }
        cj.f("CoBoxExportManager", new g(this));
        if (lz3.w.compareAndSet(false, true)) {
            cj.f("CoBoxExportWorker", n14.INSTANCE);
            cj.f("CoBoxExportWorker", p14.INSTANCE);
            cj.f("CoBoxExportWorker", o14.INSTANCE);
            oic oic = lz3.r;
            if (oic != null) {
                oic.a();
                lz3.r = null;
            }
            jen jen = lz3.n;
            if (jen != null) {
                jen.b();
            }
            ssa ssa = lz3.m;
            if (ssa != null) {
                ssa.c();
            }
            lz3.n = null;
            lz3.m = null;
            cj.f("CoBoxExportWorker", j14.INSTANCE);
            lz3.y.quitSafely();
        }
        this.l = null;
    }
}
