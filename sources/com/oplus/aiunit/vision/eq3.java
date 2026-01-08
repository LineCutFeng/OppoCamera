package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.searchpage.SearchActivity;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class eq3 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3799a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;

    public /* synthetic */ eq3(Context context, String str, int i) {
        this.f3799a = i;
        this.c = context;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Intent intent;
        int i = this.f3799a;
        Context context = this.c;
        switch (i) {
            case 0:
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                kg8.f("CloudReceiverHelper", null, new fq3(SyncStateInfoCreator.e(context, 1, false), 0));
                dq3.a();
                return null;
            default:
                SearchActivity searchActivity = (SearchActivity) context;
                CoroutineScope coroutineScope2 = (CoroutineScope) obj;
                Continuation continuation2 = (Continuation) obj2;
                String str = this.b;
                searchActivity.k0 = str;
                try {
                    Context context2 = zt4.f13129a;
                    Uri uri = kh0.f6308a;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (kh0.d(context2)) {
                        intent = kh0.c(context2);
                    } else {
                        intent = null;
                    }
                    if (intent == null) {
                        searchActivity.runOnUiThread(new gf3(1, searchActivity, str));
                    } else {
                        searchActivity.m0.launch(intent);
                    }
                } catch (Exception e) {
                    kg8.l("SearchActivity", 3, "goToAlbumPageWithPwd error:", e);
                }
                return null;
        }
    }
}
