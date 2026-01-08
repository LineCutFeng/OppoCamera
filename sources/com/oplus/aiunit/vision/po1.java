package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback;
import com.oplus.gallery.business_lib.viewmodel.base.Operation;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: BaseDataDiffer.kt */
@SourceDebugExtension({"SMAP\nBaseDataDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseDataDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseDataDiffer\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n17#2,6:293\n1855#3,2:299\n1855#3,2:301\n*S KotlinDebug\n*F\n+ 1 BaseDataDiffer.kt\ncom/oplus/gallery/business_lib/viewmodel/base/BaseDataDiffer\n*L\n38#1:293,6\n60#1:299,2\n77#1:301,2\n*E\n"})
/* loaded from: classes8.dex */
public abstract class po1<TDiffCallback extends BaseDiffUpdateEventCallback> {

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8586a;

        static {
            int[] iArr = new int[Operation.values().length];
            try {
                iArr[Operation.REMOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Operation.INSERT.ordinal()] = 2;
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
            f8586a = iArr;
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $consume;
        final /* synthetic */ po1<TDiffCallback> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(po1<TDiffCallback> po1, long j) {
            super(0);
            this.this$0 = po1;
            this.$consume = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calculateDiff: " + this.this$0.c() + ", consume=" + this.$consume;
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchUpdateEventsTo. callback is null ,not notify";
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ po1<TDiffCallback> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(po1<TDiffCallback> po1) {
            super(0);
            this.this$0 = po1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("dispatchUpdateEventsTo. size=");
            u4c.b(this.this$0.c().f13731a, sb, ", ");
            sb.append(this.this$0.c());
            return sb.toString();
        }
    }

    public void a(DiffUtil.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "diffCallback");
        long currentTimeMillis = System.currentTimeMillis();
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(callback);
        Intrinsics.checkNotNullExpressionValue(calculateDiff, "calculateDiff(...)");
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        calculateDiff.dispatchUpdatesTo(c());
        kg8.c(d(), 3, new b(this, currentTimeMillis2));
    }

    public final void b(c6n c6n) {
        if (c6n == null) {
            kg8.s(d(), 3, null, c.INSTANCE, 4);
            return;
        }
        kg8.c(d(), 3, new d(this));
        Iterator it = c().f13731a.iterator();
        while (it.hasNext()) {
            b6n b6n = (b6n) it.next();
            int i = a.f8586a[b6n.f2232a.ordinal()];
            int i2 = b6n.d;
            int i3 = b6n.b;
            if (i != 1) {
                int i4 = b6n.c;
                if (i == 2) {
                    c6n.onInserted(i4, i2);
                } else if (i == 3) {
                    c6n.onMoved(i3, i4);
                } else if (i == 4) {
                    c6n.a(i3, i2);
                }
            } else {
                c6n.onRemoved(i3, i2);
            }
        }
        c().f13731a.clear();
    }

    public abstract TDiffCallback c();

    public String d() {
        return "Diff_.".concat(getClass().getSimpleName());
    }

    public final boolean e() {
        if (c().f13731a.size() != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return d() + FilenameUtils.EXTENSION_SEPARATOR + c();
    }
}
