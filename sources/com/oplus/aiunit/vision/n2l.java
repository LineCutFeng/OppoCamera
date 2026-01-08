package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.coui.appcompat.statement.COUIStatementClickableSpan;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SpanParams.kt */
@SourceDebugExtension({"SMAP\nSpanParams.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanParams.kt\ncom/oplus/gallery/foundation/authorizing/ui/text/style/SpanParams\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,82:1\n11095#2:83\n11430#2,3:84\n13374#2,3:89\n37#3,2:87\n*S KotlinDebug\n*F\n+ 1 SpanParams.kt\ncom/oplus/gallery/foundation/authorizing/ui/text/style/SpanParams\n*L\n56#1:83\n56#1:84,3\n60#1:89,3\n56#1:87,2\n*E\n"})
/* loaded from: classes9.dex */
public final class n2l {

    /* renamed from: a  reason: collision with root package name */
    public final int f7417a;
    public final int[] b;
    public final a[] c;
    public final boolean d;

    /* compiled from: SpanParams.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void b();
    }

    /* compiled from: SpanParams.kt */
    /* loaded from: classes9.dex */
    public static final class b extends COUIStatementClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n2l f7418a;
        public final /* synthetic */ int b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, n2l n2l, int i) {
            super(context);
            this.f7418a = n2l;
            this.b = i;
        }

        @Override // com.coui.appcompat.statement.COUIStatementClickableSpan, android.text.style.ClickableSpan
        public final void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "widget");
            super.onClick(view);
            this.f7418a.c[this.b].b();
        }
    }

    public /* synthetic */ n2l(int i, int[] iArr, a[] aVarArr, int i2) {
        this(i, (i2 & 2) != 0 ? null : iArr, (i2 & 4) != 0 ? null : aVarArr, false);
    }

    public final CharSequence a(Context context) {
        boolean z;
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = this.f7417a;
        if (i2 == 0) {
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
                for (int i3 : iArr) {
                    arrayList.add(context.getString(i3));
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                String string = context.getString(i2, Arrays.copyOf(strArr, strArr.length));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int length = strArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    String str = strArr[i4];
                    int i6 = i5 + 1;
                    if (this.d) {
                        Intrinsics.checkNotNull(str);
                        i = StringsKt__StringsKt.lastIndexOf$default(string, str, 0, false, 6, (Object) null);
                    } else {
                        Intrinsics.checkNotNull(str);
                        i = StringsKt__StringsKt.indexOf$default((CharSequence) string, str, 0, false, 6, (Object) null);
                    }
                    if (i != -1) {
                        spannableStringBuilder.setSpan(new b(context, this, i5), i, str.length() + i, 33);
                    }
                    i4++;
                    i5 = i6;
                }
                return spannableStringBuilder;
            }
        }
        String string2 = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @JvmOverloads
    public n2l(int i, int[] iArr, a[] aVarArr, boolean z) {
        this.f7417a = i;
        this.b = iArr;
        this.c = aVarArr;
        this.d = z;
    }
}
