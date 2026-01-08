package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import com.oplus.camera.groupphoto.aigcface.AIGCFaceGalleryJavaAPI;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoEngine.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoEngine.kt\ncom/oplus/gallery/framework/abilities/groupphoto/engine/GroupPhotoEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,303:1\n1#2:304\n*E\n"})
/* loaded from: classes9.dex */
public final class hb9 implements mba {
    @SuppressLint({"SdCardPath"})
    public static final String b = "/sdcard/Download/ori-face-in-" + System.currentTimeMillis() + ".bin";
    @SuppressLint({"SdCardPath"})
    public static final String c = "/sdcard/Download/process-out-" + System.currentTimeMillis() + ".bin";

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f5002a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<AIGCFaceGalleryJavaAPI> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final AIGCFaceGalleryJavaAPI invoke() {
            return new AIGCFaceGalleryJavaAPI();
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<cancelProcess> failed! return false!";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<closeLib> error, reason=" + this.$it + ", return -1";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<compressRes> start";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<compressRes> failed! reason=" + this.$it + " return null";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $cameraMode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$cameraMode = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getOptimizedImageScaleFactor> cameraMode=" + this.$cameraMode;
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<calcImageScaleFactor> failed! reason=" + this.$it + " return default scale!";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getVersion> error=" + this.$it + ", return -1L";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ long $initStartTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(long j) {
            super(0);
            this.$initStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<init> cost time=");
            long j = this.$initStartTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<init> error=" + this.$it + ", return false";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<isEngineSupportGroupPhoto> isSupportGroupPhoto=" + this.$it;
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ long $openStartTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j) {
            super(0);
            this.$openStartTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<openLib> cost time=");
            long j = this.$openStartTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<openLib> error=" + this.$it + ", return false";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ int $outImageScale;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(int i, int i2, int i3) {
            super(0);
            this.$width = i;
            this.$height = i2;
            this.$outImageScale = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<pasteFaces> bmpSize.width=" + this.$width + ",bmpSize.height=" + this.$height + ",optimizedScale=" + this.$outImageScale;
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $outImage;
        final /* synthetic */ long $pasteTime;
        final /* synthetic */ int $resultCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, Bitmap bitmap, long j) {
            super(0);
            this.$resultCode = i;
            this.$outImage = bitmap;
            this.$pasteTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<pasteFaces> resultCode=");
            sb.append(this.$resultCode);
            sb.append(",outBitmap colorSpace=");
            sb.append(this.$outImage.getColorSpace());
            sb.append(",cost time=");
            long j = this.$pasteTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<pasteFaces> failed! return null!";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;
        final /* synthetic */ long $releaseTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(int i, long j) {
            super(0);
            this.$it = i;
            this.$releaseTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<releaseMemory> result=");
            sb.append(this.$it);
            sb.append(" cost time=");
            long j = this.$releaseTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<releaseMemory> failed! reason=" + this.$it + " return -1!";
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ int $it;
        final /* synthetic */ long $unInitTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(int i, long j) {
            super(0);
            this.$it = i;
            this.$unInitTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<unInit> result=");
            sb.append(this.$it);
            sb.append(" cost time=");
            long j = this.$unInitTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* compiled from: GroupPhotoEngine.kt */
    /* loaded from: classes9.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "unInit error, reason=" + this.$it + ", return -1";
        }
    }

    @Override // com.oplus.aiunit.vision.mba
    public final byte[] B(byte[] bArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(bArr, "originFaceData");
        kg8.c("GroupPhotoEngine", 5, d.INSTANCE);
        try {
            Result.Companion companion = Result.Companion;
            a().getClass();
            obj = Result.m99constructorimpl(AIGCFaceGalleryJavaAPI.a(bArr));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.s("GroupPhotoEngine", 3, null, new e(r5), 4);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (byte[]) obj;
    }

    @Override // com.oplus.aiunit.vision.mba
    public final int C7() {
        Integer num;
        qi8.d("unInit");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            int unInit = a().f13231a.unInit();
            kg8.c("GroupPhotoEngine", 5, new s(unInit, currentTimeMillis));
            qi8.g();
            num = Result.m99constructorimpl(Integer.valueOf(unInit));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.H("GroupPhotoEngine", 3, new t(r1));
            qi8.g();
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final int E6() {
        Integer num;
        qi8.d("closeLib");
        try {
            Result.Companion companion = Result.Companion;
            int closeLib = a().f13231a.closeLib();
            qi8.g();
            num = Result.m99constructorimpl(Integer.valueOf(closeLib));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(num);
        if (r0 != null) {
            kg8.H("GroupPhotoEngine", 3, new c(r0));
            qi8.g();
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final Bitmap G(Bitmap bitmap, byte[] bArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(bitmap, "inOriginBmp");
        Intrinsics.checkNotNullParameter(bArr, "faceData");
        qi8.d("pasteFaces");
        long currentTimeMillis = System.currentTimeMillis();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        try {
            Result.Companion companion = Result.Companion;
            int c2 = c();
            kg8.c("GroupPhotoEngine", 5, new n(width, height, c2));
            Bitmap createBitmap = Bitmap.createBitmap(width * c2, height * c2, Bitmap.Config.ARGB_8888);
            w52.I(createBitmap, bitmap.getColorSpace(), "pasteFaces");
            Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
            int pasteFaces = a().f13231a.pasteFaces(bitmap, createBitmap, width, height, bArr);
            qb9.a(createBitmap, bitmap);
            kg8.c("GroupPhotoEngine", 5, new o(pasteFaces, createBitmap, currentTimeMillis));
            qi8.g();
            obj = Result.m99constructorimpl(createBitmap);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            kg8.s("GroupPhotoEngine", 3, null, p.INSTANCE, 4);
            qi8.g();
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Bitmap) obj;
    }

    @Override // com.oplus.aiunit.vision.mba
    public final boolean M4() {
        qi8.d("isSupportGP");
        a().getClass();
        boolean exists = new File("/odm/etc/camera/aigc/libs/libOPAlgoCamAIGCFace.so").exists();
        kg8.c("GroupPhotoEngine", 5, new k(exists));
        qi8.g();
        return exists;
    }

    public final AIGCFaceGalleryJavaAPI a() {
        return (AIGCFaceGalleryJavaAPI) this.f5002a.getValue();
    }

    public final int c() {
        Integer num;
        int i2;
        int cameraMode = a().f13231a.getCameraMode();
        kg8.c("GroupPhotoEngine", 5, new f(cameraMode));
        try {
            Result.Companion companion = Result.Companion;
            if (cameraMode == 0) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            num = Result.m99constructorimpl(Integer.valueOf(i2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.s("GroupPhotoEngine", 3, null, new g(r1), 4);
        }
        if (Result.m105isFailureimpl(num)) {
            num = 1;
        }
        return ((Number) num).intValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final boolean cancelProcess() {
        Boolean bool;
        qi8.d("cancelProcess");
        try {
            Result.Companion companion = Result.Companion;
            boolean z = true;
            int param = a().f13231a.setParam(1);
            qi8.g();
            if (param == -1) {
                z = false;
            }
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(bool) != null) {
            kg8.s("GroupPhotoEngine", 3, null, b.INSTANCE, 4);
            qi8.g();
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final long getVersion() {
        Long l2;
        qi8.d("getVersion");
        try {
            Result.Companion companion = Result.Companion;
            l2 = Result.m99constructorimpl(Long.valueOf(a().f13231a.getVersion()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            l2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(l2);
        if (r0 != null) {
            kg8.H("GroupPhotoEngine", 3, new h(r0));
            qi8.g();
        }
        if (Result.m105isFailureimpl(l2)) {
            l2 = -1L;
        }
        return ((Number) l2).longValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final void i3(Bitmap bitmap, byte[] bArr, p99 p99) {
        Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
        Intrinsics.checkNotNullParameter(bArr, "inputFaceData");
        Intrinsics.checkNotNullParameter(p99, "processCallback");
        qi8.b("processGroupPhoto", new ib9(bitmap, p99, bArr, this));
    }

    @Override // com.oplus.aiunit.vision.mba
    public final boolean init() {
        Boolean bool;
        boolean z;
        qi8.d("init");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            if (a().f13231a.init() == 0) {
                z = true;
            } else {
                z = false;
            }
            kg8.c("GroupPhotoEngine", 5, new i(currentTimeMillis));
            qi8.g();
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(bool);
        if (r1 != null) {
            kg8.H("GroupPhotoEngine", 3, new j(r1));
            qi8.g();
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final boolean q0(String str) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "enginePath");
        qi8.d("openLib");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            if (a().d(str) == 0) {
                z = true;
            } else {
                z = false;
            }
            kg8.c("GroupPhotoEngine", 5, new l(currentTimeMillis));
            qi8.g();
            bool = Result.m99constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bool = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(bool);
        if (r5 != null) {
            kg8.H("GroupPhotoEngine", 3, new m(r5));
            qi8.g();
        }
        Boolean bool2 = Boolean.FALSE;
        if (Result.m105isFailureimpl(bool)) {
            bool = bool2;
        }
        return ((Boolean) bool).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.mba
    public final int releaseMemory() {
        Integer num;
        qi8.d("releaseMemory");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            int releaseMemory = a().f13231a.releaseMemory();
            kg8.c("GroupPhotoEngine", 5, new q(releaseMemory, currentTimeMillis));
            qi8.g();
            num = Result.m99constructorimpl(Integer.valueOf(releaseMemory));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            num = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(num);
        if (r1 != null) {
            kg8.s("GroupPhotoEngine", 3, null, new r(r1), 4);
            qi8.g();
        }
        if (Result.m105isFailureimpl(num)) {
            num = -1;
        }
        return ((Number) num).intValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
