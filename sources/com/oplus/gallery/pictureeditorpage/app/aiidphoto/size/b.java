package com.oplus.gallery.pictureeditorpage.app.aiidphoto.size;

import com.oplus.aiunit.vision.c50;
import com.oplus.aiunit.vision.c9h;
import com.oplus.aiunit.vision.d50;
import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.gy4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kge;
import com.oplus.aiunit.vision.ok;
import com.oplus.aiunit.vision.p6f;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.rug;
import com.oplus.aiunit.vision.vn6;
import com.oplus.aiunit.vision.wn4;
import com.oplus.aiunit.vision.y40;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.z50;
import com.oplus.aiunit.vision.zd6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.FreeCropType;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: AiIDPhotoSizeSheet.kt */
/* loaded from: classes10.dex */
public final class b extends ok {
    public c z;

    /* compiled from: AiIDPhotoSizeSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f15254a;

        public a(b bVar) {
            this.f15254a = bVar;
        }

        @Override // com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c.a
        public final void a(rug rug) {
            gy4 gy4;
            boolean z;
            AnimationGradientTexture.a aVar;
            p6f p6f;
            FreeCropType freeCropType;
            Intrinsics.checkNotNullParameter(rug, "photoSizeEntry");
            b bVar = this.f15254a;
            if (!bVar.j && !bVar.w) {
                kg8.A("AiIDPhotoSizeSheet", "apply: " + rug);
                c cVar = bVar.z;
                boolean z2 = false;
                if (cVar != null) {
                    cVar.z0(false);
                }
                int i = rug.g;
                int i2 = rug.g;
                if (i == -1) {
                    if (rug.b == 0) {
                        freeCropType = FreeCropType.FREE_SIZE_PX;
                    } else {
                        freeCropType = FreeCropType.FREE_SIZE_MM;
                    }
                    gy4 = new gy4(rug.c, rug.d, freeCropType, ((long) rug.e) * 1024);
                } else {
                    gy4 = new gy4(i2);
                }
                if (i2 == 1 || i2 == 4 || i2 == 10001) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    y40 c0 = bVar.c0();
                    if (c0 == null || (p6f = c0.e) == null) {
                        aVar = null;
                    } else {
                        aVar = p6f.b;
                    }
                    if (!Intrinsics.areEqual(aVar, p6f.d)) {
                        z2 = true;
                    }
                }
                zd6 zd6 = bVar.e;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.EditorAiIDPhotoSizeState");
                c50 c50 = ((fc6) zd6).p;
                if (c50 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                    c50 = null;
                }
                z50 z50 = new z50(bVar, rug, z2);
                c50.getClass();
                Intrinsics.checkNotNullParameter(gy4, "cropCfg");
                Intrinsics.checkNotNullParameter(z50, Constants.METHOD_CALLBACK);
                BuildersKt.launch$default(y41.f12395a, null, null, new d50(c50, gy4, z50, null), 3, null);
            }
        }
    }

    public static void h0(rug rug, String str) {
        boolean z;
        String str2;
        if (rug.f) {
            StringBuilder sb = new StringBuilder();
            sb.append(rug.c);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(rug.d);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            if (rug.b == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str2 = "px";
            } else {
                str2 = "mm";
            }
            sb.append(str2);
            String sb2 = sb.toString();
            kge<Integer> kge = c9h.f2690a;
            Intrinsics.checkNotNullParameter(sb2, "sizeStr");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("edit_pageName", "size");
            linkedHashMap.put("edit_clickButtonName", "size0");
            if (str != null) {
                linkedHashMap.put("sizechange_abnormal", str);
            }
            linkedHashMap.put("edit_size", sb2);
            c9h.a("aiidphoto_subpage_click", linkedHashMap);
            return;
        }
        kge<Integer> kge2 = c9h.f2690a;
        c9h.h(c9h.d(rug.g), str);
    }

    @Override // com.oplus.aiunit.vision.ok, com.oplus.aiunit.vision.ljk
    public final void A(q8h q8h, PhotoEditorView photoEditorView, zd6 zd6, vn6 vn6) {
        pe6 pe6;
        super.A(q8h, photoEditorView, zd6, vn6);
        if (zd6 != null) {
            pe6 = zd6.h;
        } else {
            pe6 = null;
        }
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.EditorAiIDPhotoSizeUIController");
        c cVar = (c) pe6;
        this.z = cVar;
        if (cVar != null) {
            cVar.D = new a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ok
    public final void g0() {
        rug rug;
        if (this.s == null) {
            c cVar = this.z;
            if (cVar != null) {
                rug = cVar.A.get(cVar.F);
            } else {
                rug = null;
            }
            this.s = rug;
        }
        f0().post(new wn4(this, 6));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiIDPhotoSizeSheet";
    }
}
