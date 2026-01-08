package com.oplus.gallery.business_lib.timeline.diff;

import com.oplus.gallery.business_lib.timeline.diff.f;
import java.util.Iterator;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ElementAdapter.kt */
@SourceDebugExtension({"SMAP\nElementAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElementAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/ElementAdapter$selectionAlphaAnim$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,575:1\n1855#2,2:576\n1855#2,2:578\n*S KotlinDebug\n*F\n+ 1 ElementAdapter.kt\ncom/oplus/gallery/business_lib/timeline/diff/ElementAdapter$selectionAlphaAnim$2$1\n*L\n55#1:576,2\n59#1:578,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d implements f.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ElementAdapter<ElementHolder> f13633a;

    public d(ElementAdapter<ElementHolder> elementAdapter) {
        this.f13633a = elementAdapter;
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.f.a
    public final void a() {
        c(false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.f.a
    public final void b(float f) {
        Iterator it = this.f13633a.d.iterator();
        while (it.hasNext()) {
            ((ElementHolder) it.next()).d = f;
        }
    }

    public final void c(boolean z) {
        Iterator it = this.f13633a.d.iterator();
        while (it.hasNext()) {
            ((ElementHolder) it.next()).c = z;
        }
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.f.a
    public final void onCancel() {
        c(false);
    }

    @Override // com.oplus.gallery.business_lib.timeline.diff.f.a
    public final void onStart() {
        c(true);
    }
}
