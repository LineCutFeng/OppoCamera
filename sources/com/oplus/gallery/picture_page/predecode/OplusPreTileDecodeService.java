package com.oplus.gallery.picture_page.predecode;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.cmh;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.vlh;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.x4b;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.xx2;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.picture_page.predecode.a;
import com.oplus.gallery.predecode.IPreDecode;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OplusPreTileDecodeService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/picture_page/predecode/OplusPreTileDecodeService;", "Landroid/app/Service;", "<init>", "()V", "PredecodeBinder", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"VisibleForTests"})
/* loaded from: classes10.dex */
public final class OplusPreTileDecodeService extends Service {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f15239a = LazyKt.lazy(new g(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public final Lazy c = LazyKt.lazy(new f(this));

    /* compiled from: OplusPreTileDecodeService.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ,\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J.\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0016J\"\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017J\"\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/picture_page/predecode/OplusPreTileDecodeService$PredecodeBinder;", "Lcom/oplus/gallery/predecode/IPreDecode$Stub;", "", RequestParamConstant.PARAM_KEY_IMAGE_URI, "imagePath", "", "imageDate", "", "isNewImage", "", "setImageInfo", "", "targetSize", "Landroid/graphics/Bitmap;", "getBitmap", "method", "callPackageName", "Landroid/os/Bundle;", "extras", NotificationCompat.CATEGORY_CALL, "onewayCall", "Lcom/oplus/aiunit/vision/cmh;", "predecodeManager", "Lcom/oplus/aiunit/vision/cmh;", "Lcom/oplus/aiunit/vision/g5a;", "cachingAbility", "Lcom/oplus/aiunit/vision/g5a;", "getCachingAbility", "()Lcom/oplus/aiunit/vision/g5a;", "<init>", "(Lcom/oplus/aiunit/vision/cmh;Lcom/oplus/aiunit/vision/g5a;)V", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nOplusPreTileDecodeService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusPreTileDecodeService.kt\ncom/oplus/gallery/picture_page/predecode/OplusPreTileDecodeService$PredecodeBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class PredecodeBinder extends IPreDecode.Stub {
        private final g5a cachingAbility;
        private final cmh predecodeManager;

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getConfig] [DebugS6] supported only when firstAPILevel >= V";
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Bundle $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Bundle bundle) {
                super(0);
                this.$this_apply = bundle;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getConfig] [DebugS6] config:" + this.$this_apply;
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[setThumbInfo] [DebugS6] supported only when firstAPILevel >= V";
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(long j) {
                super(0);
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[setThumbInfo] [DebugS6] cost time:");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[setThumbInfo] [DebugS6] error: screenNailCache is null.";
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class f extends Lambda implements Function0<String> {
            final /* synthetic */ long $imageDate;
            final /* synthetic */ String $imagePath;
            final /* synthetic */ String $imageUri;
            final /* synthetic */ int $targetSize;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str, String str2, long j, int i) {
                super(0);
                this.$imageUri = str;
                this.$imagePath = str2;
                this.$imageDate = j;
                this.$targetSize = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[getBitmap] uri: ");
                sb.append(this.$imageUri);
                sb.append(", path: ");
                xr4.c(que.b, this.$imagePath, sb, ", date: ");
                sb.append(this.$imageDate);
                sb.append(", targetSize: ");
                sb.append(this.$targetSize);
                return sb.toString();
            }
        }

        /* compiled from: OplusPreTileDecodeService.kt */
        /* loaded from: classes10.dex */
        public static final class g extends Lambda implements Function0<String> {
            final /* synthetic */ long $imageDate;
            final /* synthetic */ String $imagePath;
            final /* synthetic */ String $imageUri;
            final /* synthetic */ boolean $isNewImage;
            final /* synthetic */ boolean $isRunningForeground;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(String str, String str2, long j, boolean z, boolean z2) {
                super(0);
                this.$imageUri = str;
                this.$imagePath = str2;
                this.$imageDate = j;
                this.$isNewImage = z;
                this.$isRunningForeground = z2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[setImageInfo] uri: ");
                sb.append(this.$imageUri);
                sb.append(", path: ");
                xr4.c(que.b, this.$imagePath, sb, ", date: ");
                sb.append(this.$imageDate);
                sb.append(", isNew: ");
                sb.append(this.$isNewImage);
                sb.append(", isRunningForeground: ");
                sb.append(this.$isRunningForeground);
                return sb.toString();
            }
        }

