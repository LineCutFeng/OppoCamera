package com.oplus.gallery.photoeditor.editingvvm.watermark.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.gyl;
import com.oplus.aiunit.vision.hwe;
import com.oplus.aiunit.vision.iwe;
import com.oplus.aiunit.vision.j16;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.lh2;
import com.oplus.aiunit.vision.y05;
import com.oplus.aiunit.vision.yt4;
import com.oplus.aiunit.vision.z05;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$style;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CustomInfoEditDialogHelper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", com.baidu.mapauto.auth.net.a.b, "b", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCustomInfoEditDialogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomInfoEditDialogHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,306:1\n107#2:307\n79#2,22:308\n58#3,23:330\n93#3,3:353\n49#3:356\n65#3,16:357\n93#3,3:373\n*S KotlinDebug\n*F\n+ 1 CustomInfoEditDialogHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermark/dialog/CustomInfoEditDialogHelper\n*L\n120#1:307\n120#1:308,22\n264#1:330,23\n264#1:353,3\n273#1:356\n273#1:357,16\n273#1:373,3\n*E\n"})
/* loaded from: classes10.dex */
public final class CustomInfoEditDialogHelper extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int o = 0;

    /* renamed from: a  reason: collision with root package name */
    public j16 f15066a;
    public COUIInputView b;
    public boolean f;
    public int g;
    public boolean h;
    public int l;
    public a m;
    public b n;
    public String c = "";
    public String d = "";
    public String e = "";
    public boolean i = true;
    public boolean j = true;
    public boolean k = true;

    /* compiled from: CustomInfoEditDialogHelper.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b(String str);

        void c(String str);
    }

    /* compiled from: CustomInfoEditDialogHelper.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void a(int i);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CustomInfoEditDialogHelper(Context context, int i, int i2) {
        super(context, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a() {
        j16 j16;
        j16 j162 = this.f15066a;
        boolean z = false;
        if (j162 != null && j162.f()) {
            z = true;
        }
        if (z && (j16 = this.f15066a) != null) {
            j16.b();
        }
        this.m = null;
        this.n = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r0.isErrorState() == true) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "errorMsg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.coui.appcompat.edittext.COUIInputView r0 = r3.b
            r1 = 0
            if (r0 == 0) goto L_0x0018
            com.coui.appcompat.edittext.COUIEditText r0 = r0.getEditText()
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.isErrorState()
            r2 = 1
            if (r0 != r2) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r2 = r1
        L_0x0019:
            if (r2 == 0) goto L_0x002b
            com.coui.appcompat.edittext.COUIInputView r0 = r3.b
            if (r0 == 0) goto L_0x0024
            com.coui.appcompat.edittext.COUIEditText r0 = r0.getEditText()
            goto L_0x0025
        L_0x0024:
            r0 = 0
        L_0x0025:
            if (r0 != 0) goto L_0x0028
            goto L_0x002b
        L_0x0028:
            r0.setErrorState(r1)
        L_0x002b:
            com.coui.appcompat.edittext.COUIInputView r3 = r3.b
            if (r3 == 0) goto L_0x0032
            r3.showError(r4)
        L_0x0032:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper.b(java.lang.String):void");
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        boolean z;
        int i;
        int i2;
        COUIEditText editText;
        Window e;
        Button button;
        AlertDialog alertDialog = null;
        if (!yt4.b(getContext())) {
            j16 j16 = this.f15066a;
            boolean z2 = false;
            if (j16 == null || !j16.f()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (this.f) {
                    i = R$style.CustomEditDialogWithInputCount;
                } else {
                    i = R$style.CustomEditDialogWithoutInputCount;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (bq4.e("feature_is_support_hassel_device", false, 6)) {
                    i2 = com.support.appcompat.R$style.Theme_COUI_Dark_Orange;
                } else {
                    i2 = com.support.appcompat.R$style.Theme_COUI_Dark_Yellow;
                }
                j16.a aVar = new j16.a(i, context, Integer.valueOf(i2));
                int i3 = R$string.common_save;
                hwe hwe = new hwe(this, 1);
                COUIAlertDialogBuilder cOUIAlertDialogBuilder = aVar.f8573a;
                cOUIAlertDialogBuilder.setPositiveButton(i3, (DialogInterface.OnClickListener) hwe);
                cOUIAlertDialogBuilder.setNegativeButton(R$string.common_cancel, (DialogInterface.OnClickListener) new iwe(this, 2));
                aVar.g(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.w05
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        int i4 = CustomInfoEditDialogHelper.o;
                        CustomInfoEditDialogHelper customInfoEditDialogHelper = CustomInfoEditDialogHelper.this;
                        Intrinsics.checkNotNullParameter(customInfoEditDialogHelper, "this$0");
                        CustomInfoEditDialogHelper.a aVar2 = customInfoEditDialogHelper.m;
                        if (aVar2 != null) {
                            aVar2.a();
                        }
                    }
                });
                aVar.j(this.c);
                aVar.e(this.j);
                aVar.f(this.i);
                j16 j162 = (j16) aVar.a();
                j162.k();
                this.f15066a = j162;
                String str = this.d;
                String str2 = this.e;
                COUIInputView cOUIInputView = (COUIInputView) j162.c(R$id.input_first);
                this.b = cOUIInputView;
                if (cOUIInputView != null) {
                    COUIEditText editText2 = cOUIInputView.getEditText();
                    if (editText2 != null) {
                        Intrinsics.checkNotNull(editText2);
                        editText2.setHint(str2);
                        editText2.setEllipsize(TextUtils.TruncateAt.END);
                        editText2.setText(str);
                        editText2.setSingleLine();
                        editText2.selectAll();
                        jyl.a(editText2, new InputFilter() { // from class: com.oplus.aiunit.vision.x05
                            @Override // android.text.InputFilter
                            public final CharSequence filter(CharSequence charSequence, int i4, int i5, Spanned spanned, int i6, int i7) {
                                int i8 = CustomInfoEditDialogHelper.o;
                                CustomInfoEditDialogHelper customInfoEditDialogHelper = CustomInfoEditDialogHelper.this;
                                Intrinsics.checkNotNullParameter(customInfoEditDialogHelper, "this$0");
                                Intrinsics.checkNotNullParameter(charSequence, "source");
                                Intrinsics.checkNotNullParameter(spanned, "dest");
                                if (customInfoEditDialogHelper.k || !jyl.b(charSequence)) {
                                    customInfoEditDialogHelper.l = 0;
                                    return charSequence;
                                }
                                customInfoEditDialogHelper.l = 1;
                                return spanned.subSequence(i6, i7);
                            }
                        });
                        jyl.a(editText2, new gyl(this.g, null, false));
                        editText2.addTextChangedListener(new y05(this, editText2));
                        editText2.addTextChangedListener(new z05(this));
                    }
                    if (this.f) {
                        cOUIInputView.setMaxCount(this.g);
                    }
                    cOUIInputView.setEnableError(this.h);
                }
                j16 j163 = this.f15066a;
                if (j163 != null) {
                    if (str.length() > 0) {
                        z2 = true;
                    }
                    AlertDialog alertDialog2 = j163.b;
                    if (alertDialog2 != null) {
                        button = alertDialog2.getButton(-1);
                    } else {
                        button = null;
                    }
                    if (button != null) {
                        button.setEnabled(z2);
                    }
                }
                COUIInputView cOUIInputView2 = this.b;
                if (!(cOUIInputView2 == null || (editText = cOUIInputView2.getEditText()) == null)) {
                    editText.setFocusable(true);
                    editText.requestFocus();
                    j16 j164 = this.f15066a;
                    if (!(j164 == null || (e = j164.e()) == null)) {
                        e.setSoftInputMode(5);
                    }
                }
                j16 j165 = this.f15066a;
                if (j165 != null) {
                    alertDialog = j165.b;
                }
                lh2.f(alertDialog);
            }
        }
        return alertDialog;
    }
}
