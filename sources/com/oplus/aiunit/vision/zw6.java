package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.aiunit.vision.hzn;
import com.oplus.aiunit.vision.vrf;
import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalBgColor;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorWatermarkState.kt */
/* loaded from: classes10.dex */
public final class zw6 extends zd6 implements x9e {
    public dx6 p;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zw6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Watermark", q8h, viewGroup, photoEditorView);
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        Intrinsics.checkNotNullParameter(viewGroup, "rootView");
        Intrinsics.checkNotNullParameter(photoEditorView, "photoEditorView");
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        vrf.b bVar = vrf.l;
        Context context = this.e;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        bVar.getClass();
        if (vrf.b.c(context)) {
            rectF.bottom -= (float) context.getResources().getDimensionPixelOffset(R$dimen.watermark_bottom_container_bar_height_landscape);
        }
        return rectF;
    }

    public final void T(String str) {
        ljk ljk = this.g;
        Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
        hzn hzn = (hzn) ljk;
        isn y = hzn.y();
        if (y != null) {
            jsn jsn = y.e;
            jsn jsn2 = null;
            c4i c4i = null;
            if (jsn != null) {
                c4i f = y.f();
                if (f != null) {
                    c4i = c4i.a(f, null, str, str, 1);
                }
                jsn2 = jsn.a(jsn, null, null, null, null, null, c4i, null, null, null, null, null, false, 8159);
            }
            y.e = jsn2;
        }
        hzn.b0();
    }

    public final isn U() {
        hzn hzn;
        ljk ljk = this.g;
        if (ljk instanceof hzn) {
            hzn = (hzn) ljk;
        } else {
            hzn = null;
        }
        if (hzn != null) {
            return hzn.y();
        }
        return null;
    }

    public final boolean V() {
        dx6 dx6;
        pe6 pe6 = this.h;
        if (pe6 instanceof dx6) {
            dx6 = (dx6) pe6;
        } else {
            dx6 = null;
        }
        if (dx6 == null || !dx6.C) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0052, code lost:
        if (r5.j() == true) goto L_0x0056;
     */
    @Override // com.oplus.aiunit.vision.x9e
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(android.view.View r5) {
        /*
        // Method dump skipped, instructions count: 581
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zw6.a(android.view.View):void");
    }

    @Override // com.oplus.aiunit.vision.x9e
    public final void b(int i, View view) {
        Integer num;
        hzn hzn = null;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i2 = R$id.picture3d_editor_id_watermark_position_top_left;
        if (num != null && num.intValue() == i2) {
            ljk ljk = this.g;
            if (ljk instanceof hzn) {
                hzn = (hzn) ljk;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i3 = R$id.picture3d_editor_id_watermark_position_bottom_left;
        if (num != null && num.intValue() == i3) {
            ljk ljk2 = this.g;
            if (ljk2 instanceof hzn) {
                hzn = (hzn) ljk2;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i4 = R$id.picture3d_editor_id_watermark_position_bottom;
        if (num != null && num.intValue() == i4) {
            ljk ljk3 = this.g;
            if (ljk3 instanceof hzn) {
                hzn = (hzn) ljk3;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i5 = R$id.picture3d_editor_id_watermark_position_center;
        if (num != null && num.intValue() == i5) {
            ljk ljk4 = this.g;
            if (ljk4 instanceof hzn) {
                hzn = (hzn) ljk4;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i6 = R$id.picture3d_editor_id_watermark_position_top_right;
        if (num != null && num.intValue() == i6) {
            ljk ljk5 = this.g;
            if (ljk5 instanceof hzn) {
                hzn = (hzn) ljk5;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i7 = R$id.picture3d_editor_id_watermark_position_bottom_right;
        if (num != null && num.intValue() == i7) {
            ljk ljk6 = this.g;
            if (ljk6 instanceof hzn) {
                hzn = (hzn) ljk6;
            }
            if (hzn != null) {
                hzn.e0(i);
                return;
            }
            return;
        }
        int i8 = R$id.picture_editor_text_watermark_font_size_small;
        if (num != null && num.intValue() == i8) {
            ljk ljk7 = this.g;
            if (ljk7 instanceof hzn) {
                hzn = (hzn) ljk7;
            }
            if (hzn != null) {
                hzn.d0(i);
                return;
            }
            return;
        }
        int i9 = R$id.picture_editor_text_watermark_font_size_medium;
        if (num != null && num.intValue() == i9) {
            ljk ljk8 = this.g;
            if (ljk8 instanceof hzn) {
                hzn = (hzn) ljk8;
            }
            if (hzn != null) {
                hzn.d0(i);
                return;
            }
            return;
        }
        int i10 = R$id.picture_editor_text_watermark_font_size_large;
        if (num != null && num.intValue() == i10) {
            ljk ljk9 = this.g;
            if (ljk9 instanceof hzn) {
                hzn = (hzn) ljk9;
            }
            if (hzn != null) {
                hzn.d0(i);
                return;
            }
            return;
        }
        int i11 = R$id.picture3d_editor_id_watermark_model_name;
        if (num != null && num.intValue() == i11) {
            ljk ljk10 = this.g;
            if (ljk10 instanceof hzn) {
                hzn = (hzn) ljk10;
            }
            if (hzn != null) {
                hzn.f0(true);
                return;
            }
            return;
        }
        int i12 = R$id.picture3d_editor_id_watermark_location;
        if (num != null && num.intValue() == i12) {
            ljk ljk11 = this.g;
            if (ljk11 instanceof hzn) {
                hzn = (hzn) ljk11;
            }
            if (hzn != null) {
                hzn.g0(true);
                return;
            }
            return;
        }
        int i13 = R$id.picture3d_editor_id_watermark_time;
        if (num != null && num.intValue() == i13) {
            ljk ljk12 = this.g;
            if (ljk12 instanceof hzn) {
                hzn = (hzn) ljk12;
            }
            if (hzn != null) {
                hzn.h0(true);
                return;
            }
            return;
        }
        int i14 = R$id.picture3d_editor_id_watermark_custom_info;
        if (num != null && num.intValue() == i14 && this.p != null) {
            String str = "";
            String i15 = bq4.i("watermark_custom_info_key", str);
            if (i15 != null) {
                str = i15;
            }
            ljk ljk13 = this.g;
            Intrinsics.checkNotNull(ljk13, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk13).c0(str);
        }
    }

    @Override // com.oplus.aiunit.vision.x9e
    public final void e() {
        hzn hzn;
        ljk ljk = this.g;
        if (ljk instanceof hzn) {
            hzn = (hzn) ljk;
        } else {
            hzn = null;
        }
        if (hzn != null) {
            hzn.t0();
        }
    }

    @Override // com.oplus.aiunit.vision.x9e
    public final void f(int i) {
        isn isn;
        String str;
        String str2;
        k4l g;
        jsn jsn;
        nwn nwn;
        k4l k4l;
        String str3;
        SpringFestivalBgColor springFestivalBgColor;
        SpringFestivalBgColor springFestivalBgColor2;
        k4l g2;
        ljk ljk = this.g;
        Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
        hzn hzn = (hzn) ljk;
        sua sua = hzn.c.b.f11340a;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        StringBuilder sb = new StringBuilder("onSpringWatermarkStyleSelected content:");
        if (isn == null || (g2 = isn.g()) == null) {
            str = null;
        } else {
            str = g2.c;
        }
        zr2.e(sb, str, "WatermarkSheet", null);
        if (isn != null) {
            jsn jsn2 = isn.e;
            if (jsn2 != null) {
                nwn i2 = isn.i();
                if (i2 != null) {
                    nwn = nwn.a(i2, null, false, false, false, null, null, null, 0, 0.0d, 0.0d, 1919);
                } else {
                    nwn = null;
                }
                Typeface font = hzn.t().getResources().getFont(R$font.source_han_serif_cn_bold);
                if (isn.g() != null) {
                    SpringFestivalStyle springFestivalStyle = SpringFestivalStyle.values()[i];
                    SpringFestivalStyle springFestivalStyle2 = SpringFestivalStyle.values()[i];
                    int[] iArr = hzn.a.c;
                    int i3 = iArr[springFestivalStyle2.ordinal()];
                    if (i3 == 1) {
                        kg8.e("WatermarkSheet", "GREETING", null);
                        str3 = hzn.t().getResources().getString(R$string.picture_editor_spring_festival_default);
                    } else if (i3 == 2) {
                        k4l g3 = isn.g();
                        if (g3 != null) {
                            str3 = g3.c;
                        }
                        str3 = null;
                    } else if (i3 == 3) {
                        k4l g4 = isn.g();
                        if (g4 != null) {
                            str3 = g4.c;
                        }
                        str3 = null;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    SpringFestivalStyle springFestivalStyle3 = SpringFestivalStyle.values()[i];
                    k4l g5 = isn.g();
                    if (g5 != null) {
                        springFestivalBgColor = g5.b;
                    } else {
                        springFestivalBgColor = null;
                    }
                    int i4 = iArr[springFestivalStyle3.ordinal()];
                    if (i4 == 1) {
                        springFestivalBgColor2 = SpringFestivalBgColor.RED;
                    } else if (i4 == 2) {
                        springFestivalBgColor2 = SpringFestivalBgColor.RED;
                        if (springFestivalBgColor == springFestivalBgColor2) {
                            springFestivalBgColor2 = SpringFestivalBgColor.GOLD;
                        }
                    } else if (i4 == 3) {
                        springFestivalBgColor2 = SpringFestivalBgColor.GOLD;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    k4l = new k4l(springFestivalStyle, springFestivalBgColor2, str3);
                } else {
                    k4l = null;
                }
                jsn = jsn.a(jsn2, null, nwn, null, null, null, null, null, k4l, font, null, null, false, 7805);
            } else {
                jsn = null;
            }
            isn.e = jsn;
        }
        StringBuilder sb2 = new StringBuilder("onSpringWatermarkStyleSelected content:");
        if (isn == null || (g = isn.g()) == null) {
            str2 = null;
        } else {
            str2 = g.c;
        }
        sb2.append(str2);
        kg8.e("WatermarkSheet", sb2.toString(), null);
        hzn.t0();
        hzn.b0();
    }

    @Override // com.oplus.aiunit.vision.x9e
    public final void g(View view) {
        Integer num;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i = R$id.picture3d_editor_id_watermark_model_name;
        if (num != null && num.intValue() == i) {
            ljk ljk = this.g;
            Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk).f0(false);
            return;
        }
        int i2 = R$id.picture3d_editor_id_watermark_location;
        if (num != null && num.intValue() == i2) {
            ljk ljk2 = this.g;
            Intrinsics.checkNotNull(ljk2, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk2).g0(false);
            return;
        }
        int i3 = R$id.picture3d_editor_id_watermark_time;
        if (num != null && num.intValue() == i3) {
            ljk ljk3 = this.g;
            Intrinsics.checkNotNull(ljk3, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk3).h0(false);
            return;
        }
        int i4 = R$id.picture3d_editor_id_watermark_custom_info;
        if (num != null && num.intValue() == i4) {
            ljk ljk4 = this.g;
            Intrinsics.checkNotNull(ljk4, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
            ((hzn) ljk4).c0("");
        }
    }

    @Override // com.oplus.aiunit.vision.x9e
    public final void h(int i) {
        isn isn;
        boolean z;
        String str;
        c4i f;
        PrivacyWatermarkStyle privacyWatermarkStyle;
        ljk ljk = this.g;
        Intrinsics.checkNotNull(ljk, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
        hzn hzn = (hzn) ljk;
        sua sua = hzn.c.b.f11340a;
        jsn jsn = null;
        c4i c4i = null;
        if (sua instanceof isn) {
            isn = (isn) sua;
        } else {
            isn = null;
        }
        if (isn == null || (f = isn.f()) == null || (privacyWatermarkStyle = f.f2642a) == null || privacyWatermarkStyle.ordinal() != i) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (isn != null) {
                jsn jsn2 = isn.e;
                if (jsn2 != null) {
                    c4i f2 = isn.f();
                    if (f2 != null) {
                        PrivacyWatermarkStyle privacyWatermarkStyle2 = PrivacyWatermarkStyle.values()[i];
                        int i2 = hzn.a.b[PrivacyWatermarkStyle.values()[i].ordinal()];
                        if (i2 == 1) {
                            str = hzn.t().getResources().getString(R$string.picture_editor_privacy_watermark_for_certificate);
                        } else if (i2 == 2) {
                            str = hzn.t().getResources().getString(R$string.picture_editor_privacy_watermark_for_register);
                        } else if (i2 != 3) {
                            str = "";
                        } else {
                            c4i f3 = isn.f();
                            if (f3 != null) {
                                str = f3.c;
                            } else {
                                str = null;
                            }
                        }
                        c4i = c4i.a(f2, privacyWatermarkStyle2, str, null, 4);
                    }
                    jsn = jsn.a(jsn2, null, null, null, null, null, c4i, null, null, null, null, null, false, 8159);
                }
                isn.e = jsn;
            }
            hzn.t0();
            hzn.b0();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        hzn hzn;
        isn isn;
        jsn jsn;
        jsn jsn2;
        isn y;
        super.n(view);
        ljk ljk = this.g;
        jsn jsn3 = null;
        c4i c4i = null;
        jsn3 = null;
        if (ljk instanceof hzn) {
            hzn = (hzn) ljk;
        } else {
            hzn = null;
        }
        if (!(hzn == null || (jsn2 = hzn.w) == null || (y = hzn.y()) == null)) {
            y.e = jsn.a(jsn2, null, null, null, null, null, null, null, null, null, null, null, false, 8191);
        }
        dx6 dx6 = this.p;
        if (dx6 != null) {
            dx6.M0("");
            if (bq4.e("feature_is_support_privacy_watermark", false, 6)) {
                dx6 dx62 = this.p;
                if (dx62 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editorWatermarkUIController");
                    dx62 = null;
                }
                zd6 zd6 = dx62.p;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.EditorWatermarkState");
                ljk ljk2 = ((zw6) zd6).g;
                Intrinsics.checkNotNull(ljk2, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.watermark.WatermarkSheet");
                hzn hzn2 = (hzn) ljk2;
                sua sua = hzn2.c.b.f11340a;
                if (sua instanceof isn) {
                    isn = (isn) sua;
                } else {
                    isn = null;
                }
                isn y2 = hzn2.y();
                if (y2 != null) {
                    if (!(isn == null || (jsn = isn.e) == null)) {
                        c4i f = hzn2.y().f();
                        if (f != null) {
                            c4i = c4i.a(f, null, "", "", 1);
                        }
                        jsn3 = jsn.a(jsn, null, null, null, null, null, c4i, null, null, null, null, null, false, 8159);
                    }
                    y2.e = jsn3;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        jsn jsn;
        super.p();
        this.b.E.p = true;
        kg8.e("EditorWatermarkState", "[create] enter watermark editor", null);
        isn U = U();
        if (U != null && (jsn = U.e) != null) {
            jsn.n();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new hzn();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        q8h q8h = this.d;
        Intrinsics.checkNotNullExpressionValue(q8h, "mPictureContext");
        ViewGroup viewGroup = this.f;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "mRootView");
        dx6 dx6 = new dx6(q8h, viewGroup, this);
        Intrinsics.checkNotNullParameter(this, "listener");
        dx6.W = this;
        this.p = dx6;
        return dx6;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void t() {
        jsn jsn;
        kg8.e("EditorWatermarkState", "[destroy] exit watermark editor", null);
        isn U = U();
        if (!(U == null || (jsn = U.e) == null)) {
            jsn.n();
        }
        super.t();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
