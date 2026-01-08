package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.wqa;
import com.oplus.aiunit.vision.yqa;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CloudPortraitGenerator.kt */
@SourceDebugExtension({"SMAP\nCloudPortraitGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudPortraitGenerator.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/CloudPortraitGenerator\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,270:1\n29#2:271\n29#2:273\n81#3:272\n81#3:274\n*S KotlinDebug\n*F\n+ 1 CloudPortraitGenerator.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/CloudPortraitGenerator\n*L\n245#1:271\n255#1:273\n245#1:272\n255#1:274\n*E\n"})
/* loaded from: classes10.dex */
public final class ip3 implements s2a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5583a;
    public final String b;
    public final long c = 1572864;
    public final int d = 2;
    public final int e = 1200;
    public final int f = 95;

    /* compiled from: CloudPortraitGenerator.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5584a;
        public final String b;

        public /* synthetic */ a(int i) {
            this(i, "");
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f5584a == (aVar = (a) obj).f5584a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Integer.hashCode(this.f5584a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ParseResult(code=");
            sb.append(this.f5584a);
            sb.append(", content=");
            return q15.a(sb, this.b, ')');
        }

        public a(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "content");
            this.f5584a = i;
            this.b = str;
        }
    }

    /* compiled from: CloudPortraitGenerator.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseResult] failed! responseResult code not ok";
        }
    }

    /* compiled from: CloudPortraitGenerator.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseResult] failed! responseResult data empty";
        }
    }

    /* compiled from: CloudPortraitGenerator.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ a $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar) {
            super(0);
            this.$result = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseResult] result=" + this.$result.f5584a;
        }
    }

    /* compiled from: CloudPortraitGenerator.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[parseResult] failed! responseResult null";
        }
    }

    public ip3(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f5583a = context;
        this.b = str;
    }

    public static String b() {
        StringBuilder sb = new StringBuilder();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        sb.append(StringsKt__StringsJVMKt.replace$default(uuid, "-", "", false, 4, (Object) null));
        sb.append(System.currentTimeMillis());
        return sb.toString();
    }

    public static Map c(ip3 ip3, int i) {
        ip3.getClass();
        return MapsKt.mapOf(TuplesKt.to("status", String.valueOf(i)));
    }

    public static a d(pyi pyi) {
        xqa xqa;
        boolean z;
        if (pyi == null || (xqa = (xqa) pyi.c()) == null) {
            kg8.s("CloudPortraitGenerator", 3, null, e.INSTANCE, 4);
            return new a(400);
        } else if (xqa.a() != 200) {
            kg8.s("CloudPortraitGenerator", 3, null, b.INSTANCE, 4);
            return new a(xqa.a());
        } else {
            String b2 = xqa.b();
            if (b2.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.s("CloudPortraitGenerator", 3, null, c.INSTANCE, 4);
                return new a(400);
            }
            a aVar = new a(200, b2);
            kg8.c("CloudPortraitGenerator", 3, new d(aVar));
            return aVar;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.pyi] */
    public static pyi e(Context context, wqa.a aVar, String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = applicationContext.getApplicationContext();
        th = 0;
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility == null) {
            return th;
        }
        try {
            return iDownloadAbility.b5(context, new wqa(context, aVar, str));
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(iDownloadAbility, th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable, com.oplus.aiunit.vision.pyi] */
    public static pyi f(Context context, yqa.a aVar, String str) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Context applicationContext2 = applicationContext.getApplicationContext();
        th = 0;
        if (applicationContext2 instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext2;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(IDownloadAbility.class);
        } else {
            autoCloseable = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) autoCloseable;
        if (iDownloadAbility == null) {
            return th;
        }
        try {
            return iDownloadAbility.b5(context, new yqa(context, aVar, str));
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(iDownloadAbility, th);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v24, types: [T, byte[]] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0175 A[Catch: SocketTimeoutException -> 0x0261, Exception -> 0x024e, TryCatch #5 {SocketTimeoutException -> 0x0261, Exception -> 0x024e, blocks: (B:34:0x00e8, B:37:0x0126, B:38:0x0134, B:40:0x014d, B:42:0x015a, B:45:0x0167, B:52:0x0175, B:53:0x0183, B:76:0x0242), top: B:101:0x00e8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0183 A[Catch: SocketTimeoutException -> 0x0261, Exception -> 0x024e, TRY_LEAVE, TryCatch #5 {SocketTimeoutException -> 0x0261, Exception -> 0x024e, blocks: (B:34:0x00e8, B:37:0x0126, B:38:0x0134, B:40:0x014d, B:42:0x015a, B:45:0x0167, B:52:0x0175, B:53:0x0183, B:76:0x0242), top: B:101:0x00e8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0217 A[Catch: SocketTimeoutException -> 0x024a, Exception -> 0x0246, TryCatch #4 {SocketTimeoutException -> 0x024a, Exception -> 0x0246, blocks: (B:55:0x01ba, B:58:0x01c9, B:60:0x01da, B:62:0x01f3, B:64:0x0200, B:67:0x020b, B:73:0x0217, B:74:0x0226), top: B:102:0x01ba }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0226 A[Catch: SocketTimeoutException -> 0x024a, Exception -> 0x0246, TRY_LEAVE, TryCatch #4 {SocketTimeoutException -> 0x024a, Exception -> 0x0246, blocks: (B:55:0x01ba, B:58:0x01c9, B:60:0x01da, B:62:0x01f3, B:64:0x0200, B:67:0x020b, B:73:0x0217, B:74:0x0226), top: B:102:0x01ba }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0292 A[ADDED_TO_REGION] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.s2a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(android.graphics.Bitmap r26, java.lang.String r27, kotlin.coroutines.jvm.internal.ContinuationImpl r28) {
        /*
        // Method dump skipped, instructions count: 737
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ip3.a(android.graphics.Bitmap, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
