package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.d36;
import com.oplus.gallery.albumsetpage.R$string;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutTitleViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class t76 extends Lambda implements Function1<Boolean, String> {
    final /* synthetic */ AlbumViewData $viewData;
    final /* synthetic */ u76 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t76(u76 u76, AlbumViewData albumViewData) {
        super(1);
        this.this$0 = u76;
        this.$viewData = albumViewData;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Boolean bool) {
        return invoke(bool.booleanValue());
    }

    public final String invoke(boolean z) {
        u76 u76 = this.this$0;
        int i = u76.j;
        Context context = u76.f4837a;
        EditGroupType editGroupType = x76.f(EditGroupType.Shortcut, this.$viewData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editGroupType, "type");
        int i2 = d36.a.f3101a[editGroupType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                return null;
            }
            if (z) {
                return context.getString(R$string.expand_media_type);
            }
            return context.getString(R$string.fold_media_type);
        } else if (z) {
            return context.getString(R$string.expand_my_album_set);
        } else {
            return context.getString(R$string.fold_my_album_set);
        }
    }
}
