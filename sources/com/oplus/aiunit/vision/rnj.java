package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.archv2.section.Section;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionPool.kt */
/* loaded from: classes9.dex */
public final class rnj implements dla<Class<? extends Section>, Section> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ snj f9553a;

    public rnj(snj snj) {
        this.f9553a = snj;
    }

    @Override // com.oplus.aiunit.vision.dla
    public final void a(Class<? extends Section> cls, Section section) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        Intrinsics.checkNotNullParameter(section, "section");
        snj snj = this.f9553a;
        synchronized (snj.h) {
            snj.c.remove(cls);
            snj.b.remove(cls);
            snj.e.remove(cls);
            snj.d.put(cls, section);
        }
    }

    @Override // com.oplus.aiunit.vision.dla
    public final void b(Class<? extends Section> cls, Section section) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        Intrinsics.checkNotNullParameter(section, "section");
        snj snj = this.f9553a;
        synchronized (snj.h) {
            snj.b.remove(cls);
            snj.e.remove(cls);
            snj.d.remove(cls);
            snj.c.put(cls, section);
        }
    }

    @Override // com.oplus.aiunit.vision.dla
    public final void c(Class<? extends Section> cls, Section section) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        Intrinsics.checkNotNullParameter(section, "section");
        snj snj = this.f9553a;
        synchronized (snj.h) {
            snj.c.remove(cls);
            snj.e.remove(cls);
            snj.d.remove(cls);
            snj.b.put(cls, section);
        }
    }

    @Override // com.oplus.aiunit.vision.dla
    public final void d(Class<? extends Section> cls, Section section) {
        Intrinsics.checkNotNullParameter(cls, "sectionClazz");
        Intrinsics.checkNotNullParameter(section, "section");
        snj snj = this.f9553a;
        synchronized (snj.h) {
            snj.c.remove(cls);
            snj.b.remove(cls);
            snj.d.remove(cls);
            snj.e.put(cls, section);
        }
    }
}
