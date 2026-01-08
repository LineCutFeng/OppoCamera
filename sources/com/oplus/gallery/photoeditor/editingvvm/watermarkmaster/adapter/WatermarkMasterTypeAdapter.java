package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.fun;
import com.oplus.aiunit.vision.h3a;
import com.oplus.aiunit.vision.hk2;
import com.oplus.aiunit.vision.hun;
import com.oplus.aiunit.vision.iun;
import com.oplus.aiunit.vision.jun;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kun;
import com.oplus.aiunit.vision.lun;
import com.oplus.aiunit.vision.mla;
import com.oplus.aiunit.vision.mun;
import com.oplus.aiunit.vision.ntn;
import com.oplus.aiunit.vision.oun;
import com.oplus.aiunit.vision.r0o;
import com.oplus.aiunit.vision.szi;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.data.TypeButtonStatue;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: WatermarkMasterTypeAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/r0o;", "WatermarkStyleViewHolder", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWatermarkMasterTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,630:1\n288#2,2:631\n1#3:633\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter\n*L\n214#1:631,2\n*E\n"})
/* loaded from: classes10.dex */
public final class WatermarkMasterTypeAdapter extends BaseRecyclerAdapter<r0o> {
    public final Context o;
    public final Function0<Boolean> p;
    public final Lazy q = LazyKt.lazy(new mun(this));
    public final Lazy r = LazyKt.lazy(new oun(this));
    public final Lazy s = LazyKt.lazy(new fun(this));
    public final Lazy t = LazyKt.lazy(new kun(this));
    public final Lazy u = LazyKt.lazy(new lun(this));
    public final Lazy v = LazyKt.lazy(new hun(this));
    public final Lazy w = LazyKt.lazy(new iun(this));
    public final Lazy x = LazyKt.lazy(new jun(this));
    public final CoroutineScope y = CoroutineScopeKt.MainScope();

    /* compiled from: WatermarkMasterTypeAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$WatermarkStyleViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static class WatermarkStyleViewHolder extends EditorAnimViewHolder {
        public ImageView d;
        public ImageView e;
        public TextView f;
        public ImageView g;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public WatermarkStyleViewHolder(View view, mla mla) {
            super(view, mla, 4);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(mla, "selectableAnimation");
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
        public void z(Object obj) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(obj, "value");
            if (obj instanceof Drawable) {
                drawable = (Drawable) obj;
            } else {
                drawable = null;
            }
            if (drawable != null) {
                this.itemView.setBackground(drawable);
            }
        }
    }

    /* compiled from: WatermarkMasterTypeAdapter.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15094a;

        static {
            int[] iArr = new int[TypeButtonStatue.values().length];
            try {
                iArr[TypeButtonStatue.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TypeButtonStatue.SELECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TypeButtonStatue.UNSELECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15094a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WatermarkMasterTypeAdapter(BaseActivity baseActivity, List list, ntn ntn) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "data");
        this.o = baseActivity;
        this.p = ntn;
    }

    public static szi S(int i, List list) {
        Object obj;
        boolean z;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Integer num = ((szi) obj).c;
            if (num != null && num.intValue() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        return (szi) obj;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final boolean A(int i) {
        boolean z;
        if (super.A(i)) {
            return true;
        }
        int i2 = g.v0;
        if (i == g.v0) {
            Function0<Boolean> function0 = this.p;
            if (function0 != null) {
                z = Intrinsics.areEqual(function0.invoke(), Boolean.TRUE);
            } else {
                z = false;
            }
            if (z) {
                kg8.G(3, "WatermarkMasterTypeAdapter", "[checkClickEvent] is drwaing watermark, cannot remove watermark");
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        a aVar = new a();
        int i2 = R$drawable.picture3d_editor_watermark_master_type_item_select_shape;
        Context context = this.d;
        aVar.d = AppCompatResources.getDrawable(context, i2);
        aVar.e = AppCompatResources.getDrawable(context, R$drawable.picture3d_editor_watermark_master_type_item_unselect_shape);
        EditorAnimViewHolder watermarkMasterTypeAdapter$createViewHolder$1 = new WatermarkStyleViewHolder(view, aVar) { // from class: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter$createViewHolder$1
            public final /* synthetic */ View h;

