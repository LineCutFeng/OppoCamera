package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import java.util.ArrayList;

/* compiled from: AlbumGroupSortLoadDataTask.kt */
/* loaded from: classes8.dex */
public abstract class cg0 extends AbsLoadTask<ArrayList<kg0>> {
    public final a j;
    public final ig0 k;

    /* compiled from: AlbumGroupSortLoadDataTask.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void t(ArrayList<kg0> arrayList);
    }

    public cg0(a aVar, ig0 ig0) {
        this.j = aVar;
        this.k = ig0;
    }

    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final String b() {
        return "AlbumGroupSortLoadDataTask";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final void g(ArrayList<kg0> arrayList) {
        a aVar;
        ArrayList<kg0> arrayList2 = arrayList;
        super.g(arrayList2);
        if (arrayList2 != null && (aVar = this.j) != null) {
            aVar.t(arrayList2);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask
    public final ArrayList<kg0> h() {
        return (ArrayList) qi8.b("AlbumGroupSortLoadDataTask.run", new dg0(this));
    }
}
