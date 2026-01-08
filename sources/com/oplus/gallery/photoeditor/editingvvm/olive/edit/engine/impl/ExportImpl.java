package com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl;

import android.util.Size;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.fgn;
import com.oplus.aiunit.vision.fin;
import com.oplus.aiunit.vision.gh1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m16;
import com.oplus.aiunit.vision.mpa;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.v1c;
import com.oplus.aiunit.vision.ven;
import com.oplus.aiunit.vision.wam;
import com.oplus.aiunit.vision.x9a;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.yk4;
import com.oplus.aiunit.vision.z64;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.PlayType;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.io.Closeable;
import java.util.Hashtable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: ExportImpl.kt */
/* loaded from: classes10.dex */
public final class ExportImpl implements Closeable {
    public static final Lazy<Boolean> e = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final NvsStreamingContext f14864a;
    public final mpa b;
    public final wam c;
    public final gh1 d;

    /* compiled from: ExportImpl.kt */
    /* loaded from: classes10.dex */
    public static final class ExportCallback implements NvsStreamingContext.CompileCallback, NvsStreamingContext.CompileCallback2 {

        /* renamed from: a  reason: collision with root package name */
        public final x9a f14865a;
        public final Function1<FinishType, Unit> b;
        public FinishType c = FinishType.SUCCESS;

        /* compiled from: ExportImpl.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/ExportImpl$ExportCallback$FinishType;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAIL", "USER_CANCEL", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes10.dex */
        public static final class FinishType extends Enum<FinishType> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ FinishType[] $VALUES;
            public static final FinishType SUCCESS = new FinishType("SUCCESS", 0);
            public static final FinishType FAIL = new FinishType("FAIL", 1);
            public static final FinishType USER_CANCEL = new FinishType("USER_CANCEL", 2);

            private static final /* synthetic */ FinishType[] $values() {
                return new FinishType[]{SUCCESS, FAIL, USER_CANCEL};
            }

            static {
                FinishType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private FinishType(String str, int i) {
            }

            public static EnumEntries<FinishType> getEntries() {
                return $ENTRIES;
            }

            public static FinishType valueOf(String str) {
                return (FinishType) Enum.valueOf(FinishType.class, str);
            }

            public static FinishType[] values() {
                return (FinishType[]) $VALUES.clone();
            }
        }

