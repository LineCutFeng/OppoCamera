package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.archv2.section.Section;
import com.oplus.gallery.photoeditor.EditingFragment;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: SectionPool.kt */
@SourceDebugExtension({"SMAP\nSectionPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionPool.kt\ncom/oplus/gallery/foundation/archv2/section/SectionPool\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,144:1\n215#2,2:145\n*S KotlinDebug\n*F\n+ 1 SectionPool.kt\ncom/oplus/gallery/foundation/archv2/section/SectionPool\n*L\n102#1:145,2\n*E\n"})
/* loaded from: classes9.dex */
public final class snj implements Iterable, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final ala<?, ? extends cda> f10008a;
    public boolean f;
    public final HashMap<Class<? extends Section>, Section> b = new HashMap<>(0);
    public final HashMap<Class<? extends Section>, Section> c = new HashMap<>(0);
    public final HashMap<Class<? extends Section>, Section> d = new HashMap<>(0);
    public final HashMap<Class<? extends Section>, Section> e = new HashMap<>(0);
    public final HashMap<Class<? extends Section>, Section> g = new HashMap<>(0);
    public final Object h = new Object();
    public rnj i = new rnj(this);

    public snj(EditingFragment editingFragment) {
        Intrinsics.checkNotNullParameter(editingFragment, "sectionBus");
        this.f10008a = editingFragment;
    }

    public final Section b(Class<? extends Section> cls) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        HashMap<Class<? extends Section>, Section> hashMap = this.g;
        Section section = hashMap.get(cls);
        if (section != null) {
            return section;
        }
        Section section2 = (Section) cls.getConstructor(ala.class).newInstance(this.f10008a);
        section2.f13955a = this.i;
        Intrinsics.checkNotNull(section2);
        hashMap.put(cls, section2);
        return section2;
    }

    @Override // java.lang.Iterable
    public final Iterator<Section> iterator() {
        return this.g.values().iterator();
    }
}
