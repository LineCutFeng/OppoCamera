package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LabelGraphCryptoUtil.kt */
@SourceDebugExtension({"SMAP\nLabelGraphCryptoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelGraphCryptoUtil.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/LabelGraphCryptoUtil\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,144:1\n29#2:145\n81#3:146\n*S KotlinDebug\n*F\n+ 1 LabelGraphCryptoUtil.kt\ncom/oplus/gallery/framework/abilities/scan/modeldownload/LabelGraphCryptoUtil\n*L\n102#1:145\n102#1:146\n*E\n"})
/* loaded from: classes9.dex */
public final class dib {

    /* renamed from: a  reason: collision with root package name */
    public static final dib f3287a = new dib();

    /* compiled from: LabelGraphCryptoUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a implements x41<hib> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ mzj f3288a;
        public final /* synthetic */ Function1<String, Unit> b;
        public final /* synthetic */ Context c;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(mzj mzj, Function1<? super String, Unit> function1, Context context) {
            this.f3288a = mzj;
            this.b = function1;
            this.c = context;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            kg8.o("LabelGraphCryptoUtil", dl2.a("[getLabelGraphKey] onFailed: getLabelGraphKey failed. code: ", i, " msg: ", str), null);
            nz4.d(this.f3288a);
            jib.f5908a.n(this.c);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(hib hib) {
            eib a2;
            hib hib2 = hib;
            mzj mzj = this.f3288a;
            if (hib2 == null || (a2 = hib2.a()) == null) {
                new cib(this.c);
            } else {
                kg8.e("LabelGraphCryptoUtil", "[getLabelGraphKey] state of getLabelGraphKey: success", null);
                String b = mzj.b(a2.a(), "gcm");
                Intrinsics.checkNotNullExpressionValue(b, "decrypt(...)");
                this.b.invoke(b);
                Unit unit = Unit.INSTANCE;
            }
            nz4.d(mzj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @JvmStatic
    public static final void a(Context context, int i, Function1<? super String, Unit> function1) {
        GalleryApplication galleryApplication;
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, NotificationCompat.CATEGORY_CALL);
        Throwable th = null;
        kg8.e("LabelGraphCryptoUtil", "[getLabelGraphKey] start", th);
        mzj a2 = nz4.a("video-clip");
        a2.c("", "gcm");
        String e = a2.e("gcm");
        Intrinsics.checkNotNullExpressionValue(e, "getHeader(...)");
        s8l.c(context);
        String str = s8l.b(16).f9330a;
        kg8.e("LabelGraphCryptoUtil", "[getLabelGraphKey] start getting LabelGraphKey from gallery3d server", th);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != 0) {
            obj = galleryApplication.a(IDownloadAbility.class);
        } else {
            obj = th;
        }
        IDownloadAbility iDownloadAbility = (IDownloadAbility) obj;
        if (iDownloadAbility != null) {
            try {
                if (bq4.d("is_region_cn", false, true) || !y11.i.a()) {
                    z = false;
                } else {
                    z = true;
                }
                ghd ghd = new ghd();
                Intrinsics.checkNotNull(str);
                iDownloadAbility.Y(context, new a(a2, function1, context), new lib(context, ghd, z, e, str, i));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } finally {
                    AutoCloseableKt.closeFinally(iDownloadAbility, th2);
                }
            }
        }
    }
}
