package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class s66 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
    final /* synthetic */ AlbumViewData $data;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s66(AlbumViewData albumViewData) {
        super(1);
        this.$data = albumViewData;
    }

    public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "it");
        return Boolean.valueOf(copyOnWriteArrayList.remove(this.$data));
    }
}
