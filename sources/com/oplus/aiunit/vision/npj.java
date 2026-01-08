package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SecurityShareVideoService.kt */
@SourceDebugExtension({"SMAP\nSecurityShareVideoService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurityShareVideoService.kt\ncom/oplus/gallery/business_lib/securityshare/service/video/SecurityShareVideoService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
/* loaded from: classes8.dex */
public final class npj extends moj {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7704a;
    public hla b;

    /* compiled from: SecurityShareVideoService.kt */
    /* loaded from: classes8.dex */
    public final class a implements hla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7705a;
        public boolean b;
        public int c;
        public final C0356a d = new C0356a(this);

        /* compiled from: SecurityShareVideoService.kt */
        /* renamed from: com.oplus.aiunit.vision.npj$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0356a implements eu9 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f7706a;

            public C0356a(a aVar) {
                this.f7706a = aVar;
            }

            @Override // com.oplus.aiunit.vision.eu9
            public final void a(int i) {
                this.f7706a.c = i;
            }

            @Override // com.oplus.aiunit.vision.eu9
            public final void b(int i) {
                a aVar = this.f7706a;
                if (i == 2) {
                    aVar.f7705a = true;
                    aVar.b = true;
                    kg8.e("SecurityShareVideoService", "onExportStatusChange hdr is export_status_complete ", null);
                } else if (i == 3) {
                    aVar.f7705a = true;
                    kg8.e("SecurityShareVideoService", "onExportStatusChange hdr is export_status_cancel ", null);
                    aVar.b = false;
                } else if (i == 4) {
                    aVar.f7705a = true;
                    aVar.b = false;
                    kg8.e("SecurityShareVideoService", "onExportStatusChange hdr is export_status_error ", null);
                }
            }
        }

        /* compiled from: SecurityShareVideoService.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.securityshare.service.video.SecurityShareVideoService$HDRVideoConvertCacheService$writeCacheFile$1$1", f = "SecurityShareVideoService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $filePath;
            final /* synthetic */ Ref.ObjectRef<zl9> $hdrVideoTransformImpl;
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ long $time;
            int label;
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.ObjectRef<zl9> objectRef, a aVar, qlc qlc, String str, long j, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$hdrVideoTransformImpl = objectRef;
                this.this$0 = aVar;
                this.$mediaItem = qlc;
                this.$filePath = str;
                this.$time = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$hdrVideoTransformImpl, this.this$0, this.$mediaItem, this.$filePath, this.$time, continuation);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [T, com.oplus.aiunit.vision.zl9] */
            /* JADX WARNING: Unknown variable types count: 1 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r0 = r10.label
                    if (r0 != 0) goto L_0x0068
                    kotlin.ResultKt.throwOnFailure(r11)
                    kotlin.jvm.internal.Ref$ObjectRef<com.oplus.aiunit.vision.zl9> r11 = r10.$hdrVideoTransformImpl
                    com.oplus.aiunit.vision.zl9 r0 = new com.oplus.aiunit.vision.zl9
                    android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
                    r2 = 0
                    if (r1 == 0) goto L_0x0014
                    goto L_0x001a
                L_0x0014:
                    java.lang.String r1 = "context"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r1 = r2
                L_0x001a:
                    com.oplus.aiunit.vision.npj$a r3 = r10.this$0
                    com.oplus.aiunit.vision.npj$a$a r3 = r3.d
                    com.oplus.gallery.framework.abilities.transform.TransformMode r4 = com.oplus.gallery.framework.abilities.transform.TransformMode.APP_CACHE
                    r5 = 0
                    java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
                    r0.<init>(r1, r3, r4, r6)
                    com.oplus.aiunit.vision.qlc r1 = r10.$mediaItem
                    java.lang.String r3 = r10.$filePath
                    com.oplus.aiunit.vision.npj$a r4 = r10.this$0
                    long r6 = r10.$time
                    android.net.Uri r10 = r1.e()
                    java.lang.String r10 = r10.toString()
                    java.lang.String r1 = r1.w()
                    boolean r10 = r0.d(r10, r1, r2)
                    if (r10 == 0) goto L_0x0063
                    com.oplus.aiunit.vision.wl9 r10 = r0.f13046a
                    long r8 = java.lang.System.currentTimeMillis()
                    boolean r10 = r10.e(r8, r3)
                    if (r10 != 0) goto L_0x0056
                    r10 = 1
                    r4.f7705a = r10
                    r4.b = r5
                    r0.release()
                L_0x0056:
                    java.lang.StringBuilder r10 = new java.lang.StringBuilder
                    java.lang.String r1 = "writeCacheFile cost time "
                    r10.<init>(r1)
                    java.lang.String r1 = "SecurityShareVideoService"
                    com.oplus.aiunit.vision.xn.c(r6, r10, r1, r2)
                L_0x0063:
                    r11.element = r0
                    kotlin.Unit r10 = kotlin.Unit.INSTANCE
                    return r10
                L_0x0068:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.npj.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.aiunit.vision.hla
        public final void b() {
            kg8.e("SecurityShareVideoService", "stopCacheFile", null);
            this.f7705a = true;
            this.b = false;
        }

        @Override // com.oplus.aiunit.vision.hla
        public final String d(qlc qlc, boolean z) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                npj npj = npj.this;
                String str = null;
                Result.Companion companion = Result.Companion;
                long currentTimeMillis = System.currentTimeMillis();
                String w = qlc.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                String h = npj.h(w, z);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new b(objectRef, this, qlc, h, currentTimeMillis, null), 2, null);
                while (!this.f7705a) {
                    if (this.c >= 100) {
                        this.f7705a = true;
                        this.b = true;
                    }
                }
                kg8.e("SecurityShareVideoService", "writeCacheFile cost time = " + (System.currentTimeMillis() - currentTimeMillis), null);
                if (this.b) {
                    str = h;
                }
                return str;
            } finally {
                zl9 zl9 = (zl9) objectRef.element;
                if (zl9 != null) {
                    zl9.release();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.hla
        public final boolean e(String str, List list, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "cacheFilePath");
            Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
            return true;
        }
    }

    public npj(boolean z) {
        this.f7704a = z;
    }

    public static final void i(npj npj, int i, MediaMuxer mediaMuxer, MediaExtractor mediaExtractor) {
        npj.getClass();
        if (i >= 0) {
            mediaExtractor.selectTrack(i);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.presentationTimeUs = 0;
            ByteBuffer allocate = ByteBuffer.allocate(CastModeFlagInfo.MODE_SINGLE_APP_CAST);
            while (true) {
                int readSampleData = mediaExtractor.readSampleData(allocate, 0);
                if (readSampleData > 0) {
                    bufferInfo.offset = 0;
                    bufferInfo.size = readSampleData;
                    bufferInfo.flags = mediaExtractor.getSampleFlags();
                    bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                    mediaMuxer.writeSampleData(i, allocate, bufferInfo);
                    mediaExtractor.advance();
                } else {
                    return;
                }
            }
        }
    }

    public static zwh j(qlc qlc) {
        Object obj;
        zwh zwh = new zwh(false, false);
        try {
            Result.Companion companion = Result.Companion;
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            mediaMetadataRetriever.setDataSource(context, qlc.e());
            if (mediaMetadataRetriever.extractMetadata(23) != null) {
                zwh.f13172a = true;
            }
            zwh.b = false;
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.o("SecurityShareVideoService", "hasPrivacyInfoFromRetriever", r5);
        }
        return zwh;
    }

    @Override // com.oplus.aiunit.vision.moj, com.oplus.aiunit.vision.ila
    public final void c() {
        kg8.b("SecurityShareVideoService", 3, "cancelSecurityShare");
        hla hla = this.b;
        if (hla != null) {
            hla.b();
        }
    }

    @Override // com.oplus.aiunit.vision.hla
    public final String d(qlc qlc, boolean z) {
        hla hla;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (this.b == null) {
            if (!this.f7704a || (!jkn.e(qlc) && !jkn.d(qlc))) {
                hla = new b();
            } else {
                hla = new a();
            }
            this.b = hla;
        }
        hla hla2 = this.b;
        Intrinsics.checkNotNull(hla2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.securityshare.service.base.ISecurityShareCacheService");
        return hla2.d(qlc, z);
    }

    @Override // com.oplus.aiunit.vision.ila
    public final zwh f(qlc qlc) {
        boolean z;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        if (!(qlc instanceof qwb)) {
            return j(qlc);
        }
        if (!((qwb) qlc).Y()) {
            return j(qlc);
        }
        zwh zwh = new zwh(false, false);
        if (Double.isNaN(qlc.C()) || Double.isNaN(qlc.E())) {
            z = false;
        } else {
            z = true;
        }
        zwh.f13172a = z;
        zwh.b = false;
        return zwh;
    }

    /* compiled from: SecurityShareVideoService.kt */
    /* loaded from: classes8.dex */
    public final class b implements hla {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX INFO: finally extract failed */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00ac A[Catch: all -> 0x00ff, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00ff, blocks: (B:26:0x009a, B:27:0x00a4, B:30:0x00ac), top: B:52:0x009a }] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00d0  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x00d5  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00fd A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:39:0x00fe A[RETURN] */
        @Override // com.oplus.aiunit.vision.hla
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String d(com.oplus.aiunit.vision.qlc r14, boolean r15) {
            /*
            // Method dump skipped, instructions count: 273
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.npj.b.d(com.oplus.aiunit.vision.qlc, boolean):java.lang.String");
        }

        @Override // com.oplus.aiunit.vision.hla
        public final boolean e(String str, List list, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "cacheFilePath");
            Intrinsics.checkNotNullParameter(list, "keepOplusExifTagList");
            return true;
        }

        @Override // com.oplus.aiunit.vision.hla
        public final void b() {
        }
    }
}
