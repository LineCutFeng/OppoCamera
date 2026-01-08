package com.oplus.aiunit.vision;

import com.oplus.gallery.searchpage.SearchResultFragment;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ohb implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8054a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ohb(Object obj, int i) {
        this.f8054a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f8054a;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                Continuation continuation = (Continuation) obj2;
                if (CoroutineScopeKt.isActive((CoroutineScope) obj)) {
                    nl3.a();
                    kg8.F("LabelCloudHelper", "disable cloud label scan result");
                }
                return null;
            case 1:
                ((Function2) obj3).invoke((CoroutineScope) obj, (Continuation) obj2);
                return null;
            case 2:
                SearchResultFragment searchResultFragment = (SearchResultFragment) obj3;
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                int i2 = SearchResultFragment.E0;
                Boolean valueOf = Boolean.valueOf(kh0.d(searchResultFragment.getContext()));
                if (searchResultFragment.z0 == valueOf.booleanValue()) {
                    kg8.b("SearchResultFragment", 3, "onResume no need refresh adapter");
                } else {
                    searchResultFragment.z0 = valueOf.booleanValue();
                    searchResultFragment.getActivity().runOnUiThread(new am2(searchResultFragment, 10));
                }
                return null;
            default:
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation3 = (Continuation) obj2;
                ch6 ch6 = ((EditorActivity) obj3).A;
                ch6.a0(2, ch6.B());
                return null;
        }
    }
}
