package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VirtualViewHolder.kt */
@SourceDebugExtension({"SMAP\nVirtualViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualViewHolder.kt\ncom/oplus/gallery/timelinepage/presentation/VirtualViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1855#2,2:57\n1855#2,2:59\n1855#2,2:61\n*S KotlinDebug\n*F\n+ 1 VirtualViewHolder.kt\ncom/oplus/gallery/timelinepage/presentation/VirtualViewHolder\n*L\n34#1:57,2\n41#1:59,2\n48#1:61,2\n*E\n"})
/* loaded from: classes10.dex */
public final class inn implements psl {

    /* renamed from: a  reason: collision with root package name */
    public final View f5569a;
    public final List<mbb> b;

    public inn(TimelineView timelineView, List list) {
        Intrinsics.checkNotNullParameter(timelineView, "view");
        Intrinsics.checkNotNullParameter(list, "itemHolders");
        this.f5569a = timelineView;
        this.b = list;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void b(float f) {
        for (mbb mbb : this.b) {
            mbb.b = f;
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final float c() {
        mbb mbb = (mbb) CollectionsKt.firstOrNull((List<? extends Object>) this.b);
        if (mbb != null) {
            return mbb.b;
        }
        return 1.0f;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void d(float f) {
        for (mbb mbb : this.b) {
            mbb.e = f;
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void e(float f) {
        for (mbb mbb : this.b) {
            mbb.f = f;
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final Context getContext() {
        Context context = this.f5569a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getHeight() {
        Rect rect;
        mbb mbb = (mbb) CollectionsKt.firstOrNull((List<? extends Object>) this.b);
        if (mbb == null || (rect = mbb.f13625a) == null) {
            return 1;
        }
        return rect.height();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getWidth() {
        Rect rect;
        mbb mbb = (mbb) CollectionsKt.firstOrNull((List<? extends Object>) this.b);
        if (mbb == null || (rect = mbb.f13625a) == null) {
            return 1;
        }
        return rect.width();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void invalidate() {
        this.f5569a.invalidate();
    }
}
