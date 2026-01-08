package com.oplus.gallery.photopager.viewpager.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.kg8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: COUIPhotoPagerRecyclerView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoPagerRecyclerView;", "Landroidx/recyclerview/widget/COUIRecyclerView;", "Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager;", a.b, "Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager;", "getViewPager", "()Lcom/oplus/gallery/photopager/viewpager/widget/COUIPhotoViewPager;", "viewPager", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
/* loaded from: classes10.dex */
public class COUIPhotoPagerRecyclerView extends COUIRecyclerView {

    /* renamed from: a  reason: collision with root package name */
    public final COUIPhotoViewPager f15203a;
    public final float[] b = new float[2];
    public final float[] c = new float[2];
    public final float[] d = new float[2];

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public COUIPhotoPagerRecyclerView(COUIPhotoViewPager cOUIPhotoViewPager, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(cOUIPhotoViewPager, "viewPager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15203a = cOUIPhotoViewPager;
    }

    public static boolean b(float f, int i, boolean z) {
        if (z) {
            if (i > 0 || ((float) Math.abs(i)) > f) {
                return false;
            }
            return true;
        } else if (i < 0 || ((float) Math.abs(i)) > f) {
            return false;
        } else {
            return true;
        }
    }

    public final void c(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        boolean z2;
        int i4;
        if (!isLayoutSuppressed()) {
            RecyclerView.LayoutManager layoutManager = getLayoutManager();
            boolean z3 = true;
            int i5 = 0;
            if (layoutManager == null || layoutManager.canScrollHorizontally()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                i4 = 0;
            } else {
                i4 = i;
            }
            RecyclerView.LayoutManager layoutManager2 = getLayoutManager();
            if (layoutManager2 == null || layoutManager2.canScrollVertically()) {
                z3 = false;
            }
            if (!z3) {
                i5 = i2;
            }
            if (i4 == 0 && i5 == 0) {
                kg8.e("COUIPhotoPagerRecyclerView", "slowSmoothScrollByCustom dix is zero return", null);
                return;
            }
            getViewFlinger().smoothScrollBy(i4, i5, this.f15203a.j(i, i2, i3, z), interpolator);
        }
    }

    public final COUIPhotoViewPager getViewPager() {
        return this.f15203a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x004f, code lost:
        r8 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0081, code lost:
        if (b(r9, r13, r8) != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0083, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a0, code lost:
        if (b(r9, r14, r8) != false) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e2, code lost:
        if (b(r9, r13, r8) != false) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00e4, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ff, code lost:
        if (b(r9, r14, r8) != false) goto L_0x00e4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0112  */
    @Override // androidx.recyclerview.widget.COUIRecyclerView, androidx.recyclerview.widget.RecyclerView
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void smoothScrollBy(@androidx.annotation.Px int r13, @androidx.annotation.Px int r14, android.view.animation.Interpolator r15) {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.viewpager.widget.COUIPhotoPagerRecyclerView.smoothScrollBy(int, int, android.view.animation.Interpolator):void");
    }
}
