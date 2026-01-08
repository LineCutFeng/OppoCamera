package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AlbumViewDataBinding.kt */
@SourceDebugExtension({"SMAP\nAlbumViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumViewDataBinding.kt\ncom/oplus/gallery/business_lib/ui/view/AlbumViewDataBinding\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n1#2:364\n*E\n"})
/* loaded from: classes8.dex */
public class wm0 extends ch0<vbb> {
    public static final /* synthetic */ int z = 0;
    public final Function1<Integer, Integer> g;
    public final Function1<Integer, AutoCloseable> h;
    public final js4 i;
    public final Function0<String> j;
    public final Function0<Boolean> k;
    public final Function0<Boolean> l;
    public final int m;
    public final Drawable n;
    public mq0 o;
    public WeakReference<Bitmap> p;
    public SlotView q;
    public long r;
    public long s;
    public int t;
    public int u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    /* compiled from: AlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Drawable> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Drawable invoke() {
            return this.$context.getResources().getDrawable(R$drawable.base_icon_albumfavorite_small, null);
        }
    }

    /* compiled from: AlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isChecked;
        final /* synthetic */ wm0 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z, wm0 wm0) {
            super(0);
            this.$isChecked = z;
            this.this$0 = wm0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[refreshEditState] isChecked=");
            sb.append(this.$isChecked);
            sb.append(", viewData=[");
            wm0 wm0 = this.this$0;
            int i = wm0.z;
            sb.append(wm0.i().getTag());
            sb.append(']');
            return sb.toString();
        }
    }

    /* compiled from: AlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_list_slot_view_type_icon_live_photo_margin_start));
        }
    }

    /* compiled from: AlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_list_slot_view_type_icon_live_photo_tag_rect_margin_bottom));
        }
    }

    /* compiled from: AlbumViewDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(this.$context.getResources().getDimensionPixelSize(R$dimen.base_list_slot_view_type_icon_live_photo_wh));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.AutoCloseable> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wm0(Context context, ina ina, Function1<? super Integer, Integer> function1, Function1<? super Integer, ? extends AutoCloseable> function12, js4 js4, Function0<String> function0, Function0<Boolean> function02, Function0<Boolean> function03, int i) {
        super(context, ina);
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function02, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function03, "checkboxAnimEnableGet");
        this.g = function1;
        this.h = function12;
        this.i = js4;
        this.j = function0;
        this.k = function02;
        this.l = function03;
        this.m = i;
        Drawable drawable = null;
        if (ina != null) {
            ggl ggl = new ggl(ina.getStyle(StyleType.TYPE_RECT_THUMB_STYLE));
            int i3 = R$color.base_placeholder_color;
            Context context2 = this.f4837a;
            if (i != 0) {
                i2 = ContextCompat.getColor(context2, i);
            } else {
                i2 = ContextCompat.getColor(context2, i3);
            }
            drawable = ggl.d(ggl, new ColorDrawable(i2), null, 6);
        }
        this.n = drawable;
        this.v = LazyKt.lazy(new a(context));
        this.w = LazyKt.lazy(new e(context));
        this.x = LazyKt.lazy(new c(context));
        this.y = LazyKt.lazy(new d(context));
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void g(BaseViewHolder baseViewHolder) {
        Bitmap bitmap;
        Drawable drawable;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
        SlotView slotView = this.q;
        if (!(slotView == null || (drawable = slotView.o) == null)) {
            drawable.setState(new int[0]);
        }
        js4 js4 = this.i;
        if (js4 != null) {
            qd5 qd5 = (qd5) js4.f6019a.get(Integer.valueOf(this.u));
            if (qd5 != null) {
                qd5.f8930a = null;
            }
        }
        SlotView slotView2 = this.q;
        if (slotView2 != null) {
            slotView2.E = slotView2.w;
            slotView2.F = slotView2.x;
            slotView2.G = slotView2.y;
            slotView2.n0 = slotView2.z;
            slotView2.k0 = slotView2.A;
            slotView2.j0 = slotView2.B;
            slotView2.m0 = slotView2.C;
            slotView2.l0 = slotView2.D;
        }
        mq0 mq0 = this.o;
        if (mq0 != null) {
            kg8.e("CarouselComposeDrawable", "cancelTransition.", null);
            mq0.j.cancel();
        }
        this.o = null;
        WeakReference<Bitmap> weakReference = this.p;
        if (!(weakReference == null || (bitmap = weakReference.get()) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new xm0(bitmap, null), 2, null);
        }
        this.p = null;
    }

    @Override // com.oplus.aiunit.vision.bob
    public View j(ViewGroup viewGroup, int i) {
        SlotView slotView;
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.base_album_item, viewGroup, false);
        if (inflate instanceof SlotView) {
            slotView = (SlotView) inflate;
        } else {
            slotView = null;
        }
        if (slotView == null) {
            slotView = (SlotView) inflate.findViewById(R$id.base_album_item_img);
        }
        this.q = slotView;
        inflate.setForceDarkAllowed(false);
        t(null);
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void l() {
        vbb vbb;
        boolean z2;
        SlotView slotView = this.q;
        if (slotView != null) {
            Object tag = i().getTag();
            if (tag instanceof vbb) {
                vbb = (vbb) tag;
            } else {
                vbb = null;
            }
            if (vbb != null) {
                z2 = ew7.c(vbb);
            } else {
                z2 = false;
            }
            if (slotView.isChecked() != z2) {
                kg8.i("AlbumViewDataBinding", new b(z2, this), 2);
                m(z2, false);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final void m(boolean z2, boolean z3) {
        SlotView slotView = this.q;
        if (slotView != null) {
            slotView.setChecked(z2);
            js4 js4 = this.i;
            if (js4 != null) {
                int i = this.u;
                qd5 qd5 = new qd5(slotView, i, this.t, this.r, this.s, slotView.isChecked());
                Intrinsics.checkNotNullParameter(qd5, "descriptionRequest");
                js4.f6019a.put(Integer.valueOf(i), qd5);
                if (js4.f6019a.size() >= js4.b) {
                    LinkedHashMap linkedHashMap = js4.f6019a;
                    Intrinsics.checkNotNullParameter(linkedHashMap, "descriptionRequestMap");
                    if (!linkedHashMap.isEmpty()) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nsl(linkedHashMap, new LinkedHashMap(), null), 2, null);
                    }
                    js4.f6019a = new LinkedHashMap();
                }
            }
            if (!z3) {
                slotView.jumpDrawablesToCurrentState();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ch0
    public final void t(Drawable drawable) {
        SlotView slotView = this.q;
        if (slotView != null) {
            if (drawable == null) {
                drawable = this.n;
            }
            if (drawable != null) {
                slotView.setImageDrawable(drawable);
            }
        }
    }

    /* renamed from: v */
    public bob<vbb> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new wm0(context, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v3. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r3v1, types: [T] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x03d1, code lost:
        if (r2 != false) goto L_0x03d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x03d5, code lost:
        if (r4 == false) goto L_0x03d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x03d7, code lost:
        r6 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x03d8, code lost:
        r1.setMaskVisible(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03db, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0085, code lost:
        if ((r14 != null ? r14.d() : null) == null) goto L_0x0089;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02b5  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0260  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* renamed from: w */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder<com.oplus.aiunit.vision.vbb> r22, int r23, com.oplus.aiunit.vision.vbb r24) {
        /*
        // Method dump skipped, instructions count: 988
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wm0.e(com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder, int, com.oplus.aiunit.vision.vbb):void");
    }
}
