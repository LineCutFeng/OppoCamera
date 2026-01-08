package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditVideoActionBuilder.kt */
@SourceDebugExtension({"SMAP\nEditVideoActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditVideoActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/EditVideoActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
/* loaded from: classes8.dex */
public final class z76 extends os {
    public WeakReference<BaseFragment> d;
    public String e;
    public String f;
    public qlc g;
    public String h;
    public Uri i;
    public String j;
    public Integer k;
    public String l;
    public Drawable m;
    public ColorSpace n;
    public ITransitionBoundsProvider o;
    public String p;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("fragment", this.d);
        hashMap.put("invoker", this.e);
        hashMap.put("invoker_token", this.f);
        hashMap.put("mediaItem", this.g);
        hashMap.put("media_model_type", this.j);
        hashMap.put("video_uri", this.i);
        hashMap.put("media_item_path", this.l);
        hashMap.put("thumbnail", this.m);
        hashMap.put("color_space", this.n);
        hashMap.put("init_screen_orientation", this.k);
        hashMap.put("chain_from", this.h);
        hashMap.put("photo_position_for_editor", this.o);
        hashMap.put("editor_type_tag", this.p);
        return hashMap;
    }
}
