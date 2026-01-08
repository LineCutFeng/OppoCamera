package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.R$string;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageSolutionTypeViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageSolutionTypeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageSolutionTypeViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionTypeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1549#2:74\n1620#2,3:75\n*S KotlinDebug\n*F\n+ 1 CollageSolutionTypeViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/solution/CollageSolutionTypeViewModel\n*L\n56#1:74\n56#1:75,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vg4 {

    /* renamed from: a  reason: collision with root package name */
    public final List<a> f11243a;
    public final MutableStateFlow<SolutionType> b;
    public final MutableStateFlow<List<a>> c;

    /* compiled from: CollageSolutionTypeViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final SolutionType f11244a;
        public final int b;
        public final boolean c;

        public a(SolutionType solutionType, int i, boolean z) {
            Intrinsics.checkNotNullParameter(solutionType, "solutionType");
            this.f11244a = solutionType;
            this.b = i;
            this.c = z;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f11244a == (aVar = (a) obj).f11244a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + l65.a(this.b, this.f11244a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SolutionTypeState(solutionType=");
            sb.append(this.f11244a);
            sb.append(", title=");
            sb.append(this.b);
            sb.append(", isSelected=");
            return lg2.c(sb, this.c, ')');
        }
    }

    public vg4() {
        SolutionType solutionType = SolutionType.Template;
        List<a> listOf = CollectionsKt.listOf((Object[]) new a[]{new a(solutionType, R$string.collage_template, true), new a(SolutionType.Join, R$string.collage_joint, false), new a(SolutionType.Poster, R$string.collage_poster, false)});
        this.f11243a = listOf;
        this.b = StateFlowKt.MutableStateFlow(solutionType);
        this.c = StateFlowKt.MutableStateFlow(listOf);
    }
}