        public PredecodeBinder(cmh cmh, g5a g5a) {
            Intrinsics.checkNotNullParameter(cmh, "predecodeManager");
            this.predecodeManager = cmh;
            this.cachingAbility = g5a;
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        @RequiresApi(34)
        public Bundle call(String str, String str2, Bundle bundle) {
            g5a.b F3;
            Object obj;
            Intrinsics.checkNotNullParameter(str, "method");
            Intrinsics.checkNotNullParameter(str2, "callPackageName");
            if (Intrinsics.areEqual(IndexProtocol.METHOD_GET_CONFIG, str)) {
                if (!((Boolean) bi8.i.getValue()).booleanValue()) {
                    kg8.c("OplusPreTileDecodeService", 3, a.INSTANCE);
                    Bundle bundle2 = Bundle.EMPTY;
                    Intrinsics.checkNotNullExpressionValue(bundle2, "EMPTY");
                    return bundle2;
                }
                Lazy<Bundle> lazy = a.c;
                Bundle value = a.c.getValue();
                kg8.c("OplusPreTileDecodeService", 3, new b(value));
                return value;
            } else if (!Intrinsics.areEqual("setThumbInfo", str)) {
                Bundle bundle3 = Bundle.EMPTY;
                Intrinsics.checkNotNullExpressionValue(bundle3, "EMPTY");
                return bundle3;
            } else if (bundle == null) {
                Bundle bundle4 = Bundle.EMPTY;
                Intrinsics.checkNotNullExpressionValue(bundle4, "EMPTY");
                return bundle4;
            } else if (!((Boolean) bi8.i.getValue()).booleanValue()) {
                kg8.H("OplusPreTileDecodeService", 3, c.INSTANCE);
                Bundle bundle5 = Bundle.EMPTY;
                Intrinsics.checkNotNullExpressionValue(bundle5, "EMPTY");
                return bundle5;
            } else {
                g5a g5a = this.cachingAbility;
                if (g5a == null || (F3 = g5a.F3()) == null) {
                    kg8.H("OplusPreTileDecodeService", 3, e.INSTANCE);
                    Bundle bundle6 = Bundle.EMPTY;
                    Intrinsics.checkNotNullExpressionValue(bundle6, "EMPTY");
                    return bundle6;
                }
                long currentTimeMillis = System.currentTimeMillis();
                a aVar = new a(F3, bundle);
                try {
                    Result.Companion companion = Result.Companion;
                    a.d.C0980a aVar2 = a.d.j;
                    Bundle bundle7 = aVar.b;
                    aVar2.getClass();
                    obj = Result.m99constructorimpl(a.d.C0980a.a(bundle7));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r10 = Result.m102exceptionOrNullimpl(obj);
                if (r10 != null) {
                    kg8.s("CameraThumbInfo", 3, null, new xx2(r10), 4);
                }
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                a.d dVar = (a.d) obj;
                if (dVar != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        a.a(aVar.f15240a, dVar);
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                kg8.c("OplusPreTileDecodeService", 3, new d(currentTimeMillis));
                Bundle bundle8 = Bundle.EMPTY;
                Intrinsics.checkNotNullExpressionValue(bundle8, "EMPTY");
                return bundle8;
            }
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public Bitmap getBitmap(String str, String str2, long j, int i) {
            boolean z;
            kg8.c("OplusPreTileDecodeService", 3, new f(str, str2, j, i));
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            Bitmap b2 = this.predecodeManager.b(new vlh(str, str2, j, i));
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return b2;
        }

        public final g5a getCachingAbility() {
            return this.cachingAbility;
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        @RequiresApi(34)
        public void onewayCall(String str, String str2, Bundle bundle) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "method");
            Intrinsics.checkNotNullParameter(str2, "callPackageName");
            if (Intrinsics.areEqual("setIntegrationUIState", str) && bundle != null) {
                int i = bundle.getInt("state", -1);
                mq.b("[setIntegrationUIState] state: ", i, "OplusPreTileDecodeService", 3);
                AtomicBoolean atomicBoolean = x4b.f11966a;
                if (i == 6) {
                    z = true;
                } else {
                    z = false;
                }
                x4b.f11966a.set(z);
                Lazy lazy = x4b.c;
                ((Handler) lazy.getValue()).removeMessages(11);
                if (z) {
                    ((Handler) lazy.getValue()).sendEmptyMessageDelayed(11, 1000);
                }
            }
        }

        @Override // com.oplus.gallery.predecode.IPreDecode
        public void setImageInfo(String str, String str2, long j, boolean z) {
            boolean z2;
            boolean c2 = nt.c();
            kg8.c("OplusPreTileDecodeService", 3, new g(str, str2, j, z, c2));
            if (str == null || str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && !c2) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                this.predecodeManager.c(new vlh(str, str2, j, 0));
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    @SourceDebugExtension({"SMAP\nOplusPreTileDecodeService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OplusPreTileDecodeService.kt\ncom/oplus/gallery/picture_page/predecode/OplusPreTileDecodeService$cachingAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,208:1\n29#2:209\n81#3:210\n*S KotlinDebug\n*F\n+ 1 OplusPreTileDecodeService.kt\ncom/oplus/gallery/picture_page/predecode/OplusPreTileDecodeService$cachingAbility$2\n*L\n74#1:209\n74#1:210\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<g5a> {
        final /* synthetic */ OplusPreTileDecodeService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(OplusPreTileDecodeService oplusPreTileDecodeService) {
            super(0);
            this.this$0 = oplusPreTileDecodeService;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g5a invoke() {
            Context applicationContext = this.this$0.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(g5a.class);
            }
            return (g5a) autoCloseable;
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBind] [DebugS6]";
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $forceDecode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Boolean bool) {
            super(0);
            this.$forceDecode = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onBind] [DebugS6] forceDecodeForLargeImage: " + this.$forceDecode;
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onDestroy] [DebugS6]";
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUnbind] [DebugS6]";
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<PredecodeBinder> {
        final /* synthetic */ OplusPreTileDecodeService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(OplusPreTileDecodeService oplusPreTileDecodeService) {
            super(0);
            this.this$0 = oplusPreTileDecodeService;
        }

        @Override // kotlin.jvm.functions.Function0
        public final PredecodeBinder invoke() {
            OplusPreTileDecodeService oplusPreTileDecodeService = this.this$0;
            int i = OplusPreTileDecodeService.d;
            return new PredecodeBinder(oplusPreTileDecodeService.a(), (g5a) this.this$0.b.getValue());
        }
    }

    /* compiled from: OplusPreTileDecodeService.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<cmh> {
        final /* synthetic */ OplusPreTileDecodeService this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(OplusPreTileDecodeService oplusPreTileDecodeService) {
            super(0);
            this.this$0 = oplusPreTileDecodeService;
        }

        @Override // kotlin.jvm.functions.Function0
        public final cmh invoke() {
            return new cmh(this.this$0);
        }
    }

    public final cmh a() {
        return (cmh) this.f15239a.getValue();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Boolean bool;
        kg8.c("OplusPreTileDecodeService", 3, b.INSTANCE);
        if (intent != null) {
            bool = Boolean.valueOf(intent.getBooleanExtra("forceDecodeForLargeImage", false));
        } else {
            bool = null;
        }
        kg8.c("OplusPreTileDecodeService", 3, new c(bool));
        if (bool != null) {
            a().b = bool.booleanValue();
        }
        cmh a2 = a();
        synchronized (a2.d) {
            a2.c++;
            a2.d.m();
            Unit unit = Unit.INSTANCE;
        }
        return (PredecodeBinder) this.c.getValue();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        kg8.c("OplusPreTileDecodeService", 3, d.INSTANCE);
        cmh a2 = a();
        cy2 cy2 = a2.f;
        if (cy2 != null) {
            cy2.a();
        }
        a2.d.k();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        kg8.c("OplusPreTileDecodeService", 3, e.INSTANCE);
        a().b = false;
        cmh a2 = a();
        synchronized (a2.d) {
            a2.c--;
            if (a2.c <= 0) {
                a2.d.l();
            }
            Unit unit = Unit.INSTANCE;
        }
        return super.onUnbind(intent);
    }
}
