package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.albumsetpage.cardcase.ui.CardCaseAlbumFragment;
import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class h53 implements FragmentResultListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CardCaseAlbumFragment f4921a;
    public final /* synthetic */ List b;

    public /* synthetic */ h53(CardCaseAlbumFragment cardCaseAlbumFragment, List list) {
        this.f4921a = cardCaseAlbumFragment;
        this.b = list;
    }

    @Override // androidx.fragment.app.FragmentResultListener
    public final void onFragmentResult(String str, Bundle bundle) {
        MutableLiveData mutableLiveData;
        g8d g8d;
        CardCaseAlbumViewModel cardCaseAlbumViewModel;
        y53 y53;
        int i = CardCaseAlbumFragment.h2;
        CardCaseAlbumFragment cardCaseAlbumFragment = this.f4921a;
        Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "this$0");
        List list = this.b;
        Intrinsics.checkNotNullParameter(list, "$movablePaths");
        Intrinsics.checkNotNullParameter(str, "requestKey");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        cardCaseAlbumFragment.getClass();
        if (bundle != null) {
            String[] stringArray = bundle.getStringArray("result_data_list");
            boolean z = false;
            if (stringArray == null) {
                stringArray = new String[0];
            }
            ArrayList arrayList = new ArrayList(stringArray.length);
            for (String str2 : stringArray) {
                arrayList.add(fue.b(str2));
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList2.contains((fue) obj)) {
                    arrayList3.add(obj);
                }
            }
            if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) == -1) {
                int size = arrayList2.size();
                int size2 = arrayList3.size();
                Intrinsics.checkNotNullParameter("1", "operation");
                o63.a("2006002022", new n63(size, size2, "1"));
                if ((!arrayList2.isEmpty()) && (y53 = cardCaseAlbumFragment.V1) != null) {
                    cardCaseAlbumFragment.E4().getClass();
                    Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "fragment");
                    Intrinsics.checkNotNullParameter(y53, "movableCountSet");
                    Intrinsics.checkNotNullParameter(arrayList2, "paths");
                    l9d l9d = new l9d();
                    Intrinsics.checkNotNullParameter(cardCaseAlbumFragment, "fragment");
                    l9d.d = new WeakReference<>(cardCaseAlbumFragment);
                    Intrinsics.checkNotNullParameter(y53, "movableCountSet");
                    l9d.e = y53;
                    Intrinsics.checkNotNullParameter(arrayList2, "paths");
                    l9d.f = arrayList2;
                    jxc.f(33, l9d.a(), null, 12);
                }
                if ((!arrayList3.isEmpty()) && (cardCaseAlbumViewModel = cardCaseAlbumFragment.b2) != null) {
                    Intrinsics.checkNotNullParameter(arrayList3, "unselectedPaths");
                    Job unused = BuildersKt__Builders_commonKt.launch$default(cardCaseAlbumViewModel, Dispatchers.getIO(), null, new l53(arrayList3, null), 2, null);
                }
                CardCaseAlbumViewModel cardCaseAlbumViewModel2 = cardCaseAlbumFragment.b2;
                if (cardCaseAlbumViewModel2 != null) {
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(cardCaseAlbumViewModel2, Dispatchers.getIO(), null, new o53(false, null), 2, null);
                }
            } else {
                int size3 = arrayList2.size();
                int size4 = arrayList3.size();
                Intrinsics.checkNotNullParameter("0", "operation");
                o63.a("2006002022", new n63(size3, size4, "0"));
                CardCaseAlbumViewModel cardCaseAlbumViewModel3 = cardCaseAlbumFragment.b2;
                if (!(cardCaseAlbumViewModel3 == null || (mutableLiveData = cardCaseAlbumViewModel3.w) == null || (g8d = (g8d) mutableLiveData.getValue()) == null)) {
                    z = g8d.a();
                }
                cardCaseAlbumFragment.S1 = z;
                cardCaseAlbumFragment.l5();
            }
        }
        CardCaseAlbumViewModel cardCaseAlbumViewModel4 = cardCaseAlbumFragment.b2;
        if (cardCaseAlbumViewModel4 != null) {
            cardCaseAlbumViewModel4.u = null;
        }
    }
}
