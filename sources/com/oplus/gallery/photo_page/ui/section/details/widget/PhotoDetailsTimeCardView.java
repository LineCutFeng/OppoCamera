package com.oplus.gallery.photo_page.ui.section.details.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.adj;
import com.oplus.aiunit.vision.arf;
import com.oplus.aiunit.vision.d7c;
import com.oplus.aiunit.vision.j60;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n8a;
import com.oplus.aiunit.vision.oe5;
import com.oplus.aiunit.vision.pe5;
import com.oplus.aiunit.vision.v7c;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.xmf;
import com.oplus.aiunit.vision.yxh;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.oplus.gallery.framework.abilities.map.IMapAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.R$drawable;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.AutoEndMarqueeTextView;
import com.support.appcompat.R$color;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoDetailsTimeCardView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001:\u0001#J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004H\u0002R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006$"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView;", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsBaseCardView;", "", "getLayoutId", "", "canShow", "", "setCanVLineShow$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(Z)V", "setCanVLineShow", "Lcom/oplus/aiunit/vision/n8a;", "stateGetter", "setIDisplayStateGetter", "Lcom/oplus/aiunit/vision/pe5;", "inputMapPageManagerPool", "setMapPool", "needShowMap", "setupMapLayoutVisibility", "setupMapCoverVisibility", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$a;", "y", "Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$a;", "getMapClickListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "()Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$a;", "setMapClickListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease", "(Lcom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$a;)V", "mapClickListener", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "Lkotlin/Lazy;", "getMapAuthorized", "()Z", "mapAuthorized", "B", "getCanShowMap", "canShowMap", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoDetailsTimeCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,763:1\n262#2,2:764\n262#2,2:766\n262#2,2:768\n262#2,2:770\n262#2,2:772\n262#2,2:774\n262#2,2:776\n262#2,2:778\n36#3:780\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView\n*L\n303#1:764,2\n331#1:766,2\n333#1:768,2\n346#1:770,2\n369#1:772,2\n387#1:774,2\n448#1:776,2\n475#1:778,2\n485#1:780\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoDetailsTimeCardView extends PhotoDetailsBaseCardView {
    public static final /* synthetic */ int P = 0;
    public double[] A;
    public final Lazy B;
    public final boolean C;
    public final boolean D;
    public final adj E;
    public final e F;
    public xmf G;
    public boolean H;
    public n8a O;
    public TextView j;
    public ImageView k;
    public TextView l;
    public AutoEndMarqueeTextView m;
    public TextView n;
    public View o;
    public MapContainerLayout p;
    public FrameLayout q;
    public ImageView r;
    public ObjectAnimator s;
    public oe5 t;
    public ImageView u;
    public TextView v;
    public pe5 w;
    public Lifecycle x;
    public a y;
    public final Lazy z;

    /* compiled from: PhotoDetailsTimeCardView.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void onClick();
    }

    /* compiled from: PhotoDetailsTimeCardView.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14371a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14371a = iArr;
        }
    }

    /* compiled from: PhotoDetailsTimeCardView.kt */
    @SourceDebugExtension({"SMAP\nPhotoDetailsTimeCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$canShowMap$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,763:1\n29#2:764\n81#3:765\n*S KotlinDebug\n*F\n+ 1 PhotoDetailsTimeCardView.kt\ncom/oplus/gallery/photo_page/ui/section/details/widget/PhotoDetailsTimeCardView$canShowMap$2\n*L\n163#1:764\n163#1:765\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r4v5 */
        /* JADX WARN: Type inference failed for: r4v7 */
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context applicationContext = this.$context.getApplicationContext();
            Throwable th = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : th;
            AutoCloseable a2 = galleryApplication != 0 ? galleryApplication.a(IMapAbility.class) : th;
            try {
                IMapAbility iMapAbility = (IMapAbility) a2;
                boolean z = false;
                if (iMapAbility != null && iMapAbility.z8()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: PhotoDetailsTimeCardView.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PhotoDetailsTimeCardView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoDetailsTimeCardView photoDetailsTimeCardView) {
            super(0);
            this.this$0 = photoDetailsTimeCardView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return Boolean.valueOf(v7c.a.a(context));
        }
    }

    /* compiled from: PhotoDetailsTimeCardView.kt */
    /* loaded from: classes9.dex */
    public static final class e implements IMapAbility.i {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoDetailsTimeCardView f14372a;
        public final /* synthetic */ Context b;

        public e(PhotoDetailsTimeCardView photoDetailsTimeCardView, Context context) {
            this.f14372a = photoDetailsTimeCardView;
            this.b = context;
        }

        @Override // com.oplus.gallery.framework.abilities.map.IMapAbility.i
        public final void a(IMapAbility.j jVar, Bitmap bitmap, int i) {
            boolean z;
            Intrinsics.checkNotNullParameter(jVar, SearchProtocol.ARG_REQUEST);
            PhotoDetailsTimeCardView photoDetailsTimeCardView = this.f14372a;
            if (photoDetailsTimeCardView.C) {
                kg8.b("PhotoDetailsTimeCardView", 3, "onBitmapReturn bitmap " + bitmap + ", code " + i + ", request " + jVar);
            }
            xmf photoDetails = photoDetailsTimeCardView.getPhotoDetails();
            if (photoDetails == null || jVar.b.F() != photoDetails.e.F()) {
                z = false;
            } else {
                z = true;
            }
            if (z && bitmap != null && i == 0) {
                if (photoDetailsTimeCardView.u == null) {
                    ImageView imageView = new ImageView(this.b);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    imageView.setLayoutParams(layoutParams);
                    imageView.setClickable(false);
                    imageView.setFocusable(false);
                    imageView.setContentDescription(null);
                    imageView.setVisibility(8);
                    photoDetailsTimeCardView.u = imageView;
                }
                ImageView imageView2 = photoDetailsTimeCardView.u;
                if (imageView2 != null) {
                    imageView2.setImageBitmap(bitmap);
                    imageView2.setVisibility(0);
                    MapContainerLayout mapContainerLayout = photoDetailsTimeCardView.p;
                    if (mapContainerLayout != null) {
                        mapContainerLayout.addView(imageView2);
                    }
                }
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsTimeCardView(Context context) {
        this(context, null, 0, 14, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean getCanShowMap() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    private final boolean getMapAuthorized() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        if (r0 == true) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void setupMapCoverVisibility(boolean r6) {
        /*
            r5 = this;
            com.oplus.aiunit.vision.oe5 r0 = r5.t
            r1 = 0
            if (r0 == 0) goto L_0x0014
            java.lang.String r0 = r0.f8008a
            int r0 = r0.length()
            r2 = 1
            if (r0 <= 0) goto L_0x0010
            r0 = r2
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            if (r0 != r2) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r2 = r1
        L_0x0015:
            boolean r0 = r5.C
            if (r0 == 0) goto L_0x0041
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "setupMapCoverVisibility this "
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r3 = " mapPageManager "
            r0.append(r3)
            com.oplus.aiunit.vision.oe5 r3 = r5.t
            r0.append(r3)
            java.lang.String r3 = " config needShowMap "
            r0.append(r3)
            r0.append(r6)
            java.lang.String r3 = ", hasAlreadyBindData "
            r0.append(r3)
            java.lang.String r3 = "PhotoDetailsTimeCardView"
            r4 = 3
            com.oplus.aiunit.vision.al2.b(r0, r2, r3, r4)
        L_0x0041:
            r0 = 8
            if (r6 == 0) goto L_0x0059
            if (r2 != 0) goto L_0x0050
            android.widget.ImageView r6 = r5.r
            if (r6 != 0) goto L_0x004c
            goto L_0x0061
        L_0x004c:
            r6.setVisibility(r1)
            goto L_0x0061
        L_0x0050:
            android.widget.ImageView r6 = r5.r
            if (r6 != 0) goto L_0x0055
            goto L_0x0061
        L_0x0055:
            r6.setVisibility(r0)
            goto L_0x0061
        L_0x0059:
            android.widget.ImageView r6 = r5.r
            if (r6 != 0) goto L_0x005e
            goto L_0x0061
        L_0x005e:
            r6.setVisibility(r0)
        L_0x0061:
            android.widget.ImageView r5 = r5.r
            if (r5 == 0) goto L_0x006a
            r6 = 1065353216(0x3f800000, float:1.0)
            r5.setAlpha(r6)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView.setupMapCoverVisibility(boolean):void");
    }

    private final void setupMapLayoutVisibility(boolean z) {
        boolean z2;
        int i;
        FrameLayout frameLayout = this.q;
        int i2 = 8;
        if (frameLayout != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            frameLayout.setVisibility(i);
        }
        View view = this.o;
        if (view != null) {
            if (z || !this.H) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                i2 = 0;
            }
            view.setVisibility(i2);
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void a() {
        AutoEndMarqueeTextView autoEndMarqueeTextView = this.m;
        if (autoEndMarqueeTextView != null) {
            autoEndMarqueeTextView.setOnClickListener(new j60(this, 1));
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void b() {
        this.j = (TextView) getView().findViewById(R$id.tv_date);
        this.k = (ImageView) getView().findViewById(R$id.iv_cloud);
        this.l = (TextView) getView().findViewById(R$id.tv_full_name);
        AutoEndMarqueeTextView autoEndMarqueeTextView = (AutoEndMarqueeTextView) getView().findViewById(R$id.tv_adjust);
        this.m = autoEndMarqueeTextView;
        if (autoEndMarqueeTextView != null) {
            int i = AutoEndMarqueeTextView.f;
            autoEndMarqueeTextView.b(2, null);
        }
        this.n = (TextView) getView().findViewById(R$id.tv_address);
        this.o = getView().findViewById(R$id.v_line);
        this.p = (MapContainerLayout) getView().findViewById(R$id.detail_map_container);
        this.q = (FrameLayout) getView().findViewById(R$id.map_layout);
        this.r = (ImageView) getView().findViewById(R$id.map_forground_img);
        if (this.D) {
            MapContainerLayout mapContainerLayout = this.p;
            if (mapContainerLayout != null) {
                mapContainerLayout.setBackgroundColor(getContext().getResources().getColor(R$color.Blue40, null));
            }
            FrameLayout frameLayout = this.q;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(getContext().getResources().getColor(R$color.Green30, null));
            }
        }
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            AutoEndMarqueeTextView autoEndMarqueeTextView = this.m;
            if (autoEndMarqueeTextView != null) {
                autoEndMarqueeTextView.setTextColor(ContextCompat.getColor(getContext(), com.oplus.gallery.photo_page.R$color.photopage_details_adjust_blue_night));
            }
            AutoEndMarqueeTextView autoEndMarqueeTextView2 = this.m;
            if (autoEndMarqueeTextView2 != null) {
                autoEndMarqueeTextView2.setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_bg_photo_details_adjust_gray_night));
            }
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_cloud_night));
            }
        } else {
            AutoEndMarqueeTextView autoEndMarqueeTextView3 = this.m;
            if (autoEndMarqueeTextView3 != null) {
                autoEndMarqueeTextView3.setTextColor(ContextCompat.getColor(getContext(), com.oplus.gallery.photo_page.R$color.photopage_details_adjust_blue));
            }
            AutoEndMarqueeTextView autoEndMarqueeTextView4 = this.m;
            if (autoEndMarqueeTextView4 != null) {
                autoEndMarqueeTextView4.setBackgroundDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_bg_photo_details_adjust_gray));
            }
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setImageDrawable(ContextCompat.getDrawable(getContext(), R$drawable.photopage_ic_details_cloud));
            }
        }
        View view = this.o;
        if (view != null) {
            view.setBackgroundColor(getLineColor());
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextColor(getNormalTextColor());
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setTextColor(getNormalTextColor());
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(getNormalTextColor());
        }
        TextView textView4 = this.n;
        if (textView4 != null) {
            textView4.setTextColor(getNormalTextColor());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00a0, code lost:
        if (r4 == false) goto L_0x00a3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x011c  */
    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(com.oplus.aiunit.vision.xmf r15) {
        /*
        // Method dump skipped, instructions count: 369
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView.f(com.oplus.aiunit.vision.xmf):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03c5, code lost:
        if (r5 == true) goto L_0x03c9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(com.oplus.aiunit.vision.xmf r18, java.lang.String r19) {
        /*
        // Method dump skipped, instructions count: 1210
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsTimeCardView.g(com.oplus.aiunit.vision.xmf, java.lang.String):void");
    }

    @Override // com.oplus.gallery.photo_page.ui.section.details.widget.PhotoDetailsBaseCardView
    public int getLayoutId() {
        return R$layout.photo_details_time_card;
    }

    public final a getMapClickListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease() {
        return this.y;
    }

    public final boolean h(arf arf) {
        if (arf.e == null || !getMapAuthorized() || !getCanShowMap() || !vid.d()) {
            return false;
        }
        return true;
    }

    public final void i(String str) {
        Boolean bool;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "entrance");
        if (this.C) {
            StringBuilder a2 = yxh.a("recycleMapView entrance ", str, " mapPageManager ");
            a2.append(this.t);
            a2.append(", this ");
            a2.append(this);
            kg8.b("PhotoDetailsTimeCardView", 3, a2.toString());
        }
        oe5 oe5 = this.t;
        if (oe5 != null) {
            oe5.c();
            pe5 pe5 = this.w;
            if (pe5 != null) {
                Intrinsics.checkNotNullParameter(oe5, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
                synchronized (pe5) {
                    if (pe5.b.size() < pe5.f8459a) {
                        oe5.b = 2;
                        pe5.b.add(oe5);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (pe5.c) {
                        kg8.b("DetailMapPageManagerPool", 3, "recycle this " + pe5 + " input " + oe5 + ", result " + z + ", poolsize " + pe5.a());
                    }
                }
                bool = Boolean.valueOf(z);
            } else {
                bool = null;
            }
            if (this.C) {
                kg8.b("PhotoDetailsTimeCardView", 3, "recycleMapView to pool[" + this.w + "] mapPageManager " + this.t + ", recycled " + bool);
            }
            this.t = null;
        }
        MapContainerLayout mapContainerLayout = this.p;
        if (mapContainerLayout != null) {
            mapContainerLayout.setVisibility(8);
        }
        xmf photoDetails = getPhotoDetails();
        if (photoDetails != null) {
            boolean h = h(photoDetails.f);
            setupMapLayoutVisibility(h);
            setupMapCoverVisibility(h);
        }
    }

    public final void j() {
        if (this.C) {
            kg8.b("PhotoDetailsTimeCardView", 3, "refreshMapContainer photoDetails " + getPhotoDetails() + ", this " + this + ", mapPageManager " + this.t);
        }
        xmf photoDetails = getPhotoDetails();
        if (photoDetails != null) {
            boolean h = h(photoDetails.f);
            setupMapLayoutVisibility(h);
            setupMapCoverVisibility(h);
            g(photoDetails, "refreshMapContainer");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        kg8.b("PhotoDetailsTimeCardView", 3, "onAttachedToWindow this " + this);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        kg8.b("PhotoDetailsTimeCardView", 3, "onDetachedFromWindow this " + this);
        super.onDetachedFromWindow();
    }

    public final void setCanVLineShow$photo_page_opporealmeDeviceallDomesticApilevelallRelease(boolean z) {
        View view;
        this.H = z;
        if (!z && (view = this.o) != null) {
            view.setVisibility(8);
        }
    }

    public final void setIDisplayStateGetter(n8a n8a) {
        this.O = n8a;
    }

    public final void setMapClickListener$photo_page_opporealmeDeviceallDomesticApilevelallRelease(a aVar) {
        this.y = aVar;
    }

    public final void setMapPool(pe5 pe5) {
        Intrinsics.checkNotNullParameter(pe5, "inputMapPageManagerPool");
        this.w = pe5;
    }

    @Override // android.view.View, java.lang.Object
    public final String toString() {
        return "PhotoDetailsTimeCardView@" + hashCode();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsTimeCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsTimeCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PhotoDetailsTimeCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhotoDetailsTimeCardView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = LazyKt.lazy(new d(this));
        this.B = LazyKt.lazy(new c(context));
        this.C = d7c.a();
        this.D = ((Boolean) d7c.b.getValue()).booleanValue();
        this.E = new adj(this, 1);
        this.F = new e(this, context);
        this.H = true;
    }
}
