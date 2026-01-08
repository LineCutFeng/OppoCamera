package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.foundation.ui.transition.ITransitionBoundsProvider;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditPhotoOperation.kt */
@SourceDebugExtension({"SMAP\nEditPhotoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditPhotoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/EditPhotoOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
/* loaded from: classes8.dex */
public final class c36 extends gxc<Unit> {
    public ITransitionBoundsProvider A;
    public rba B;
    public WeakReference<Fragment> i;
    public boolean j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public qlc u;
    public Drawable v;
    public ColorSpace w;
    public Bundle x;
    public Integer z;
    public int y = 3;
    public Long C = 0L;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c36(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        qlc qlc;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("mediaItem");
        Uri uri = null;
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            uri = qlc.e();
        }
        hashMap.put("content_uri", String.valueOf(uri));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "edit_photo";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        qlc qlc;
        Drawable drawable;
        ColorSpace colorSpace;
        Bundle bundle;
        Integer num;
        int i;
        int i2;
        rba rba;
        Long l;
        ITransitionBoundsProvider iTransitionBoundsProvider;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, Object> map = this.b;
            Object obj2 = map.get("fragment");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<androidx.fragment.app.Fragment>");
            this.i = (WeakReference) obj2;
            Object obj3 = map.get(GalleryOpenProvider.COLUMN_IS_CSHOT);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            this.j = ((Boolean) obj3).booleanValue();
            Object obj4 = map.get("media_set_path");
            if (obj4 instanceof String) {
                str = (String) obj4;
            } else {
                str = null;
            }
            this.k = str;
            Object obj5 = map.get("edit_skill");
            if (obj5 instanceof String) {
                str2 = (String) obj5;
            } else {
                str2 = null;
            }
            this.l = str2;
            Object obj6 = map.get("invoker");
            if (obj6 instanceof String) {
                str3 = (String) obj6;
            } else {
                str3 = null;
            }
            this.m = str3;
            Object obj7 = map.get("invoker_token");
            if (obj7 instanceof String) {
                str4 = (String) obj7;
            } else {
                str4 = null;
            }
            this.n = str4;
            Object obj8 = map.get("media_model_type");
            if (obj8 instanceof String) {
                str5 = (String) obj8;
            } else {
                str5 = null;
            }
            this.o = str5;
            Object obj9 = map.get("chain_from");
            if (obj9 instanceof String) {
                str6 = (String) obj9;
            } else {
                str6 = null;
            }
            this.p = str6;
            Object obj10 = map.get("from_photopage");
            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Boolean");
            this.q = ((Boolean) obj10).booleanValue();
            Object obj11 = map.get("editor_from_photo");
            Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Boolean");
            this.r = ((Boolean) obj11).booleanValue();
            Object obj12 = map.get("show_back_title");
            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Boolean");
            this.s = ((Boolean) obj12).booleanValue();
            Object obj13 = map.get("support_loss_less_cache");
            Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Boolean");
            this.t = ((Boolean) obj13).booleanValue();
            Object obj14 = map.get("mediaItem");
            if (obj14 instanceof qlc) {
                qlc = (qlc) obj14;
            } else {
                qlc = null;
            }
            this.u = qlc;
            Object obj15 = map.get("thumbnail");
            if (obj15 instanceof Drawable) {
                drawable = (Drawable) obj15;
            } else {
                drawable = null;
            }
            this.v = drawable;
            Object obj16 = map.get("color_space");
            if (obj16 instanceof ColorSpace) {
                colorSpace = (ColorSpace) obj16;
            } else {
                colorSpace = null;
            }
            this.w = colorSpace;
            Object obj17 = map.get("extras");
            if (obj17 instanceof Bundle) {
                bundle = (Bundle) obj17;
            } else {
                bundle = null;
            }
            this.x = bundle;
            Object obj18 = map.get("request_code");
            if (obj18 instanceof Integer) {
                num = (Integer) obj18;
            } else {
                num = null;
            }
            if (num != null) {
                i = num.intValue();
            } else {
                i = 3;
            }
            this.y = i;
            Object obj19 = map.get("init_screen_orientation");
            if (obj19 instanceof Integer) {
                i2 = (Integer) obj19;
            } else {
                i2 = null;
            }
            if (i2 == null) {
                i2 = 2;
            }
            this.z = i2;
            Object obj20 = map.get("hdr_image_content");
            if (obj20 instanceof rba) {
                rba = (rba) obj20;
            } else {
                rba = null;
            }
            this.B = rba;
            Object obj21 = map.get("start_editor_time");
            if (obj21 instanceof Long) {
                l = (Long) obj21;
            } else {
                l = null;
            }
            this.C = l;
            Object obj22 = map.get("photo_position_for_editor");
            if (obj22 instanceof ITransitionBoundsProvider) {
                iTransitionBoundsProvider = (ITransitionBoundsProvider) obj22;
            } else {
                iTransitionBoundsProvider = null;
            }
            this.A = iTransitionBoundsProvider;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.o("EditPhotoOperation", "onCheckAndPrepare :", r2);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        Bitmap bitmap;
        WeakReference<Fragment> weakReference = this.i;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentRef");
            weakReference = null;
        }
        Fragment fragment = weakReference.get();
        if (fragment != null) {
            Bundle bundle = new Bundle();
            qlc qlc = this.u;
            if (qlc != null) {
                bundle.putString("editor_image_uri", qlc.e().toString());
                bundle.putString("editor_image_path", qlc.w());
                bundle.putString("editor_media_item_path", qlc.b.toString());
                bundle.putInt("rotation", qlc.K());
            }
            bundle.putString("editor_media_set_path", this.k);
            bundle.putString("invoker", this.m);
            bundle.putString("media_model_type", this.o);
            bundle.putString("edit_skill", this.l);
            bundle.putString("invoker_token", this.n);
            bundle.putString("chain_from", this.p);
            bundle.putBoolean("edit_cshot", this.j);
            bundle.putBoolean("from_photopage", this.q);
            bundle.putBoolean("editor_from_photo", this.r);
            bundle.putBoolean("show_back_title", this.s);
            bundle.putBoolean("support_loss_less_cache", this.t);
            ITransitionBoundsProvider iTransitionBoundsProvider = this.A;
            if (iTransitionBoundsProvider != null) {
                bundle.putParcelable("photo_position_for_editor", iTransitionBoundsProvider);
            }
            Drawable drawable = this.v;
            if (drawable != null) {
                ColorSpace colorSpace = this.w;
                if (drawable instanceof f5m) {
                    f5m f5m = (f5m) drawable;
                    bitmap = w52.C(f5m.c, f5m.f4002a, false);
                } else {
                    kg8.c("EditPhotoOperation", 3, new b36(drawable, colorSpace));
                    bitmap = w52.n(drawable, colorSpace);
                }
                if (bitmap != null) {
                    bundle.putBinder("editor_thumbnail", new TransBitmapBinder(bitmap));
                }
            }
            bundle.putBundle("editor_extras", this.x);
            Integer num = this.z;
            if (num != null) {
                bundle.putInt("init_screen_orientation", num.intValue());
            }
            rba rba = this.B;
            if (rba != null) {
                bundle.putBinder("brighten_gray_image", new TransBitmapBinder(rba.f()));
                bundle.putParcelable("brighten_metadata", rba.getMetadata());
            }
            Long l = this.C;
            if (l != null) {
                bundle.putLong("start_editor_time", l.longValue());
            }
            new a7l.a((Object) fragment, bundle, new pkh("router://picture3d/photoeditor_activity"), Integer.valueOf(this.y), (Bundle) null, false, false, (Function1) null, (int) Downloads.Impl.STATUS_HTTP_EXCEPTION).a();
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                activity.overridePendingTransition(0, 0);
            }
            gxc.m(this, "result_success", null, new gxc.c("success", null), false, 10);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("EditPhotoOperation", "onRun :activity is null", null, "failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
