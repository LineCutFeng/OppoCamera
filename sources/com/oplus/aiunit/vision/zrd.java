package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.coloros.gallery3d.app.MainActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.ui.dialog.OldHiddenOfflineDialog;
import com.oplus.gallery.business_lib.ui.dialog.SafeBoxEntryTipsDialog;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;

/* compiled from: OPOldHiddenCollectionHelper.kt */
@SourceDebugExtension({"SMAP\nOPOldHiddenCollectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,953:1\n1#2:954\n766#3:955\n857#3,2:956\n1855#3,2:958\n766#3:960\n857#3,2:961\n766#3:963\n857#3,2:964\n1855#3,2:968\n1855#3,2:970\n29#4:966\n81#5:967\n*S KotlinDebug\n*F\n+ 1 OPOldHiddenCollectionHelper.kt\ncom/oplus/gallery/business_lib/model/data/oldhidden/OPOldHiddenCollectionHelper\n*L\n402#1:955\n402#1:956,2\n434#1:958,2\n478#1:960\n478#1:961,2\n492#1:963\n492#1:964,2\n910#1:968,2\n943#1:970,2\n548#1:966\n548#1:967\n*E\n"})
/* loaded from: classes8.dex */
public final class zrd {
    public static final String v;
    public static final String[] w;
    public static final String x;

