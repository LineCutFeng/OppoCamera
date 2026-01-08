package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import com.oplus.aiunit.vision.ptk;
import com.oplus.gallery.albumsetpage.allalbum.ui.OtherAlbumSetFragment;
import com.oplus.gallery.basebiz.helper.NetworkFloatingViewHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class yke implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12588a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yke(int i, Object obj, Object obj2) {
        this.f12588a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f12588a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                OtherAlbumSetFragment otherAlbumSetFragment = (OtherAlbumSetFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = OtherAlbumSetFragment.J0;
                Intrinsics.checkNotNullParameter(otherAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                bc3.a();
                otherAlbumSetFragment.onOptionsItemSelected(menuItem);
                return;
            case 1:
                NetworkFloatingViewHelper.TipsType tipsType = (NetworkFloatingViewHelper.TipsType) obj2;
                Function1 function1 = (Function1) obj;
                Intrinsics.checkNotNullParameter(tipsType, "$type");
                int i3 = NetworkFloatingViewHelper.a.f13453a[tipsType.ordinal()];
                if (i3 == 1) {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    r8j.h(context, null, "need_show_timeline_network_tip", false);
                    NetworkFloatingViewHelper.f13452a = Boolean.FALSE;
                } else if (i3 == 2) {
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    r8j.h(context2, null, "need_show_peralbum_network_tip", false);
                } else if (i3 == 3) {
                    Context context3 = zt4.f13129a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    r8j.h(context3, null, "need_show_memalbum_network_tip", false);
                } else if (i3 == 4) {
                    Context context4 = zt4.f13129a;
                    if (context4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context4 = null;
                    }
                    r8j.h(context4, null, "need_show_labalbum_network_tip", false);
                } else if (i3 == 5) {
                    Context context5 = zt4.f13129a;
                    if (context5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context5 = null;
                    }
                    r8j.h(context5, null, "need_show_localbum_network_tip", false);
                }
                if (function1 != null) {
                    function1.invoke(NetworkFloatingViewHelper.ClickType.CLICKED_CLOSE_IMG);
                    return;
                }
                return;
            default:
                Function1 function12 = (Function1) obj2;
                ptk.b bVar = (ptk.b) obj;
                Intrinsics.checkNotNullParameter(function12, "$onClickListener");
                Intrinsics.checkNotNullParameter(bVar, "this$0");
                function12.invoke(Integer.valueOf(bVar.b));
                return;
        }
    }
}
