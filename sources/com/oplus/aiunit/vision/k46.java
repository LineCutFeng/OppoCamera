package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.bean.EditTitleAlbumViewData;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class k46 extends Lambda implements Function1<CopyOnWriteArrayList<AlbumViewData>, Boolean> {
    public static final k46 INSTANCE = new k46();

    /* compiled from: EditShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<AlbumViewData, Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Boolean invoke(AlbumViewData albumViewData) {
            return Boolean.valueOf(!(albumViewData instanceof EditTitleAlbumViewData));
        }
    }

    public k46() {
        super(1);
    }

    public final Boolean invoke(CopyOnWriteArrayList<AlbumViewData> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "list");
        return Boolean.valueOf(CollectionsKt.removeAll((List) copyOnWriteArrayList, (Function1) a.INSTANCE));
    }
}
