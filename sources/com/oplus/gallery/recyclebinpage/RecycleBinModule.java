package com.oplus.gallery.recyclebinpage;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.oplus.aiunit.vision.ad5;
import com.oplus.aiunit.vision.bd5;
import com.oplus.aiunit.vision.cd5;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.hd5;
import com.oplus.aiunit.vision.hki;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.ov7;
import com.oplus.aiunit.vision.owe;
import com.oplus.aiunit.vision.oz1;
import com.oplus.aiunit.vision.pda;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.uic;
import com.oplus.aiunit.vision.ut4;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wsl;
import com.oplus.aiunit.vision.xc5;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yla;
import com.oplus.aiunit.vision.zc5;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: RecycleBinModule.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/recyclebinpage/RecycleBinModule;", "Lcom/oplus/gallery/router_lib/center/BaseAppInit;", "Lcom/oplus/aiunit/vision/mi8;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "recyclebinpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRecycleBinModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleBinModule.kt\ncom/oplus/gallery/recyclebinpage/RecycleBinModule\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,55:1\n29#2:56\n81#3:57\n*S KotlinDebug\n*F\n+ 1 RecycleBinModule.kt\ncom/oplus/gallery/recyclebinpage/RecycleBinModule\n*L\n37#1:56\n37#1:57\n*E\n"})
/* loaded from: classes10.dex */
public final class RecycleBinModule extends BaseAppInit implements mi8 {

    /* compiled from: RecycleBinModule.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bundle, Bundle> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Bundle invoke(Bundle bundle) {
            xc5 xc5 = xc5.f12049a;
            int i = 0;
            if (bundle == null) {
                return uic.a("result", 0);
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("displayName");
            ArrayList<String> stringArrayList2 = bundle.getStringArrayList("originPath");
            ArrayList<String> stringArrayList3 = bundle.getStringArrayList("packageLabel");
            if (stringArrayList == null || stringArrayList2 == null || stringArrayList.size() != stringArrayList2.size()) {
                kg8.c("DeleteProtectProcessor", 3, zc5.INSTANCE);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("result", 0);
                return bundle2;
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            boolean e = owe.e(context);
            xc5 xc52 = xc5.f12049a;
            if (e) {
                xc52.getClass();
                ((Handler) xc5.f.getValue()).removeMessages(1);
                for (String str : stringArrayList2) {
                    if (!xc5.c || !xc5.d) {
                        if (t0d.j(t0d.b(str, VideoUtils.IMAGE_UNSPECIFIED))) {
                            xc5.c = true;
                        } else {
                            xc5.d = true;
                        }
                    }
                }
            }
            xc52.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            nz1.a aVar = new nz1.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            Iterator it = stringArrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) next;
                ContentValues contentValues = new ContentValues();
                String a2 = vdo.a(new StringBuilder(), (String) xc5.b.getValue(), stringArrayList.get(i));
                contentValues.put("is_trashed", (Integer) 1);
                contentValues.put("_data", a2);
                contentValues.put("date_recycled", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("is_recycle_data_updated", (Integer) 1);
                contentValues.put("_original_data", str2);
                contentValues.put(GalleryOpenProvider.COLUMN_MEDIA_ID, (Integer) 0);
                contentValues.put("invalid", (Integer) 0);
                contentValues.put("relative_path", com.oplus.gallery.standard_lib.file.utils.a.t(a2, true));
                contentValues.put("title", com.oplus.gallery.standard_lib.file.utils.a.z(a2));
                contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.m(a2));
                contentValues.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, com.oplus.gallery.standard_lib.file.utils.a.h(a2));
                contentValues.put("bucket_id", com.oplus.gallery.standard_lib.file.utils.a.d(a2));
                h6n.a aVar2 = new h6n.a();
                aVar2.f6623a = 0;
                aVar2.b = 0;
                aVar2.g = "_original_data = ? ";
                aVar2.h = new String[]{str2};
                aVar2.f = new ut4(contentValues);
                aVar.a(new h6n(aVar2));
                stringArrayList = stringArrayList;
                it = it;
                i = i2;
            }
            oz1[] a3 = j35.b.a(new nz1(aVar));
            if (a3 != null) {
                kg8.c("DeleteProtectProcessor", 3, new hd5(a3, currentTimeMillis));
            }
            ov7.a(context, "third_app_delete", stringArrayList2);
            if (stringArrayList3 == null || stringArrayList3.isEmpty()) {
                kg8.c("DeleteProtectProcessor", 3, ad5.INSTANCE);
                Bundle bundle3 = new Bundle();
                bundle3.putInt("result", 0);
                return bundle3;
            }
            String str3 = stringArrayList3.get(0);
            if (!e) {
                Context applicationContext = context.getApplicationContext();
                GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                yla yla = (yla) (galleryApplication != null ? galleryApplication.a(yla.class) : null);
                if (yla != null) {
                    try {
                        Intrinsics.checkNotNull(str3);
                        yla.h5(str3);
                        Unit unit = Unit.INSTANCE;
                        th = null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(yla, th);
                        }
                    }
                }
                kg8.c("DeleteProtectProcessor", 3, bd5.INSTANCE);
                Bundle bundle4 = new Bundle();
                bundle4.putInt("result", 1);
                return bundle4;
            }
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.setData(bundle);
            ((Handler) xc5.f.getValue()).sendMessageDelayed(obtain, 2200);
            kg8.c("DeleteProtectProcessor", 3, new cd5(str3, stringArrayList2));
            Bundle bundle5 = new Bundle();
            bundle5.putInt("result", 1);
            return bundle5;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecycleBinModule(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void a(wsl wsl) {
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new hki(null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void b(Activity activity, wsl wsl, int i) {
        mi8.a.a(activity, wsl);
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void c(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
    }

    @Override // com.oplus.aiunit.vision.mi8
    public final void d(mtl.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "taskCollector");
    }

    @Override // com.oplus.gallery.router_lib.center.BaseAppInit
    public final void g() {
        GalleryApplication galleryApplication;
        Context applicationContext = this.f15340a.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pda.class);
        }
        pda pda = (pda) autoCloseable;
        if (pda != null) {
            pda.a.b(pda, "INSERT_RECYCLE_BIN", false, false, a.INSTANCE, 6);
        }
    }
}
