package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import com.oplus.gallery.photoeditor.editingvvm.beauty.ipu.FaceBeautyBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AiIDPhotoBeautyManager.kt */
@SourceDebugExtension({"SMAP\nAiIDPhotoBeautyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiIDPhotoBeautyManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoBeautyManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1864#2,3:219\n*S KotlinDebug\n*F\n+ 1 AiIDPhotoBeautyManager.kt\ncom/oplus/gallery/pictureeditorpage/app/aiidphoto/common/AiIDPhotoBeautyManager\n*L\n196#1:219,3\n*E\n"})
/* loaded from: classes10.dex */
public final class p40 {

    /* renamed from: a  reason: collision with root package name */
    public final rtl f8332a;
    public final Uri b;
    public final String c;
    public p9b e;
    public s9b f;
    public List<FaceBeautyBean> h;
    public a02 i;
    public boolean j;
    public Bitmap k;
    public y40 d = null;
    public final ArrayList<sl6> g = new ArrayList<>();
    public final RectF l = new RectF();

    /* compiled from: AiIDPhotoBeautyManager.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8333a;

        static {
            int[] iArr = new int[BeautyFeatureType.values().length];
            try {
                iArr[BeautyFeatureType.IPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BeautyFeatureType.LOCAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8333a = iArr;
        }
    }

    public p40(rtl rtl, Uri uri, String str) {
        Intrinsics.checkNotNullParameter(rtl, "loader");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f8332a = rtl;
        this.b = uri;
        this.c = str;
    }

    public final lzl a() {
        n4a n4a;
        if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
            n4a = new q8j();
        } else {
            n4a = new g5j();
        }
        int i = a.f8333a[n4a.b().ordinal()];
        if (i == 1) {
            return this.f;
        }
        if (i == 2) {
            return this.i;
        }
        throw new NoWhenBranchMatchedException();
    }
}
