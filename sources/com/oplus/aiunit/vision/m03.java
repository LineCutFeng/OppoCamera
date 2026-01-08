package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.FontViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.StyleViewData;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.TextDecorationItem;
import com.oplus.gallery.videoeditorpage.video.business.caption.selector.TextEffectsType;

/* compiled from: ViewPagerAdapter.kt */
/* loaded from: classes11.dex */
public interface m03 {
    void g(PageType pageType, StyleViewData styleViewData, int i);

    void i(PageType pageType, String str);

    void p(PageType pageType, TextEffectsType textEffectsType, float f);

    void s(PageType pageType, TextDecorationItem textDecorationItem);

    void t(PageType pageType, FontViewData fontViewData, int i);
}
