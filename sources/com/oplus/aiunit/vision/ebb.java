package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ItemDiffer.kt */
@SourceDebugExtension({"SMAP\nItemDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemDiffer.kt\ncom/oplus/gallery/business_lib/timeline/diff/ItemDiffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1864#2,3:195\n*S KotlinDebug\n*F\n+ 1 ItemDiffer.kt\ncom/oplus/gallery/business_lib/timeline/diff/ItemDiffer\n*L\n65#1:195,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ebb {

    /* renamed from: a  reason: collision with root package name */
    public final mi5 f3616a = new mi5();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final LinkedList<Integer> d = new LinkedList<>();

    /* compiled from: ItemDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final ebb f3617a;

        public a(ebb ebb) {
            Intrinsics.checkNotNullParameter(ebb, "itemDiffer");
            this.f3617a = ebb;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return true;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            fue fue;
            ebb ebb = this.f3617a;
            nbb nbb = (nbb) ebb.b.get(i);
            nbb nbb2 = (nbb) ebb.c.get(i2);
            nbb.getClass();
            if (nbb2 != null) {
                if (nbb != nbb2) {
                    fue fue2 = null;
                    qlc qlc = nbb.b;
                    if (qlc != null) {
                        fue = qlc.b;
                    } else {
                        fue = null;
                    }
                    qlc qlc2 = nbb2.b;
                    if (qlc2 != null) {
                        fue2 = qlc2.b;
                    }
                    if (Intrinsics.areEqual(fue, fue2)) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.f3617a.c.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f3617a.b.size();
        }
    }

    public final String toString() {
        return "TIMELINE.ItemDiffer: " + this.f3616a;
    }

    /* compiled from: ItemDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ListUpdateCallback {

        /* renamed from: a  reason: collision with root package name */
        public final ebb f3618a;

        public b(ebb ebb) {
            Intrinsics.checkNotNullParameter(ebb, "itemDiffer");
            this.f3618a = ebb;
            ebb.d.clear();
            int size = ebb.b.size();
            for (int i = 0; i < size; i++) {
                this.f3618a.d.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onInserted(int i, int i2) {
            int i3 = i2 + i;
            while (i < i3) {
                this.f3618a.d.add(i, -2);
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onMoved(int i, int i2) {
            ebb ebb = this.f3618a;
            Integer remove = ebb.d.remove(i);
            if (remove == null || remove.intValue() != -1) {
                ebb.d.add(i2, remove);
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onRemoved(int i, int i2) {
            String str;
            fue fue;
            int i3 = i2 + i;
            while (i < i3) {
                ebb ebb = this.f3618a;
                nbb nbb = (nbb) ebb.b.get(i);
                ArrayList arrayList = ebb.f3616a.c;
                qlc qlc = nbb.b;
                if (qlc == null || (fue = qlc.b) == null || (str = fue.toString()) == null) {
                    str = "";
                }
                Intrinsics.checkNotNull(str);
                arrayList.add(new s93(str, nbb.f7521a, 0, 4));
                ebb.d.remove(Integer.valueOf(i));
                i++;
            }
        }

        @Override // androidx.recyclerview.widget.ListUpdateCallback
        public final void onChanged(int i, int i2, Object obj) {
        }
    }
}
