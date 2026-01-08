package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.uzl;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.List;

/* compiled from: ThemeAutoDownloadHelper.java */
/* loaded from: classes11.dex */
public final class tzl implements pae<ThemeItem> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f10595a;
    public final /* synthetic */ uzl.a b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public tzl(Context context, uzl.a aVar) {
        this.f10595a = context;
        this.b = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final void b(int i, ThemeItem themeItem) {
        kg8.e("ThemeAutoDownloadHelper", "onIconDownloadError errCode = " + i + "item = " + themeItem, null);
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void e(int i) {
        sum.a("onLoadingError errCode = ", i, "ThemeAutoDownloadHelper", null);
    }

    @Override // com.oplus.aiunit.vision.pae
    public final void j(int i, List<ThemeItem> list) {
        sum.a("ThemeList ready code = ", i, "ThemeAutoDownloadHelper", null);
        synchronized (uzl.class) {
            uzl uzl = uzl.k;
            if (uzl != null) {
                uzl.b();
            }
            uzl uzl2 = new uzl(this.f10595a, this.b);
            uzl.k = uzl2;
            uzl2.start();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.pae
    public final void o(ThemeItem themeItem) {
        kg8.e("ThemeAutoDownloadHelper", "onIconDownloadFinish item = " + themeItem, null);
    }
}
