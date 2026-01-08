package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.basebiz.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumBottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class dfd extends Lambda implements Function0<Unit> {
    final /* synthetic */ gfd this$0;

    /* compiled from: MyAlbumBottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ gfd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gfd gfd) {
            super(0);
            this.this$0 = gfd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onActionCompletedCallback actionType is " + this.this$0.e;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(gfd gfd) {
        super(0);
        this.this$0 = gfd;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        gfd gfd = this.this$0;
        int i = gfd.e;
        String str = null;
        if (i == 1) {
            Resources resources = gfd.c.getResources();
            if (resources != null) {
                str = resources.getString(R$string.already_add_to_short_cut_album_set);
            }
            kim.h(str);
        } else if (i == 2) {
            Resources resources2 = gfd.c.getResources();
            if (resources2 != null) {
                str = resources2.getString(R$string.already_remove_from_short_cut_album_set);
            }
            kim.h(str);
        } else if (i == 3) {
            Resources resources3 = gfd.c.getResources();
            if (resources3 != null) {
                str = resources3.getString(R$string.base_album_hide_on_album_home_page_success);
            }
            kim.h(str);
        } else if (i != 4) {
            kg8.H("MyAlbumBottomMenuHelper", 3, new a(gfd));
        } else {
            Resources resources4 = gfd.c.getResources();
            if (resources4 != null) {
                str = resources4.getString(R$string.base_album_hide_on_album_home_page_cancel);
            }
            kim.h(str);
        }
    }
}
