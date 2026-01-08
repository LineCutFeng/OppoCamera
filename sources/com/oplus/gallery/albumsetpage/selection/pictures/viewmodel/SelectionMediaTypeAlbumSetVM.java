package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import android.app.Application;
import android.os.Bundle;
import com.oplus.aiunit.vision.ekl;
import com.oplus.aiunit.vision.vi0;
import com.oplus.aiunit.vision.y45;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionMediaTypeAlbumSetVM.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0015B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016R\u001a\u0010\n\u001a\u00020\u00078\u0016XD¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u00078\u0016XD¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/viewmodel/SelectionMediaTypeAlbumSetVM;", "Lcom/oplus/gallery/albumsetpage/allalbum/viewmodel/BaseFooterAlbumSetViewModel;", "Lcom/oplus/aiunit/vision/vi0;", "Lcom/oplus/aiunit/vision/yca;", "Landroid/os/Bundle;", "arguments", "onCreateModel", "", "getReloadTaskName", "getTag", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", TtmlNode.RUBY_CONTAINER, "getContainer", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionMediaTypeAlbumSetVM extends BaseFooterAlbumSetViewModel<vi0> {
    public static final a Companion = new a();
    private static final String TAG = "SelectionMediaTypeAlbumSetVM";
    private static final String TASK_NAME = "SelectionMediaTypeReloadTask";
    private final String id = "selectionMediaTypeAlbumSet";
    private final String container = "selectionMediaTypeAlbumSet";

    /* compiled from: SelectionMediaTypeAlbumSetVM.kt */
    /* loaded from: classes8.dex */
    public static final class a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionMediaTypeAlbumSetVM(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getContainer() {
        return this.container;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.aiunit.vision.yca
    public String getId() {
        return this.id;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public String getReloadTaskName() {
        return TASK_NAME;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public String getTag() {
        return TAG;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.viewmodel.BaseFooterAlbumSetViewModel
    public vi0 onCreateModel(Bundle bundle) {
        com.oplus.gallery.framework.abilities.data.model.a d = y45.d(ekl.a(bundle), "/Local/mediaGroup/selection");
        Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.AlbumSetModel");
        return (vi0) d;
    }
}
