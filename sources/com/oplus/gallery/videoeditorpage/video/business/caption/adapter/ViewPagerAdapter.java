package com.oplus.gallery.videoeditorpage.video.business.caption.adapter;

import android.content.Context;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.jgl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.l13;
import com.oplus.aiunit.vision.m03;
import com.oplus.aiunit.vision.mv1;
import com.oplus.aiunit.vision.oel;
import com.oplus.aiunit.vision.pmn;
import com.oplus.aiunit.vision.t48;
import com.oplus.aiunit.vision.tvl;
import com.oplus.aiunit.vision.vj1;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.z4k;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.TextDecorationAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.DownloadItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.resource.ResourceManager;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextEffectsType;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextSelector;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewPagerAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapter$PageViewHolder;", "Lcom/oplus/aiunit/vision/m03;", "PageViewHolder", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nViewPagerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewPagerAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,935:1\n329#2,4:936\n215#3,2:940\n215#3,2:942\n215#3,2:944\n215#3,2:946\n1855#4,2:948\n*S KotlinDebug\n*F\n+ 1 ViewPagerAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapter\n*L\n159#1:936,4\n266#1:940,2\n351#1:942,2\n380#1:944,2\n407#1:946,2\n659#1:948,2\n*E\n"})
/* loaded from: classes11.dex */
public final class ViewPagerAdapter extends RecyclerView.Adapter<PageViewHolder> implements m03 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15721a;
    public final int b;
    public final List<PageType> c;
    public final l13 d;
    public final Context e;
    public MeicamCaption f;
    public final LinkedHashMap g = new LinkedHashMap();
    public final Set<String> h = SetsKt.mutableSetOf("REEJI-TaikoMagicGB-Flash", "FZZhaoGeYuanS", "FZShuangQuTiJF", "MFKeSong Bold");
    public final ResourceManager i;

    /* compiled from: ViewPagerAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/adapter/ViewPagerAdapter$PageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public final class PageViewHolder extends RecyclerView.ViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PageViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
    }

    /* compiled from: ViewPagerAdapter.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15722a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[PageType.values().length];
            try {
                iArr[PageType.PAGE_TYPE_STYLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PageType.PAGE_TYPE_FONT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PageType.PAGE_TYPE_TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PageType.PAGE_TYPE_STROKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PageType.PAGE_TYPE_SHADOW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PageType.PAGE_TYPE_BACKGROUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f15722a = iArr;
            int[] iArr2 = new int[TextEffectsType.values().length];
            try {
                iArr2[TextEffectsType.TRANSPARENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TextEffectsType.THICKNESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TextEffectsType.BLUR.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TextEffectsType.DISTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TextEffectsType.ANGLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TextEffectsType.CORNERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TextEffectsType.MARGIN.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            b = iArr2;
            int[] iArr3 = new int[TextDecoration.values().length];
            try {
                iArr3[TextDecoration.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[TextDecoration.ITALIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[TextDecoration.UNDERLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[TextDecoration.LINE_THROUGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            c = iArr3;
        }
    }

    /* compiled from: ViewPagerAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function2<String, DownloadItem, Unit> {
        final /* synthetic */ ViewPagerAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewPagerAdapter viewPagerAdapter) {
            super(2);
            this.this$0 = viewPagerAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, DownloadItem downloadItem) {
            invoke(str, downloadItem);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, DownloadItem downloadItem) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(downloadItem, MapController.ITEM_LAYER_TAG);
            MeicamCaption meicamCaption = this.this$0.f;
            if (meicamCaption != null) {
                if (!Intrinsics.areEqual(meicamCaption.getFontId(), downloadItem.getResourceId())) {
                    meicamCaption.setFontByFilePath(downloadItem.getLocalPath());
                    meicamCaption.setFontId(downloadItem.getResourceId());
                } else {
                    return;
                }
            }
            this.this$0.d.K();
        }
    }

    /* compiled from: ViewPagerAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function2<PageType, Integer, Unit> {
        final /* synthetic */ ViewPagerAdapter this$0;

        /* compiled from: ViewPagerAdapter.kt */
        /* loaded from: classes11.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f15723a;

            static {
                int[] iArr = new int[PageType.values().length];
                try {
                    iArr[PageType.PAGE_TYPE_STYLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PageType.PAGE_TYPE_FONT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15723a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewPagerAdapter viewPagerAdapter) {
            super(2);
            this.this$0 = viewPagerAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(PageType pageType, Integer num) {
            invoke(pageType, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PageType pageType, int i) {
            StylesAdapter stylesAdapter;
            FontsAdapter fontsAdapter;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            int i2 = a.f15723a[pageType.ordinal()];
            jgl jgl = null;
            t48 t48 = null;
            if (i2 == 1) {
                Object obj = this.this$0.g.get(pageType);
                if (obj instanceof jgl) {
                    jgl = (jgl) obj;
                }
                if (jgl != null && (stylesAdapter = jgl.j) != null) {
                    stylesAdapter.notifyItemChanged(i);
                }
            } else if (i2 == 2) {
                Object obj2 = this.this$0.g.get(pageType);
                if (obj2 instanceof t48) {
                    t48 = (t48) obj2;
                }
                if (t48 != null && (fontsAdapter = t48.j) != null) {
                    fontsAdapter.notifyItemChanged(i);
                }
            }
        }
    }

    /* compiled from: ViewPagerAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ StyleViewData $captionStyle;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(StyleViewData styleViewData, int i) {
            super(0);
            this.$captionStyle = styleViewData;
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "styleChanged captionStyle:" + this.$captionStyle.getLocalPath() + ", position:" + this.$position;
        }
    }

    /* compiled from: ViewPagerAdapter.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function2<String, DownloadItem, Unit> {
        final /* synthetic */ StyleViewData $captionStyle;
        final /* synthetic */ ViewPagerAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ViewPagerAdapter viewPagerAdapter, StyleViewData styleViewData) {
            super(2);
            this.this$0 = viewPagerAdapter;
            this.$captionStyle = styleViewData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, DownloadItem downloadItem) {
            invoke(str, downloadItem);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, DownloadItem downloadItem) {
            Unit unit;
            FontsAdapter fontsAdapter;
            Intrinsics.checkNotNullParameter(str, "assetPackageId");
            Intrinsics.checkNotNullParameter(downloadItem, MapController.ITEM_LAYER_TAG);
            ViewPagerAdapter viewPagerAdapter = this.this$0;
            MeicamCaption meicamCaption = viewPagerAdapter.f;
            l13 l13 = viewPagerAdapter.d;
            StyleViewData styleViewData = null;
            t48 t48 = null;
            if (meicamCaption != null) {
                StyleViewData styleViewData2 = this.$captionStyle;
                if (!Intrinsics.areEqual(meicamCaption.getStyleId(), downloadItem.getResourceId())) {
                    if (meicamCaption.getCaptionType() == styleViewData2.getCaptionType()) {
                        if (!Intrinsics.areEqual(meicamCaption.getCaptionStyleId(), str)) {
                            meicamCaption.setCaptionStyleId(str);
                        }
                        meicamCaption.setStyleId(downloadItem.getResourceId());
                    } else {
                        MeicamCaption y = l13.y(styleViewData2.getCaptionType(), str);
                        if (y != null) {
                            y.setStyleId(downloadItem.getResourceId());
                        }
                    }
                    StyleViewData styleViewData3 = downloadItem instanceof StyleViewData ? (StyleViewData) downloadItem : null;
                    FontViewData fontViewData = styleViewData3 != null ? styleViewData3.getFontViewData() : null;
                    if (fontViewData != null) {
                        meicamCaption.setFontByFilePath(fontViewData.getLocalPath());
                        meicamCaption.setFontId(fontViewData.getResourceId());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        meicamCaption.setFontByFilePath("");
                        meicamCaption.setFontId("videoeditor_caption_font_oppo_sans_builtin");
                    }
                    Object obj = viewPagerAdapter.g.get(PageType.PAGE_TYPE_FONT);
                    if (obj instanceof t48) {
                        t48 = (t48) obj;
                    }
                    if (!(t48 == null || (fontsAdapter = t48.j) == null)) {
                        fontsAdapter.B(-1);
                        if (fontViewData != null) {
                            Iterator it = fontsAdapter.c.iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                FontViewData fontViewData2 = (FontViewData) next;
                                if (Intrinsics.areEqual(fontViewData.getResourceId(), fontViewData2.getResourceId())) {
                                    fontsAdapter.B(i);
                                    fontViewData2.setDownloadState(fontViewData.getDownloadState());
                                    fontViewData2.setProgress(fontViewData.getProgress());
                                    fontViewData2.setLocalPath(fontViewData.getLocalPath());
                                }
                                i = i2;
                            }
                        }
                        if (fontsAdapter.f == -1) {
                            fontsAdapter.B(0);
                        }
                    }
                    l13.K();
                } else {
                    return;
                }
            } else {
                if (downloadItem instanceof StyleViewData) {
                    styleViewData = (StyleViewData) downloadItem;
                }
                if (styleViewData != null) {
                    viewPagerAdapter.f = l13.l(styleViewData, str);
                }
            }
            ViewPagerAdapter viewPagerAdapter2 = this.this$0;
            MeicamCaption meicamCaption2 = viewPagerAdapter2.f;
            if (meicamCaption2 != null) {
                for (Map.Entry entry : viewPagerAdapter2.g.entrySet()) {
                    viewPagerAdapter2.z(meicamCaption2, (PageType) entry.getKey(), (mv1) entry.getValue());
                }
            }
            this.this$0.d.A();
        }
    }

    public ViewPagerAdapter(Context context, boolean z, int i, List<PageType> list, LifecycleCoroutineScope lifecycleCoroutineScope, l13 l13) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "pageTypes");
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "captionScope");
        Intrinsics.checkNotNullParameter(l13, "operationListener");
        this.f15721a = z;
        this.b = i;
        this.c = list;
        this.d = l13;
        this.e = context;
        this.i = new ResourceManager(context, lifecycleCoroutineScope, new c(this));
    }

    public final void A(int i) {
        MeicamCaption meicamCaption;
        if (i >= 0) {
            List<PageType> list = this.c;
            if (i < list.size() && (meicamCaption = this.f) != null) {
                PageType pageType = list.get(i);
                mv1 mv1 = (mv1) this.g.get(pageType);
                if (mv1 != null) {
                    z(meicamCaption, pageType, mv1);
                }
            }
        }
    }

    public final void B(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (!this.f15721a) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (yfj.v(context)) {
                    Context context2 = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    layoutParams.width = yfj.t(this.e.getResources().getDisplayMetrics().widthPixels, context2);
                    view.setLayoutParams(layoutParams);
                    return;
                }
            }
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.oplus.aiunit.vision.m03
    public final void g(PageType pageType, StyleViewData styleViewData, int i) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(styleViewData, "captionStyle");
        kg8.c("ViewPagerAdapter", 3, new d(styleViewData, i));
        if (pageType == PageType.PAGE_TYPE_STYLE) {
            this.i.applyCaptionStyle(styleViewData, i, new e(this, styleViewData));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).getValue();
    }

    @Override // com.oplus.aiunit.vision.m03
    public final void i(PageType pageType, String str) {
        float f;
        tvl tvl;
        MeicamCaption meicamCaption;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(str, "colorHexString");
        boolean areEqual = Intrinsics.areEqual(str, ColorItem.CLEAR_COLOR_HEX_STRING);
        int i = a.f15722a[pageType.ordinal()];
        if (i == 3) {
            MeicamCaption meicamCaption2 = this.f;
            if (meicamCaption2 != null) {
                if (areEqual) {
                    meicamCaption2.clearTextColorEffect(MeicamCaption.TextEffectType.TEXT, ColorItem.CLEAR_COLOR_HEX_STRING);
                } else {
                    String textColor = meicamCaption2.getTextColor();
                    Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
                    f = (float) pmn.e(textColor);
                    meicamCaption2.setTextColor(pmn.c(f, str));
                }
            }
            f = 0.0f;
        } else if (i == 4) {
            MeicamCaption meicamCaption3 = this.f;
            if (meicamCaption3 != null) {
                meicamCaption3.setOutlineSelectNone(areEqual);
                if (areEqual) {
                    meicamCaption3.clearTextColorEffect(MeicamCaption.TextEffectType.STROKE, ColorItem.CLEAR_COLOR_HEX_STRING);
                    meicamCaption3.setOutlineColor(ColorItem.CLEAR_COLOR_HEX_STRING);
                } else {
                    f = meicamCaption3.getOutlineAlpha();
                    meicamCaption3.setOutlineColor(pmn.c(f, str));
                    meicamCaption3.setDrawOutline(!areEqual);
                }
            }
            f = 0.0f;
        } else if (i != 5) {
            if (i == 6 && (meicamCaption = this.f) != null) {
                meicamCaption.setBackgroundSelectNone(areEqual);
                if (areEqual) {
                    meicamCaption.clearTextColorEffect(MeicamCaption.TextEffectType.BACKGROUND, ColorItem.CLEAR_COLOR_HEX_STRING);
                    meicamCaption.setBackgroundColor(ColorItem.CLEAR_COLOR_HEX_STRING);
                } else {
                    f = meicamCaption.getBackgroundAlpha();
                    meicamCaption.setBackgroundColor(pmn.c(f, str));
                    meicamCaption.setDrawBackground(!areEqual);
                }
            }
            f = 0.0f;
        } else {
            MeicamCaption meicamCaption4 = this.f;
            if (meicamCaption4 != null) {
                meicamCaption4.setShadowSelectNone(areEqual);
                if (areEqual) {
                    meicamCaption4.clearTextColorEffect(MeicamCaption.TextEffectType.SHADOW, ColorItem.CLEAR_COLOR_HEX_STRING);
                    meicamCaption4.setShadowColor(ColorItem.CLEAR_COLOR_HEX_STRING);
                } else {
                    f = meicamCaption4.getShadowAlpha();
                    meicamCaption4.setShadowColor(pmn.c(f, str));
                    meicamCaption4.setDrawShadow(!areEqual);
                }
            }
            f = 0.0f;
        }
        Object obj = this.g.get(pageType);
        if (obj instanceof tvl) {
            tvl = (tvl) obj;
        } else {
            tvl = null;
        }
        if (areEqual) {
            if (tvl != null) {
                tvl.j(false);
            }
        } else if (tvl != null) {
            tvl.j(true);
            tvl.l(TextEffectsType.TRANSPARENT, (int) f);
        }
        this.d.K();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(PageViewHolder pageViewHolder, int i) {
        Intrinsics.checkNotNullParameter(pageViewHolder, "holder");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final PageViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        PageViewHolder pageViewHolder;
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.videoeditor_caption_styles_fonts_layout, viewGroup, false);
        Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) inflate;
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.videoeditor_caption_text_effects_layout, viewGroup, false);
        Intrinsics.checkNotNull(inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) inflate2;
        LinearLayout linearLayout = (LinearLayout) viewGroup3.findViewById(R$id.text_effects_linearlayout_container);
        if (linearLayout != null) {
            B(linearLayout);
        }
        ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i2 = this.b;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i2);
            viewGroup3.setLayoutParams(marginLayoutParams);
        }
        int value = PageType.PAGE_TYPE_STYLE.getValue();
        LinkedHashMap linkedHashMap = this.g;
        ResourceManager resourceManager = this.i;
        boolean z = this.f15721a;
        List<PageType> list = this.c;
        if (i == value) {
            mv1 mv1 = (mv1) linkedHashMap.get(list.get(i));
            if (mv1 != null) {
                mv1.e();
            }
            PageType pageType = list.get(i);
            jgl jgl = new jgl(z, i2, resourceManager, list.get(i));
            jgl.h(viewGroup2);
            jgl.c = this;
            linkedHashMap.put(pageType, jgl);
            pageViewHolder = new PageViewHolder(viewGroup2);
        } else if (i == PageType.PAGE_TYPE_FONT.getValue()) {
            mv1 mv12 = (mv1) linkedHashMap.get(list.get(i));
            if (mv12 != null) {
                mv12.e();
            }
            PageType pageType2 = list.get(i);
            t48 t48 = new t48(z, i2, resourceManager, list.get(i));
            t48.h(viewGroup2);
            t48.c = this;
            linkedHashMap.put(pageType2, t48);
            pageViewHolder = new PageViewHolder(viewGroup2);
        } else if (i == PageType.PAGE_TYPE_TEXT.getValue()) {
            mv1 mv13 = (mv1) linkedHashMap.get(list.get(i));
            if (mv13 != null) {
                mv13.e();
            }
            PageType pageType3 = list.get(i);
            TextSelector textSelector = new TextSelector(list.get(i));
            textSelector.h(viewGroup3);
            textSelector.c = this;
            linkedHashMap.put(pageType3, textSelector);
            pageViewHolder = new PageViewHolder(viewGroup3);
        } else if (i == PageType.PAGE_TYPE_STROKE.getValue()) {
            mv1 mv14 = (mv1) linkedHashMap.get(list.get(i));
            if (mv14 != null) {
                mv14.e();
            }
            PageType pageType4 = list.get(i);
            oel oel = new oel(list.get(i));
            oel.h(viewGroup3);
            oel.c = this;
            linkedHashMap.put(pageType4, oel);
            pageViewHolder = new PageViewHolder(viewGroup3);
        } else if (i == PageType.PAGE_TYPE_SHADOW.getValue()) {
            mv1 mv15 = (mv1) linkedHashMap.get(list.get(i));
            if (mv15 != null) {
                mv15.e();
            }
            PageType pageType5 = list.get(i);
            z4k z4k = new z4k(list.get(i));
            z4k.h(viewGroup3);
            z4k.c = this;
            linkedHashMap.put(pageType5, z4k);
            pageViewHolder = new PageViewHolder(viewGroup3);
        } else if (i == PageType.PAGE_TYPE_BACKGROUND.getValue()) {
            mv1 mv16 = (mv1) linkedHashMap.get(list.get(i));
            if (mv16 != null) {
                mv16.e();
            }
            PageType pageType6 = list.get(i);
            vj1 vj1 = new vj1(list.get(i));
            vj1.h(viewGroup3);
            vj1.c = this;
            linkedHashMap.put(pageType6, vj1);
            pageViewHolder = new PageViewHolder(viewGroup3);
        } else {
            pageViewHolder = new PageViewHolder(new View(viewGroup.getContext()));
        }
        A(i);
        return pageViewHolder;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(PageViewHolder pageViewHolder) {
        PageViewHolder pageViewHolder2 = pageViewHolder;
        Intrinsics.checkNotNullParameter(pageViewHolder2, "holder");
        super.onViewAttachedToWindow(pageViewHolder2);
        A(pageViewHolder2.getBindingAdapterPosition());
    }

    @Override // com.oplus.aiunit.vision.m03
    public final void p(PageType pageType, TextEffectsType textEffectsType, float f) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(textEffectsType, "effectType");
        MeicamCaption meicamCaption = this.f;
        if (meicamCaption != null && pageType != PageType.PAGE_TYPE_STYLE && pageType != PageType.PAGE_TYPE_FONT) {
            int i = a.f15722a[pageType.ordinal()];
            if (i != 3) {
                if (i == 4) {
                    meicamCaption.setDrawOutline(true);
                    int i2 = a.b[textEffectsType.ordinal()];
                    if (i2 == 1) {
                        meicamCaption.setOutlineAlpha(f);
                        String outlineColor = meicamCaption.getOutlineColor();
                        Intrinsics.checkNotNullExpressionValue(outlineColor, "getOutlineColor(...)");
                        meicamCaption.setOutlineColor(pmn.c(f, outlineColor));
                    } else if (i2 == 2) {
                        meicamCaption.setOutlineWidth(f);
                    }
                } else if (i == 5) {
                    meicamCaption.setDrawShadow(true);
                    int i3 = a.b[textEffectsType.ordinal()];
                    if (i3 == 1) {
                        meicamCaption.setShadowAlpha(f);
                        String shadowColor = meicamCaption.getShadowColor();
                        Intrinsics.checkNotNullExpressionValue(shadowColor, "getShadowColor(...)");
                        meicamCaption.setShadowColor(pmn.c(f, shadowColor));
                    } else if (i3 == 3) {
                        meicamCaption.setShadowFeather(f);
                    } else if (i3 == 4) {
                        meicamCaption.setDistance(f);
                        double radians = Math.toRadians((double) meicamCaption.getAngle());
                        double d2 = (double) f;
                        meicamCaption.setShadowOffset(new PointF((float) (Math.cos(radians) * d2), (float) (Math.sin(radians) * d2)));
                    } else if (i3 == 5) {
                        meicamCaption.setAngle(f);
                        float distance = meicamCaption.getDistance();
                        double radians2 = Math.toRadians((double) f);
                        double d3 = (double) distance;
                        meicamCaption.setShadowOffset(new PointF((float) (Math.cos(radians2) * d3), (float) (Math.sin(radians2) * d3)));
                    }
                } else if (i == 6) {
                    meicamCaption.setDrawBackground(true);
                    int i4 = a.b[textEffectsType.ordinal()];
                    if (i4 == 1) {
                        meicamCaption.setBackgroundAlpha(f);
                        String backgroundColor = meicamCaption.getBackgroundColor();
                        Intrinsics.checkNotNullExpressionValue(backgroundColor, "getBackgroundColor(...)");
                        meicamCaption.setBackgroundColor(pmn.c(f, backgroundColor));
                    } else if (i4 == 6) {
                        meicamCaption.setBackgroundRadius(f);
                    } else if (i4 == 7) {
                        meicamCaption.setBoundaryPaddingRatio(f / 100.0f);
                    }
                }
            } else if (textEffectsType == TextEffectsType.TRANSPARENT) {
                String textColor = meicamCaption.getTextColor();
                Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
                meicamCaption.setTextColor(pmn.c(f, textColor));
            }
            this.d.K();
        }
    }

    @Override // com.oplus.aiunit.vision.m03
    public final void s(PageType pageType, TextDecorationItem textDecorationItem) {
        MeicamCaption meicamCaption;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(textDecorationItem, MapController.ITEM_LAYER_TAG);
        if (pageType == PageType.PAGE_TYPE_TEXT) {
            if (!textDecorationItem.isBoldEnabled()) {
                kim.g(R$string.videoeditor_caption_font_not_support_bold);
                return;
            }
            int i = a.c[textDecorationItem.getTextDecoration().ordinal()];
            if (i == 1) {
                MeicamCaption meicamCaption2 = this.f;
                if (meicamCaption2 != null) {
                    meicamCaption2.setBold(textDecorationItem.getSelected());
                }
            } else if (i == 2) {
                MeicamCaption meicamCaption3 = this.f;
                if (meicamCaption3 != null) {
                    meicamCaption3.setItalic(textDecorationItem.getSelected());
                }
            } else if (i == 3) {
                MeicamCaption meicamCaption4 = this.f;
                if (meicamCaption4 != null) {
                    meicamCaption4.setUnderline(textDecorationItem.getSelected());
                }
            } else if (i == 4 && (meicamCaption = this.f) != null) {
                meicamCaption.setStrikeOut(textDecorationItem.getSelected());
            }
        }
        this.d.K();
    }

    @Override // com.oplus.aiunit.vision.m03
    public final void t(PageType pageType, FontViewData fontViewData, int i) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(fontViewData, "captionFont");
        if (pageType == PageType.PAGE_TYPE_FONT) {
            this.i.applyCaptionFont(fontViewData, i, new b(this));
        }
    }

    public final void z(MeicamCaption meicamCaption, PageType pageType, mv1 mv1) {
        boolean z;
        int i = a.f15722a[pageType.ordinal()];
        String str = "";
        String str2 = ColorItem.CLEAR_COLOR_HEX_STRING;
        boolean z2 = false;
        switch (i) {
            case 1:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.StyleSelector");
                jgl jgl = (jgl) mv1;
                String styleId = meicamCaption.getStyleId();
                if (styleId != null) {
                    str = styleId;
                }
                jgl.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                jgl.f = str;
                return;
            case 2:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.FontSelector");
                t48 t48 = (t48) mv1;
                String fontId = meicamCaption.getFontId();
                if (fontId != null) {
                    str = fontId;
                }
                t48.getClass();
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                t48.f = str;
                return;
            case 3:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextSelector");
                TextSelector textSelector = (TextSelector) mv1;
                String fontFamily = meicamCaption.getFontFamily();
                Intrinsics.checkNotNullExpressionValue(fontFamily, "getFontFamily(...)");
                boolean z3 = !this.h.contains(fontFamily);
                String textColor = meicamCaption.getTextColor();
                Intrinsics.checkNotNullExpressionValue(textColor, "getTextColor(...)");
                textSelector.k(textColor, false);
                TextEffectsType textEffectsType = TextEffectsType.TRANSPARENT;
                String textColor2 = meicamCaption.getTextColor();
                Intrinsics.checkNotNullExpressionValue(textColor2, "getTextColor(...)");
                textSelector.l(textEffectsType, pmn.e(textColor2));
                boolean italic = meicamCaption.getItalic();
                boolean bold = meicamCaption.getBold();
                boolean underline = meicamCaption.getUnderline();
                boolean strikeOut = meicamCaption.getStrikeOut();
                TextDecorationAdapter textDecorationAdapter = textSelector.f;
                if (textDecorationAdapter != null) {
                    Iterator it = textDecorationAdapter.c.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        TextDecorationItem textDecorationItem = (TextDecorationItem) next;
                        int i4 = TextDecorationAdapter.c.f15720a[textDecorationItem.getTextDecoration().ordinal()];
                        if (i4 == 1) {
                            textDecorationItem.setSelected(italic);
                        } else if (i4 == 2) {
                            if (z3) {
                                z = bold;
                            } else {
                                z = false;
                            }
                            textDecorationItem.setSelected(z);
                            textDecorationItem.setBoldEnabled(z3);
                        } else if (i4 == 3) {
                            textDecorationItem.setSelected(underline);
                        } else if (i4 == 4) {
                            textDecorationItem.setSelected(strikeOut);
                        }
                        textDecorationAdapter.notifyItemChanged(i2);
                        i2 = i3;
                    }
                    return;
                }
                return;
            case 4:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.StrokeSelector");
                oel oel = (oel) mv1;
                if (!meicamCaption.getOutlineSelectNone() && meicamCaption.getDrawOutline()) {
                    z2 = true;
                }
                if (z2) {
                    str2 = meicamCaption.getOutlineColor();
                    Intrinsics.checkNotNull(str2);
                    meicamCaption.setOutlineAlpha((float) pmn.e(str2));
                } else {
                    meicamCaption.setOutlineSelectNone(true);
                    meicamCaption.setOutlineColor(str2);
                }
                oel.k(str2, meicamCaption.getOutlineSelectNone());
                oel.j(z2);
                for (Map.Entry entry : MapsKt.mapOf(TuplesKt.to(TextEffectsType.TRANSPARENT, Integer.valueOf((int) meicamCaption.getOutlineAlpha())), TuplesKt.to(TextEffectsType.THICKNESS, Integer.valueOf((int) meicamCaption.getOutlineWidth()))).entrySet()) {
                    oel.l((TextEffectsType) entry.getKey(), ((Number) entry.getValue()).intValue());
                }
                return;
            case 5:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.ShadowSelector");
                z4k z4k = (z4k) mv1;
                if (!meicamCaption.getShadowSelectNone() && meicamCaption.getDrawShadow()) {
                    z2 = true;
                }
                if (z2) {
                    str2 = meicamCaption.getShadowColor();
                    Intrinsics.checkNotNull(str2);
                    meicamCaption.setShadowAlpha((float) pmn.e(str2));
                } else {
                    meicamCaption.setShadowSelectNone(true);
                    meicamCaption.setShadowColor(str2);
                }
                z4k.k(str2, meicamCaption.getShadowSelectNone());
                z4k.j(z2);
                if (meicamCaption.getShadowOffset() != null) {
                    for (Map.Entry entry2 : MapsKt.mapOf(TuplesKt.to(TextEffectsType.TRANSPARENT, Integer.valueOf((int) meicamCaption.getShadowAlpha())), TuplesKt.to(TextEffectsType.BLUR, Integer.valueOf((int) meicamCaption.getShadowFeather())), TuplesKt.to(TextEffectsType.ANGLE, Integer.valueOf((int) meicamCaption.getAngle())), TuplesKt.to(TextEffectsType.DISTANCE, Integer.valueOf((int) meicamCaption.getDistance()))).entrySet()) {
                        z4k.l((TextEffectsType) entry2.getKey(), ((Number) entry2.getValue()).intValue());
                    }
                    return;
                }
                return;
            case 6:
                Intrinsics.checkNotNull(mv1, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.caption.selector.BackgroundSelector");
                vj1 vj1 = (vj1) mv1;
                if (!meicamCaption.getBackgroundSelectNone() && meicamCaption.getDrawBackground()) {
                    z2 = true;
                }
                if (z2) {
                    str2 = meicamCaption.getBackgroundColor();
                    Intrinsics.checkNotNull(str2);
                    meicamCaption.setBackgroundAlpha((float) pmn.e(str2));
                } else {
                    meicamCaption.setBackgroundSelectNone(true);
                    meicamCaption.setBackgroundColor(str2);
                }
                vj1.k(str2, meicamCaption.getBackgroundSelectNone());
                vj1.j(z2);
                for (Map.Entry entry3 : MapsKt.mapOf(TuplesKt.to(TextEffectsType.TRANSPARENT, Integer.valueOf((int) meicamCaption.getBackgroundAlpha())), TuplesKt.to(TextEffectsType.CORNERS, Integer.valueOf((int) meicamCaption.getBackgroundRadius())), TuplesKt.to(TextEffectsType.MARGIN, Integer.valueOf((int) (meicamCaption.getBoundaryPaddingRatio() * 100.0f)))).entrySet()) {
                    vj1.l((TextEffectsType) entry3.getKey(), ((Number) entry3.getValue()).intValue());
                }
                return;
            default:
                return;
        }
    }
}
