package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.preference.Preference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIPagerFooterPreference;
import com.coui.appcompat.preference.COUIPagerHeaderPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.aiunit.vision.as3;
import com.oplus.aiunit.vision.au3;
import com.oplus.aiunit.vision.bs3;
import com.oplus.aiunit.vision.cs3;
import com.oplus.aiunit.vision.dn9;
import com.oplus.aiunit.vision.ds3;
import com.oplus.aiunit.vision.et4;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.md3;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.o5o;
import com.oplus.aiunit.vision.oll;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qub;
import com.oplus.aiunit.vision.r42;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.tcd;
import com.oplus.aiunit.vision.tgd;
import com.oplus.aiunit.vision.tr3;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.oplus.gallery.framework.abilities.ocloudsync.R$layout;
import com.oplus.gallery.framework.abilities.ocloudsync.R$string;
import com.oplus.gallery.framework.abilities.ocloudsync.R$xml;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncAlbumActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "LocalAlbumListFragment", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCloudSyncAlbumActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,543:1\n27#2,11:544\n*S KotlinDebug\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity\n*L\n86#1:544,11\n*E\n"})
/* loaded from: classes9.dex */
public final class CloudSyncAlbumActivity extends BasePermissionsActivity {

    /* compiled from: CloudSyncAlbumActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity$LocalAlbumListFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension({"SMAP\nCloudSyncAlbumActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity$LocalAlbumListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,543:1\n1855#2,2:544\n1855#2,2:546\n1#3:548\n260#4:549\n*S KotlinDebug\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity$LocalAlbumListFragment\n*L\n266#1:544,2\n289#1:546,2\n429#1:549\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class LocalAlbumListFragment extends BasePreferenceWithAppbarFragment {
        public static final /* synthetic */ int u = 0;
        public COUIPagerFooterPreference g;
        public COUIPagerHeaderPreference h;
        public COUIPreferenceCategory i;
        public COUIPreferenceCategory j;
        public COUIMarkPreference k;
        public COUIMarkPreference l;
        public mtb n;
        public oll o;
        public View p;
        public final e s;
        public final d t;
        public ArrayList<qub> m = new ArrayList<>();
        public final Lazy q = LazyKt.lazy(new b(this));
        public final Lazy r = LazyKt.lazy(new c(this));

        /* compiled from: CloudSyncAlbumActivity.kt */
        /* loaded from: classes9.dex */
        public final class a extends r42 implements a {
            public final String d;
            public final qlc e;
            public final LocalAlbumPreference f;
            public final Bitmap g;
            public final /* synthetic */ LocalAlbumListFragment h;

            public a(LocalAlbumListFragment localAlbumListFragment, String str, qlc qlc, LocalAlbumPreference localAlbumPreference) {
                Intrinsics.checkNotNullParameter(str, "itemPath");
                Intrinsics.checkNotNullParameter(qlc, "mediaItem");
                Intrinsics.checkNotNullParameter(localAlbumPreference, "localAlbumPref");
                this.h = localAlbumListFragment;
                this.d = str;
                this.e = qlc;
                this.f = localAlbumPreference;
                Drawable drawable = localAlbumListFragment.getResources().getDrawable(R$drawable.common_album_default_cover_icon, null);
                Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                Intrinsics.checkNotNullExpressionValue(bitmap, "getBitmap(...)");
                this.g = bitmap;
            }

