package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.layout.BaseLayouter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseSwitchAnimation.kt */
/* loaded from: classes8.dex */
public abstract class ow1<F extends BaseLayouter, T extends BaseLayouter> implements qna {

    /* renamed from: a  reason: collision with root package name */
    public final F f8249a;
    public final T b;
    public final boolean c;
    public boolean d;
    public final LinkedHashMap<Integer, d95> e;
    public final LinkedHashMap<Integer, wii> f;

    public ow1() {
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.gallery.business_lib.timeline.layout.BaseLayouter */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.gallery.business_lib.timeline.layout.BaseLayouter */
    /* JADX WARN: Multi-variable type inference failed */
    public ow1(BaseLayouter baseLayouter, BaseLayouter baseLayouter2, boolean z, int i) {
        z = (i & 4) != 0 ? true : z;
        Intrinsics.checkNotNullParameter(baseLayouter, "selfLayouter");
        Intrinsics.checkNotNullParameter(baseLayouter2, "targetLayouter");
        this.f8249a = baseLayouter;
        this.b = baseLayouter2;
        this.c = z;
        this.d = true;
        this.e = new LinkedHashMap<>();
        this.f = new LinkedHashMap<>();
    }

    public abstract void a(int i, int i2, bhh bhh);

    @Override // com.oplus.aiunit.vision.qna
    public final void b(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        this.d = true;
        this.e.clear();
        e(i, i2, bhh);
        this.f.clear();
        a(i, i2, bhh);
    }

    @Override // com.oplus.aiunit.vision.qna
    public boolean c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.qna
    public final void d(int i, int i2, bhh bhh) {
        Intrinsics.checkNotNullParameter(bhh, "pivot");
        this.d = false;
        this.e.clear();
        e(i, i2, bhh);
        this.f.clear();
        a(i, i2, bhh);
    }

    public abstract void e(int i, int i2, bhh bhh);

    @Override // com.oplus.aiunit.vision.qna
    public void setProgress(float f) {
    }
}
