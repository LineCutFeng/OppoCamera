package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.editingability.codec.CodecType;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AvCodecManager.kt */
@WorkerThread
/* loaded from: classes9.dex */
public final class xg1 {

    /* renamed from: a  reason: collision with root package name */
    public final aq0 f12097a;
    public final Lazy b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final Lazy e = LazyKt.lazy(new d(this));

    /* compiled from: AvCodecManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<s64<i8a<? super b95, ? extends a95>>> {
        final /* synthetic */ n54 $codecConfig;
        final /* synthetic */ xg1 this$0;

        /* compiled from: AvCodecManager.kt */
        /* renamed from: com.oplus.aiunit.vision.xg1$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0556a implements Function2<CodecType, r64, i8a<? super b95, ? extends a95>> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ n54 f12098a;

            /* compiled from: AvCodecManager.kt */
            /* renamed from: com.oplus.aiunit.vision.xg1$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0557a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f12099a;

                static {
                    int[] iArr = new int[CodecType.values().length];
                    try {
                        iArr[CodecType.HARDWARE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CodecType.SOFTWARE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12099a = iArr;
                }
            }

            public C0556a(n54 n54) {
                this.f12098a = n54;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final i8a<? super b95, ? extends a95> invoke(CodecType codecType, r64 r64) {
                CodecType codecType2 = codecType;
                r64 r642 = r64;
                Intrinsics.checkNotNullParameter(codecType2, "expectedCodecType");
                Intrinsics.checkNotNullParameter(r642, "codecInfo");
                f96.a(kg8.f6299a, "Codec#AvCodecManager", new yg1(codecType2, r642));
                int i = C0557a.f12099a[codecType2.ordinal()];
                n54 n54 = this.f12098a;
                if (i == 1) {
                    return new vta(r642.b, n54.g, n54.h, n54.f);
                } else if (i == 2) {
                    return new txa(r642.b, n54.g, n54.h, n54.f);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class b implements Function2<i8a<? super b95, ? extends a95>, Boolean, Unit> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(i8a<? super b95, ? extends a95> i8a, Boolean bool) {
                i8a<? super b95, ? extends a95> i8a2 = i8a;
                boolean booleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(i8a2, "decoder");
                if (booleanValue) {
                    i8a2.release();
                } else {
                    i8a2.reset();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(xg1 xg1, n54 n54) {
            super(0);
            this.this$0 = xg1;
            this.$codecConfig = n54;
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.s64<com.oplus.aiunit.vision.i8a<com.oplus.aiunit.vision.b95, com.oplus.aiunit.vision.a95>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final s64<i8a<? super b95, ? extends a95>> invoke() {
            return new s64<>("ImageDecoderPool", new x85(this.this$0.f12097a, new C0556a(this.$codecConfig), new b()));
        }
    }

    /* compiled from: AvCodecManager.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<s64<q9a<InputStream, Object>>> {
        final /* synthetic */ xg1 this$0;

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Function2<CodecType, r64, q9a<InputStream, Object>> {

            /* compiled from: AvCodecManager.kt */
            /* renamed from: com.oplus.aiunit.vision.xg1$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0558a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f12100a;

                static {
                    int[] iArr = new int[CodecType.values().length];
                    try {
                        iArr[CodecType.HARDWARE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CodecType.SOFTWARE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12100a = iArr;
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final q9a<InputStream, Object> invoke(CodecType codecType, r64 r64) {
                CodecType codecType2 = codecType;
                r64 r642 = r64;
                Intrinsics.checkNotNullParameter(codecType2, "expectedCodecType");
                Intrinsics.checkNotNullParameter(r642, "codecInfo");
                int i = C0558a.f12100a[codecType2.ordinal()];
                if (i == 1) {
                    return new wta(r642.b);
                }
                if (i == 2) {
                    return new wxa(r642.b);
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* compiled from: AvCodecManager.kt */
        /* renamed from: com.oplus.aiunit.vision.xg1$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0559b implements Function2<q9a<InputStream, Object>, Boolean, Unit> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(q9a<InputStream, Object> q9a, Boolean bool) {
                q9a<InputStream, Object> q9a2 = q9a;
                boolean booleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(q9a2, FFmpegMediaMetadataRetriever.METADATA_KEY_ENCODER);
                if (booleanValue) {
                    q9a2.release();
                } else {
                    q9a2.reset();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xg1 xg1) {
            super(0);
            this.this$0 = xg1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s64<q9a<InputStream, Object>> invoke() {
            return new s64<>("ImageEncoderPool", new m77(this.this$0.f12097a, new a(), new C0559b()));
        }
    }

    /* compiled from: AvCodecManager.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<s64<i8a<? super b95, ? extends a95>>> {
        final /* synthetic */ xg1 this$0;

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Function2<CodecType, r64, i8a<? super b95, ? extends a95>> {

            /* compiled from: AvCodecManager.kt */
            /* renamed from: com.oplus.aiunit.vision.xg1$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0560a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f12101a;

                static {
                    int[] iArr = new int[CodecType.values().length];
                    try {
                        iArr[CodecType.HARDWARE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CodecType.SOFTWARE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12101a = iArr;
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final i8a<? super b95, ? extends a95> invoke(CodecType codecType, r64 r64) {
                CodecType codecType2 = codecType;
                r64 r642 = r64;
                Intrinsics.checkNotNullParameter(codecType2, "expectedCodecType");
                Intrinsics.checkNotNullParameter(r642, "codecInfo");
                int i = C0560a.f12101a[codecType2.ordinal()];
                if (i == 1) {
                    return new zfn(r642.b);
                }
                if (i == 2) {
                    return new bin(r642.b);
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class b implements Function2<i8a<? super b95, ? extends a95>, Boolean, Unit> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(i8a<? super b95, ? extends a95> i8a, Boolean bool) {
                i8a<? super b95, ? extends a95> i8a2 = i8a;
                boolean booleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(i8a2, "decoder");
                if (booleanValue) {
                    i8a2.release();
                } else {
                    i8a2.reset();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(xg1 xg1) {
            super(0);
            this.this$0 = xg1;
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.s64<com.oplus.aiunit.vision.i8a<com.oplus.aiunit.vision.b95, com.oplus.aiunit.vision.a95>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final s64<i8a<? super b95, ? extends a95>> invoke() {
            return new s64<>("VideoDecoderPool", new x85(this.this$0.f12097a, new a(), new b()));
        }
    }

    /* compiled from: AvCodecManager.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<s64<q9a<InputStream, Object>>> {
        final /* synthetic */ xg1 this$0;

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class a implements Function2<CodecType, r64, q9a<InputStream, Object>> {

            /* compiled from: AvCodecManager.kt */
            /* renamed from: com.oplus.aiunit.vision.xg1$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class C0561a {

                /* renamed from: a  reason: collision with root package name */
                public static final /* synthetic */ int[] f12102a;

                static {
                    int[] iArr = new int[CodecType.values().length];
                    try {
                        iArr[CodecType.HARDWARE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CodecType.SOFTWARE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12102a = iArr;
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final q9a<InputStream, Object> invoke(CodecType codecType, r64 r64) {
                CodecType codecType2 = codecType;
                r64 r642 = r64;
                Intrinsics.checkNotNullParameter(codecType2, "expectedCodecType");
                Intrinsics.checkNotNullParameter(r642, "codecInfo");
                int i = C0561a.f12102a[codecType2.ordinal()];
                if (i == 1) {
                    return new agn(r642.b);
                }
                if (i == 2) {
                    return new cin(r642.b);
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* compiled from: AvCodecManager.kt */
        /* loaded from: classes9.dex */
        public static final class b implements Function2<q9a<InputStream, Object>, Boolean, Unit> {
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(q9a<InputStream, Object> q9a, Boolean bool) {
                q9a<InputStream, Object> q9a2 = q9a;
                boolean booleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(q9a2, FFmpegMediaMetadataRetriever.METADATA_KEY_ENCODER);
                if (booleanValue) {
                    q9a2.release();
                } else {
                    q9a2.reset();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(xg1 xg1) {
            super(0);
            this.this$0 = xg1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final s64<q9a<InputStream, Object>> invoke() {
            return new s64<>("VideoEncoderPool", new m77(this.this$0.f12097a, new a(), new b()));
        }
    }

    public xg1(n54 n54) {
        Intrinsics.checkNotNullParameter(n54, "codecConfig");
        this.f12097a = new aq0(n54);
        this.b = LazyKt.lazy(new a(this, n54));
    }
}
