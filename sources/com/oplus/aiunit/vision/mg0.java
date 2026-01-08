package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AlbumGroupSortViewModel;

/* compiled from: AlbumGroupSortViewModel.kt */
/* loaded from: classes8.dex */
public final class mg0 extends cg0 {
    public final String l;
    public final AlbumGroupSortViewModel m;
    public final String n;

    public mg0(AlbumGroupSortViewModel albumGroupSortViewModel, String str, ig0 ig0) {
        super(albumGroupSortViewModel, ig0);
        String str2;
        xsl taskConfigStrategy = albumGroupSortViewModel.getTaskConfigStrategy();
        ig0 ig02 = albumGroupSortViewModel.f;
        if (ig02 != null) {
            str2 = ig02.getModelType();
        } else {
            str2 = null;
        }
        this.l = taskConfigStrategy.e(str2);
        this.m = albumGroupSortViewModel;
        this.n = str;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String a() {
        return this.n;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.m;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String getName() {
        return this.l;
    }
}
