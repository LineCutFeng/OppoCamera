package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NodeDiffer.kt */
@SourceDebugExtension({"SMAP\nNodeDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeDiffer.kt\ncom/oplus/gallery/business_lib/timeline/diff/NodeDiffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,162:1\n1864#2,3:163\n*S KotlinDebug\n*F\n+ 1 NodeDiffer.kt\ncom/oplus/gallery/business_lib/timeline/diff/NodeDiffer\n*L\n67#1:163,3\n*E\n"})
/* loaded from: classes8.dex */
public final class nkd {

    /* renamed from: a  reason: collision with root package name */
    public final mi5 f7629a = new mi5();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final LinkedList<Integer> d = new LinkedList<>();

    /* compiled from: NodeDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final nkd f7630a;

        public a(nkd nkd) {
            Intrinsics.checkNotNullParameter(nkd, "nodeDiffer");
            this.f7630a = nkd;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return true;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            nkd nkd = this.f7630a;
            return Intrinsics.areEqual(((gam) nkd.b.get(i)).f4497a, ((gam) nkd.c.get(i2)).f4497a);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.f7630a.c.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f7630a.b.size();
        }
    }

    static {
        new mi5();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TIMELINE.NodeDiffer: insert[");
        mi5 mi5 = this.f7629a;
        u4c.b(mi5.b, sb, "], remove[");
        u4c.b(mi5.c, sb, "], move[");
        sb.append(mi5.d.size());
        sb.append(']');
        return sb.toString();
    }

    /* compiled from: NodeDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ListUpdateCallback {

        /* renamed from: a  reason: collision with root package name */
        public final nkd f7631a;

        public b(nkd nkd) {
            Intrinsics.checkNotNullParameter(nkd, "nodeDiffer");
            this.f7631a = nkd;
            nkd.d.clear();
            int size = nkd.b.size();
            for (int i = 0; i < size; i++) {
                this.f7631a.d.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onInserted(int i, int i2) {
            int i3 = i2 + i;
            while (i < i3) {
                this.f7631a.d.add(i, -2);
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onMoved(int i, int i2) {
            nkd nkd = this.f7631a;
            Integer remove = nkd.d.remove(i);
            if (remove == null || remove.intValue() != -1) {
                nkd.d.add(i2, remove);
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onRemoved(int i, int i2) {
            int i3 = i2 + i;
            while (i < i3) {
                nkd nkd = this.f7631a;
                nkd.f7629a.c.add(new t93(((gam) nkd.b.get(i)).f4497a, i, 0, 4));
                nkd.d.remove(Integer.valueOf(i));
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onChanged(int i, int i2, Object obj) {
        }
    }
}
