package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.oplus.camera.livephoto.inversetmc.GainmapInfo;
import com.oplus.camera.livephoto.inversetmc.LivePhotoInverseTMCAPI;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProXDRProcessorImpl.kt */
@SourceDebugExtension({"SMAP\nProXDRProcessorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProXDRProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/ProXDRProcessorImpl\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,264:1\n17#2,6:265\n17#2,6:271\n17#2,6:278\n1#3:277\n*S KotlinDebug\n*F\n+ 1 ProXDRProcessorImpl.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/engine/processor/proxdr/ProXDRProcessorImpl\n*L\n119#1:265,6\n152#1:271,6\n195#1:278,6\n*E\n"})
/* loaded from: classes10.dex */
public final class p4i implements IProcessor {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f8338a = LazyKt.lazy(e.INSTANCE);
    public final Lazy b = LazyKt.lazy(g.INSTANCE);
    public boolean c;

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends IProcessor.a {

        /* renamed from: a  reason: collision with root package name */
        public final long f8339a;
        public final long b;
        public final Bitmap c;
        public final Bitmap d;
        public final GainmapInfo e;
        public final Bitmap f;
        public final Bitmap g;
        public final GainmapInfo h;
        public final Bundle i;

        public a(long j, Bitmap bitmap, Bitmap bitmap2, GainmapInfo gainmapInfo, Bitmap bitmap3, Bitmap bitmap4, GainmapInfo gainmapInfo2, Bundle bundle) {
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(bitmap, "originBitmap");
            Intrinsics.checkNotNullParameter(bitmap2, "originGainMap");
            Intrinsics.checkNotNullParameter(gainmapInfo, "originGainMapInfo");
            Intrinsics.checkNotNullParameter(bitmap3, "inputBitmap");
            Intrinsics.checkNotNullParameter(bitmap4, "outGainMap");
            Intrinsics.checkNotNullParameter(gainmapInfo2, "outGainMapInfo");
            this.f8339a = j;
            this.b = currentTimeMillis;
            this.c = bitmap;
            this.d = bitmap2;
            this.e = gainmapInfo;
            this.f = bitmap3;
            this.g = bitmap4;
            this.h = gainmapInfo2;
            this.i = bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f8339a == aVar.f8339a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f) && Intrinsics.areEqual(this.g, aVar.g) && Intrinsics.areEqual(this.h, aVar.h) && Intrinsics.areEqual(this.i, aVar.i)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = mi.a(this.d, mi.a(this.c, u8b.a(this.b, Long.hashCode(this.f8339a) * 31, 31), 31), 31);
            int hashCode = (this.h.hashCode() + mi.a(this.g, mi.a(this.f, (this.e.hashCode() + a2) * 31, 31), 31)) * 31;
            Bundle bundle = this.i;
            if (bundle == null) {
                i = 0;
            } else {
                i = bundle.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Params(id=");
            sb.append(this.f8339a);
            sb.append(", timestamp=");
            sb.append(this.b);
            sb.append(", originBitmap=");
            sb.append(this.c);
            sb.append(", originGainMap=");
            sb.append(this.d);
            sb.append(", originGainMapInfo=");
            sb.append(this.e);
            sb.append(", inputBitmap=");
            sb.append(this.f);
            sb.append(", outGainMap=");
            sb.append(this.g);
            sb.append(", outGainMapInfo=");
            sb.append(this.h);
            sb.append(", extData=");
            return kjd.a(sb, this.i, ')');
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[cancelRequest] cancel fail";
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isCancelSuccess;
        final /* synthetic */ boolean $isCloseLibSuccess;
        final /* synthetic */ boolean $isUnInitSuccess;
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, boolean z2, boolean z3, long j) {
            super(0);
            this.$isCancelSuccess = z;
            this.$isUnInitSuccess = z2;
            this.$isCloseLibSuccess = z3;
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[close] isCancelSuccess = ");
            sb.append(this.$isCancelSuccess);
            sb.append(", isUnInitSuccess = ");
            sb.append(this.$isUnInitSuccess);
            sb.append(", isCloseLibSuccess = ");
            sb.append(this.$isCloseLibSuccess);
            sb.append(", consuming = ");
            return lh0.a(System.currentTimeMillis(), this.$start, sb, "ms");
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] init fail";
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<LivePhotoInverseTMCAPI> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final LivePhotoInverseTMCAPI invoke() {
            return new LivePhotoInverseTMCAPI();
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ long $costTime;
        final /* synthetic */ Ref.BooleanRef $isSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.BooleanRef booleanRef, long j) {
            super(0);
            this.$isSuccess = booleanRef;
            this.$costTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[requestProcess] process finish. isSuccess = ");
            sb.append(this.$isSuccess.element);
            sb.append(", costTime = ");
            return tmc.a(sb, this.$costTime, "ms");
        }
    }

    /* compiled from: ProXDRProcessorImpl.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<tt7> {
        public static final g INSTANCE = new g();

        /* compiled from: ProXDRProcessorImpl.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "resourceDir isExist = false";
            }
        }

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            Integer num = jxd.f6083a;
            tt7 tt7 = new tt7(jxd.d().d());
            if (!tt7.e()) {
                kg8.s("ProXDRProcessorImpl", 3, null, a.INSTANCE, 4);
            }
            return tt7;
        }
    }

    public final boolean a(Integer num) {
        boolean z;
        if (c().cancelProcess() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.u("ProXDRProcessorImpl", null, b.INSTANCE, 2);
        }
        return z;
    }

    public final LivePhotoInverseTMCAPI c() {
        return (LivePhotoInverseTMCAPI) this.f8338a.getValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        boolean a2 = a(null);
        boolean z2 = false;
        if (c().unInit() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (c().closeLib() == 0) {
            z2 = true;
        }
        kg8.i("ProXDRProcessorImpl", new c(a2, z, z2, currentTimeMillis), 2);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    public final IProcessor.ProcessorType getType() {
        return IProcessor.ProcessorType.PRO_XDR;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004d  */
    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean init() {
        /*
            r8 = this;
            com.oplus.camera.livephoto.inversetmc.LivePhotoInverseTMCAPI r0 = r8.c()
            boolean r0 = r0.isSupport()
            kotlin.Lazy r1 = r8.b
            java.lang.Object r2 = r1.getValue()
            com.oplus.aiunit.vision.tt7 r2 = (com.oplus.aiunit.vision.tt7) r2
            com.oplus.aiunit.vision.tt7[] r3 = r2.u()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0023
            int r3 = r3.length
            if (r3 != 0) goto L_0x001d
            r3 = r4
            goto L_0x001e
        L_0x001d:
            r3 = r5
        L_0x001e:
            if (r3 == 0) goto L_0x0021
            goto L_0x0023
        L_0x0021:
            r3 = r5
            goto L_0x0024
        L_0x0023:
            r3 = r4
        L_0x0024:
            if (r3 == 0) goto L_0x0028
            r2 = r5
            goto L_0x0038
        L_0x0028:
            com.oplus.gallery.framework.abilities.download.utils.ConfigChecker r3 = com.oplus.gallery.framework.abilities.download.utils.ConfigChecker.f14091a
            com.oplus.aiunit.vision.tt7 r6 = new com.oplus.aiunit.vision.tt7
            java.lang.String r7 = ""
            r6.<init>(r7)
            r3.getClass()
            boolean r2 = com.oplus.gallery.framework.abilities.download.utils.ConfigChecker.a(r6, r2)
        L_0x0038:
            if (r0 == 0) goto L_0x003e
            if (r2 == 0) goto L_0x003e
            r3 = r4
            goto L_0x003f
        L_0x003e:
            r3 = r5
        L_0x003f:
            com.oplus.aiunit.vision.t4i r6 = new com.oplus.aiunit.vision.t4i
            r6.<init>(r3, r0, r2)
            java.lang.String r0 = "ProXDRProcessorImpl"
            r2 = 2
            com.oplus.aiunit.vision.kg8.i(r0, r6, r2)
            if (r3 != 0) goto L_0x004d
            return r5
        L_0x004d:
            com.oplus.camera.livephoto.inversetmc.LivePhotoInverseTMCAPI r3 = r8.c()
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.tt7 r1 = (com.oplus.aiunit.vision.tt7) r1
            java.lang.String r1 = r1.f()
            int r1 = r3.openLib(r1)
            if (r1 != 0) goto L_0x0062
            r5 = r4
        L_0x0062:
            com.oplus.aiunit.vision.u4i r1 = new com.oplus.aiunit.vision.u4i
            r1.<init>(r5, r8)
            com.oplus.aiunit.vision.kg8.i(r0, r1, r2)
            if (r5 == 0) goto L_0x007c
            com.oplus.camera.livephoto.inversetmc.LivePhotoInverseTMCAPI r8 = r8.c()
            int r8 = r8.init()
            if (r8 == 0) goto L_0x007c
            com.oplus.aiunit.vision.p4i$d r8 = com.oplus.aiunit.vision.p4i.d.INSTANCE
            r1 = 0
            com.oplus.aiunit.vision.kg8.u(r0, r1, r8, r2)
        L_0x007c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.p4i.init():boolean");
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.IProcessor
    @WorkerThread
    public final void z6(IProcessor.a aVar, Function3<? super Long, ? super Bitmap, ? super Bundle, Unit> function3) {
        a aVar2;
        Object obj;
        String str;
        String str2;
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "requestParams");
        Intrinsics.checkNotNullParameter(function3, "responseCallback");
        Bitmap bitmap = null;
        if (aVar instanceof a) {
            aVar2 = (a) aVar;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            boolean z2 = true;
            boolean z3 = false;
            if (!this.c) {
                long currentTimeMillis = System.currentTimeMillis();
                if (c().readCoverImage(aVar2.c, aVar2.d, aVar2.e) >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.c = z;
                kg8.c("ProXDRProcessorImpl", 3, new v4i(this, System.currentTimeMillis() - currentTimeMillis));
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            long currentTimeMillis2 = System.currentTimeMillis();
            LivePhotoInverseTMCAPI c2 = c();
            GainmapInfo gainmapInfo = aVar2.h;
            Bitmap bitmap2 = aVar2.f;
            Bitmap bitmap3 = aVar2.g;
            if (c2.processNewImage(bitmap2, bitmap3, gainmapInfo) < 0) {
                z2 = false;
            }
            booleanRef.element = z2;
            kg8.c("ProXDRProcessorImpl", 3, new f(booleanRef, System.currentTimeMillis() - currentTimeMillis2));
            if (bi8.f2380a) {
                z3 = ((Boolean) ci8.Z0.getValue()).booleanValue();
            }
            if (z3) {
                kg8.s("ProXDRProcessorImpl", 3, null, q4i.INSTANCE, 4);
                try {
                    Result.Companion companion = Result.Companion;
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long currentTimeMillis4 = System.currentTimeMillis();
                    StringBuilder sb = new StringBuilder();
                    sb.append(currentTimeMillis3);
                    sb.append("_original_xdr_");
                    sb.append(bitmap2.getWidth());
                    sb.append('_');
                    sb.append(bitmap2.getHeight());
                    sb.append('_');
                    ColorSpace colorSpace = bitmap2.getColorSpace();
                    if (colorSpace != null) {
                        str = colorSpace.getName();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sy5.a(bitmap2, sb.toString());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(currentTimeMillis3);
                    sb2.append("_gainmap_xdr_");
                    sb2.append(bitmap3.getWidth());
                    sb2.append('_');
                    sb2.append(bitmap3.getHeight());
                    sb2.append('_');
                    ColorSpace colorSpace2 = bitmap3.getColorSpace();
                    if (colorSpace2 != null) {
                        str2 = colorSpace2.getName();
                    } else {
                        str2 = null;
                    }
                    sb2.append(str2);
                    sy5.a(bitmap3, sb2.toString());
                    kg8.s("ProXDRProcessorImpl", 3, null, new r4i(System.currentTimeMillis() - currentTimeMillis4), 4);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r13 = Result.m102exceptionOrNullimpl(obj);
                if (r13 != null) {
                    kg8.s("ProXDRProcessorImpl", 3, null, new s4i(r13), 4);
                }
            }
            if (booleanRef.element) {
                bitmap = bitmap3;
            }
            function3.invoke(Long.valueOf(aVar2.f8339a), bitmap, aVar2.i);
        }
    }
}
