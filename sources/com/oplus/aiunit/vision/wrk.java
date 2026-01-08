package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.Editable;
import android.view.inputmethod.InputMethodManager;
import com.coui.appcompat.edittext.COUIEditText;
import com.oplus.gallery.foundation.ui.R$string;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SingleEditWithCountDialog.kt */
@SourceDebugExtension({"SMAP\nSingleEditWithCountDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleEditWithCountDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditWithCountDialog\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,323:1\n107#2:324\n79#2,22:325\n107#2:347\n79#2,22:348\n58#3,23:370\n93#3,3:393\n49#3:396\n65#3,16:397\n93#3,3:413\n*S KotlinDebug\n*F\n+ 1 SingleEditWithCountDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/SingleEditWithCountDialog\n*L\n139#1:324\n139#1:325,22\n144#1:347\n144#1:348,22\n259#1:370,23\n259#1:393,3\n273#1:396\n273#1:397,16\n273#1:413,3\n*E\n"})
/* loaded from: classes9.dex */
public final class wrk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11829a;
    public hw4 b;
    public COUIEditText c;
    public a f;
    public Integer g;
    public Integer h;
    public boolean k;
    public String d = "";
    public String e = "";
    public String i = "";
    public int j = 20;
    public boolean l = true;

    /* compiled from: SingleEditWithCountDialog.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a();

        void b(String str);
    }

    public wrk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11829a = context;
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
    }

    public final void a() {
        int i;
        Editable editable;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        int i5;
        boolean z3;
        COUIEditText cOUIEditText = this.c;
        if (cOUIEditText == null || cOUIEditText.getText() == null) {
            Integer num = this.h;
            if (num != null) {
                i = num.intValue();
            } else {
                i = R$string.common_edit_text_hint;
            }
            kim.g(i);
            return;
        }
        COUIEditText cOUIEditText2 = this.c;
        if (cOUIEditText2 != null) {
            editable = cOUIEditText2.getText();
        } else {
            editable = null;
        }
        String valueOf = String.valueOf(editable);
        int length = valueOf.length() - 1;
        boolean z4 = false;
        int i6 = 0;
        boolean z5 = false;
        while (i6 <= length) {
            if (!z5) {
                i5 = i6;
            } else {
                i5 = length;
            }
            if (Intrinsics.compare((int) valueOf.charAt(i5), 32) <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z5) {
                if (!z3) {
                    z5 = true;
                } else {
                    i6++;
                }
            } else if (!z3) {
                break;
            } else {
                length--;
            }
        }
        String obj = valueOf.subSequence(i6, length + 1).toString();
        if (obj.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Integer num2 = this.h;
            if (num2 != null) {
                i4 = num2.intValue();
            } else {
                i4 = R$string.common_edit_text_hint;
            }
            kim.g(i4);
            return;
        }
        String str = StringsKt__StringsJVMKt.replace$default(obj, ".", "", false, 4, (Object) null);
        int length2 = str.length() - 1;
        int i7 = 0;
        boolean z6 = false;
        while (i7 <= length2) {
            if (!z6) {
                i3 = i7;
            } else {
                i3 = length2;
            }
            if (Intrinsics.compare((int) str.charAt(i3), 32) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z6) {
                if (!z2) {
                    z6 = true;
                } else {
                    i7++;
                }
            } else if (!z2) {
                break;
            } else {
                length2--;
            }
        }
        if (str.subSequence(i7, length2 + 1).toString().length() == 0) {
            z4 = true;
        }
        if (z4 || (StringsKt__StringsJVMKt.startsWith$default(obj, ".", false, 2, null))) {
            Integer num3 = this.g;
            if (num3 != null) {
                i2 = num3.intValue();
            } else {
                i2 = R$string.common_create_album_invalid_string;
            }
            kim.g(i2);
            return;
        }
        this.k = true;
        a aVar = this.f;
        if (aVar != null) {
            aVar.b(obj);
        }
    }
}
