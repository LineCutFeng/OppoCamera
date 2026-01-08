package com.oplus.gallery.cloudsyncpage;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coloros.gallery3d.app.MainActivity;
import com.oplus.aiunit.vision.IntentSenderNotifier;
import com.oplus.aiunit.vision.at3;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.csd;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fb2;
import com.oplus.aiunit.vision.gb2;
import com.oplus.aiunit.vision.hb2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ya2;
import com.oplus.aiunit.vision.zs3;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.api.ICloudSyncPageDM;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.business_lib.cloudsync.EntryPoint;
import com.oplus.gallery.business_lib.helper.g0;
import com.oplus.gallery.framework.abilities.gcloudsync.utils.GCloudPageHelper;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncPageDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/cloudsyncpage/CloudSyncPageDM;", "Lcom/oplus/gallery/business_lib/api/ICloudSyncPageDM;", "<init>", "()V", "cloudsyncpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CloudSyncPageDM implements ICloudSyncPageDM {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f13752a = LazyKt.lazy(a.INSTANCE);
    public final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: CloudSyncPageDM.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<GCloudPageHelper> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final GCloudPageHelper invoke() {
            return new GCloudPageHelper((WeakReference) null, "blank_page");
        }
    }

    /* compiled from: CloudSyncPageDM.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    public static boolean j() {
        return Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final void a(IntentSenderNotifier intentSenderNotifier, List list, ya2.a aVar, ya2.b bVar) {
        Intrinsics.checkNotNullParameter(intentSenderNotifier, "intentSenderNotifier");
        Intrinsics.checkNotNullParameter(list, "localIdList");
        if (!j()) {
            kg8.K("CloudSyncPageDM", "tryShowMoveToSafeBoxConfirmDialog not google channel", null);
            bVar.invoke((ya2.b) Boolean.FALSE);
            return;
        }
        i().tryShowMoveToSafeBoxConfirmDialog(intentSenderNotifier, list, aVar, (Function0) null, bVar);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final void b(IntentSenderNotifier intentSenderNotifier, gb2 gb2, fb2 fb2, g0 g0Var) {
        Intrinsics.checkNotNullParameter(intentSenderNotifier, "intentSenderNotifier");
        if (!j()) {
            kg8.K("CloudSyncPageDM", "tryShowDeleteAllConfirmDialog not google channel", null);
            g0Var.invoke((g0) Boolean.FALSE);
            return;
        }
        i().tryShowDeleteAllConfirmDialog(intentSenderNotifier, gb2, fb2, g0Var);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final void c(Activity activity, EntryPoint entryPoint) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        if (j()) {
            i().launchBackupPage(activity, entryPoint);
        } else {
            e01.c().n(activity, true, CloudSyncOpenEntrance.EMPTY, true);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final void d(IntentSenderNotifier intentSenderNotifier, List list, gb2 gb2, fb2 fb2, g0 g0Var, hb2 hb2) {
        Intrinsics.checkNotNullParameter(intentSenderNotifier, "intentSenderNotifier");
        Intrinsics.checkNotNullParameter(list, "localIdList");
        if (!j()) {
            kg8.K("CloudSyncPageDM", "tryShowDeleteConfirmDialog not google channel", null);
            g0Var.invoke((g0) Boolean.FALSE);
            return;
        }
        i().tryShowDeleteConfirmDialog(intentSenderNotifier, list, gb2, fb2, g0Var, hb2);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final Integer e() {
        int i;
        if (j()) {
            i = R$string.main_download_from_google_cloud;
        } else {
            i = R$string.main_download_from_cloud_sync;
        }
        return Integer.valueOf(i);
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final void f(MainActivity mainActivity, IntentSenderNotifier intentSenderNotifier, Function1 function1) {
        Intrinsics.checkNotNullParameter(mainActivity, "activity");
        Intrinsics.checkNotNullParameter(intentSenderNotifier, "intentSenderNotifier");
        Intrinsics.checkNotNullParameter(function1, "interceptEvent");
        if (!j() || i().alreadyCheckToGuide()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mainActivity), Dispatchers.getMain(), null, new at3(function1, null), 2, null);
        } else if (!e01.c().d()) {
            kg8.K("CloudSyncPageDM", "tryToShowGoogleGuidePanelDialog.  AppState not available, ignore it.", null);
            new WeakReference(mainActivity);
            new WeakReference(intentSenderNotifier);
            new WeakReference(function1);
            e01.c().M(new zs3());
        } else {
            kg8.e("CloudSyncPageDM", "tryToShowGoogleGuidePanelDialog.  tryToShowGuidePanelDialog", null);
            i().tryToShowGuidePanelDialog(mainActivity, intentSenderNotifier, function1);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final Boolean g() {
        boolean z;
        Lazy lazy = this.b;
        if (((Boolean) lazy.getValue()).booleanValue() || !csd.b(30)) {
            boolean z2 = false;
            if (((Boolean) lazy.getValue()).booleanValue()) {
                ICloudSyncProxyDM c = e01.c();
                if (!c.L() || c.b1() || c.N() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(z2);
        } else if (!e01.c().w()) {
            kg8.K("CloudSyncPageDM", "isShowCloudItem.  not support google cloud.", null);
            return Boolean.FALSE;
        } else if (!j()) {
            kg8.K("CloudSyncPageDM", "isShowCloudItem.  not google channel , hide the cloud item.", null);
            return Boolean.FALSE;
        } else {
            ICloudSyncProxyDM c2 = e01.c();
            if ((!c2.d() || !c2.s()) && !c2.c() && !c2.P()) {
                kg8.K("CloudSyncPageDM", "isShowCloudItem.  google cloud sdk not available", null);
                return Boolean.FALSE;
            } else if (c2.b1()) {
                kg8.K("CloudSyncPageDM", "isShowCloudItem.  google cloud backup switch turned on", null);
                return Boolean.FALSE;
            } else {
                kg8.e("CloudSyncPageDM", "isShowCloudItem.  should show google cloud item", null);
                return Boolean.TRUE;
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ICloudSyncPageDM
    public final Boolean h() {
        boolean z;
        if (!e01.c().R0() || !j()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final GCloudPageHelper i() {
        return (GCloudPageHelper) this.f13752a.getValue();
    }
}
