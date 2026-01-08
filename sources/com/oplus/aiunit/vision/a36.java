package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditPhotoActionBuilder.kt */
@SourceDebugExtension({"SMAP\nEditPhotoActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditPhotoActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/EditPhotoActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
/* loaded from: classes8.dex */
public final class a36 extends os {
    public WeakReference<Fragment> d;
    public boolean e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public qlc o;
    public int p;
    public Integer q;
    public ITransitionBoundsProvider r;
    public Drawable s;
    public ColorSpace t;
    public Bundle u;
    public String v;
    public rba w;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(GalleryOpenProvider.COLUMN_IS_CSHOT, Boolean.valueOf(this.e));
        hashMap.put("media_set_path", this.f);
        hashMap.put("invoker", this.g);
        hashMap.put("invoker_token", this.h);
        hashMap.put("media_model_type", this.i);
        hashMap.put("edit_skill", this.v);
        hashMap.put("fragment", this.d);
        hashMap.put("from_photopage", Boolean.valueOf(this.k));
        hashMap.put("chain_from", this.j);
        hashMap.put("editor_from_photo", Boolean.valueOf(this.l));
        hashMap.put("show_back_title", Boolean.valueOf(this.m));
        hashMap.put("support_loss_less_cache", Boolean.valueOf(this.n));
        hashMap.put("mediaItem", this.o);
        hashMap.put("thumbnail", this.s);
        hashMap.put("color_space", this.t);
        hashMap.put("extras", this.u);
        hashMap.put("request_code", Integer.valueOf(this.p));
        hashMap.put("init_screen_orientation", this.q);
        hashMap.put("hdr_image_content", this.w);
        hashMap.put("start_editor_time", 0L);
        hashMap.put("photo_position_for_editor", this.r);
        return hashMap;
    }
}
