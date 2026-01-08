package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionShortcutAlbumSetViewModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0016XD¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00068\u0016X\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionShortcutAlbumSetViewModel;", "Lcom/oplus/gallery/albumsetpage/shortcutalbum/ShortcutAlbumSetViewModel;", "Landroid/os/Bundle;", "argument", "Lcom/oplus/aiunit/vision/vi0;", "onCreateModel", "", "getTag", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.RUBY_CONTAINER, "getContainer", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class SelectionShortcutAlbumSetViewModel extends ShortcutAlbumSetViewModel {
    public static final a Companion = new a();
    private static final String TAG = "SelectionShortcutAlbumSetViewModel";
    private final String container;
    private final String id = "selectionShortcutAlbumSet";

    /* compiled from: SelectionShortcutAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionShortcutAlbumSetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel, com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    @Override // com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.AlbumSetAllViewModel
    public vi0 onCreateModel(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        com.oplus.gallery.framework.abilities.data.model.a d = y45.d(bundle, "/Local/Shortcut/selection");
        if (d instanceof vi0) {
            return (vi0) d;
        }
        return null;
    }
}
