package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.IBinder;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.g5a;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.bitmap.ICameraTransBitmap;
import com.oppo.gallery3d.bitmap.ICameraTransBitmap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: FastCaptureManager.kt */
@SourceDebugExtension({"SMAP\nFastCaptureManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastCaptureManager.kt\ncom/oplus/gallery/fastcapture/FastCaptureManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,422:1\n1#2:423\n17#3,6:424\n*S KotlinDebug\n*F\n+ 1 FastCaptureManager.kt\ncom/oplus/gallery/fastcapture/FastCaptureManager\n*L\n374#1:424,6\n*E\n"})
/* loaded from: classes8.dex */
public final class br7 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2477a = new Object();
    public final Lazy b;
    public final s72 c;

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public interface a {
        Map<String, Bitmap> b();
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $hasIntegrationUITransition;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z) {
            super(0);
            this.$hasIntegrationUITransition = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[findBitmapFromBitmapMapping] Use temp bitmap, do blur is ");
            sb.append(!this.$hasIntegrationUITransition);
            return sb.toString();
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findBitmapFromBitmapMapping] Bitmap is recycled";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[findBitmapFromBitmapMapping] Use quick bitmap";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ zu2 $cacheOptions;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(zu2 zu2) {
            super(0);
            this.$cacheOptions = zu2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToCaching] saving. cacheOption=" + this.$cacheOptions;
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToMemCaching] ignore, video cache must not less than size(540).";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ long $syncTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(0);
            this.$syncTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return mu7.a(new StringBuilder("[saveBitmapToMemCaching] sync, syncTime="), this.$syncTime, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToMemCaching] can't create CacheKey.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[saveBitmapToMemCaching] ignore, no screenNailCache.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetParcelBitmap] ignore, clipData is null.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetParcelBitmap] ignore, item is null.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetParcelBitmap] ignore, intent is null.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetParcelBitmap] ignore, bundle is null.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<tryGetParcelBitmap> quick image is too large, try resizeByLongSide to MAX_QUICK_IMAGE_SIZE!";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ int $parcelBitmapHeight;
        final /* synthetic */ int $parcelBitmapWidth;
        final /* synthetic */ swb $resourceKey;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, int i2, swb swb, long j) {
            super(0);
            this.$parcelBitmapWidth = i;
            this.$parcelBitmapHeight = i2;
            this.$resourceKey = swb;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[tryGetParcelBitmap] got, targetBitmapSize=");
            sb.append(this.$parcelBitmapWidth);
            sb.append(" x ");
            sb.append(this.$parcelBitmapHeight);
            sb.append(", orientation=");
            sb.append(vlc.g(this.$resourceKey.f10117a));
            sb.append(", costTime=");
            return lh0.a(System.currentTimeMillis(), this.$time, sb, " ms");
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetParcelBitmap] ignore, bitmap is null.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $remoteBitmap;
        final /* synthetic */ swb $resourceKey;
        final /* synthetic */ long $time;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Bitmap bitmap, swb swb, long j) {
            super(0);
            this.$remoteBitmap = bitmap;
            this.$resourceKey = swb;
            this.$time = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[tryGetRemoteBitmap] got, targetBitmapSize=");
            mqa.a(this.$remoteBitmap, sb, " x ");
            rpb.a(this.$remoteBitmap, sb, ", orientation=");
            sb.append(vlc.g(this.$resourceKey.f10117a));
            sb.append(", costTime=");
            return lh0.a(System.currentTimeMillis(), this.$time, sb, " ms");
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        public static final r INSTANCE = new r();

        public r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetRemoteBitmap] ignore, bitmapMapping not found from remoteBitmapProxy.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        public static final s INSTANCE = new s();

        public s() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetRemoteBitmap] ignore, bitmap not found from bitmapMapping.";
        }
    }

    /* compiled from: FastCaptureManager.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        public static final t INSTANCE = new t();

        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[tryGetRemoteBitmap] ignore, bitmapProxy not found remoteBitmapProxy.";
        }
    }

    public br7(Context context, AppAbilityBrokerImpl appAbilityBrokerImpl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appAbilityBrokerImpl, "abilityBus");
        this.b = LazyKt.lazy(new dr7(appAbilityBrokerImpl));
        s72 b2 = s72.b(context.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(b2, "getInstance(...)");
        this.c = b2;
    }

    public static a c(Intent intent) {
        IBinder binder;
        a aVar;
        a aVar2;
        Bundle extras = intent.getExtras();
        if (extras == null || (binder = extras.getBinder("key_camera_transfer_bitmap_to_gallery")) == null) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String interfaceDescriptor = binder.getInterfaceDescriptor();
        if (interfaceDescriptor != null) {
            int hashCode = interfaceDescriptor.hashCode();
            if (hashCode != -2128845540) {
                if (hashCode == -964704710 && interfaceDescriptor.equals(ICameraTransBitmap.DESCRIPTOR)) {
                    aVar2 = new xrd(ICameraTransBitmap.Stub.asInterface(binder));
                    aVar = aVar2;
                }
            } else if (interfaceDescriptor.equals(com.oppo.gallery3d.bitmap.ICameraTransBitmap.DESCRIPTOR)) {
                aVar2 = new ar7(ICameraTransBitmap.Stub.asInterface(binder));
                aVar = aVar2;
            }
            wy5.a(currentTimeMillis, new StringBuilder("[asRemoteBitmapProxy.Stub.asInterface] cost time = "), " ms", "FastCaptureManager", null);
            return aVar;
        }
        kg8.u("FastCaptureManager", null, new cr7(binder), 2);
        aVar = null;
        wy5.a(currentTimeMillis, new StringBuilder("[asRemoteBitmapProxy.Stub.asInterface] cost time = "), " ms", "FastCaptureManager", null);
        return aVar;
    }

    public static Bitmap d(swb swb, Intent intent) {
        Bitmap bitmap;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            ClipData clipData = intent.getClipData();
            if (clipData == null) {
                kg8.c("FastCaptureManager", 3, j.INSTANCE);
                return null;
            }
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                kg8.c("FastCaptureManager", 3, k.INSTANCE);
                return null;
            }
            Intent intent2 = itemAt.getIntent();
            if (intent2 == null) {
                kg8.c("FastCaptureManager", 3, l.INSTANCE);
                return null;
            }
            Bundle extras = intent2.getExtras();
            if (extras == null) {
                kg8.c("FastCaptureManager", 3, m.INSTANCE);
                return null;
            }
            Object obj = extras.get("preview_bitmap");
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            } else {
                bitmap = null;
            }
            if (bitmap == null) {
                kg8.c("FastCaptureManager", 3, p.INSTANCE);
                return null;
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (Math.max(width, height) > 2048) {
                kg8.H("FastCaptureManager", 3, n.INSTANCE);
                bitmap = w52.w(bitmap, 2048, true);
                Intrinsics.checkNotNullExpressionValue(bitmap, "resizeByLongSide(...)");
            }
            kg8.x("FastCaptureManager", 3, new o(width, height, swb, currentTimeMillis));
            return bitmap;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.l("FastCaptureManager", 3, "[tryGetParcelBitmap] fail., e: ", c2);
            }
            return null;
        }
    }

    public static Bitmap f(Intent intent) {
        int intExtra = intent.getIntExtra(ExifInterface.TAG_ORIENTATION, 0);
        byte[] byteArrayExtra = intent.getByteArrayExtra("SharedElementThumb");
        if (byteArrayExtra == null) {
            kg8.i("FastCaptureManager", gr7.INSTANCE, 2);
            return null;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArrayExtra, 0, byteArrayExtra.length);
        int width = decodeByteArray.getWidth();
        int height = decodeByteArray.getHeight();
        Bitmap C = w52.C(decodeByteArray, intExtra, true);
        kg8.z("FastCaptureManager", null, new fr7(width, height, C.getWidth(), C.getHeight(), intExtra));
        return C;
    }

    public final Bitmap a(Intent intent, Map<String, Bitmap> map, zu2 zu2) {
        boolean z;
        Bitmap bitmap = map.get("quickBitmap");
        if (bitmap != null) {
            kg8.z("FastCaptureManager", null, d.INSTANCE);
        } else {
            bitmap = null;
        }
        boolean z2 = false;
        if (bitmap == null) {
            Bitmap w = w52.w(map.get("tempBitmap"), 128, true);
            if (p7b.a(intent, "com.oplus.camera.inputtoken") != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                zu2.e = 15.0f;
                bitmap = this.c.a(w, 15.0f);
            } else {
                bitmap = w;
            }
            kg8.z("FastCaptureManager", null, new b(z));
        }
        if (bitmap != null && bitmap.isRecycled()) {
            z2 = true;
        }
        if (!z2) {
            return bitmap;
        }
        kg8.i("FastCaptureManager", c.INSTANCE, 2);
        return null;
    }

    public final boolean b(swb swb, Bitmap bitmap, zu2 zu2) {
        g5a.b F3;
        qwb qwb;
        lu2 lu2;
        Object obj;
        kg8.i("FastCaptureManager", new e(zu2), 2);
        g5a g5a = (g5a) this.b.getValue();
        if (g5a == null || (F3 = g5a.F3()) == null) {
            kg8.P("FastCaptureManager", null, i.INSTANCE, 2);
            return false;
        }
        qwb qwb2 = swb.f10117a;
        if (!vlc.x(qwb2) || Math.max(bitmap.getWidth(), bitmap.getHeight()) >= 540) {
            if (!vlc.x(qwb2) || swb.b() != 0) {
                qwb = qwb2;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                qlc i2 = fwb.i(qwb2.b, true, false);
                if (i2 instanceof qwb) {
                    qwb = (qwb) i2;
                } else {
                    qwb = null;
                }
                if (qwb == null) {
                    qwb = qwb2;
                }
                kg8.z("FastCaptureManager", null, new g(System.currentTimeMillis() - currentTimeMillis));
            }
            if (vlc.x(qwb)) {
                j93 j93 = j93.f5809a;
                Intrinsics.checkNotNullParameter(qwb, "mediaItem");
                Intrinsics.checkNotNullParameter(j93, "cropParams");
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(new cwb(qwb, j93));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    kg8.o("CacheKeyFactory", "Exception when create cacheKey with message: " + r4.getMessage() + ' ', null);
                }
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                lu2 = (lu2) obj;
            } else {
                fue fue = qwb2.b;
                if (fue != null) {
                    lu2 = mu2.c(fue, 0, null, null, 14);
                } else {
                    lu2 = null;
                }
            }
            if (lu2 == null) {
                kg8.P("FastCaptureManager", null, h.INSTANCE, 2);
                return false;
            }
            bv2 b2 = F3.b(lu2, bitmap, zu2);
            if (b2 != null) {
                return b2.a();
            }
            return false;
        }
        kg8.i("FastCaptureManager", f.INSTANCE, 2);
        return false;
    }

    public final Bitmap e(swb swb, Intent intent, zu2 zu2) {
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            a c2 = c(intent);
            if (c2 == null) {
                kg8.i("FastCaptureManager", t.INSTANCE, 2);
                return null;
            }
            Map<String, Bitmap> b2 = c2.b();
            if (b2 == null) {
                kg8.i("FastCaptureManager", r.INSTANCE, 2);
                return null;
            }
            Bitmap a2 = a(intent, b2, zu2);
            if (a2 == null) {
                kg8.i("FastCaptureManager", s.INSTANCE, 2);
                return null;
            }
            kg8.z("FastCaptureManager", null, new q(a2, swb, currentTimeMillis));
            return a2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c3 = vp1.c(th);
            if (c3 != null) {
                kg8.l("FastCaptureManager", 3, "[tryGetRemoteBitmap] fail., e: ", c3);
            }
            return null;
        }
    }
}
