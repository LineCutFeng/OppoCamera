package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: AllAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class ep0 extends AbsLoadTask<Unit> {
    public final AllAlbumSetViewModel k;
    public final /* synthetic */ AllAlbumSetViewModel m;
    public final /* synthetic */ a<?> n;
    public final String j = "MtpAlbumSetLoad";
    public final String l = "onContentChanged";

    public ep0(AllAlbumSetViewModel allAlbumSetViewModel, a aVar) {
        this.m = allAlbumSetViewModel;
        this.n = aVar;
        this.k = allAlbumSetViewModel;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String a() {
        return this.l;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return this.n.getModelType();
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final yca e() {
        return this.k;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String getName() {
        return this.j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final Unit h() {
        a<?> aVar = this.n;
        aVar.reload();
        AllAlbumSetViewModel allAlbumSetViewModel = this.m;
        kg8.c(allAlbumSetViewModel.getTag(), 3, new dp0(aVar));
        int count = aVar.getCount();
        allAlbumSetViewModel.w = count;
        Function1<? super Integer, Unit> function1 = allAlbumSetViewModel.g;
        if (function1 == null) {
            return null;
        }
        function1.invoke(Integer.valueOf(count));
        return null;
    }
}
