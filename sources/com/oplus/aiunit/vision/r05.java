package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.sharepage.widget.CustomDefaultItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: CustomDefaultItemAnimator.java */
/* loaded from: classes10.dex */
public final class r05 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ArrayList f9223a;
    public final /* synthetic */ CustomDefaultItemAnimator b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public r05(CustomDefaultItemAnimator customDefaultItemAnimator, ArrayList arrayList) {
        this.b = customDefaultItemAnimator;
        this.f9223a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f9223a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            CustomDefaultItemAnimator customDefaultItemAnimator = this.b;
            if (hasNext) {
                RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
                customDefaultItemAnimator.getClass();
                View view = viewHolder.itemView;
                ViewPropertyAnimator animate = view.animate();
                customDefaultItemAnimator.h.add(viewHolder);
                animate.alpha(1.0f).setDuration(customDefaultItemAnimator.getAddDuration()).setListener(new t05(view, animate, viewHolder, customDefaultItemAnimator)).start();
            } else {
                arrayList.clear();
                customDefaultItemAnimator.e.remove(arrayList);
                return;
            }
        }
    }
}
