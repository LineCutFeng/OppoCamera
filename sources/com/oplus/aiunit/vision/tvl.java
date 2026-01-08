package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$array;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.ColorsAdapter;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextEffectsType;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.LinearSpacingItemDecoration;
import com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TextEffectsSelector.kt */
@SourceDebugExtension({"SMAP\nTextEffectsSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextEffectsSelector.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/selector/TextEffectsSelector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,301:1\n215#2,2:302\n1855#3,2:304\n1855#3,2:308\n13309#4,2:306\n*S KotlinDebug\n*F\n+ 1 TextEffectsSelector.kt\ncom/oplus/gallery/videoeditorpage/video/business/caption/selector/TextEffectsSelector\n*L\n75#1:302,2\n95#1:304,2\n174#1:308,2\n148#1:306,2\n*E\n"})
/* loaded from: classes11.dex */
public abstract class tvl extends mv1 implements ProgressSeekbar.a {
    public final LinkedHashMap d = new LinkedHashMap();
    public ColorsAdapter e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tvl(PageType pageType) {
        super(pageType);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar.a
    public void b(ProgressSeekbar progressSeekbar, float f, boolean z) {
        Intrinsics.checkNotNullParameter(progressSeekbar, "seekBar");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar.a
    public final void c(ProgressSeekbar progressSeekbar) {
        Intrinsics.checkNotNullParameter(progressSeekbar, "seekBar");
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.caption.widget.ProgressSeekbar.a
    public final void d(ProgressSeekbar progressSeekbar) {
        Intrinsics.checkNotNullParameter(progressSeekbar, "seekBar");
    }

    @Override // com.oplus.aiunit.vision.mv1
    public void e() {
        LinkedHashMap linkedHashMap = this.d;
        for (ProgressSeekbar progressSeekbar : linkedHashMap.values()) {
            progressSeekbar.setOnCaptionSeekBarChangeListener(null);
        }
        linkedHashMap.clear();
        this.c = null;
    }

    @Override // com.oplus.aiunit.vision.mv1
    public void g() {
        int i;
        LinearLayout linearLayout;
        RecyclerView recyclerView;
        int i2;
        ViewGroup viewGroup = this.b;
        PageType pageType = this.f7342a;
        if (!(viewGroup == null || (recyclerView = (RecyclerView) viewGroup.findViewById(R$id.caption_color_recycler_view)) == null)) {
            Intrinsics.checkNotNull(recyclerView);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!yfj.v(context)) {
                int dimensionPixelSize = recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_caption_color_horizontal_padding);
                if (ResourceUtils.e(recyclerView.getContext())) {
                    i2 = dimensionPixelSize;
                    dimensionPixelSize = 0;
                } else {
                    i2 = 0;
                }
                recyclerView.setPadding(dimensionPixelSize, 0, i2, 0);
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(new LinearSpacingItemDecoration(recyclerView.getResources().getDimensionPixelSize(R$dimen.videoeditor_item_caption_color_spacing)));
            ColorsAdapter colorsAdapter = new ColorsAdapter(recyclerView);
            ArrayList arrayList = new ArrayList();
            if (pageType != PageType.PAGE_TYPE_TEXT) {
                arrayList.add(new ColorItem(ColorItem.CLEAR_COLOR_HEX_STRING));
            }
            String[] stringArray = recyclerView.getResources().getStringArray(R$array.fontColor);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            for (String str : stringArray) {
                Intrinsics.checkNotNull(str);
                arrayList.add(new ColorItem(str));
            }
            colorsAdapter.A(arrayList);
            colorsAdapter.e = new svl(this);
            this.e = colorsAdapter;
            recyclerView.setAdapter(colorsAdapter);
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            for (TextEffectsType textEffectsType : i()) {
                Context context2 = viewGroup2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ProgressSeekbar progressSeekbar = new ProgressSeekbar(context2, null, 6, 0);
                progressSeekbar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                progressSeekbar.setProgressName(viewGroup2.getResources().getString(textEffectsType.getNameResId()));
                progressSeekbar.setProgressId(textEffectsType.getProgressId());
                if (textEffectsType == TextEffectsType.ANGLE) {
                    progressSeekbar.setProgressValueRange(new Pair<>(-180, 180));
                    progressSeekbar.b.setStartFromMiddle(true);
                } else if (textEffectsType == TextEffectsType.THICKNESS) {
                    progressSeekbar.setProgressValueRange(new Pair<>(0, 50));
                } else if (textEffectsType == TextEffectsType.BLUR) {
                    progressSeekbar.setProgressValueRange(new Pair<>(0, 50));
                }
                progressSeekbar.setOnCaptionSeekBarChangeListener(this);
                if (pageType == PageType.PAGE_TYPE_TEXT) {
                    i = 0;
                } else {
                    i = 4;
                }
                progressSeekbar.setVisibility(i);
                this.d.put(textEffectsType, progressSeekbar);
                Intrinsics.checkNotNullParameter(progressSeekbar, "subview");
                ViewGroup viewGroup3 = this.b;
                if (!(viewGroup3 == null || (linearLayout = (LinearLayout) viewGroup3.findViewById(R$id.text_effects_linearlayout_container)) == null)) {
                    linearLayout.addView(progressSeekbar);
                }
            }
        }
    }

    public abstract List<TextEffectsType> i();

    public final void j(boolean z) {
        int i;
        for (Map.Entry entry : this.d.entrySet()) {
            ProgressSeekbar progressSeekbar = (ProgressSeekbar) entry.getValue();
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            progressSeekbar.setVisibility(i);
        }
    }

    public final void k(String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "colorHexString");
        ColorsAdapter colorsAdapter = this.e;
        if (colorsAdapter != null) {
            Intrinsics.checkNotNullParameter(str, "colorHexString");
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            colorsAdapter.B(-1);
            Iterator it = colorsAdapter.c.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ColorItem colorItem = (ColorItem) next;
                int length = str.length();
                if (length == 7) {
                    StringBuilder sb = new StringBuilder("#FF");
                    String substring = str.substring(1);
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    sb.append(substring);
                    str2 = sb.toString();
                } else if (length == 9 && (!Intrinsics.areEqual(str, ColorItem.CLEAR_COLOR_HEX_STRING) || !z)) {
                    StringBuilder sb2 = new StringBuilder("#FF");
                    String substring2 = str.substring(3);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    sb2.append(substring2);
                    str2 = sb2.toString();
                } else {
                    str2 = str;
                }
                String upperCase = str2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.areEqual(upperCase, colorItem.getColor())) {
                    intRef.element = i;
                }
                i = i2;
            }
            colorsAdapter.g.post(new kxe(2, intRef, colorsAdapter));
            colorsAdapter.f15718a.post(new x4i(colorsAdapter, 9));
        }
    }

    public final void l(TextEffectsType textEffectsType, int i) {
        Intrinsics.checkNotNullParameter(textEffectsType, "effectsType");
        ProgressSeekbar progressSeekbar = (ProgressSeekbar) this.d.get(textEffectsType);
        if (progressSeekbar != null) {
            progressSeekbar.setProgress(i);
        }
    }
}
