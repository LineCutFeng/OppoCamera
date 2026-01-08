package com.oplus.gallery.photoeditor.editingvvm.preview;

import android.graphics.PointF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewVM.kt */
/* loaded from: classes10.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public final PointF f15003a;

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends h {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PointF pointF) {
            super(pointF);
            Intrinsics.checkNotNullParameter(pointF, "point");
        }
    }

    /* compiled from: PreviewVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends h {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PointF pointF) {
            super(pointF);
            Intrinsics.checkNotNullParameter(pointF, "point");
        }
    }

    public h(PointF pointF) {
        this.f15003a = pointF;
    }
}
