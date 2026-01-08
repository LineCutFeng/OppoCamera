package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.uzl;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.List;

/* compiled from: ThemeAutoDownloadHelper.java */
/* loaded from: classes11.dex */
public final class szl implements pae<MusicItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f10157a;
    public final /* synthetic */ uzl.a b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public szl(Context context, uzl.a aVar) {
        this.f10157a = context;
        this.b = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final /* bridge */ /* synthetic */ void b(int i, MusicItem musicItem) {
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, List<MusicItem> list) {
        if (i == 1 || i == 2) {
            uzl.l = b.v().A(new tzl(this.f10157a, this.b), false, true);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final /* bridge */ /* synthetic */ void o(MusicItem musicItem) {
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void e(int i) {
    }
}
