package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.poplist.COUIPopupListWindow;
import com.coui.appcompat.poplist.PopupListItem;
import com.oplus.gallery.basebiz.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NewCreateAlbumMenu.kt */
@SourceDebugExtension({"SMAP\nNewCreateAlbumMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewCreateAlbumMenu.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/NewCreateAlbumMenu\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1855#2,2:111\n*S KotlinDebug\n*F\n+ 1 NewCreateAlbumMenu.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/NewCreateAlbumMenu\n*L\n60#1:111,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ejd {

    /* renamed from: a  reason: collision with root package name */
    public final Activity f3710a;
    public COUIPopupListWindow b;
    public final ArrayList c = new ArrayList();
    public Function1<? super Boolean, Unit> d;
    public Function1<? super Integer, Unit> e;

    public ejd(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "activity");
        this.f3710a = fragmentActivity;
        ArrayList arrayListOf = CollectionsKt.arrayListOf(Integer.valueOf(R$string.base_add_album_item_shared), Integer.valueOf(R$string.base_create_local_album));
        PopupListItem.Builder builder = new PopupListItem.Builder();
        Iterator it = arrayListOf.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Activity activity = this.f3710a;
            ArrayList arrayList = this.c;
            if (hasNext) {
                builder.setTitle(activity.getString(((Number) it.next()).intValue()));
                builder.setGroupId(0);
                PopupListItem build = builder.build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                arrayList.add(build);
            } else {
                COUIPopupListWindow cOUIPopupListWindow = new COUIPopupListWindow(activity);
                cOUIPopupListWindow.setItemList(arrayList);
                cOUIPopupListWindow.setDismissTouchOutside(true);
                cOUIPopupListWindow.setUseBackgroundBlur(true);
                this.b = cOUIPopupListWindow;
                cOUIPopupListWindow.setOnItemClickListener(new AdapterView.OnItemClickListener(cOUIPopupListWindow) { // from class: com.oplus.aiunit.vision.cjd
                    public final /* synthetic */ COUIPopupListWindow b;

                    {
                        this.b = r2;
                    }

                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                        ejd ejd = ejd.this;
                        Intrinsics.checkNotNullParameter(ejd, "this$0");
                        COUIPopupListWindow cOUIPopupListWindow2 = this.b;
                        Intrinsics.checkNotNullParameter(cOUIPopupListWindow2, "$this_apply");
                        Function1<? super Integer, Unit> function1 = ejd.e;
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(i));
                        }
                        cOUIPopupListWindow2.dismiss();
                    }
                });
                cOUIPopupListWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.oplus.aiunit.vision.djd
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        ejd ejd = ejd.this;
                        Intrinsics.checkNotNullParameter(ejd, "this$0");
                        Function1<? super Boolean, Unit> function1 = ejd.d;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }
                });
                return;
            }
        }
    }
}
