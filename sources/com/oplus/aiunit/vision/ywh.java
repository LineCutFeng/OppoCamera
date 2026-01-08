package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.settingpage.PrivacyInfoCollectDetailActivity;
import com.oplus.gallery.settingpage.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class ywh implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ COUIPopupListWindow f12751a;
    public final /* synthetic */ PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment b;
    public final /* synthetic */ Ref.ObjectRef c;
    public final /* synthetic */ COUIPreferenceCategory d;
    public final /* synthetic */ String e;

    public /* synthetic */ ywh(COUIPopupListWindow cOUIPopupListWindow, PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment, Ref.ObjectRef objectRef, COUIPreferenceCategory cOUIPreferenceCategory, String str) {
        this.f12751a = cOUIPopupListWindow;
        this.b = collectPersonInfoDetailFragment;
        this.c = objectRef;
        this.d = cOUIPreferenceCategory;
        this.e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        String str3;
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        int i = PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment.j;
        COUIPopupListWindow cOUIPopupListWindow = this.f12751a;
        Intrinsics.checkNotNullParameter(cOUIPopupListWindow, "$menuView");
        PrivacyInfoCollectDetailActivity.CollectPersonInfoDetailFragment collectPersonInfoDetailFragment = this.b;
        Intrinsics.checkNotNullParameter(collectPersonInfoDetailFragment, "this$0");
        Ref.ObjectRef objectRef = this.c;
        Intrinsics.checkNotNullParameter(objectRef, "$textInRight");
        Intrinsics.checkNotNull(view);
        String str4 = (String) objectRef.element;
        String[] strArr = new String[4];
        Context context = collectPersonInfoDetailFragment.getContext();
        String str5 = null;
        if (context == null || (resources4 = context.getResources()) == null) {
            str = null;
        } else {
            str = resources4.getString(R$string.link_personal_last_7_days);
        }
        strArr[0] = str;
        Context context2 = collectPersonInfoDetailFragment.getContext();
        if (context2 == null || (resources3 = context2.getResources()) == null) {
            str2 = null;
        } else {
            str2 = resources3.getString(R$string.clear_wechat_last_month);
        }
        strArr[1] = str2;
        Context context3 = collectPersonInfoDetailFragment.getContext();
        if (context3 == null || (resources2 = context3.getResources()) == null) {
            str3 = null;
        } else {
            str3 = resources2.getString(R$string.clear_wechat_last_three_month);
        }
        strArr[2] = str3;
        Context context4 = collectPersonInfoDetailFragment.getContext();
        if (!(context4 == null || (resources = context4.getResources()) == null)) {
            str5 = resources.getString(R$string.clear_wechat_last_year);
        }
        strArr[3] = str5;
        List<String> listOf = CollectionsKt.listOf((Object[]) strArr);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listOf, 10));
        for (String str6 : listOf) {
            arrayList.add(new PopupListItem(null, str6, true, Intrinsics.areEqual(str6, str4), true));
        }
        mjh.a(cOUIPopupListWindow, view, arrayList, new n(objectRef, this.d, collectPersonInfoDetailFragment, this.e));
    }
}
