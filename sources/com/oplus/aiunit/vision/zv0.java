package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimatablePathValue.java */
/* loaded from: classes.dex */
public final class zv0 implements ww0, n5m {

    /* renamed from: a  reason: collision with root package name */
    public final Object f13148a;

    public zv0(EditorMenuItemView editorMenuItemView) {
        Intrinsics.checkNotNullParameter(editorMenuItemView, "imageView");
        this.f13148a = new WeakReference(editorMenuItemView);
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final oq1 a() {
        Object obj = this.f13148a;
        if (((ffb) ((List) obj).get(0)).c()) {
            return new fhh((List) obj);
        }
        return new pue((List) obj);
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final List b() {
        return (List) this.f13148a;
    }

    @Override // com.oplus.aiunit.vision.n5m
    public final void c(z5m z5m) {
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) ((WeakReference) this.f13148a).get();
        if (editorMenuItemView != null) {
            Object tag = editorMenuItemView.getTag();
            if (tag == null || Intrinsics.areEqual(tag, z5m.f12854a)) {
                editorMenuItemView.c(z5m.b, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final boolean isStatic() {
        Object obj = this.f13148a;
        if (((List) obj).size() != 1 || !((ffb) ((List) obj).get(0)).c()) {
            return false;
        }
        return true;
    }

    public zv0(ArrayList arrayList) {
        this.f13148a = arrayList;
    }
}
