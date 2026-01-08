package com.oplus.gallery.sharepage.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f15510a;
    public final /* synthetic */ CustomDefaultItemAnimator b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public a(CustomDefaultItemAnimator customDefaultItemAnimator, ArrayList arrayList) {
        this.b = customDefaultItemAnimator;
        this.f15510a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        ArrayList arrayList = this.f15510a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            CustomDefaultItemAnimator customDefaultItemAnimator = this.b;
            if (hasNext) {
                CustomDefaultItemAnimator.b bVar = (CustomDefaultItemAnimator.b) it.next();
                customDefaultItemAnimator.getClass();
                RecyclerView.ViewHolder viewHolder = bVar.f15493a;
                View view2 = null;
                if (viewHolder == null) {
                    view = null;
                } else {
                    view = viewHolder.itemView;
                }
                RecyclerView.ViewHolder viewHolder2 = bVar.b;
                if (viewHolder2 != null) {
                    view2 = viewHolder2.itemView;
                }
                ArrayList<RecyclerView.ViewHolder> arrayList2 = customDefaultItemAnimator.k;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(customDefaultItemAnimator.getChangeDuration());
                    arrayList2.add(bVar.f15493a);
                    duration.translationX((float) (bVar.e - bVar.c));
                    duration.translationY((float) (bVar.f - bVar.d));
                    duration.alpha(0.0f).setListener(new b(customDefaultItemAnimator, bVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator animate = view2.animate();
                    arrayList2.add(bVar.b);
                    animate.translationX(0.0f).translationY(0.0f).setDuration(customDefaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new c(customDefaultItemAnimator, bVar, animate, view2)).start();
                }
            } else {
                arrayList.clear();
                customDefaultItemAnimator.g.remove(arrayList);
                return;
            }
        }
    }
}
