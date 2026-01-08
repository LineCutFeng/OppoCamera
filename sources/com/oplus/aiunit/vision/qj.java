package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.yce;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.FilenameUtils;

/* compiled from: AVPlayerLoader.kt */
@SourceDebugExtension({"SMAP\nAVPlayerLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPlayerLoader.kt\ncom/oplus/gallery/business/contentloading/loader/AVPlayerLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
/* loaded from: classes8.dex */
public final class qj extends ts4<Drawable> {
    public final Context g;
    public final cy2 h = new cy2();
    public a i;

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public ColorSpace f9011a;
        public AVPlayer.VideoPlayType b;
        public AVPlayer.d c;
        public jy6 d;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f9011a, aVar.f9011a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            ColorSpace colorSpace = this.f9011a;
            int i4 = 0;
            if (colorSpace == null) {
                i = 0;
            } else {
                i = colorSpace.hashCode();
            }
            int i5 = i * 31;
            AVPlayer.VideoPlayType videoPlayType = this.b;
            if (videoPlayType == null) {
                i2 = 0;
            } else {
                i2 = videoPlayType.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            AVPlayer.d dVar = this.c;
            if (dVar == null) {
                i3 = 0;
            } else {
                i3 = dVar.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            jy6 jy6 = this.d;
            if (jy6 != null) {
                i4 = jy6.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            return "OuterPlayOption(targetColorSpace=" + this.f9011a + ", playType=" + this.b + ", oliveSubVideoInfo=" + this.c + ", videoPlayEffect=" + this.d + ')';
        }

        public a(int i) {
            this.f9011a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $maxSupportedFps;
        final /* synthetic */ qj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(qj qjVar, float f) {
            super(0);
            this.this$0 = qjVar;
            this.$maxSupportedFps = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[couldPlaybackAt120Fps] not support 120 fps for ");
            sb.append(this.this$0.f10488a.F());
            sb.append(", Max supported fps: ");
            return tue.b(sb, this.$maxSupportedFps, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qj qjVar) {
            super(0);
            this.this$0 = qjVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[couldPlaybackAt120Fps] unknown codecType for " + this.this$0.f10488a.F() + ", default 120 fps.";
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[couldPlaybackAt120Fps] failed to get SupportedFps from codecCap. Is your mediaItem size valid?";
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $codecType;
        final /* synthetic */ qj this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(qj qjVar, String str) {
            super(0);
            this.this$0 = qjVar;
            this.$codecType = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[couldPlaybackAt120Fps] not found codec for ");
            sb.append(this.this$0.f10488a.F());
            sb.append("(codec: ");
            return vdo.a(sb, this.$codecType, "), default 120 fps.");
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ qj $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(qj qjVar) {
            super(0);
            this.$this_run = qjVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[couldPlaybackAt120Fps] invalid fps for " + this.$this_run.f10488a.F() + ", default 120 fps.";
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onCreateLoadJob] the mediaItem used to create the AVPlayer loader job must be LocalVideo or OlivePhoto, return null";
        }
    }

    /* compiled from: AVPlayerLoader.kt */
    @SourceDebugExtension({"SMAP\nAVPlayerLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPlayerLoader.kt\ncom/oplus/gallery/business/contentloading/loader/AVPlayerLoader$onCreateLoadJob$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,395:1\n50#2:396\n29#2:397\n81#3:398\n*S KotlinDebug\n*F\n+ 1 AVPlayerLoader.kt\ncom/oplus/gallery/business/contentloading/loader/AVPlayerLoader$onCreateLoadJob$2\n*L\n112#1:396\n112#1:397\n112#1:398\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h implements ecb<Drawable> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ qj f9012a;

        public h(qj qjVar) {
            this.f9012a = qjVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.ecb
        public final Drawable e(fcb fcb) {
            ColorSpace colorSpace;
            AVPlayer.VideoPlayType videoPlayType;
            AVPlayer.d dVar;
            jy6 jy6;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            AVPlayer aVPlayer;
            int i;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            qj qjVar = this.f9012a;
            Drawable drawable = null;
            try {
                Result.Companion companion = Result.Companion;
                qlc qlc = qjVar.f10488a;
                sxi b = txi.b(vlc.B(qlc));
                if (b == null) {
                    kg8.P("AVPlayerLoader", null, new ak(qjVar), 2);
                    return null;
                }
                vh1 vh1 = new vh1();
                a aVar = qjVar.i;
                if (aVar != null) {
                    colorSpace = aVar.f9011a;
                } else {
                    colorSpace = null;
                }
                vh1.r = colorSpace;
                vh1.t = qjVar.g();
                a aVar2 = qjVar.i;
                if (aVar2 != null) {
                    videoPlayType = aVar2.b;
                } else {
                    videoPlayType = null;
                }
                vh1.u = videoPlayType;
                if (aVar2 != null) {
                    dVar = aVar2.c;
                } else {
                    dVar = null;
                }
                vh1.v = dVar;
                if (aVar2 != null) {
                    jy6 = aVar2.d;
                } else {
                    jy6 = null;
                }
                vh1.s = jy6;
                Context applicationContext = qjVar.g.getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(dka.class);
                } else {
                    autoCloseable = null;
                }
                dka dka = (dka) autoCloseable;
                if (dka != null) {
                    aVPlayer = dka.M1(b, vh1, qjVar.h);
                } else {
                    aVPlayer = null;
                }
                AutoCloseableKt.closeFinally(autoCloseable, null);
                if (aVPlayer == null) {
                    kg8.P("AVPlayerLoader", null, new zj(b), 2);
                    return null;
                }
                qj.f(qjVar, b, aVPlayer);
                Size e = qj.e(qjVar, qlc, aVPlayer);
                if (vlc.r(qlc)) {
                    i = 0;
                } else {
                    i = qlc.K();
                }
                return new oj(aVPlayer, e, i);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r1 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r2 = Result.m102exceptionOrNullimpl(r1);
                if (r2 != null) {
                    kg8.q("AVPlayerLoader", r2, new bk(qjVar));
                }
                if (!Result.m105isFailureimpl(r1)) {
                    drawable = r1;
                }
                return drawable;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, qlc qlc, iwh iwh, CoroutineScope coroutineScope, q91.d dVar) {
        super(qlc, iwh, coroutineScope, dVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(dVar, "futureListener");
        this.g = context;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, android.util.Size] */
    public static final Size e(qj qjVar, qlc qlc, AVPlayer aVPlayer) {
        boolean z;
        boolean z2;
        jy6 jy6;
        Object obj;
        Unit unit;
        long j;
        int i;
        int i2;
        int i3;
        T t;
        if (vlc.s(qlc)) {
            return new Size(qlc.Q, qlc.R);
        }
        if (!vlc.r(qlc)) {
            return new Size(qlc.R(), qlc.y());
        }
        qlc B = vlc.B(qlc);
        if (B == null) {
            kg8.P("AVPlayerLoader", null, new uj(qlc), 2);
            return new Size(qlc.R(), qlc.y());
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Size(B.R(), B.y());
        Intrinsics.checkNotNullParameter(qlc, "<this>");
        boolean z3 = true;
        if (qlc.Q() == -1 || (qlc.Q() & 1048576) != 1048576) {
            z = false;
        } else {
            z = true;
        }
        if (z || ehc.i(qlc.Q(), 131072)) {
            z2 = true;
        } else {
            z2 = false;
        }
        a aVar = qjVar.i;
        if (aVar != null) {
            jy6 = aVar.d;
        } else {
            jy6 = null;
        }
        if (jy6 == null) {
            z3 = false;
        }
        if (z2 || z3) {
            AVPlayer.e eVar = aVPlayer.e;
            AVPlayer.f fVar = eVar.g;
            if (!(fVar instanceof AVPlayer.f.a)) {
                kg8.o("AVPlayerLoader", "<calculateOliveVideoSize> videoSourceDescriptor is not MIX, sth is wrong, skip retrieve olive video size.", null);
                return (Size) objectRef.element;
            }
            AVPlayer.f.a aVar2 = (AVPlayer.f.a) fVar;
            long j2 = aVar2.c;
            if (j2 <= 0) {
                kg8.o("AVPlayerLoader", lp6.a("<calculateOliveVideoSize> has no length:", j2, ", skip retrieve olive video size."), null);
                return (Size) objectRef.element;
            }
            long j3 = aVar2.b;
            long currentTimeMillis = System.currentTimeMillis();
            yce.a aVar3 = new yce.a();
            aVar3.c = Boolean.TRUE;
            aVar3.b = 0;
            aVar3.d = eVar.b;
            aVar3.a(eVar.c);
            yce yce = new yce(aVar3);
            try {
                Result.Companion companion = Result.Companion;
                ParcelFileDescriptor b2 = ut7.j().b(qjVar.g, yce);
                if (b2 != null) {
                    if (b2.getFileDescriptor() != null && b2.getFileDescriptor().valid()) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        AVPlayer.d dVar = ((AVPlayer.f.a) fVar).e;
                        if (((AVPlayer.f.a) fVar).f15537a != AVPlayer.VideoPlayType.SUB || dVar == null) {
                            j = currentTimeMillis;
                            mediaMetadataRetriever.setDataSource(b2.getFileDescriptor(), j3, j2);
                        } else {
                            mediaMetadataRetriever.setDataSource(b2.getFileDescriptor(), dVar.f15535a, dVar.b);
                            j = currentTimeMillis;
                        }
                        String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
                        if (extractMetadata != null) {
                            Intrinsics.checkNotNull(extractMetadata);
                            i = Integer.parseInt(extractMetadata);
                        } else {
                            i = 0;
                        }
                        String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                        if (extractMetadata2 != null) {
                            Intrinsics.checkNotNull(extractMetadata2);
                            i2 = Integer.parseInt(extractMetadata2);
                        } else {
                            i2 = 0;
                        }
                        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                        if (extractMetadata3 != null) {
                            Intrinsics.checkNotNull(extractMetadata3);
                            i3 = Integer.parseInt(extractMetadata3);
                        } else {
                            i3 = 0;
                        }
                        if ((i3 + 90) % 180 == 0) {
                            t = new Size(i2, i);
                        } else {
                            t = new Size(i, i2);
                        }
                        objectRef.element = t;
                        kg8.i("AVPlayerLoader", new tj(i3, objectRef, j), 2);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(b2, null);
                        unit = Unit.INSTANCE;
                    }
                    kg8.u("AVPlayerLoader", null, new sj(b2), 2);
                    Size size = (Size) objectRef.element;
                    CloseableKt.closeFinally(b2, null);
                    return size;
                }
                unit = null;
                obj = Result.m99constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                n4c.b(r0, new StringBuilder("<calculateOliveVideoSize> retrieve video size got error: "), "AVPlayerLoader", null);
            }
            return (Size) objectRef.element;
        }
        kg8.i("AVPlayerLoader", rj.INSTANCE, 2);
        return (Size) objectRef.element;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void f(com.oplus.aiunit.vision.qj r11, com.oplus.aiunit.vision.sxi r12, com.oplus.gallery.standard_lib.codec.player.AVPlayer r13) {
        /*
            boolean r11 = r12 instanceof com.oplus.aiunit.vision.swb
            r0 = 2
            java.lang.String r1 = "AVPlayerLoader"
            r2 = 0
            if (r11 == 0) goto L_0x000d
            com.oplus.aiunit.vision.swb r12 = (com.oplus.aiunit.vision.swb) r12
            com.oplus.aiunit.vision.qwb r11 = r12.f10117a
            goto L_0x001c
        L_0x000d:
            boolean r11 = r12 instanceof com.oplus.aiunit.vision.qik
            if (r11 == 0) goto L_0x0016
            com.oplus.aiunit.vision.qik r12 = (com.oplus.aiunit.vision.qik) r12
            com.oplus.aiunit.vision.nik r11 = r12.f9008a
            goto L_0x001c
        L_0x0016:
            com.oplus.aiunit.vision.vj r11 = com.oplus.aiunit.vision.vj.INSTANCE
            com.oplus.aiunit.vision.kg8.P(r1, r2, r11, r0)
            r11 = r2
        L_0x001c:
            if (r11 == 0) goto L_0x006b
            boolean r12 = com.oplus.aiunit.vision.vlc.s(r11)
            if (r12 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r11 = r2
        L_0x0026:
            if (r11 == 0) goto L_0x006b
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r12 = r11.G
            if (r12 == 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r5 = com.oplus.aiunit.vision.e01.c()
            androidx.media3.session.SessionToken r5 = r5.p(r12)
            if (r5 != 0) goto L_0x0051
            r5 = 80
            java.lang.Thread.sleep(r5)
            com.oplus.aiunit.vision.xj r5 = com.oplus.aiunit.vision.xj.INSTANCE
            com.oplus.aiunit.vision.kg8.P(r1, r2, r5, r0)
            com.oplus.gallery.business_lib.api.ICloudSyncProxyDM r2 = com.oplus.aiunit.vision.e01.c()
            androidx.media3.session.SessionToken r12 = r2.p(r12)
            r2 = r12
            goto L_0x0052
        L_0x0051:
            r2 = r5
        L_0x0052:
            r6 = r2
            com.oplus.aiunit.vision.wj r12 = new com.oplus.aiunit.vision.wj
            r12.<init>(r6, r11, r3)
            com.oplus.aiunit.vision.kg8.i(r1, r12, r0)
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$c r2 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$c
            int r7 = r11.Q
            int r8 = r11.R
            int r11 = r11.s()
            long r9 = (long) r11
            r5 = r2
            r5.<init>(r6, r7, r8, r9)
            goto L_0x0070
        L_0x006b:
            com.oplus.aiunit.vision.yj r11 = com.oplus.aiunit.vision.yj.INSTANCE
            com.oplus.aiunit.vision.kg8.i(r1, r11, r0)
        L_0x0070:
            r9 = r2
            if (r9 == 0) goto L_0x00a1
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$e r11 = r13.e
            android.content.Context r4 = r11.f15536a
            android.net.Uri r5 = r11.b
            java.lang.String r6 = r11.c
            com.oplus.aiunit.vision.tyk$a r7 = r11.d
            kotlin.ranges.LongRange r8 = r11.e
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$f r10 = r11.g
            java.lang.String r11 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r11)
            java.lang.String r11 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r11)
            java.lang.String r11 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r11)
            java.lang.String r11 = "videoSourceDescriptor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r11)
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$e r11 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$e
            r3 = r11
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r13.x(r11)
        L_0x00a1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qj.f(com.oplus.aiunit.vision.qj, com.oplus.aiunit.vision.sxi, com.oplus.gallery.standard_lib.codec.player.AVPlayer):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0035  */
    @Override // com.oplus.aiunit.vision.ts4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.ecb<android.graphics.drawable.Drawable> c() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.qlc r0 = r3.f10488a
            boolean r1 = com.oplus.aiunit.vision.vlc.r(r0)
            r2 = 0
            if (r1 == 0) goto L_0x000a
            goto L_0x0027
        L_0x000a:
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            com.oplus.aiunit.vision.lxb r1 = com.oplus.aiunit.vision.vlc.A(r0)
            if (r1 == 0) goto L_0x0016
            goto L_0x0025
        L_0x0016:
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.nik
            if (r1 == 0) goto L_0x0024
            boolean r1 = com.oplus.aiunit.vision.vlc.x(r0)
            if (r1 == 0) goto L_0x0024
            com.oplus.aiunit.vision.nik r0 = (com.oplus.aiunit.vision.nik) r0
            r1 = r0
            goto L_0x0025
        L_0x0024:
            r1 = r2
        L_0x0025:
            if (r1 == 0) goto L_0x0029
        L_0x0027:
            r0 = 1
            goto L_0x002a
        L_0x0029:
            r0 = 0
        L_0x002a:
            if (r0 != 0) goto L_0x0035
            com.oplus.aiunit.vision.qj$g r3 = com.oplus.aiunit.vision.qj.g.INSTANCE
            r0 = 2
            java.lang.String r1 = "AVPlayerLoader"
            com.oplus.aiunit.vision.kg8.u(r1, r2, r3, r0)
            return r2
        L_0x0035:
            com.oplus.aiunit.vision.qj$h r0 = new com.oplus.aiunit.vision.qj$h
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qj.c():com.oplus.aiunit.vision.ecb");
    }

    @Override // com.oplus.aiunit.vision.ts4
    public final void d() {
        this.h.a();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003b, code lost:
        if (r1 == null) goto L_0x003d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0099, code lost:
        if (r8 == null) goto L_0x00a3;
     */
    @androidx.annotation.VisibleForTesting(otherwise = 2)
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g() {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qj.g():boolean");
    }
}
