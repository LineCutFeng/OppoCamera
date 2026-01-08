package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyAlbumBottomMenuHelper.kt */
@SourceDebugExtension({"SMAP\nMyAlbumBottomMenuHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyAlbumBottomMenuHelper.kt\ncom/oplus/gallery/albumsetpage/myalbum/MyAlbumBottomMenuHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n1#2:373\n2624#3,3:374\n1855#3,2:377\n*S KotlinDebug\n*F\n+ 1 MyAlbumBottomMenuHelper.kt\ncom/oplus/gallery/albumsetpage/myalbum/MyAlbumBottomMenuHelper\n*L\n200#1:374,3\n287#1:377,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gfd {

    /* renamed from: a  reason: collision with root package name */
    public final MyAlbumSetViewModel f4563a;
    public final BottomMenuHelper b;
    public final Context c;
    public final Lifecycle d;
    public int e;
    public COUIPopupListWindow f;

    public gfd(MyAlbumSetViewModel myAlbumSetViewModel, BottomMenuHelper bottomMenuHelper, Context context, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(context, "myAlbumFragmentContext");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.f4563a = myAlbumSetViewModel;
        this.b = bottomMenuHelper;
        this.c = context;
        this.d = lifecycle;
    }

    public static final void a(gfd gfd, int i) {
        gfd.getClass();
        if (i == 2) {
            fw4.b(y41.f12395a, new dfd(gfd));
        }
    }

    public static Pair c(Set set) {
        shc shc;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = set.iterator();
        boolean z = true;
        while (it.hasNext()) {
            MediaObject f = ((fue) it.next()).f();
            if (f instanceof shc) {
                shc = (shc) f;
            } else {
                shc = null;
            }
            if (shc != null) {
                int i0 = shc.i0();
                if (yg0.a(i0)) {
                    arrayList2.add(Integer.valueOf(i0));
                } else {
                    arrayList.add(Integer.valueOf(i0));
                    z = false;
                }
            }
        }
        Boolean valueOf = Boolean.valueOf(z);
        if (z) {
            arrayList = arrayList2;
        }
        return new Pair(valueOf, arrayList);
    }

    public final PopupListItem b(String str, boolean z, boolean z2) {
        int i;
        PopupListItem build = new PopupListItem.Builder().reset().setTitle(str).setIsEnable(z2).setSubMenuItemList(null).setIsChecked(z).build();
        if (build.isEnable()) {
            if (z) {
                i = R$color.shortcut_album_menu_text_selected_color;
            } else {
                i = R$color.shortcut_album_menu_text_default_color;
            }
            build.setTitleColorList(ColorStateList.valueOf(this.c.getColor(i)));
        }
        Intrinsics.checkNotNull(build);
        return build;
    }
}
