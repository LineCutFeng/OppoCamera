package com.oplus.gallery.photo_page.widget.infotag;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.oplus.aiunit.vision.czg;
import com.oplus.aiunit.vision.ogj;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.ui.anim.PhotoRenderAlphaSpringAnimation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* compiled from: PhotoTagGroup.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/infotag/PhotoTagGroup;", "Landroid/widget/LinearLayout;", "Lcom/oplus/gallery/photo_page/ui/anim/PhotoRenderAlphaSpringAnimation$ICustomAlphaSetterView;", "", "", "getTag", "", "alpha", "", "setAlpha", "getAlpha", "Lcom/oplus/gallery/photo_page/ui/anim/PhotoRenderAlphaSpringAnimation$ICustomAlphaSetterView$AlphaSetStrategy;", "getStrategy", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nPhotoTagGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTagGroup.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagGroup\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,115:1\n1855#2,2:116\n1313#3,2:118\n1313#3,2:120\n51#4:122\n*S KotlinDebug\n*F\n+ 1 PhotoTagGroup.kt\ncom/oplus/gallery/photo_page/widget/infotag/PhotoTagGroup\n*L\n51#1:116,2\n64#1:118,2\n75#1:120,2\n89#1:122\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoTagGroup extends LinearLayout implements PhotoRenderAlphaSpringAnimation.ICustomAlphaSetterView {

    /* renamed from: a  reason: collision with root package name */
    public float f14658a = 1.0f;

    /* compiled from: PhotoTagGroup.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<View, Object> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Object invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            return view.getTag();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoTagGroup(Context context, ArrayList arrayList) {
        super(context);
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "tagViews");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (PhotoTagView) it.next();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            marginLayoutParams = marginLayoutParams == null ? new LinearLayout.LayoutParams(-2, getContext().getResources().getDimensionPixelSize(R$dimen.photopage_detail_tag_height)) : marginLayoutParams;
            if (getChildCount() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                marginLayoutParams.setMarginStart(ogj.a(8));
            }
            view.setLayoutParams(marginLayoutParams);
            addView(view);
        }
    }

    public final void a(czg czg) {
        PhotoTagView photoTagView;
        Intrinsics.checkNotNullParameter(czg, "theme");
        for (View view : ViewGroupKt.getChildren(this)) {
            if (view instanceof PhotoTagView) {
                photoTagView = (PhotoTagView) view;
            } else {
                photoTagView = null;
            }
            if (photoTagView != null) {
                photoTagView.setTheme(czg);
            }
        }
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.f14658a;
    }

    @Override // com.oplus.gallery.photo_page.ui.anim.PhotoRenderAlphaSpringAnimation.ICustomAlphaSetterView
    public PhotoRenderAlphaSpringAnimation.ICustomAlphaSetterView.AlphaSetStrategy getStrategy() {
        return PhotoRenderAlphaSpringAnimation.ICustomAlphaSetterView.AlphaSetStrategy.PROPAGATE_TO_CHILDREN;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view != null) {
            view.setAlpha(this.f14658a);
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        this.f14658a = f;
        for (View view : ViewGroupKt.getChildren(this)) {
            view.setAlpha(f);
        }
    }

    @Override // android.view.View
    public List<Object> getTag() {
        return SequencesKt.toList(SequencesKt.map(ViewGroupKt.getChildren(this), a.INSTANCE));
    }
}
