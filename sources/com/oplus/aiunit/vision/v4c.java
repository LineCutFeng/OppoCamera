package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;

/* compiled from: MainTabAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class v4c extends z4c {
    public final String r;
    public final MainTabAlbumSetViewModel s;
    public final String t;

    public v4c(MainTabAlbumSetViewModel mainTabAlbumSetViewModel, a<tf0<?>> aVar, String str, bu1<tf0<?>, pg0> bu1, boolean z, int i) {
        super(i, aVar, bu1, z, mainTabAlbumSetViewModel);
        this.r = mainTabAlbumSetViewModel.getTaskConfigStrategy().e(aVar);
        this.s = mainTabAlbumSetViewModel;
        this.t = str;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String a() {
        return this.t;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.s;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String getName() {
        return this.r;
    }
}
