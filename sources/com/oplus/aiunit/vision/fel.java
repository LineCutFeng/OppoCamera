package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.coui.appcompat.statement.COUIStatementClickableSpan;
import java.util.ArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: StringSpanParams.kt */
@SourceDebugExtension({"SMAP\nStringSpanParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringSpanParams.kt\ncom/oplus/gallery/foundation/authorizing/ui/text/style/StringSpanParams\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,70:1\n11095#2:71\n11430#2,3:72\n13374#2,3:77\n37#3,2:75\n*S KotlinDebug\n*F\n+ 1 StringSpanParams.kt\ncom/oplus/gallery/foundation/authorizing/ui/text/style/StringSpanParams\n*L\n52#1:71\n52#1:72,3\n55#1:77,3\n52#1:75,2\n*E\n"})
/* loaded from: classes9.dex */
public final class fel {

    /* renamed from: a  reason: collision with root package name */
    public final String f4101a;
    public final int[] b;
    public final a[] c;

    /* compiled from: StringSpanParams.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void b();
    }

    /* compiled from: StringSpanParams.kt */
    /* loaded from: classes9.dex */
    public static final class b extends COUIStatementClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fel f4102a;
        public final /* synthetic */ int b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, fel fel, int i) {
            super(context);
            this.f4102a = fel;
            this.b = i;
        }

        @Override // com.coui.appcompat.statement.COUIStatementClickableSpan, android.text.style.ClickableSpan
        public final void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "widget");
            super.onClick(view);
            this.f4102a.c[this.b].b();
        }
    }

    @JvmOverloads
    public fel(String str, int[] iArr, a[] aVarArr) {
        this.f4101a = str;
        this.b = iArr;
        this.c = aVarArr;
    }

    public final CharSequence a(Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.f4101a;
        if (str == null) {
            return "";
        }
        int[] iArr = this.b;
        if (iArr != null) {
            boolean z3 = true;
            if (iArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                a[] aVarArr = this.c;
                if (aVarArr != null) {
                    if (aVarArr.length == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        z3 = false;
                    }
                }
                if (z3 || iArr.length != aVarArr.length) {
                    return "";
                }
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i : iArr) {
                    arrayList.add(context.getString(i));
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                int length = strArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    String str2 = strArr[i2];
                    Intrinsics.checkNotNull(str2);
                    int i4 = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
                    spannableStringBuilder.setSpan(new b(context, this, i3), i4, str2.length() + i4, 33);
                    i2++;
                    i3++;
                }
                return spannableStringBuilder;
            }
        }
        return str;
    }
}
