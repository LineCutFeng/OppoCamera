package com.oplus.gallery.business_lib.viewmodel.base;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.oplus.aiunit.vision.b6n;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseDataDiffer.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseDataDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDataDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n1855#2,2:293\n*S KotlinDebug\n*F\n+ 1 BaseDataDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback\n*L\n177#1:293,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class BaseDiffUpdateEventCallback implements ListUpdateCallback {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f13731a = new ArrayList();

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13732a;

        static {
            int[] iArr = new int[Operation.values().length];
            try {
                iArr[Operation.INSERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Operation.REMOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Operation.MOVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Operation.CHANGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13732a = iArr;
        }
    }

    public String a() {
        return "BaseDiffUpdateEventCallback.".concat(getClass().getSimpleName());
    }

    public abstract b6n b(int i, int i2);

    public abstract b6n c(int i, int i2);

    public abstract b6n d(int i, int i2);

    public abstract b6n e(int i, int i2);

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        this.f13731a.add(b(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        this.f13731a.add(c(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        this.f13731a.add(d(i, i2));
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        this.f13731a.add(e(i, i2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("diffEvent: " + a());
        Iterator it = this.f13731a.iterator();
        while (it.hasNext()) {
            b6n b6n = (b6n) it.next();
            int i = a.f13732a[b6n.f2232a.ordinal()];
            int i2 = b6n.c;
            int i3 = b6n.d;
            if (i != 1) {
                int i4 = b6n.b;
                if (i == 2) {
                    sb.append(" R" + i3 + '[' + i4 + "->" + ((i4 + i3) - 1) + ']');
                } else if (i == 3) {
                    sb.append(" M[$" + i4 + "->" + i2 + ']');
                } else if (i == 4) {
                    sb.append(" C" + i3 + '[' + i4 + "->" + ((i4 + i3) - 1) + ']');
                }
            } else {
                sb.append(" I" + i3 + '[' + i2 + "->" + ((i2 + i3) - 1) + ']');
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
