package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.kq;
import com.oplus.aiunit.vision.rc5;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import com.oplus.gallery.framework.abilities.transform.TransformStorage;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrOliveTransformImpl.kt */
@SourceDebugExtension({"SMAP\nHdrOliveTransformImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrOliveTransformImpl.kt\ncom/oplus/gallery/abilities/transform/channel/livephoto/HdrOliveTransformImpl\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,734:1\n29#2:735\n1#3:736\n*S KotlinDebug\n*F\n+ 1 HdrOliveTransformImpl.kt\ncom/oplus/gallery/abilities/transform/channel/livephoto/HdrOliveTransformImpl\n*L\n199#1:735\n*E\n"})
/* loaded from: classes6.dex */
public final class ps9 implements tpa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8675a;
    public final z1a b;
    public final eu9 c;
    public final TransformMode d;
    public final boolean e;
    public final boolean f;
    public final Lazy g;
    public tt7 h;
    public String i;
    public npd j;
    public xod k;
    public Uri l;
    public String m;
    public tt7 n;
    public String o;
    public String p;
    public Uri q;
    public String r;
    public float s;
    public ok7 t;

    /* compiled from: HdrOliveTransformImpl.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8676a;

        static {
            int[] iArr = new int[TransformMode.values().length];
            try {
                iArr[TransformMode.APP_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransformMode.HIDDEN_DIR_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8676a = iArr;
        }
    }

    /* compiled from: HdrOliveTransformImpl.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Uri> $savedUri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.ObjectRef<Uri> objectRef) {
            super(0);
            this.$savedUri = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveTransform] savedUri: " + this.$savedUri.element;
        }
    }

    public ps9(Context context, z1a z1a, kq.c cVar, TransformMode transformMode, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(cVar, "hdrTransformEngineListener");
        Intrinsics.checkNotNullParameter(transformMode, "transformMode");
        this.f8675a = context;
        this.b = z1a;
        this.c = cVar;
        this.d = transformMode;
        this.e = z;
        if (transformMode.getStorage() == TransformStorage.APP_PRIV_CACHE) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f = z2;
        this.g = LazyKt.lazy(new ss9(this));
        this.s = 1.0f;
    }

    public static void g(tt7 tt7) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (tt7.e()) {
                tt7.d();
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(tt7.b()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.l("HdrOliveTransformImpl", 3, "deleteAndCreateNewFile", r3);
        }
    }

    public static void h(tt7 tt7) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (tt7.e()) {
                tt7.d();
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.l("HdrOliveTransformImpl", 3, "deleteFile", r3);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v117, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v118, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v119, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v120, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x02ac, code lost:
        if (r6.intValue() != 0) goto L_0x02ae;
     */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0263  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0264 A[Catch: all -> 0x02dd, TryCatch #16 {all -> 0x02dd, blocks: (B:99:0x0215, B:101:0x0219, B:105:0x0222, B:107:0x0226, B:109:0x022a, B:112:0x022f, B:113:0x0233, B:115:0x0243, B:117:0x0247, B:120:0x024d, B:123:0x025f, B:126:0x0264, B:127:0x0268, B:129:0x0276, B:131:0x027e, B:133:0x028a, B:138:0x02a3, B:141:0x02a8, B:143:0x02ae, B:144:0x02c3), top: B:239:0x0215 }] */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0276 A[Catch: all -> 0x02dd, TryCatch #16 {all -> 0x02dd, blocks: (B:99:0x0215, B:101:0x0219, B:105:0x0222, B:107:0x0226, B:109:0x022a, B:112:0x022f, B:113:0x0233, B:115:0x0243, B:117:0x0247, B:120:0x024d, B:123:0x025f, B:126:0x0264, B:127:0x0268, B:129:0x0276, B:131:0x027e, B:133:0x028a, B:138:0x02a3, B:141:0x02a8, B:143:0x02ae, B:144:0x02c3), top: B:239:0x0215 }] */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x02f3  */
    /* JADX WARNING: Removed duplicated region for block: B:216:0x0443  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x044f  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0499  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0189  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.tpa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Pair<java.lang.Boolean, android.net.Uri> a(long r32) {
        /*
        // Method dump skipped, instructions count: 1200
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps9.a(long):kotlin.Pair");
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void b() {
        kg8.b("HdrOliveTransformImpl", 3, TrackHelper.KEY_CANCEL);
        try {
            h(i());
            h(k());
            if (!TextUtils.isEmpty(this.o) && this.n != null) {
                tt7 l = l();
                rc5.a aVar = new rc5.a();
                aVar.f9367a = l;
                aVar.c = this.q;
                aVar.b = Boolean.FALSE;
                if (!ut7.j().d(this.f8675a, new rc5(aVar))) {
                    kg8.G(3, "HdrOliveTransformImpl", "deleteSavedVideoIfNeed, delete file failed. mediaFile = " + l);
                }
            }
        } catch (Exception e) {
            kg8.G(3, "HdrOliveTransformImpl", "deleteSavedVideoIfNeed, Exception:" + e);
        }
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void c(nq nqVar) {
        kg8.b("HdrOliveTransformImpl", 3, "afterTransform listener:" + nqVar);
        MediaStoreScannerHelper.g(this.f8675a, l().f(), nqVar);
        h(i());
        h(k());
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void clear() {
        kg8.b("HdrOliveTransformImpl", 3, IndexProtocol.METHOD_CLEAR);
        wl9 j = j();
        NvsStreamingContext nvsStreamingContext = j.b;
        if (nvsStreamingContext != null) {
            nvsStreamingContext.removeTimeline(j.c);
        }
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final boolean d(String str, String str2, ok7 ok7) {
        Uri uri;
        Object obj;
        Unit unit = null;
        if (str2 == null) {
            kg8.l("HdrOliveTransformImpl", 3, "beforeTransform error!! filePath is null", null);
            return false;
        }
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        this.l = uri;
        this.m = str2;
        this.t = ok7;
        kg8.c("HdrOliveTransformImpl", 3, new ts9(str2));
        try {
            Result.Companion companion = Result.Companion;
            qlc i = fwb.i(fwb.k(str2), false, false);
            if (i != null) {
                this.i = i.H();
                String w = i.w();
                Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
                Intrinsics.checkNotNullParameter(w, "filePath");
                xod xod = new xod(new tv7(w));
                this.k = xod;
                this.j = xod.b();
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 == null) {
            return true;
        }
        kg8.l("HdrOliveTransformImpl", 3, "convertOliveToImageAndVideo filePath:" + hma.l(str2), r4);
        return true;
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final boolean e(long j, opm opm) {
        long j2 = ((long) 2) * j;
        tt7 tt7 = null;
        if (this.f) {
            OplusEnvironment.StorageType storageType = OplusEnvironment.StorageType.PHONE_STORAGE;
            if (!StorageLimitHelper.f(storageType, j2)) {
                this.h = null;
                if (opm != null) {
                    opm.c(storageType);
                }
            } else {
                this.h = StorageLimitHelper.b(this.f8675a);
            }
        } else {
            OplusEnvironment.StorageType storageType2 = OplusEnvironment.StorageType.PHONE_STORAGE;
            tt7 h = pv7.h(storageType2, null);
            if (!StorageLimitHelper.f(storageType2, j2)) {
                if (!OplusEnvironment.n()) {
                    kg8.G(3, "HdrOliveTransformImpl", "checkStorageEnough show phone storage no space dialog.");
                    if (opm != null) {
                        opm.c(storageType2);
                    }
                }
                OplusEnvironment.StorageType storageType3 = OplusEnvironment.StorageType.SDCARD_STORAGE;
                tt7 h2 = pv7.h(storageType3, null);
                if (!StorageLimitHelper.f(storageType3, j2)) {
                    kg8.G(3, "HdrOliveTransformImpl", "checkStorageEnough show sdcard storage no space dialog.");
                    if (opm != null) {
                        opm.c(storageType2);
                    }
                } else {
                    tt7 = h2;
                }
            } else {
                tt7 = h;
            }
            this.h = tt7;
        }
        StringBuilder a2 = gq.a("checkSupported totalVideoSize:", j, " oriParentFile:");
        a2.append(this.h);
        kg8.b("HdrOliveTransformImpl", 3, a2.toString());
        if (this.h != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARN: Type inference failed for: r3v27, types: [T, com.oplus.aiunit.vision.tt7] */
    /* JADX WARN: Type inference failed for: r3v28, types: [T, com.oplus.aiunit.vision.tt7, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x014c A[Catch: all -> 0x0334, TRY_LEAVE, TryCatch #2 {all -> 0x0334, blocks: (B:44:0x013c, B:45:0x0146, B:47:0x014c), top: B:101:0x013c }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01b0  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01b1 A[Catch: Exception -> 0x0208, TRY_LEAVE, TryCatch #3 {Exception -> 0x0208, blocks: (B:63:0x01ac, B:66:0x01b1, B:77:0x01fb, B:67:0x01b6, B:69:0x01c3, B:71:0x01ce, B:74:0x01d6, B:75:0x01f0, B:76:0x01f9), top: B:103:0x01ac }] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0214 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0216  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.tpa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(long r19) {
        /*
        // Method dump skipped, instructions count: 825
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps9.f(long):boolean");
    }

    public final tt7 i() {
        kg8.b("HdrOliveTransformImpl", 3, "getHdrVideoFile name:tmp_" + this.o);
        tt7 tt7 = this.n;
        return new tt7(tt7, "tmp_" + this.o);
    }

    public final wl9 j() {
        return (wl9) this.g.getValue();
    }

    public final tt7 k() {
        kg8.b("HdrOliveTransformImpl", 3, "getSdrVideoFile targetVideoFileName:" + this.o);
        return new tt7(this.n, this.o);
    }

    public final tt7 l() {
        kg8.b("HdrOliveTransformImpl", 3, "getTransformedOliveFile targetOliveFileName:" + this.p);
        return new tt7(this.n, this.p);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, float[]] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x005d A[Catch: all -> 0x00c7, TryCatch #4 {all -> 0x00d2, blocks: (B:8:0x001a, B:20:0x0039, B:40:0x00b9, B:43:0x00c0, B:10:0x0020, B:12:0x0029, B:18:0x0035, B:23:0x0040, B:25:0x0048, B:35:0x005d, B:36:0x0080, B:38:0x0097), top: B:53:0x001a }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0097 A[Catch: all -> 0x00c7, TRY_LEAVE, TryCatch #4 {all -> 0x00d2, blocks: (B:8:0x001a, B:20:0x0039, B:40:0x00b9, B:43:0x00c0, B:10:0x0020, B:12:0x0029, B:18:0x0035, B:23:0x0040, B:25:0x0048, B:35:0x005d, B:36:0x0080, B:38:0x0097), top: B:53:0x001a }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float[] m() {
        /*
        // Method dump skipped, instructions count: 218
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ps9.m():float[]");
    }

    @Override // com.oplus.aiunit.vision.tpa
    public final void release() {
        kg8.b("HdrOliveTransformImpl", 3, "release");
        j().d();
    }
}
