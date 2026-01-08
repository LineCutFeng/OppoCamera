package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.oplus.aiunit.vision.vnb;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$style;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SecurityShareSettingDialog.kt */
@SourceDebugExtension({"SMAP\nSecurityShareSettingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SecurityShareSettingDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/SecurityShareSettingDialog\n+ 2 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n122#2,14:418\n1#3:432\n*S KotlinDebug\n*F\n+ 1 SecurityShareSettingDialog.kt\ncom/oplus/gallery/sharepage/securityshare/widget/SecurityShareSettingDialog\n*L\n143#1:418,14\n*E\n"})
/* loaded from: classes10.dex */
public final class kpj implements View.OnClickListener {
    public final boolean A = bq4.e("is_realme_brand", false, 6);
    public final boolean B = bq4.e("is_oneplus_brand", false, 6);

    /* renamed from: a  reason: collision with root package name */
    public final Context f6421a;
    public a b;
    public View c;
    public View d;
    public View e;
    public View f;
    public TextView g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;
    public View o;
    public TextView p;
    public COUICheckBox q;
    public COUICheckBox r;
    public COUICheckBox s;
    public COUICheckBox t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public vnb z;

    /* compiled from: SecurityShareSettingDialog.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(boolean z, boolean z2, boolean z3, boolean z4);

        void onCancel();
    }

    public kpj(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        this.f6421a = fragmentActivity;
    }

    public final boolean a() {
        vnb vnb = this.z;
        if (vnb == null || !vnb.f()) {
            return false;
        }
        return true;
    }

    public final void b(dxh dxh, dxh dxh2, cn4 cn4, cn4 cn42) {
        View view;
        View view2;
        View view3;
        TextView textView;
        TextView textView2;
        View view4;
        TextView textView3;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(dxh, "locationStatus");
        Intrinsics.checkNotNullParameter(dxh2, "shotInfoStatus");
        Intrinsics.checkNotNullParameter(cn4, "imageFormatStatus");
        Intrinsics.checkNotNullParameter(cn42, "videoFormatStatus");
        vnb vnb = this.z;
        if (vnb != null) {
            if (!a()) {
                vnb = null;
            }
            if (vnb != null) {
                vnb.b();
            }
        }
        int i5 = R$style.SecurityShare;
        Context context = this.f6421a;
        vnb.a aVar = new vnb.a(context, i5);
        aVar.l(R$string.base_cancel, new wve(this, 3));
        aVar.f8573a.setPositiveButton(R$string.base_done, (DialogInterface.OnClickListener) new xve(this, 3));
        aVar.c = new t84(this, 2);
        aVar.i(R$string.base_share_option_title);
        boolean z2 = true;
        aVar.d().setSupportDynamicMarginTop(true);
        vnb vnb2 = (vnb) aVar.a();
        vnb2.k();
        this.z = vnb2;
        this.c = vnb2.c(R$id.location_info_parent);
        vnb vnb3 = this.z;
        if (vnb3 != null) {
            view = vnb3.c(R$id.shot_info_parent);
        } else {
            view = null;
        }
        this.d = view;
        vnb vnb4 = this.z;
        if (vnb4 != null) {
            view2 = vnb4.c(R$id.image_convert_parent);
        } else {
            view2 = null;
        }
        this.e = view2;
        vnb vnb5 = this.z;
        if (vnb5 != null) {
            view3 = vnb5.c(R$id.video_convert_parent);
        } else {
            view3 = null;
        }
        this.f = view3;
        View view5 = this.c;
        if (view5 != null) {
            view5.setOnClickListener(this);
        }
        View view6 = this.d;
        if (view6 != null) {
            view6.setOnClickListener(this);
        }
        View view7 = this.f;
        if (view7 != null) {
            view7.setOnClickListener(this);
        }
        View view8 = this.e;
        if (view8 != null) {
            view8.setOnClickListener(this);
        }
        View view9 = this.c;
        if (view9 != null) {
            TextView textView4 = (TextView) view9.findViewById(R$id.tv_title);
            this.g = textView4;
            if (textView4 != null) {
                textView4.setText(R$string.base_setting_security_share_send_erase_location_title);
            }
            this.h = (TextView) view9.findViewById(R$id.tv_subtitle);
            this.q = (COUICheckBox) view9.findViewById(R$id.checkbox);
        }
        View view10 = this.d;
        if (view10 != null) {
            TextView textView5 = (TextView) view10.findViewById(R$id.tv_title);
            this.i = textView5;
            if (textView5 != null) {
                textView5.setText(R$string.base_security_share_send_erase_take_photo_title);
            }
            this.j = (TextView) view10.findViewById(R$id.tv_subtitle);
            this.r = (COUICheckBox) view10.findViewById(R$id.checkbox);
        }
        View view11 = this.e;
        if (view11 != null) {
            TextView textView6 = (TextView) view11.findViewById(R$id.tv_title);
            if (textView6 != null) {
                textView6.setText(R$string.base_setting_share_convert_image_title);
            }
            this.k = (TextView) view11.findViewById(R$id.tv_subtitle);
            this.s = (COUICheckBox) view11.findViewById(R$id.checkbox);
        }
        View view12 = this.f;
        if (view12 != null) {
            TextView textView7 = (TextView) view12.findViewById(R$id.tv_title);
            if (textView7 != null) {
                textView7.setText(R$string.base_setting_share_convert_video_title);
            }
            this.l = (TextView) view12.findViewById(R$id.tv_subtitle);
            this.t = (COUICheckBox) view12.findViewById(R$id.checkbox);
        }
        vnb vnb6 = this.z;
        if (vnb6 != null) {
            textView = (TextView) vnb6.c(R$id.tv_security_subtitle);
        } else {
            textView = null;
        }
        this.m = textView;
        vnb vnb7 = this.z;
        if (vnb7 != null) {
            textView2 = (TextView) vnb7.c(R$id.tv_compatible_subtitle);
        } else {
            textView2 = null;
        }
        this.n = textView2;
        vnb vnb8 = this.z;
        if (vnb8 != null) {
            view4 = vnb8.c(R$id.compatible_line);
        } else {
            view4 = null;
        }
        this.o = view4;
        vnb vnb9 = this.z;
        if (vnb9 != null) {
            textView3 = (TextView) vnb9.c(R$id.tv_default_security_setting);
        } else {
            textView3 = null;
        }
        this.p = textView3;
        String string = context.getString(R$string.base_security_share_default_setting_link);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R$string.base_security_share_default_setting_desc, string);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        int i6 = StringsKt__StringsKt.indexOf$default((CharSequence) string2, string, 0, false, 6, (Object) null);
        int length = string.length() + i6;
        TextView textView8 = this.p;
        if (textView8 != null) {
            int i7 = R$color.base_span_text_color;
            if (i6 < 0 || length < 0 || i6 > length) {
                kg8.e("TextView", cfi.a("setNoLineClickableSpan: start:", i6, ",end:", length), null);
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
                spannableStringBuilder.setSpan(new lpj(textView8.getContext().getColorStateList(i7), context), i6, length, 17);
                textView8.setText(spannableStringBuilder);
                textView8.setMovementMethod(new yjd());
                textView8.setHighlightColor(0);
            }
        }
        this.w = dxh2.b;
        boolean z3 = dxh.b;
        this.v = z3;
        this.x = cn4.b;
        this.y = cn42.b;
        boolean z4 = dxh.f3469a;
        View view13 = this.c;
        if (view13 != null) {
            view13.setEnabled(z4);
        }
        TextView textView9 = this.g;
        if (textView9 != null) {
            textView9.setEnabled(z4);
        }
        COUICheckBox cOUICheckBox = this.q;
        if (cOUICheckBox != null) {
            cOUICheckBox.setEnabled(z4);
        }
        COUICheckBox cOUICheckBox2 = this.q;
        if (cOUICheckBox2 != null) {
            cOUICheckBox2.setChecked(z3);
        }
        TextView textView10 = this.h;
        if (textView10 != null) {
            textView10.setEnabled(z4);
        }
        TextView textView11 = this.h;
        if (textView11 != null) {
            if (z4) {
                i4 = R$string.base_security_share_send_erase_location_detail;
            } else {
                i4 = R$string.base_security_share_no_location;
            }
            textView11.setText(context.getString(i4));
        }
        boolean z5 = dxh2.f3469a;
        boolean z6 = this.w;
        View view14 = this.d;
        if (view14 != null) {
            view14.setEnabled(z5);
        }
        TextView textView12 = this.i;
        if (textView12 != null) {
            textView12.setEnabled(z5);
        }
        COUICheckBox cOUICheckBox3 = this.r;
        if (cOUICheckBox3 != null) {
            cOUICheckBox3.setEnabled(z5);
        }
        COUICheckBox cOUICheckBox4 = this.r;
        if (cOUICheckBox4 != null) {
            cOUICheckBox4.setChecked(z6);
        }
        TextView textView13 = this.j;
        if (textView13 != null) {
            textView13.setEnabled(z5);
        }
        TextView textView14 = this.j;
        if (textView14 != null) {
            if (z5) {
                i3 = R$string.base_security_share_send_erase_take_photo_detail;
            } else {
                i3 = R$string.base_security_share_no_shooting_data;
            }
            textView14.setText(context.getString(i3));
        }
        boolean z7 = cn4.f2906a;
        boolean z8 = this.x;
        boolean z9 = this.A;
        boolean z10 = this.B;
        if (z7) {
            View view15 = this.e;
            if (view15 != null) {
                view15.setVisibility(0);
            }
            COUICheckBox cOUICheckBox5 = this.s;
            if (cOUICheckBox5 != null) {
                cOUICheckBox5.setChecked(z8);
            }
            TextView textView15 = this.k;
            if (textView15 != null) {
                if (z10) {
                    i2 = R$string.base_setting_image_convert_summary_not_support_oneplus;
                } else if (z9) {
                    i2 = R$string.base_setting_image_convert_summary_not_support_realme;
                } else {
                    i2 = R$string.base_setting_image_convert_summary_not_support;
                }
                textView15.setText(context.getString(i2));
            }
        } else {
            View view16 = this.e;
            if (view16 != null) {
                view16.setVisibility(8);
            }
        }
        boolean z11 = cn42.f2906a;
        boolean z12 = this.y;
        if (z11) {
            View view17 = this.f;
            if (view17 != null) {
                view17.setVisibility(0);
            }
            COUICheckBox cOUICheckBox6 = this.t;
            if (cOUICheckBox6 != null) {
                cOUICheckBox6.setChecked(z12);
            }
            TextView textView16 = this.l;
            if (textView16 != null) {
                if (z10) {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support_oneplus;
                } else if (z9) {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support_realme;
                } else {
                    i = R$string.base_setting_hdr_convert_to_sdr_summary_not_support;
                }
                textView16.setText(context.getString(i));
            }
        } else {
            View view18 = this.f;
            if (view18 != null) {
                view18.setVisibility(8);
            }
        }
        if (dxh.f3469a || dxh2.f3469a) {
            z = true;
        } else {
            z = false;
        }
        if (!cn4.f2906a && !cn42.f2906a) {
            z2 = false;
        }
        if (z) {
            TextView textView17 = this.m;
            if (textView17 != null) {
                textView17.setVisibility(8);
            }
        } else {
            TextView textView18 = this.m;
            if (textView18 != null) {
                textView18.setVisibility(0);
            }
            View view19 = this.c;
            if (view19 != null) {
                view19.setVisibility(8);
            }
            View view20 = this.d;
            if (view20 != null) {
                view20.setVisibility(8);
            }
        }
        if (z2) {
            TextView textView19 = this.n;
            if (textView19 != null) {
                textView19.setVisibility(8);
            }
            View view21 = this.o;
            if (view21 != null) {
                view21.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView20 = this.n;
        if (textView20 != null) {
            textView20.setVisibility(0);
        }
        View view22 = this.o;
        if (view22 != null) {
            view22.setVisibility(0);
        }
        View view23 = this.e;
        if (view23 != null) {
            view23.setVisibility(8);
        }
        View view24 = this.f;
        if (view24 != null) {
            view24.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        COUICheckBox cOUICheckBox;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        int i = R$id.location_info_parent;
        if (num != null && num.intValue() == i) {
            COUICheckBox cOUICheckBox2 = this.q;
            if (cOUICheckBox2 != null) {
                cOUICheckBox2.setChecked(!cOUICheckBox2.isChecked());
                return;
            }
            return;
        }
        int i2 = R$id.shot_info_parent;
        if (num != null && num.intValue() == i2) {
            COUICheckBox cOUICheckBox3 = this.r;
            if (cOUICheckBox3 != null) {
                cOUICheckBox3.setChecked(!cOUICheckBox3.isChecked());
                return;
            }
            return;
        }
        int i3 = R$id.image_convert_parent;
        if (num != null && num.intValue() == i3) {
            COUICheckBox cOUICheckBox4 = this.s;
            if (cOUICheckBox4 != null) {
                cOUICheckBox4.setChecked(!cOUICheckBox4.isChecked());
                return;
            }
            return;
        }
        int i4 = R$id.video_convert_parent;
        if (num != null && num.intValue() == i4 && (cOUICheckBox = this.t) != null) {
            cOUICheckBox.setChecked(!cOUICheckBox.isChecked());
        }
    }
}
