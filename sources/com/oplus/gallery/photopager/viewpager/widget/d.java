package com.oplus.gallery.photopager.viewpager.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;

/* compiled from: ScrollEventAdapter.java */
/* loaded from: classes10.dex */
public final class d extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public ViewPager.g f15225a;
    @NonNull
    public final ViewPager b;
    @NonNull
    public final RecyclerView c;
    @NonNull
    public final LinearLayoutManager d;
    public int e;
    public int f;
    public final a g = new a();
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* compiled from: ScrollEventAdapter.java */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f15226a;
        public float b;
        public int c;
    }

    public d(@NonNull ViewPager viewPager) {
        this.b = viewPager;
        RecyclerView recyclerView = viewPager.j;
        this.c = recyclerView;
        this.d = (LinearLayoutManager) recyclerView.getLayoutManager();
        resetState();
    }

    public final void dispatchStateChanged(int i) {
        if ((this.e != 3 || this.f != 0) && this.f != i) {
            this.f = i;
            ViewPager.g gVar = this.f15225a;
            if (gVar != null) {
                gVar.a(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
        boolean z;
        boolean z2;
        ViewPager.g gVar;
        ViewPager.g gVar2;
        int i2 = this.e;
        boolean z3 = true;
        if (!(i2 == 1 && this.f == 1) && i == 1) {
            this.m = false;
            this.e = 1;
            int i3 = this.i;
            if (i3 != -1) {
                this.h = i3;
                this.i = -1;
            } else if (this.h == -1) {
                this.h = this.d.findFirstVisibleItemPosition();
            }
            dispatchStateChanged(1);
            return;
        }
        if (i2 == 1 || i2 == 4) {
            z = true;
        } else {
            z = false;
        }
        if (!z || i != 2) {
            if (i2 == 1 || i2 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            a aVar = this.g;
            if (z2 && i == 0) {
                updateScrollEventValues();
                if (!this.k) {
                    int i4 = aVar.f15226a;
                    if (!(i4 == -1 || (gVar2 = this.f15225a) == null)) {
                        gVar2.b(i4, 0.0f, 0);
                    }
                } else if (aVar.c == 0) {
                    int i5 = this.h;
                    int i6 = aVar.f15226a;
                    if (!(i5 == i6 || (gVar = this.f15225a) == null)) {
                        gVar.c(i6);
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    dispatchStateChanged(0);
                    resetState();
                }
            }
            if (this.e == 2 && i == 0 && this.l) {
                updateScrollEventValues();
                if (aVar.c == 0) {
                    int i7 = this.i;
                    int i8 = aVar.f15226a;
                    if (i7 != i8) {
                        if (i8 == -1) {
                            i8 = 0;
                        }
                        ViewPager.g gVar3 = this.f15225a;
                        if (gVar3 != null) {
                            gVar3.c(i8);
                        }
                    }
                    dispatchStateChanged(0);
                    resetState();
                }
            }
        } else if (this.k) {
            dispatchStateChanged(2);
            this.j = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001f, code lost:
        if (r7 == r5.b.b()) goto L_0x0024;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onScrolled(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.k = r6
            r5.updateScrollEventValues()
            boolean r0 = r5.j
            r1 = -1
            com.oplus.gallery.photopager.viewpager.widget.d$a r2 = r5.g
            r3 = 0
            if (r0 == 0) goto L_0x003f
            r5.j = r3
            if (r8 > 0) goto L_0x0024
            if (r8 != 0) goto L_0x0022
            if (r7 >= 0) goto L_0x0018
            r7 = r6
            goto L_0x0019
        L_0x0018:
            r7 = r3
        L_0x0019:
            com.oplus.gallery.photopager.viewpager.widget.ViewPager r8 = r5.b
            boolean r8 = r8.b()
            if (r7 != r8) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            r7 = r3
            goto L_0x0025
        L_0x0024:
            r7 = r6
        L_0x0025:
            if (r7 == 0) goto L_0x002f
            int r7 = r2.c
            if (r7 == 0) goto L_0x002f
            int r7 = r2.f15226a
            int r7 = r7 + r6
            goto L_0x0031
        L_0x002f:
            int r7 = r2.f15226a
        L_0x0031:
            r5.i = r7
            int r8 = r5.h
            if (r8 == r7) goto L_0x004f
            com.oplus.gallery.photopager.viewpager.widget.ViewPager$g r8 = r5.f15225a
            if (r8 == 0) goto L_0x004f
            r8.c(r7)
            goto L_0x004f
        L_0x003f:
            int r7 = r5.e
            if (r7 != 0) goto L_0x004f
            int r7 = r2.f15226a
            if (r7 != r1) goto L_0x0048
            r7 = r3
        L_0x0048:
            com.oplus.gallery.photopager.viewpager.widget.ViewPager$g r8 = r5.f15225a
            if (r8 == 0) goto L_0x004f
            r8.c(r7)
        L_0x004f:
            int r7 = r2.f15226a
            if (r7 != r1) goto L_0x0054
            r7 = r3
        L_0x0054:
            float r8 = r2.b
            int r0 = r2.c
            com.oplus.gallery.photopager.viewpager.widget.ViewPager$g r4 = r5.f15225a
            if (r4 == 0) goto L_0x005f
            r4.b(r7, r8, r0)
        L_0x005f:
            int r7 = r2.f15226a
            int r8 = r5.i
            if (r7 == r8) goto L_0x0067
            if (r8 != r1) goto L_0x0075
        L_0x0067:
            int r7 = r2.c
            if (r7 != 0) goto L_0x0075
            int r7 = r5.f
            if (r7 == r6) goto L_0x0075
            r5.dispatchStateChanged(r3)
            r5.resetState()
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.viewpager.widget.d.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public final void resetState() {
        this.e = 0;
        this.f = 0;
        a aVar = this.g;
        aVar.f15226a = -1;
        aVar.b = 0.0f;
        aVar.c = 0;
        this.h = -1;
        this.i = -1;
        this.j = false;
        this.k = false;
        this.m = false;
        this.l = false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x011a, code lost:
        if (r4[r12 - 1][1] >= r5) goto L_0x011d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0144  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x013e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void updateScrollEventValues() {
        /*
        // Method dump skipped, instructions count: 366
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.viewpager.widget.d.updateScrollEventValues():void");
    }
}
