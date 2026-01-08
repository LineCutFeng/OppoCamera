package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gy4;
import com.oplus.aiunit.vision.xb6;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.FreeCropType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: AiIDPhotoBackgroundSheet.kt */
/* loaded from: classes10.dex */
public final class l40 extends ok {
    public xb6 z;

    /* compiled from: AiIDPhotoBackgroundSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a implements xb6.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ l40 f6607a;

        public a(l40 l40) {
            this.f6607a = l40;
        }

        @Override // com.oplus.aiunit.vision.xb6.a
        public final void a(p6f p6f) {
            gy4 gy4;
            FreeCropType freeCropType;
            l40 l40 = this.f6607a;
            if (!l40.j && !l40.w && p6f != null) {
                kg8.w("AiIDPhotoBackgroundSheet", 3, "apply: " + p6f);
                xb6 xb6 = l40.z;
                if (xb6 != null) {
                    xb6.y0(false);
                }
                rug rug = l40.s;
                if (rug == null) {
                    Lazy<gy4> lazy = gy4.h;
                    gy4 = gy4.l.a();
                } else {
                    int i = rug.g;
                    if (i == -1) {
                        if (rug.b == 0) {
                            freeCropType = FreeCropType.FREE_SIZE_PX;
                        } else {
                            freeCropType = FreeCropType.FREE_SIZE_MM;
                        }
                        gy4 = new gy4(rug.c, rug.d, freeCropType, ((long) rug.e) * 1024);
                    } else {
                        gy4 = new gy4(i);
                    }
                }
                zd6 zd6 = l40.e;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.background.EditorAiIDPhotoBackgroundState");
                c50 c50 = ((wb6) zd6).p;
                if (c50 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("aiIDPhotoManager");
                    c50 = null;
                }
                k40 k40 = new k40(l40, p6f);
                c50.getClass();
                Intrinsics.checkNotNullParameter(gy4, "cropCfg");
                Intrinsics.checkNotNullParameter(k40, Constants.METHOD_CALLBACK);
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new d50(c50, gy4, k40, null), 3, null);
            }
        }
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
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.aiidphoto.background.EditorAiIDPhotoBackgroundUIController");
        xb6 xb6 = (xb6) pe6;
        this.z = xb6;
        if (xb6 != null) {
            xb6.C = new a(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ok
    public final void g0() {
        p6f p6f;
        if (this.t == null) {
            xb6 xb6 = this.z;
            if (xb6 != null) {
                p6f = xb6.A.get(xb6.E);
            } else {
                p6f = null;
            }
            this.t = p6f;
        }
        f0().post(new h40(this, 0));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "AiIDPhotoBackgroundSheet";
    }
}