            {
                this.h = r1;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter.WatermarkStyleViewHolder, com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
            public final void z(Object obj) {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(obj, "value");
                if (obj instanceof Drawable) {
                    drawable = (Drawable) obj;
                } else {
                    drawable = null;
                }
                if (drawable != null) {
                    this.h.setBackground(drawable);
                }
            }
        };
        watermarkMasterTypeAdapter$createViewHolder$1.v(false);
        watermarkMasterTypeAdapter$createViewHolder$1.i(watermarkMasterTypeAdapter$createViewHolder$1);
        return watermarkMasterTypeAdapter$createViewHolder$1;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_type_watermark_master_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void I(int i, int i2, View view) {
        int i3 = i - 1;
        if (i3 == F()) {
            BaseRecyclerAdapter.a<T> aVar = this.f;
            if (aVar != 0) {
                aVar.i(view, i3, this.c.get(i3));
                return;
            }
            return;
        }
        super.I(i3, i2, view);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: K */
    public final BaseRecycleViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        BaseRecycleViewHolder K = super.onCreateViewHolder(viewGroup, i);
        Intrinsics.checkNotNull(K, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter.WatermarkStyleViewHolder");
        WatermarkStyleViewHolder watermarkStyleViewHolder = (WatermarkStyleViewHolder) K;
        watermarkStyleViewHolder.d = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_item_view_image_left);
        watermarkStyleViewHolder.e = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_item_view_image_right);
        watermarkStyleViewHolder.f = (TextView) watermarkStyleViewHolder.findViewById(R$id.watermark_type_item_view_text);
        ImageView imageView = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_red_dot);
        watermarkStyleViewHolder.g = (ImageView) watermarkStyleViewHolder.findViewById(R$id.watermark_type_item_view_image);
        bt7.a(null, watermarkStyleViewHolder.itemView, new COUIPressFeedbackHelper(watermarkStyleViewHolder.itemView, 0));
        return watermarkStyleViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void L(int i) {
        if (i != F()) {
            super.L(i);
        }
    }

    public final void R(r0o r0o, Integer num) {
        Object obj;
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(r0o, MapController.ITEM_LAYER_TAG);
        Iterable iterable = this.c;
        Intrinsics.checkNotNullExpressionValue(iterable, "getData(...)");
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((r0o) obj).f9230a == r0o.f9230a) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        if (obj == null) {
            if (num == null) {
                this.c.add(r0o);
                List<T> list = this.c;
                Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                i = CollectionsKt.getLastIndex(list);
            } else {
                this.c.add(num.intValue(), r0o);
                i = num.intValue();
            }
            notifyItemInserted(i);
        }
    }

    public final void T(r0o r0o) {
        Intrinsics.checkNotNullParameter(r0o, MapController.ITEM_LAYER_TAG);
        int size = this.c.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((r0o) this.c.get(i)).f9230a == r0o.f9230a) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0 && i < this.c.size()) {
            z = true;
        }
        if (z) {
            this.c.remove(i);
            notifyItemRemoved(i);
        }
    }

    public final void U(int i) {
        int i2 = 0;
        for (T t : this.c) {
            int i3 = i2 + 1;
            if (t.f9230a == i) {
                L(i2);
                return;
            }
            i2 = i3;
        }
    }

    public final void V(TextView textView) {
        ViewGroup.LayoutParams layoutParams;
        Context context = this.o;
        Resources resources = context.getResources();
        int i = R$dimen.spring_festival_watermark_icon_text_padding;
        float dimension = resources.getDimension(i);
        float dimension2 = context.getResources().getDimension(i);
        if (textView != null) {
            layoutParams = textView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMarginStart((int) dimension);
        layoutParams2.setMarginEnd((int) dimension2);
        textView.setLayoutParams(layoutParams2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01d1, code lost:
        if (r6 != null) goto L_0x01d5;
     */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder r18, int r19, com.oplus.aiunit.vision.r0o r20) {
        /*
        // Method dump skipped, instructions count: 808
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter.z(com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1):void");
    }

    /* compiled from: WatermarkMasterTypeAdapter.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$WatermarkTypeSelectableAnimation\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,630:1\n54#2:631\n95#2,14:632\n32#2:646\n95#2,14:647\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$WatermarkTypeSelectableAnimation\n*L\n545#1:631\n545#1:632,14\n550#1:646\n550#1:647,14\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements mla {

        /* renamed from: a  reason: collision with root package name */
        public boolean f15091a;
        public h3a b;
        public int c;
        public Drawable d;
        public Drawable e;
        public Drawable f;
        public Drawable g;

        public final Drawable b(int i) {
            if (i == 1) {
                if (this.f == null) {
                    this.f = this.d;
                }
                return this.f;
            } else if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (this.f == null) {
                            this.f = null;
                        }
                        return this.f;
                    } else if (i != 5) {
                        return null;
                    }
                }
                if (this.g == null) {
                    Drawable drawable = this.e;
                    if (drawable != null) {
                        drawable.setAlpha(85);
                    }
                    this.g = this.e;
                }
                return this.g;
            } else {
                if (this.g == null) {
                    this.g = this.e;
                }
                return this.g;
            }
        }

        public final void d(int i, int i2) {
            int i3;
            long j;
            if (this.b != null) {
                int i4 = 0;
                if (i2 != 1) {
                    i3 = 0;
                } else {
                    i3 = 255;
                }
                if (i == 1) {
                    i4 = 255;
                }
                ValueAnimator ofInt = ValueAnimator.ofInt(i3, i4);
                if (i == 1) {
                    j = 280;
                } else if (i != 2) {
                    j = 0;
                } else {
                    j = 150;
                }
                ofInt.setDuration(j);
                ofInt.setInterpolator(new COUIEaseInterpolator());
                ofInt.addUpdateListener(new hk2(this, 1));
                Intrinsics.checkNotNull(ofInt);
                ofInt.addListener(new C0963a(this));
                ofInt.addListener(new b(this));
                ofInt.start();
            }
        }

        public final void g(Drawable drawable) {
            h3a h3a = this.b;
            if (h3a != null) {
                h3a.z(drawable);
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void i(EditorAnimViewHolder editorAnimViewHolder) {
            this.b = editorAnimViewHolder;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final boolean isSelected() {
            if (this.c == 1) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void setSelectedState(int i) {
            if (this.b != null) {
                int i2 = this.c;
                if (i2 == 0 || !this.f15091a) {
                    Drawable b2 = b(i);
                    if (b2 != null) {
                        g(b2);
                    }
                } else if (i != i2) {
                    d(i, i2);
                }
                this.c = i;
            }
        }

        @Override // com.oplus.aiunit.vision.mla
        public final void v(boolean z) {
            this.f15091a = z;
        }

        @Override // com.oplus.aiunit.vision.krj
        public final void y(int i, Drawable drawable) {
            Intrinsics.checkNotNullParameter(drawable, "drawable");
            if (this.b != null) {
                int i2 = this.c;
                if (i2 == 0 || !this.f15091a) {
                    g(drawable);
                } else if (i != i2) {
                    d(i, i2);
                }
                this.c = i;
            }
        }

        /* compiled from: Animator.kt */
        @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$1\n+ 4 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$WatermarkTypeSelectableAnimation\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n96#3:139\n546#4,4:140\n97#5:144\n*E\n"})
        /* renamed from: com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0963a implements Animator.AnimatorListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f15092a;

            public C0963a(a aVar) {
                this.f15092a = aVar;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                a aVar = this.f15092a;
                Drawable b = aVar.b(aVar.c);
                if (b != null) {
                    aVar.g(b);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        /* compiled from: Animator.kt */
        @SourceDebugExtension({"SMAP\nAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$listener$1\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$4\n+ 3 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$WatermarkTypeSelectableAnimation\n+ 4 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$3\n+ 5 Animator.kt\nandroidx/core/animation/AnimatorKt$addListener$2\n*L\n1#1,137:1\n99#2:138\n551#3,4:139\n98#4:143\n97#5:144\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class b implements Animator.AnimatorListener {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ a f15093a;

            public b(a aVar) {
                this.f15093a = aVar;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                a aVar = this.f15093a;
                Drawable b = aVar.b(aVar.c);
                if (b != null) {
                    aVar.g(b);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }

        @Override // com.oplus.aiunit.vision.qz9
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        }
    }
}