            /* JADX WARNING: Code restructure failed: missing block: B:7:0x0042, code lost:
                if (r3 != null) goto L_0x0046;
             */
            @Override // com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity.a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void d() {
                /*
                    r12 = this;
                    long r0 = java.lang.System.currentTimeMillis()
                    java.lang.String r2 = r12.d
                    java.util.Locale r3 = java.util.Locale.US
                    java.lang.String r4 = "US"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                    java.lang.String r2 = r2.toLowerCase(r3)
                    java.lang.String r3 = "toLowerCase(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                    int r2 = r2.hashCode()
                    android.graphics.Bitmap r3 = r12.g
                    android.graphics.Bitmap r11 = r12.c
                    if (r11 == 0) goto L_0x004f
                    com.oplus.aiunit.vision.qlc r3 = r12.e
                    int r3 = com.oplus.aiunit.vision.vlc.g(r3)
                    if (r3 == 0) goto L_0x0045
                    android.graphics.Matrix r9 = new android.graphics.Matrix
                    r9.<init>()
                    float r3 = (float) r3
                    r9.postRotate(r3)
                    r5 = 0
                    r6 = 0
                    int r7 = r11.getWidth()
                    int r8 = r11.getHeight()
                    r10 = 1
                    r4 = r11
                    android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r4, r5, r6, r7, r8, r9, r10)
                    if (r3 == 0) goto L_0x0045
                    goto L_0x0046
                L_0x0045:
                    r3 = r11
                L_0x0046:
                    com.oplus.aiunit.vision.md3$a r4 = com.oplus.aiunit.vision.md3.f7127a
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                    r4.put(r5, r3)
                L_0x004f:
                    com.oplus.gallery.framework.abilities.ocloudsync.ui.LocalAlbumPreference r4 = r12.f
                    java.lang.Object r4 = r4.b
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
                    if (r2 == 0) goto L_0x0071
                    com.oplus.gallery.framework.abilities.ocloudsync.ui.LocalAlbumPreference r2 = r12.f
                    android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable
                    com.oplus.gallery.framework.abilities.ocloudsync.ui.LocalAlbumPreference r12 = r12.f
                    android.content.Context r12 = r12.getContext()
                    android.content.res.Resources r12 = r12.getResources()
                    r4.<init>(r12, r3)
                    r2.setIcon(r4)
                L_0x0071:
                    java.lang.StringBuilder r12 = new java.lang.StringBuilder
                    java.lang.String r2 = "refreshCover, cost time:"
                    r12.<init>(r2)
                    r2 = 0
                    java.lang.String r3 = "LocalAlbumListFragment"
                    com.oplus.aiunit.vision.xn.c(r0, r12, r3, r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity.LocalAlbumListFragment.a.d():void");
            }

            @Override // com.oplus.aiunit.vision.r42
            public final void i(Bitmap bitmap) {
                Message obtainMessage = this.h.s.obtainMessage(3, this);
                if (obtainMessage != null) {
                    obtainMessage.sendToTarget();
                }
            }

            @Override // com.oplus.aiunit.vision.r42
            public final void k(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                w42.g(bitmap);
            }

            @Override // com.oplus.aiunit.vision.r42
            public final o5o n(wd8 wd8) {
                Intrinsics.checkNotNullParameter(wd8, "futureListener");
                LocalAlbumListFragment localAlbumListFragment = this.h;
                FragmentActivity activity = localAlbumListFragment.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                return ((BaseActivity) activity).S().i(new h(localAlbumListFragment, this.e), wd8);
            }
        }

        /* compiled from: CloudSyncAlbumActivity.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<View> {
            final /* synthetic */ LocalAlbumListFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(LocalAlbumListFragment localAlbumListFragment) {
                super(0);
                this.this$0 = localAlbumListFragment;
            }

            @Override // kotlin.jvm.functions.Function0
            public final View invoke() {
                View view = this.this$0.getView();
                if (view != null) {
                    return view.findViewById(R$id.appbar_layout);
                }
                return null;
            }
        }

        /* compiled from: CloudSyncAlbumActivity.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<View.OnLayoutChangeListener> {
            final /* synthetic */ LocalAlbumListFragment this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(LocalAlbumListFragment localAlbumListFragment) {
                super(0);
                this.this$0 = localAlbumListFragment;
            }

