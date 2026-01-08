package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.List;

/* compiled from: EditorMusicUIController.java */
/* loaded from: classes11.dex */
public final class sm6 implements pae<MusicItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vm6 f9989a;

    public sm6(vm6 vm6) {
        this.f9989a = vm6;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final void b(int i, MusicItem musicItem) {
        kg8.o("EditorMusicUIController", "onIconDownloadError,errCode:" + i + " , item = " + musicItem, null);
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void e(int i) {
        bm9.a("onLoadingError,errCode:", i, "EditorMusicUIController", null);
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, List<MusicItem> list) {
        hx2.b("updateNetworkSourceLists, loading finish, code = ", i, "EditorMusicUIController");
        this.f9989a.D(list);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final void o(MusicItem musicItem) {
        kg8.o("EditorMusicUIController", "onIconDownloadFinish, item = " + musicItem, null);
    }
}
