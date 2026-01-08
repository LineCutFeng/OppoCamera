package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import android.view.View;
import com.coui.appcompat.log.COUILog;
import com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class uxh implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11016a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uxh(int i, Object obj, Object obj2) {
        this.f11016a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f11016a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                String str = (String) obj2;
                wxh wxh = (wxh) obj;
                Intrinsics.checkNotNullParameter(str, "$link");
                Intrinsics.checkNotNullParameter(wxh, "this$0");
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                try {
                    wxh.f11899a.getContext().startActivity(intent);
                    return;
                } catch (ActivityNotFoundException e) {
                    COUILog.e("PrivacyPolicySpanBuilder", e.getMessage());
                    return;
                }
            default:
                BaseAlbumFragment baseAlbumFragment = (BaseAlbumFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = BaseAlbumFragment.R1;
                Intrinsics.checkNotNullParameter(baseAlbumFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                bc3.a();
                baseAlbumFragment.onOptionsItemSelected(menuItem);
                return;
        }
    }
}
