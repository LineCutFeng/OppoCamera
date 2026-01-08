package com.oplus.gallery.sharedalbumpage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.bik;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l05;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.mck;
import com.oplus.aiunit.vision.mfk;
import com.oplus.aiunit.vision.n3k;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.rg0;
import com.oplus.aiunit.vision.sck;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.u7n;
import com.oplus.aiunit.vision.uaa;
import com.oplus.aiunit.vision.ut1;
import com.oplus.aiunit.vision.v6j;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.xek;
import com.oplus.aiunit.vision.yck;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.api.ISharedAlbumPageDM;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.framework.abilities.authorizing.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumPageDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/SharedAlbumPageDM;", "Lcom/oplus/gallery/business_lib/api/ISharedAlbumPageDM;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumPageDM implements ISharedAlbumPageDM {

    /* compiled from: SharedAlbumPageDM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ SharedAlbumPageDM this$0;

        /* compiled from: SharedAlbumPageDM.kt */
        /* renamed from: com.oplus.gallery.sharedalbumpage.SharedAlbumPageDM$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0996a extends Lambda implements Function1<SharedAlbumResponse, Unit> {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ SharedAlbumPageDM this$0;

            /* compiled from: SharedAlbumPageDM.kt */
            /* renamed from: com.oplus.gallery.sharedalbumpage.SharedAlbumPageDM$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0997a extends Lambda implements Function1<ArrayList<String>, Unit> {
                final /* synthetic */ Activity $activity;
                final /* synthetic */ SharedAlbumResponse $it;
                final /* synthetic */ SharedAlbumPageDM this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0997a(SharedAlbumPageDM sharedAlbumPageDM, Activity activity, SharedAlbumResponse sharedAlbumResponse) {
                    super(1);
                    this.this$0 = sharedAlbumPageDM;
                    this.$activity = activity;
                    this.$it = sharedAlbumResponse;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ArrayList<String> arrayList) {
                    invoke(arrayList);
                    return Unit.INSTANCE;
                }

                public final void invoke(ArrayList<String> arrayList) {
                    FragmentManager supportFragmentManager;
                    Intrinsics.checkNotNullParameter(arrayList, "list");
                    SharedAlbumPageDM sharedAlbumPageDM = this.this$0;
                    Activity activity = this.$activity;
                    SharedAlbumResponse sharedAlbumResponse = this.$it;
                    sharedAlbumPageDM.getClass();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null && (supportFragmentManager = baseActivity.getSupportFragmentManager()) != null) {
                        pkh pkh = new pkh("router://shared_album/main_fragment");
                        int i = R$id.base_fragment_container;
                        int[] iArr = BaseFragment.B;
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("bundle_current_album", sharedAlbumResponse);
                        if (!arrayList.isEmpty()) {
                            bundle.putStringArrayList("bundle_shared_album_selected_path", arrayList);
                        }
                        i58.e(supportFragmentManager, 1, i, pkh, null, null, bundle, (uaa) activity, true, iArr, 0, 536);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0996a(Activity activity, SharedAlbumPageDM sharedAlbumPageDM) {
                super(1);
                this.$activity = activity;
                this.this$0 = sharedAlbumPageDM;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharedAlbumResponse sharedAlbumResponse) {
                invoke(sharedAlbumResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(SharedAlbumResponse sharedAlbumResponse) {
                Intrinsics.checkNotNullParameter(sharedAlbumResponse, "it");
                Activity activity = this.$activity;
                yck.d(activity, 0, new C0997a(this.this$0, activity, sharedAlbumResponse));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, SharedAlbumPageDM sharedAlbumPageDM) {
            super(0);
            this.$activity = activity;
            this.this$0 = sharedAlbumPageDM;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Activity activity = this.$activity;
            sck.a(activity, null, "albums_tab", new C0996a(activity, this.this$0));
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void a(Activity activity) {
        Class<?> cls;
        FragmentManager supportFragmentManager;
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        BaseActivity baseActivity2 = null;
        kg8.e("SharedAlbumPageDM", "jumpToSharedMomentsPage call", null);
        v6j b = u6j.f10683a.b(new pkh("router://main/my_album_set_tab_fragment"));
        if (b != null) {
            cls = b.a();
        } else {
            cls = null;
        }
        if (cls != null) {
            if (activity instanceof BaseActivity) {
                baseActivity = (BaseActivity) activity;
            } else {
                baseActivity = null;
            }
            if (baseActivity != null) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                baseActivity.u(1, name);
            }
        }
        if (activity instanceof BaseActivity) {
            baseActivity2 = (BaseActivity) activity;
        }
        if (baseActivity2 != null && (supportFragmentManager = baseActivity2.getSupportFragmentManager()) != null) {
            pkh pkh = new pkh("router://main/my_album_set_tab_fragment");
            int i = R$id.base_fragment_container;
            int[] iArr = BaseFragment.B;
            Bundle bundle = new Bundle();
            bundle.putBoolean("show_dynamic_panel", true);
            bundle.putInt("selected_tab_index", 1);
            i58.e(supportFragmentManager, null, i, pkh, null, null, bundle, (uaa) activity, true, iArr, 0, 537);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void b() {
        xek xek = xek.f12082a;
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a aVar = new a(activity, this);
        Intrinsics.checkNotNullParameter(activity, "context");
        if (!vid.d()) {
            er4.a aVar2 = new er4.a(activity);
            int i = R$string.authorizing_option_allow;
            n3k n3k = new n3k(aVar, 1);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar2.f8573a;
            cOUIAlertDialogBuilder.setPositiveButton(i, (DialogInterface.OnClickListener) n3k);
            cOUIAlertDialogBuilder.setNegativeButton(R$string.authorizing_option_refuse, (DialogInterface.OnClickListener) new mck());
            cOUIAlertDialogBuilder.setMessage(R$string.authorizing_request_network_share_album);
            aVar2.i(R$string.authorizing_request_network_title);
            aVar2.e(false);
            aVar2.a().k();
            return;
        }
        aVar.invoke();
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void d(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "ids");
        kg8.e("SharedAlbumPageDM", "retryToUploadSharedMedia call", null);
        Intrinsics.checkNotNullParameter(list, "ids");
        String sb = ut1.c(list.size(), "_id").toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        ContentValues contentValues = new ContentValues();
        contentValues.put("file_check", (Integer) 0);
        contentValues.put("retry_count", (Integer) 0);
        ut1.f(0, 29, contentValues, sb, (String[]) list.toArray(new String[0]));
        mfk.d.getValue().g();
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final SharedAlbumResponse e(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "id");
        kg8.e("SharedAlbumPageDM", "getShareAlbumEntityList call", null);
        Intrinsics.checkNotNullParameter(str, "id");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 28;
        aVar.g = gc7.a("_id = '", str, '\'');
        aVar.m = new l05();
        List list = (List) qci.a(aVar);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return (SharedAlbumResponse) list.get(0);
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void f(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        kg8.e("SharedAlbumPageDM", "jumpToChooseSharedAlbumPage call", null);
        bundle.putBoolean("bundle_is_choose", true);
        new a7l.a((Object) activity, bundle, new pkh("router://shared_album/main_activity"), (Integer) null, (Bundle) null, false, false, true, (Function1<? super Intent, Unit>) null).a();
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final List g(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        kg8.e("SharedAlbumPageDM", "getShareAlbumEntityList call", null);
        return bik.i(arrayList);
    }

    @Override // com.oplus.gallery.business_lib.api.ISharedAlbumPageDM
    public final void h(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        kg8.e("SharedAlbumPageDM", "deleteSharedlocalData call", null);
        Intrinsics.checkNotNullParameter(arrayList, "ids");
        String sb = ut1.c(arrayList.size(), "_id").toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_delete", Boolean.TRUE);
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 29;
        aVar.e.put("no-notify", "1");
        aVar.f = new rg0(contentValues, 1);
        aVar.g = sb;
        aVar.h = (String[]) arrayList.toArray(new String[0]);
        new h6n(aVar).a();
        ld5.a aVar2 = new ld5.a();
        aVar2.f6623a = 0;
        aVar2.b = 29;
        aVar2.e.put("no-notify", "1");
        aVar2.f = "global_id IS NULL AND is_delete = 1 ";
        new ld5(aVar2).a();
        u7n.b(null, 29, 0);
        mfk.d.getValue().g();
    }
}