            /* access modifiers changed from: private */
            public static final void invoke$lambda$0(LocalAlbumListFragment localAlbumListFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Intrinsics.checkNotNullParameter(localAlbumListFragment, "this$0");
                int i9 = LocalAlbumListFragment.u;
                localAlbumListFragment.R1();
            }

            @Override // kotlin.jvm.functions.Function0
            public final View.OnLayoutChangeListener invoke() {
                return new ds3(this.this$0);
            }
        }

        /* compiled from: CloudSyncAlbumActivity.kt */
        /* loaded from: classes9.dex */
        public static final class d extends dn9 {
            public final /* synthetic */ LocalAlbumListFragment b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(LocalAlbumListFragment localAlbumListFragment, e eVar) {
                super(eVar);
                this.b = localAlbumListFragment;
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                au3.d().getClass();
                if (au3.i()) {
                    int i = LocalAlbumListFragment.u;
                    LocalAlbumListFragment localAlbumListFragment = this.b;
                    FragmentActivity activity = localAlbumListFragment.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                    ((BaseActivity) activity).S().h(new i(localAlbumListFragment));
                }
            }
        }

        /* compiled from: CloudSyncAlbumActivity.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ LocalAlbumListFragment f14215a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(LocalAlbumListFragment localAlbumListFragment, Looper looper) {
                super(looper);
                this.f14215a = localAlbumListFragment;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Object[] objArr;
                String str;
                List<qlc> s;
                qlc qlc;
                String w;
                View view;
                ViewGroup viewGroup;
                ViewParent viewParent;
                View view2;
                String str2;
                Intrinsics.checkNotNullParameter(message, "message");
                LocalAlbumListFragment localAlbumListFragment = this.f14215a;
                FragmentActivity activity = localAlbumListFragment.getActivity();
                ViewGroup viewGroup2 = null;
                a aVar = null;
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    kg8.e("LocalAlbumListFragment", "handleMessage, activity is invalid", null);
                } else if (localAlbumListFragment.isDetached()) {
                    kg8.e("LocalAlbumListFragment", "handleMessage, fragment is detached", null);
                } else {
                    int i = message.what;
                    boolean z = true;
                    if (i == 1) {
                        int i2 = LocalAlbumListFragment.u;
                        localAlbumListFragment.O1(true);
                    } else if (i == 2) {
                        int i3 = LocalAlbumListFragment.u;
                        localAlbumListFragment.O1(false);
                        Object obj = message.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.oplus.gallery.framework.abilities.ocloudsync.album.LocalAlbumEntry>{ kotlin.collections.TypeAliasesKt.ArrayList<com.oplus.gallery.framework.abilities.ocloudsync.album.LocalAlbumEntry> }");
                        ArrayList<qub> arrayList = (ArrayList) obj;
                        localAlbumListFragment.m = arrayList;
                        if (arrayList == null || arrayList.isEmpty()) {
                            objArr = 1;
                        } else {
                            objArr = null;
                        }
                        if (objArr != null) {
                            COUIPreferenceCategory cOUIPreferenceCategory = localAlbumListFragment.i;
                            if (cOUIPreferenceCategory != null) {
                                cOUIPreferenceCategory.removeAll();
                            }
                            COUIPreferenceCategory cOUIPreferenceCategory2 = localAlbumListFragment.j;
                            if (cOUIPreferenceCategory2 != null) {
                                cOUIPreferenceCategory2.setVisible(false);
                            }
                            COUIPagerFooterPreference cOUIPagerFooterPreference = localAlbumListFragment.g;
                            if (cOUIPagerFooterPreference != null) {
                                cOUIPagerFooterPreference.setVisible(false);
                            }
                            COUIPagerHeaderPreference cOUIPagerHeaderPreference = localAlbumListFragment.h;
                            if (cOUIPagerHeaderPreference != null) {
                                cOUIPagerHeaderPreference.setVisible(false);
                            }
                            View view3 = localAlbumListFragment.p;
                            if (view3 != null) {
                                viewParent = view3.getParent();
                            } else {
                                viewParent = null;
                            }
                            if (viewParent != null) {
                                View view4 = localAlbumListFragment.p;
                                if (view4 != null) {
                                    view4.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            View view5 = localAlbumListFragment.getView();
                            if (view5 != null) {
                                view2 = view5.findViewById(16908351);
                            } else {
                                view2 = null;
                            }
                            if (view2 instanceof ViewGroup) {
                                viewGroup2 = (ViewGroup) view2;
                            }
                            if (viewGroup2 != null) {
                                View view6 = localAlbumListFragment.p;
                                if (view6 == null) {
                                    view6 = LayoutInflater.from(localAlbumListFragment.getContext()).inflate(R$layout.cloudsync_album_empty_layout, viewGroup2, false);
                                    View view7 = (View) localAlbumListFragment.q.getValue();
                                    if (view7 != null) {
                                        view7.addOnLayoutChangeListener((View.OnLayoutChangeListener) localAlbumListFragment.r.getValue());
                                    }
                                }
                                localAlbumListFragment.p = view6;
                                if (view6 != null) {
                                    view6.setVisibility(0);
                                }
                                viewGroup2.addView(localAlbumListFragment.p, 0);
                                localAlbumListFragment.R1();
                                return;
                            }
                            return;
                        }
                        View view8 = localAlbumListFragment.p;
                        if (view8 != null) {
                            view8.setVisibility(8);
                            View view9 = localAlbumListFragment.getView();
                            if (view9 != null) {
                                view = view9.findViewById(16908351);
                            } else {
                                view = null;
                            }
                            if (view instanceof ViewGroup) {
                                viewGroup = (ViewGroup) view;
                            } else {
                                viewGroup = null;
                            }
                            if (viewGroup != null) {
                                viewGroup.removeView(view8);
                            }
                        }
                        ArrayList<qub> arrayList2 = localAlbumListFragment.m;
                        int i4 = message.arg1;
                        COUIPreferenceCategory cOUIPreferenceCategory3 = localAlbumListFragment.i;
                        if (cOUIPreferenceCategory3 != null) {
                            cOUIPreferenceCategory3.removeAll();
                        }
                        COUIPreferenceCategory cOUIPreferenceCategory4 = localAlbumListFragment.j;
                        if (cOUIPreferenceCategory4 != null) {
                            cOUIPreferenceCategory4.setVisible(true);
                        }
                        if (i4 != 1) {
                            z = false;
                        }
                        localAlbumListFragment.Q1(z);
                        COUIMarkPreference cOUIMarkPreference = localAlbumListFragment.k;
                        if (cOUIMarkPreference != null) {
                            cOUIMarkPreference.setOnPreferenceChangeListener(new as3(localAlbumListFragment, activity));
                        }
                        COUIMarkPreference cOUIMarkPreference2 = localAlbumListFragment.l;
                        if (cOUIMarkPreference2 != null) {
                            cOUIMarkPreference2.setOnPreferenceChangeListener(new bs3(localAlbumListFragment, activity));
                        }
                        for (qub qub : arrayList2) {
                            LocalAlbumPreference localAlbumPreference = new LocalAlbumPreference(qub, activity);
                            wmc wmc = qub.f9172a;
                            if (wmc != null) {
                                str = wmc.g();
                            } else {
                                str = null;
                            }
                            if (!(Intrinsics.areEqual(str, com.oplus.gallery.business_lib.model.data.local.set.c.class.getName()) || wmc == null || (s = wmc.s()) == null || (qlc = (qlc) CollectionsKt.getOrNull(s, 0)) == null || (w = qlc.w()) == null)) {
                                Intrinsics.checkNotNull(w);
                                Locale locale = Locale.US;
                                Intrinsics.checkNotNullExpressionValue(locale, "US");
                                String lowerCase = w.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                int hashCode = lowerCase.hashCode();
                                localAlbumPreference.b = Integer.valueOf(hashCode);
                                Bitmap bitmap = md3.f7127a.get(Integer.valueOf(hashCode));
                                if (bitmap == null) {
                                    new a(localAlbumListFragment, w, qlc, localAlbumPreference).l();
                                    localAlbumPreference.setIcon(R$drawable.common_album_default_cover_icon);
                                } else {
                                    localAlbumPreference.setIcon(new BitmapDrawable(activity.getResources(), bitmap));
                                }
                            }
                            localAlbumPreference.setPersistent(false);
                            localAlbumPreference.setOnPreferenceChangeListener(new cs3(localAlbumListFragment));
                            COUIPreferenceCategory cOUIPreferenceCategory5 = localAlbumListFragment.i;
                            if (cOUIPreferenceCategory5 != null) {
                                cOUIPreferenceCategory5.addPreference(localAlbumPreference);
                            }
                        }
                    } else if (i == 3) {
                        Object obj2 = message.obj;
                        if (obj2 instanceof a) {
                            aVar = (a) obj2;
                        }
                        if (aVar != null) {
                            aVar.d();
                        }
                    } else if (i != 4) {
                        kg8.e("LocalAlbumListFragment", "handleMessage, handler what nothing match", null);
                    } else {
                        int i5 = LocalAlbumListFragment.u;
                        if (r8j.e(activity, tr3.f10479a, "key_meta_dir_data_recovery_anchor", 0) <= 0) {
                            z = false;
                        }
                        if (z) {
                            String string = activity.getResources().getString(R$string.cloud_setting_auto_sync);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            str2 = activity.getResources().getString(R$string.cloudsync_sync_exception_hint, string);
                        } else {
                            str2 = activity.getResources().getString(R$string.cloudsync_sync_waiting_hint);
                        }
                        kg8.K("LocalAlbumListFragment", "showExceptionToast, hint=" + str2, null);
                        kim.h(str2);
                    }
                }
            }
        }

        public LocalAlbumListFragment() {
            e eVar = new e(this, Looper.getMainLooper());
            this.s = eVar;
            this.t = new d(this, eVar);
        }

        public final void O1(boolean z) {
            boolean z2;
            FragmentActivity activity;
            FragmentActivity activity2 = getActivity();
            boolean z3 = true;
            if (activity2 == null || !activity2.isFinishing()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (z) {
                    if (this.n == null && (activity = getActivity()) != null) {
                        Intrinsics.checkNotNull(activity);
                        mtb.a aVar = new mtb.a((Context) activity, false);
                        aVar.k(R$string.cloudsync_msg_loading);
                        aVar.e(false);
                        this.n = (mtb) aVar.a();
                        Unit unit = Unit.INSTANCE;
                    }
                    mtb mtb = this.n;
                    if (mtb != null) {
                        mtb.k();
                        return;
                    }
                    return;
                }
                mtb mtb2 = this.n;
                if (mtb2 == null || !mtb2.f()) {
                    z3 = false;
                }
                if (z3) {
                    mtb mtb3 = this.n;
                    if (mtb3 != null) {
                        mtb3.b();
                    }
                    this.n = null;
                }
            }
        }

        public final void P1(Context context, boolean z) {
            Preference preference;
            if (z) {
                for (qub qub : this.m) {
                    qub.b = true;
                    COUIPreferenceCategory cOUIPreferenceCategory = this.i;
                    if (!(cOUIPreferenceCategory == null || (preference = cOUIPreferenceCategory.getPreference(this.m.indexOf(qub))) == null)) {
                        Intrinsics.checkNotNull(preference);
                        ((LocalAlbumPreference) preference).setChecked(true);
                    }
                }
            }
            oll.a aVar = oll.b(context).b;
            aVar.removeMessages(102);
            Message obtainMessage = aVar.obtainMessage(102);
            obtainMessage.obj = Boolean.valueOf(z);
            aVar.sendMessage(obtainMessage);
        }

        public final void Q1(boolean z) {
            COUIMarkPreference cOUIMarkPreference = this.k;
            if (cOUIMarkPreference != null) {
                cOUIMarkPreference.setChecked(z);
            }
            COUIMarkPreference cOUIMarkPreference2 = this.k;
            if (cOUIMarkPreference2 != null) {
                cOUIMarkPreference2.setSelectable(!z);
            }
            COUIMarkPreference cOUIMarkPreference3 = this.l;
            if (cOUIMarkPreference3 != null) {
                cOUIMarkPreference3.setChecked(!z);
            }
            COUIMarkPreference cOUIMarkPreference4 = this.l;
            if (cOUIMarkPreference4 != null) {
                cOUIMarkPreference4.setSelectable(z);
            }
            COUIPagerHeaderPreference cOUIPagerHeaderPreference = this.h;
            if (cOUIPagerHeaderPreference != null) {
                cOUIPagerHeaderPreference.setVisible(z);
            }
            COUIPagerFooterPreference cOUIPagerFooterPreference = this.g;
            if (cOUIPagerFooterPreference != null) {
                cOUIPagerFooterPreference.setVisible(!z);
            }
            COUIPreferenceCategory cOUIPreferenceCategory = this.i;
            if (cOUIPreferenceCategory != null) {
                cOUIPreferenceCategory.setVisible(!z);
            }
        }

        public final void R1() {
            boolean z;
            View view = this.p;
            if (view != null) {
                int i = 0;
                if (view.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    view = null;
                }
                if (view != null) {
                    View view2 = (View) this.q.getValue();
                    if (view2 != null) {
                        i = view2.getHeight();
                    }
                    zln.p(view, 0, i, 0, 0, 13);
                }
            }
        }

        @Override // com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
        public final String getTitle() {
            String string = getString(R$string.cloudsync_sync_select_album);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(Bundle bundle, String str) {
            super.onCreatePreferences(bundle, str);
            addPreferencesFromResource(R$xml.local_album_list);
            this.g = (COUIPagerFooterPreference) findPreference("pref_key_head_summary");
            this.h = (COUIPagerHeaderPreference) findPreference("pref_key_sync_select_summary");
            this.i = (COUIPreferenceCategory) findPreference("pref_key_local_album_list");
            this.j = (COUIPreferenceCategory) findPreference("pref_key_select_sync_album");
            this.k = (COUIMarkPreference) findPreference("pref_key_sync_all_album");
            this.l = (COUIMarkPreference) findPreference("pref_key_custom_sync_album");
            this.o = oll.b(getContext());
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            tcd.c(context, "authorize_cloud_sync", this.t);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            super.onDestroy();
            this.s.removeCallbacksAndMessages(this);
            View view = (View) this.q.getValue();
            if (view != null) {
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.r.getValue());
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String[] strArr = tcd.f10289a;
            et4.b(context, this.t);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDetach() {
            super.onDetach();
            this.s.removeCallbacksAndMessages(this);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onPause() {
            super.onPause();
            O1(false);
        }

        @Override // androidx.fragment.app.Fragment
        public final void onResume() {
            super.onResume();
            au3.d().getClass();
            if (au3.i()) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
                ((BaseActivity) activity).S().h(new i(this));
            }
        }
    }

    /* compiled from: CloudSyncAlbumActivity.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void d();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new tgd(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(com.oplus.gallery.basebiz.R$layout.base_activity_common_fragment_layout);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(beginTransaction, "beginTransaction()");
        int i = R$id.settingContent;
        LocalAlbumListFragment localAlbumListFragment = new LocalAlbumListFragment();
        localAlbumListFragment.setArguments(getIntent().getExtras());
        Unit unit = Unit.INSTANCE;
        beginTransaction.replace(i, localAlbumListFragment);
        beginTransaction.commit();
    }
}