        public ExportCallback(x9a x9a, c.b.C0939c cVar) {
            Intrinsics.checkNotNullParameter(x9a, "videoCallback");
            Intrinsics.checkNotNullParameter(cVar, "compileFunc");
            this.f14865a = x9a;
            this.b = cVar;
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            if (z) {
                this.c = FinishType.USER_CANCEL;
            }
            this.b.invoke(this.c);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFailed(NvsTimeline nvsTimeline) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            this.c = FinishType.FAIL;
            this.f14865a.a(false);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFinished(NvsTimeline nvsTimeline) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "timeline");
            this.c = FinishType.SUCCESS;
            this.f14865a.a(true);
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            Intrinsics.checkNotNullParameter(nvsTimeline, "nvsTimeline");
            this.f14865a.onProgress(i);
        }
    }

    /* compiled from: ExportImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_hdr_vision_brighten", false, 6));
        }
    }

    /* compiled from: ExportImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$exportSpecificVideo$2", f = "ExportImpl.kt", i = {0, 0, 0}, l = {114}, m = "invokeSuspend", n = {FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, "clip", "timelineSize"}, s = {"L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nExportImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/ExportImpl$exportSpecificVideo$2\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,347:1\n46#2,3:348\n46#2,3:351\n46#2,3:354\n*S KotlinDebug\n*F\n+ 1 ExportImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/ExportImpl$exportSpecificVideo$2\n*L\n86#1:348,3\n89#1:351,3\n91#1:354,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ x9a $callback;
        final /* synthetic */ Hashtable<String, ?> $configuration;
        final /* synthetic */ Integer $maxHeight;
        final /* synthetic */ String $outPath;
        final /* synthetic */ String $sourcePath;
        final /* synthetic */ long $timeout;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ ExportImpl this$0;

        /* compiled from: ExportImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "exportSpecificVideo: is called.";
            }
        }

        /* compiled from: ExportImpl.kt */
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0937b extends Lambda implements Function0<String> {
            final /* synthetic */ ExportImpl this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0937b(ExportImpl exportImpl) {
                super(0);
                this.this$0 = exportImpl;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("exportSpecificVideo, export size=");
                NvsVideoResolution videoRes = this.this$0.c.f11623a.getVideoRes();
                Intrinsics.checkNotNullExpressionValue(videoRes, "getVideoRes(...)");
                sb.append(new Size(videoRes.imageWidth, videoRes.imageHeight));
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ExportImpl exportImpl, String str, Integer num, String str2, Hashtable<String, ?> hashtable, long j, x9a x9a, Continuation<? super b> continuation) {
            super(1, continuation);
            this.this$0 = exportImpl;
            this.$sourcePath = str;
            this.$maxHeight = num;
            this.$outPath = str2;
            this.$configuration = hashtable;
            this.$timeout = j;
            this.$callback = x9a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.this$0, this.$sourcePath, this.$maxHeight, this.$outPath, this.$configuration, this.$timeout, this.$callback, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:87:0x01d0  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
            // Method dump skipped, instructions count: 485
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ExportImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$exportVideo$2", f = "ExportImpl.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ x9a $callback;
        final /* synthetic */ Hashtable<String, ?> $configuration;
        final /* synthetic */ PlayType $exportType;
        final /* synthetic */ String $filePath;
        final /* synthetic */ Integer $maxHeight;
        final /* synthetic */ long $timeout;
        int label;
        final /* synthetic */ ExportImpl this$0;

        /* compiled from: ExportImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "exportVideo: is called.";
            }
        }

        /* compiled from: ExportImpl.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$exportVideo$2$2", f = "ExportImpl.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nExportImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/engine/impl/ExportImpl$exportVideo$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
            final /* synthetic */ x9a $callback;
            final /* synthetic */ Hashtable<String, ?> $configuration;
            final /* synthetic */ PlayType $exportType;
            final /* synthetic */ String $filePath;
            final /* synthetic */ Integer $maxHeight;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ExportImpl this$0;

            /* compiled from: ExportImpl.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ LongRange $exportRange;
                final /* synthetic */ String $filePath;
                final /* synthetic */ Integer $maxHeight;
                final /* synthetic */ boolean $onlyVideo;
                final /* synthetic */ boolean $success;
                final /* synthetic */ int $videoResolution;
                final /* synthetic */ ExportImpl this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(LongRange longRange, boolean z, int i, ExportImpl exportImpl, Integer num, String str, boolean z2) {
                    super(0);
                    this.$exportRange = longRange;
                    this.$onlyVideo = z;
                    this.$videoResolution = i;
                    this.this$0 = exportImpl;
                    this.$maxHeight = num;
                    this.$filePath = str;
                    this.$success = z2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("exportVideo range=");
                    sb.append(this.$exportRange);
                    sb.append(" onlyVideo=");
                    sb.append(this.$onlyVideo);
                    sb.append(" videoResolution=");
                    sb.append(this.$videoResolution);
                    sb.append(" size=");
                    sb.append(this.this$0.c.f11623a.getVideoRes().imageWidth);
                    sb.append('x');
                    sb.append(this.this$0.c.f11623a.getVideoRes().imageHeight);
                    sb.append(" maxHeight=");
                    sb.append(this.$maxHeight);
                    sb.append(" filePath=");
                    xr4.c(que.b, this.$filePath, sb, " success=");
                    sb.append(this.$success);
                    return sb.toString();
                }
            }

            /* compiled from: ExportImpl.kt */
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$c$b$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0938b extends Lambda implements Function0<Unit> {
                final /* synthetic */ ExportImpl this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0938b(ExportImpl exportImpl) {
                    super(0);
                    this.this$0 = exportImpl;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.f14864a.setCompileCallback(null);
                    this.this$0.f14864a.setCompileCallback2(null);
                }
            }

            /* compiled from: ExportImpl.kt */
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.impl.ExportImpl$c$b$c  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0939c extends Lambda implements Function1<ExportCallback.FinishType, Unit> {
                final /* synthetic */ ProducerScope<Boolean> $$this$callbackFlow;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.channels.ProducerScope<? super java.lang.Boolean> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0939c(ProducerScope<? super Boolean> producerScope) {
                    super(1);
                    this.$$this$callbackFlow = producerScope;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ExportCallback.FinishType finishType) {
                    invoke(finishType);
                    return Unit.INSTANCE;
                }

                public final void invoke(ExportCallback.FinishType finishType) {
                    Intrinsics.checkNotNullParameter(finishType, "it");
                    this.$$this$callbackFlow.mo1583trySendJP2dKIU(Boolean.valueOf(finishType == ExportCallback.FinishType.SUCCESS));
                    SendChannel.DefaultImpls.close$default(this.$$this$callbackFlow, null, 1, null);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, x9a x9a, ExportImpl exportImpl, Integer num, PlayType playType, Hashtable<String, ?> hashtable, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$filePath = str;
                this.$callback = x9a;
                this.this$0 = exportImpl;
                this.$maxHeight = num;
                this.$exportType = playType;
                this.$configuration = hashtable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.$filePath, this.$callback, this.this$0, this.$maxHeight, this.$exportType, this.$configuration, continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i;
                boolean z;
                float f;
                LongRange longRange;
                Object obj2;
                Boolean bool;
                boolean z2;
                boolean z3;
                int i2;
                Boolean bool2;
                String str;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i3 = this.label;
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProducerScope producerScope = (ProducerScope) this.L$0;
                    new tt7(this.$filePath).d();
                    ExportCallback exportCallback = new ExportCallback(this.$callback, new C0939c(producerScope));
                    this.this$0.f14864a.setCompileCallback(exportCallback);
                    this.this$0.f14864a.setCompileCallback2(exportCallback);
                    Integer num = this.$maxHeight;
                    if (num != null) {
                        i = tgc.a(num);
                    } else {
                        i = this.this$0.c.f11623a.getVideoRes().imageHeight;
                    }
                    this.this$0.f14864a.setCustomCompileVideoHeight(i);
                    NvsVideoResolution videoRes = this.this$0.c.f11623a.getVideoRes();
                    if (videoRes.imageHeight > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        videoRes = null;
                    }
                    if (videoRes != null) {
                        f = ((float) videoRes.imageWidth) / ((float) videoRes.imageHeight);
                    } else {
                        f = 0.0f;
                    }
                    int i4 = i * ((int) (((float) i) * f));
                    ExportImpl exportImpl = this.this$0;
                    NvsStreamingContext nvsStreamingContext = exportImpl.f14864a;
                    Hashtable<String, Object> hashtable = new Hashtable<>();
                    if (!ExportImpl.e.getValue().booleanValue()) {
                        kg8.b("ExportImpl", 3, "buildCompileConfigurations, not support hdr brighten");
                    } else {
                        NvsVideoResolution videoRes2 = exportImpl.c.f11623a.getVideoRes();
                        gh1 gh1 = exportImpl.d;
                        if (videoRes2 != null) {
                            bool2 = Boolean.valueOf(z64.e("video/hevc", new fin(videoRes2.imageWidth, videoRes2.imageHeight, gh1.f4582a.d.floatValue(), null)));
                        } else {
                            bool2 = null;
                        }
                        if (gh1.f4582a.f == 2 && Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                            hashtable.put("video encoder name", "hevc");
                        }
                        fgn fgn = gh1.f4582a;
                        int i5 = fgn.g;
                        if (i5 == 1) {
                            str = "st2084";
                        } else if (i5 == 2) {
                            str = "hlg";
                        } else if (i5 == 3) {
                            str = "hdr10plus";
                        } else if (i5 != 4) {
                            str = null;
                        } else {
                            if (!bq4.e("is_support_dolby_encode_accelerate", false, 6)) {
                                hashtable.put(NvsStreamingContext.COMPILE_USE_OPERATING_RATE, Boolean.FALSE);
                            }
                            str = "hlg dolby vision";
                        }
                        if (str != null) {
                            hashtable.put("video encoder name", "hevc");
                            hashtable.put("encorder color transfer", str);
                        }
                        if (Intrinsics.areEqual(fgn.h, yk4.c())) {
                            hashtable.put(NvsStreamingContext.COMPILE_VIDEO_COLOR_PRIMARIES, "display p3");
                        }
                    }
                    Hashtable<String, ?> hashtable2 = this.$configuration;
                    if (hashtable2 != null) {
                        hashtable.putAll(hashtable2);
                    }
                    nvsStreamingContext.setCompileConfigurations(hashtable);
                    m16 s = this.this$0.b.s();
                    if (s == null || (longRange = s.s(this.$exportType)) == null) {
                        longRange = new LongRange(0, this.this$0.c.f11623a.getDuration());
                    }
                    Hashtable<String, ?> hashtable3 = this.$configuration;
                    if (hashtable3 != null) {
                        obj2 = hashtable3.get("export_config_mute");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof Boolean) {
                        bool = (Boolean) obj2;
                    } else {
                        bool = null;
                    }
                    if (bool != null) {
                        z2 = bool.booleanValue();
                    } else {
                        z2 = false;
                    }
                    ExportImpl exportImpl2 = this.this$0;
                    NvsStreamingContext nvsStreamingContext2 = exportImpl2.f14864a;
                    NvsTimeline nvsTimeline = exportImpl2.c.f11623a;
                    long first = longRange.getFirst();
                    long last = longRange.getLast();
                    String str2 = this.$filePath;
                    this.this$0.getClass();
                    synchronized (v1c.class) {
                        if (v1c.f11066a) {
                            v1c.a();
                            v1c.f11066a = false;
                        }
                        z3 = v1c.g;
                    }
                    if (!z3 || i4 <= VideoResolutionType.R_4K.getResolution() || !ps7.g()) {
                        i2 = 256;
                    } else {
                        i2 = 4352;
                    }
                    if (z2) {
                        i2 |= 4;
                    }
                    boolean compileTimeline = nvsStreamingContext2.compileTimeline(nvsTimeline, first, last, str2, 256, 2, i2);
                    this.this$0.f14864a.setCompileConfigurations(null);
                    kg8.c("ExportImpl", 5, new a(longRange, z2, i4, this.this$0, this.$maxHeight, this.$filePath, compileTimeline));
                    C0938b bVar = new C0938b(this.this$0);
                    this.label = 1;
                    if (ProduceKt.awaitClose(producerScope, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
                return ((b) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, String str, x9a x9a, ExportImpl exportImpl, Integer num, PlayType playType, Hashtable<String, ?> hashtable, Continuation<? super c> continuation) {
            super(1, continuation);
            this.$timeout = j;
            this.$filePath = str;
            this.$callback = x9a;
            this.this$0 = exportImpl;
            this.$maxHeight = num;
            this.$exportType = playType;
            this.$configuration = hashtable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new c(this.$timeout, this.$filePath, this.$callback, this.this$0, this.$maxHeight, this.$exportType, this.$configuration, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.c("ExportImpl", 3, a.INSTANCE);
                Flow flowOn = FlowKt.flowOn(FlowKt.m1615timeoutHG0u8IE(FlowKt.callbackFlow(new b(this.$filePath, this.$callback, this.this$0, this.$maxHeight, this.$exportType, this.$configuration, null)), this.$timeout), tfj.i(Dispatchers.INSTANCE));
                this.label = 1;
                obj = FlowKt.first(flowOn, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ExportImpl(NvsStreamingContext nvsStreamingContext, ven ven, wam wam, gh1 gh1) {
        Intrinsics.checkNotNullParameter(nvsStreamingContext, "nvsContext");
        Intrinsics.checkNotNullParameter(ven, "engine");
        Intrinsics.checkNotNullParameter(wam, "timeline");
        Intrinsics.checkNotNullParameter(gh1, "avInfo");
        this.f14864a = nvsStreamingContext;
        this.b = ven;
        this.c = wam;
        this.d = gh1;
    }

    public final Object a(String str, String str2, Hashtable<String, ?> hashtable, long j, Integer num, x9a x9a, Continuation<? super Boolean> continuation) {
        return qi8.f9002a.h("ExportImpl.exportSpecificVideo", new b(this, str, num, str2, hashtable, j, x9a, null), continuation);
    }

    public final Object c(String str, Hashtable<String, ?> hashtable, PlayType playType, long j, Integer num, x9a x9a, Continuation<? super Boolean> continuation) {
        return qi8.f9002a.h("ExportImpl.exportVideo", new c(j, str, x9a, this, num, playType, hashtable, null), continuation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
