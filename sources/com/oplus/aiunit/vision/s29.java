package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisActionBuilder.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/GifSynthesisActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes8.dex */
public final class s29 extends os {
    public WeakReference<BaseFragment> d;
    public String e;
    public Rect f;
    public Rect g;
    public Drawable h;
    public boolean i;
    public String k;
    public String l;
    public boolean m;
    public String n;
    public int o;
    public int q;
    public long r;
    public boolean s;
    public boolean u;
    public int v;
    public List<fue> j = CollectionsKt.emptyList();
    public String p = "";
    public String t = "";

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("action_gif_image_uri", this.k);
        hashMap.put("action_gif_image_path", this.l);
        hashMap.put("action_gif_editor_from_photo", Boolean.valueOf(this.m));
        hashMap.put("action_gif_form_cshot", Boolean.valueOf(this.i));
        hashMap.put("action_gif_from_olive", Boolean.valueOf(this.u));
        hashMap.put("action_gif_path_list", this.j);
        hashMap.put("action_gif_fragment_ref", this.d);
        hashMap.put("action_gif_current_page", this.e);
        hashMap.put("action_gif_thumbnail", this.h);
        hashMap.put("action_gif_content_display_rect", this.g);
        hashMap.put("action_gif_constraint_display_rect", this.f);
        hashMap.put("action_gif_invalid_image_count", Integer.valueOf(this.o));
        hashMap.put("action_gif_request_code", 0);
        hashMap.put("action_gif_invoker_token", this.p);
        hashMap.put("action_gif_best_pic_media_id", Integer.valueOf(this.q));
        hashMap.put("action_gif_best_cshot_Id", Long.valueOf(this.r));
        hashMap.put("action_gif_is_lock_mode", Boolean.valueOf(this.s));
        hashMap.put("action_gif_origin_set_path", this.t);
        hashMap.put("action_gif_jump_type", Integer.valueOf(this.v));
        hashMap.put("chain_from", this.n);
        return hashMap;
    }
}
