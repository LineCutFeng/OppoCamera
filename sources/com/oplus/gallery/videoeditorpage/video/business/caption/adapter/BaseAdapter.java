package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.cl5;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qui;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter.BaseVH;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.BaseItem;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: BaseAdapter.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00042\u00020\u0005:\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter;", "DataBean", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$BaseVH;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroid/view/View$OnClickListener;", "BaseVH", "DiffCallback", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public abstract class BaseAdapter<DataBean, VH extends BaseVH<DataBean>> extends RecyclerView.Adapter<BaseVH<DataBean>> implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView f15718a;
    public final Function2<? super ViewGroup, ? super Integer, ? extends BaseVH<DataBean>> b;
    public DiffCallback<DataBean> d;
    public Function3<? super View, ? super Integer, ? super DataBean, Unit> e;
    public final ArrayList c = new ArrayList();
    public int f = -1;

    /* compiled from: BaseAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u0017*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0001\u0018B\u0019\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0007\u001a\u00028\u0003\"\n\b\u0003\u0010\u0004*\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004¨\u0006\u0019"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$BaseVH;", "DataBean", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "", "id", "findViewById", "(I)Landroid/view/View;", "t", "", "bind", "(Ljava/lang/Object;)V", "", "path", "Landroid/widget/ImageView;", "imageView", "loadImage", "Landroid/view/ViewGroup;", "parent", "layoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static abstract class BaseVH<DataBean> extends RecyclerView.ViewHolder {
        public static final a Companion = new a();
        private static final String HTTP_PREFIX = "http";
        private static final int NO_PLACE_HOLDER = -1;
        private static final String TAG = "BaseVH";

        /* compiled from: BaseAdapter.kt */
        /* loaded from: classes11.dex */
        public static final class a {
        }

        /* compiled from: BaseAdapter.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "load image failed: path is null or empty";
            }
        }

        /* compiled from: BaseAdapter.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ Throwable $error;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(Throwable th) {
                super(0);
                this.$error = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "load image failed: " + this.$error;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public BaseVH(ViewGroup viewGroup, @LayoutRes int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
        }

        public abstract void bind(DataBean databean);

        public final <T extends View> T findViewById(@IdRes int i) {
            return (T) this.itemView.findViewById(i);
        }

        public final void loadImage(String str, ImageView imageView) {
            boolean z;
            Object obj;
            qui qui;
            Intrinsics.checkNotNullParameter(str, "path");
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.H(TAG, 3, b.INSTANCE);
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                if (!StringsKt.startsWith(str, "http", true)) {
                    fvi e = com.bumptech.glide.a.e(imageView.getContext());
                    File file = new File(str);
                    e.getClass();
                    qui = new qui(e.f4297a, e, Drawable.class, e.b).F(file);
                } else {
                    qui = (qui) com.bumptech.glide.a.e(imageView.getContext()).k(str).e(cl5.c);
                }
                Intrinsics.checkNotNull(qui);
                obj = Result.m99constructorimpl(qui.D(imageView));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(obj);
            if (r6 != null) {
                kg8.s(TAG, 3, null, new c(r6), 4);
            }
        }
    }

    /* compiled from: BaseAdapter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/BaseAdapter$DiffCallback;", "DataBean", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static abstract class DiffCallback<DataBean> extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f15719a = new ArrayList();
        public final ArrayList b = new ArrayList();

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            return Intrinsics.areEqual(this.f15719a.get(i), this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f15719a.size();
        }
    }

    /* compiled from: BaseAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ List<DataBean> $dataSource;
        final /* synthetic */ BaseAdapter<DataBean, VH> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends DataBean> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseAdapter<DataBean, VH> baseAdapter, List<? extends DataBean> list) {
            super(0);
            this.this$0 = baseAdapter;
            this.$dataSource = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.c.clear();
            this.this$0.c.addAll(this.$dataSource);
            this.this$0.notifyDataSetChanged();
        }
    }

    public BaseAdapter(RecyclerView recyclerView, Function2<? super ViewGroup, ? super Integer, ? extends BaseVH<DataBean>> function2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(function2, "createVHCallback");
        this.f15718a = recyclerView;
        this.b = function2;
        recyclerView.setItemAnimator(null);
    }

    public final void A(List<? extends DataBean> list) {
        Intrinsics.checkNotNullParameter(list, "dataSource");
        DiffCallback<DataBean> diffCallback = this.d;
        if (diffCallback != null) {
            ArrayList arrayList = diffCallback.f15719a;
            arrayList.clear();
            ArrayList arrayList2 = this.c;
            arrayList.addAll(arrayList2);
            ArrayList arrayList3 = diffCallback.b;
            arrayList3.clear();
            List<? extends DataBean> list2 = list;
            arrayList3.addAll(list2);
            DiffUtil.calculateDiff(diffCallback).dispatchUpdatesTo(this);
            arrayList2.clear();
            arrayList2.addAll(list2);
            return;
        }
        new a(this, list);
    }

    public final void B(int i) {
        boolean z;
        BaseItem baseItem;
        boolean z2 = z();
        ArrayList arrayList = this.c;
        BaseItem baseItem2 = null;
        boolean z3 = false;
        if (z2) {
            if (i >= 0 && i < arrayList.size()) {
                z3 = true;
            }
            if (z3) {
                Object obj = arrayList.get(i);
                if (obj instanceof BaseItem) {
                    baseItem2 = (BaseItem) obj;
                }
                if (baseItem2 != null) {
                    baseItem2.setSelected(!baseItem2.getSelected());
                    notifyItemChanged(i);
                } else {
                    return;
                }
            }
            this.f = i;
            return;
        }
        int size = arrayList.size();
        int i2 = this.f;
        if (i2 < 0 || i2 >= size) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object obj2 = arrayList.get(i2);
            if (obj2 instanceof BaseItem) {
                baseItem = (BaseItem) obj2;
            } else {
                baseItem = null;
            }
            if (baseItem != null) {
                baseItem.setSelected(false);
            }
            notifyItemChanged(this.f);
        }
        if (i >= 0 && i < arrayList.size()) {
            z3 = true;
        }
        if (z3) {
            Object obj3 = arrayList.get(i);
            if (obj3 instanceof BaseItem) {
                baseItem2 = (BaseItem) obj3;
            }
            if (baseItem2 != null) {
                baseItem2.setSelected(true);
            }
            notifyItemChanged(i);
        }
        this.f = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.oplus.gallery.videoeditorpage.video.business.caption.adapter.BaseAdapter$BaseVH */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BaseItem baseItem;
        BaseVH baseVH = (BaseVH) viewHolder;
        Intrinsics.checkNotNullParameter(baseVH, "holder");
        ArrayList arrayList = this.c;
        baseVH.bind(arrayList.get(i));
        Object obj = arrayList.get(i);
        if (obj instanceof BaseItem) {
            baseItem = (BaseItem) obj;
        } else {
            baseItem = null;
        }
        if (baseItem != null && baseItem.getSelected()) {
            this.f = baseVH.getBindingAdapterPosition();
        }
        if (this.e != null) {
            baseVH.itemView.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(view, "v");
        B(this.f15718a.getChildAdapterPosition(view));
        int i = this.f;
        ArrayList arrayList = this.c;
        if (i < 0 || i >= arrayList.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            obj = (Object) arrayList.get(i);
        } else {
            obj = (Object) null;
        }
        Function3<? super View, ? super Integer, ? super DataBean, Unit> function3 = this.e;
        if (function3 != null) {
            function3.invoke(view, Integer.valueOf(this.f), obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        return (BaseVH) this.b.invoke(viewGroup, Integer.valueOf(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        BaseVH baseVH = (BaseVH) viewHolder;
        Intrinsics.checkNotNullParameter(baseVH, "holder");
        baseVH.itemView.clearAnimation();
        super.onViewRecycled(baseVH);
    }

    public abstract boolean z();
}
