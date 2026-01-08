package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.UnaryOperator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutOpHelper.kt */
/* loaded from: classes8.dex */
public final class v66 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Unit> {
    final /* synthetic */ AlbumViewData $newData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v66(AlbumViewData albumViewData) {
        super(1);
        this.$newData = albumViewData;
    }

    /* access modifiers changed from: private */
    public static final AlbumViewData invoke$lambda$0(AlbumViewData albumViewData, AlbumViewData albumViewData2) {
        Intrinsics.checkNotNullParameter(albumViewData, "$newData");
        if (albumViewData2.getAlbumId() == albumViewData.getAlbumId()) {
            return albumViewData;
        }
        return albumViewData2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        invoke(copyOnWriteArrayList);
        return Unit.INSTANCE;
    }

    public final void invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "list");
        copyOnWriteArrayList.replaceAll(new UnaryOperator() { // from class: com.oplus.aiunit.vision.u66
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return v66.invoke$lambda$0(AlbumViewData.this, (AlbumViewData) obj);
            }
        });
    }
}
