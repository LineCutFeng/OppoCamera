package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class r66 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
    final /* synthetic */ AlbumViewData $viewData;

    /* compiled from: EditShortcutOpHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<AlbumViewData, Boolean> {
        final /* synthetic */ AlbumViewData $viewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumViewData albumViewData) {
            super(1);
            this.$viewData = albumViewData;
        }

        public final Boolean invoke(AlbumViewData albumViewData) {
            return Boolean.valueOf(albumViewData.getAlbumId() == this.$viewData.getAlbumId());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r66(AlbumViewData albumViewData) {
        super(1);
        this.$viewData = albumViewData;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "it");
        return Boolean.valueOf(copyOnWriteArrayList.removeIf(new dv8(new a(this.$viewData), 1)));
    }
}
