package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecordsSolution.kt */
/* loaded from: classes8.dex */
public class nhi implements szk {

    /* renamed from: a  reason: collision with root package name */
    public final kte f7603a;
    public final Uri b;
    public final Uri c;
    public final Set<y61> d = SetsKt.emptySet();
    public final LayoutOrientation e = LayoutOrientation.Unspecified;
    public final a f = new a(this);

    /* compiled from: RecordsSolution.kt */
    /* loaded from: classes8.dex */
    public static final class a implements hfj {

        /* renamed from: a  reason: collision with root package name */
        public final C0353a f7604a;
        public final /* synthetic */ nhi b;

        /* compiled from: RecordsSolution.kt */
        /* renamed from: com.oplus.aiunit.vision.nhi$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0353a extends unb<za7> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ nhi f7605a;

            public C0353a(nhi nhi) {
                this.f7605a = nhi;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // com.oplus.aiunit.vision.unb
            public final za7 a(int i) {
                return new mhi(this.f7605a, i);
            }

            @Override // com.oplus.aiunit.vision.unb
            public final int b() {
                return this.f7605a.f7603a.e.size();
            }
        }

        public a(nhi nhi) {
            this.b = nhi;
            this.f7604a = new C0353a(nhi);
        }

        @Override // com.oplus.aiunit.vision.hfj
        public final unb<za7> a() {
            return this.f7604a;
        }

        @Override // com.oplus.aiunit.vision.hfj
        public final int getHeight() {
            return this.b.f7603a.d.b;
        }

        @Override // com.oplus.aiunit.vision.hfj
        public final int getWidth() {
            return this.b.f7603a.d.f8487a;
        }
    }

    public nhi(kte kte) {
        Intrinsics.checkNotNullParameter(kte, "records");
        this.f7603a = kte;
        Uri uri = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri, "EMPTY");
        this.b = uri;
        Uri uri2 = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(uri2, "EMPTY");
        this.c = uri2;
    }

    @Override // com.oplus.aiunit.vision.szk
    public Uri a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.szk
    public Uri b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.szk
    public Set<y61> c() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final int d() {
        return this.f7603a.c.b;
    }

    public LayoutOrientation e() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final String getId() {
        return this.f7603a.c.f2170a;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final SolutionType getType() {
        return this.f7603a.c.c;
    }

    @Override // com.oplus.aiunit.vision.szk
    public final hfj i() {
        return this.f;
    }

    public String toString() {
        String id = getId();
        SolutionType type = getType();
        int d = d();
        LayoutOrientation e = e();
        Uri a2 = a();
        Uri b = b();
        Set<y61> c = c();
        a aVar = this.f;
        int width = aVar.getWidth();
        int height = aVar.getHeight();
        StringBuilder sb = new StringBuilder("RecordsSolution[id:");
        sb.append(id);
        sb.append(", type:");
        sb.append(type);
        sb.append(", capacity:");
        sb.append(d);
        sb.append(", orientation:");
        sb.append(e);
        sb.append(", src:'");
        sb.append(a2);
        sb.append("', thumb:'");
        sb.append(b);
        sb.append("', aspectRatios:");
        sb.append(c);
        sb.append(", sceneSize:");
        sb.append(width);
        sb.append("x");
        return cic.a(sb, height, "]");
    }
}