    /* renamed from: a  reason: collision with root package name */
    public final Activity f13110a;
    public boolean b;
    public boolean e;
    public boolean f;
    public boolean g;
    public int i;
    public boolean k;
    public er4 n;
    public er4 o;
    public int c = -1;
    public boolean d = true;
    public int h = 1;
    public final Lazy j = LazyKt.lazy(qrd.INSTANCE);
    public final Lazy l = LazyKt.lazy(new ord(this));
    public final Lazy m = LazyKt.lazy(new srd(this));
    public final Lazy p = LazyKt.lazy(new lrd(this));
    public final Lazy q = LazyKt.lazy(new jrd(this));
    public final Lazy r = LazyKt.lazy(new urd(this));
    public final Lazy s = LazyKt.lazy(new yrd(this));
    public final Lazy t = LazyKt.lazy(new trd(this));
    public final Lazy u = LazyKt.lazy(new krd(this));

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String j = qxi.j(R$string.op_flags, context);
        v = j;
        w = new String[]{"group_concat(media_id,',')"};
        x = eq.a(j, " & 32  != 0 ");
    }

    public zrd(MainActivity mainActivity) {
        Intrinsics.checkNotNullParameter(mainActivity, "activity");
        this.f13110a = mainActivity;
    }

    public static final List a(zrd zrd, boolean z) {
        List list;
        Cursor cursor;
        List i;
        zrd.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : g()) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (!z && (!mutableList.isEmpty())) {
            if (mutableList == null) {
                list = g();
            } else {
                list = mutableList;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                try {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = w;
                    aVar.g = m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, arrayList2);
                    aVar.m = new e93();
                    cursor = (Cursor) new ebi(aVar).a();
                } catch (SQLException e) {
                    kg8.o("OPOldHiddenCollectionHelper", "[getLocalMediaTableMediaIdList] e : " + e, null);
                }
                if (cursor != null) {
                    Cursor cursor2 = cursor;
                    Cursor cursor3 = cursor2;
                    if (!cursor3.moveToFirst() || cursor3.getString(0) == null) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor2, null);
                    } else {
                        kg8.e("OPOldHiddenCollectionHelper", "[getLocalMediaTableMediaIdList] : " + cursor3.getString(0), null);
                        String string = cursor3.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        i = w07.i(string);
                        if (i == null) {
                            i = CollectionsKt.emptyList();
                        }
                        CloseableKt.closeFinally(cursor2, null);
                        mutableList.removeAll(i);
                    }
                }
            }
            kg8.e("OPOldHiddenCollectionHelper", "[getLocalMediaTableMediaIdList] : emptyList", null);
            i = CollectionsKt.emptyList();
            mutableList.removeAll(i);
        }
        kg8.e("OPOldHiddenCollectionHelper", "[getUpdateMediaTableMediaIdList] size : " + mutableList.size(), null);
        return mutableList;
    }

    public static final void b(zrd zrd) {
        zrd.getClass();
        vid.h(true);
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Handler handler = CTAHelper.f13463a;
        contentResolver.notifyChange(hh2.b(), null);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        hw8.d(context2);
        Activity activity = zrd.f13110a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        List<Fragment> fragments = ((FragmentActivity) activity).getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                l((BaseFragment) fragment);
            }
        }
        zrd.f();
    }

    public static final void c(zrd zrd) {
        Activity activity = zrd.f13110a;
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            OldHiddenOfflineDialog i = zrd.i();
            if (!i.isShowing()) {
                i.show();
            }
        }
    }

    public static final void d(zrd zrd) {
        int i;
        if (zrd.g) {
            if (NetworkMonitor.d()) {
                i = R$string.base_old_hidden_toast_downloading_and_moving;
            } else if (zrd.c == 1) {
                i = R$string.base_old_hidden_toast_downloading_and_moving;
            } else {
                i = R$string.base_old_hidden_toast_download_after_wifi_connected;
            }
        } else if (zrd.i > 1) {
            i = R$string.base_old_hidden_toast_moving_multi_tip;
        } else {
            i = R$string.base_old_hidden_toast_moving_single_tip;
        }
        kim.g(i);
        ((SafeBoxEntryTipsDialog) zrd.s.getValue()).dismiss();
    }

    public static List g() {
        try {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(context.getDatabasePath("gallery.db").getPath(), null, 1);
            Cursor query = openDatabase.query("media", w, x, null, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                Cursor cursor2 = cursor;
                if (!cursor2.moveToFirst() || cursor2.getString(0) == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } else {
                    kg8.e("OPOldHiddenCollectionHelper", "[getMediaIdListInHiddenCollection] : " + cursor2.getString(0), null);
                    String string = cursor2.getString(0);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    List i = w07.i(string);
                    if (i == null) {
                        i = CollectionsKt.emptyList();
                    }
                    CloseableKt.closeFinally(cursor, null);
                    CloseableKt.closeFinally(openDatabase, null);
                    return i;
                }
            }
            CloseableKt.closeFinally(openDatabase, null);
        } catch (SQLException unused) {
            kg8.o("OPOldHiddenCollectionHelper", "[getMediaIdListInHiddenCollection] e : there is no media table", null);
        }
        kg8.e("OPOldHiddenCollectionHelper", "[getMediaIdListInHiddenCollection] : emptyList", null);
        return CollectionsKt.emptyList();
    }

    public static List h(List list) {
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        try {
            gfi.a aVar = new gfi.a();
            aVar.f6623a = 0;
            aVar.b = 20;
            aVar.h = new w51();
            aVar.f = " SELECT " + ((CharSequence) m65.P("local_media", w51.f11559a)) + " FROM local_media WHERE " + m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, list);
            List list2 = (List) new gfi(aVar).a();
            Intrinsics.checkNotNull(list2);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                kg8.e("OPOldHiddenCollectionHelper", "[getMediaItemPathByMediaIds] : " + ((fue) it.next()), null);
            }
            return list2;
        } catch (SQLException e) {
            kg8.o("OPOldHiddenCollectionHelper", "[getMediaItemPathByMediaIds] e : " + e, null);
            return CollectionsKt.emptyList();
        }
    }

    public static void k(zrd zrd) {
        List<fue> list;
        zrd.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : g()) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        if (!mutableList.isEmpty()) {
            mutableList.removeAll(nl3.b(mutableList));
            if (!mutableList.isEmpty()) {
                list = h(mutableList);
                zrd.j(false, list, null);
            }
        }
        list = CollectionsKt.emptyList();
        zrd.j(false, list, null);
    }

    public static void l(BaseFragment baseFragment) {
        baseFragment.v2(CTAHelper.CTAUserOp.OP_PERMITTED);
        List<Fragment> fragments = baseFragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment instanceof BaseFragment) {
                l((BaseFragment) fragment);
            }
        }
    }

    public static void n(int i) {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.j(context, null, "key_hidden_album_data_status", i);
    }

    public final void e() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        boolean z = !nl3.b(g()).isEmpty();
        kg8.e("OPOldHiddenCollectionHelper", "[hasThumbnails] " + z + '}', null);
        this.g = z;
        Activity activity = this.f13110a;
        Context applicationContext = activity.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(bja.class);
        } else {
            autoCloseable = null;
        }
        bja bja = (bja) autoCloseable;
        if (bja != null) {
            try {
                if (!Intrinsics.areEqual(bja.A1("authorize_cloud_sync"), Boolean.TRUE)) {
                    OldHiddenOfflineDialog i = i();
                    if (i.isShowing()) {
                        i.dismiss();
                    }
                    int i2 = mwe.f7357a;
                    mwe.c(activity, new mrd(this), new nrd(this));
                    AutoCloseableKt.closeFinally(bja, null);
                    return;
                }
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(bja, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableKt.closeFinally(bja, th);
                    throw th2;
                }
            }
        }
        if (!vid.d()) {
            ((er4) this.t.getValue()).k();
            return;
        }
        this.e = true;
        f();
    }

    public final void f() {
        if (!NetworkMonitor.d) {
            kg8.e("OPOldHiddenCollectionHelper", "[checkCloudService] cloud sync is not opened", null);
            OldHiddenOfflineDialog i = i();
            if (!i.isShowing()) {
                i.show();
            }
            kim.g(R$string.common_network_disconnected);
        } else if (!e01.c().m()) {
            kg8.e("OPOldHiddenCollectionHelper", "[checkCloudService] cloud sync is not opened", null);
            o();
        } else {
            this.e = false;
            if (!NetworkMonitor.d()) {
                m();
                return;
            }
            kg8.e("OPOldHiddenCollectionHelper", "[checkCloudService] wifi is connected", null);
            if (!Intrinsics.areEqual(e01.c().T(), Boolean.TRUE)) {
                this.k = true;
                e01.c().R((SharedPreferences.OnSharedPreferenceChangeListener) this.m.getValue());
                return;
            }
            kg8.e("OPOldHiddenCollectionHelper", "[checkCloudService] MetaDataBackUpAnchor exist", null);
            if (this.k) {
                this.k = false;
                e01.c().w0((SharedPreferences.OnSharedPreferenceChangeListener) this.m.getValue());
            }
            k(this);
            ((Job) this.l.getValue()).start();
            SafeBoxEntryTipsDialog safeBoxEntryTipsDialog = (SafeBoxEntryTipsDialog) this.s.getValue();
            if (!safeBoxEntryTipsDialog.isShowing()) {
                safeBoxEntryTipsDialog.show();
            }
        }
    }

    public final OldHiddenOfflineDialog i() {
        return (OldHiddenOfflineDialog) this.r.getValue();
    }

    public final void j(boolean z, List<fue> list, Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle = null;
        kg8.e("OPOldHiddenCollectionHelper", "[moveToSafeBox] isThumbnail=" + z + " list=" + list, null);
        u9d u9d = new u9d();
        Intrinsics.checkNotNullParameter(list, "paths");
        u9d.d = list;
        Activity activity = this.f13110a;
        if (activity instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) activity;
        } else {
            lifecycleOwner = null;
        }
        if (lifecycleOwner != null) {
            lifecycle = lifecycleOwner.getLifecycle();
        }
        u9d.d(lifecycle);
        HashMap<String, Object> a2 = u9d.a();
        this.i = list.size();
        jxc.f(0, a2, function2, 8);
    }

    /* JADX WARNING: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m() {
        /*
        // Method dump skipped, instructions count: 495
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zrd.m():void");
    }

    public final void o() {
        er4 er4;
        er4 er42 = this.o;
        boolean z = false;
        if (er42 == null) {
            er4.a aVar = new er4.a(this.f13110a);
            int i = R$string.base_old_hidden_dialog_cloud_open;
            Lazy lazy = this.q;
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
            cOUIAlertDialogBuilder.setNeutralButton(i, (DialogInterface.OnClickListener) lazy.getValue());
            cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) lazy.getValue());
            aVar.e(false);
            aVar.i(R$string.base_old_hidden_dialog_cloud_title);
            er4 k = aVar.a();
            k.k();
            this.o = k;
            return;
        }
        if (!er42.f()) {
            z = true;
        }
        if (z && (er4 = this.o) != null) {
            er4.k();
        }
    }
}
