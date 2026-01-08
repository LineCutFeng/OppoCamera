package com.oplus.gallery.business_lib.viewmodel.base;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.kg8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseDataDiffer.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffCallback;", "Data", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class BaseDiffCallback<Data> extends DiffUtil.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final List<Data> f13730a;
    public final List<Data> b;

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BaseDiffCallback<Data> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseDiffCallback<Data> baseDiffCallback) {
            super(0);
            this.this$0 = baseDiffCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.this$0.b, new StringBuilder("[getNewListSize] newListSize="));
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ BaseDiffCallback<Data> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseDiffCallback<Data> baseDiffCallback) {
            super(0);
            this.this$0 = baseDiffCallback;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.this$0.f13730a, new StringBuilder("[getOldListSize] oldListSize="));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends Data> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends Data> */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseDiffCallback(List<? extends Data> list, List<? extends Data> list2) {
        Intrinsics.checkNotNullParameter(list, "oldList");
        Intrinsics.checkNotNullParameter(list2, "newList");
        this.f13730a = list;
        this.b = list2;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i, int i2) {
        return true;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(this.f13730a.get(i), this.b.get(i2));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        if (bi8.j0()) {
            kg8.c("DiffCallback", 3, new a(this));
        }
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        if (bi8.j0()) {
            kg8.c("DiffCallback", 3, new b(this));
        }
        return this.f13730a.size();
    }
}
